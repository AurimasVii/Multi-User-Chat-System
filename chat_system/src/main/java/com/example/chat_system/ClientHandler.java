package com.example.chat_system;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ClientHandler implements Runnable {
    // Static map of all connected clients by username
    private static final Map<String, ClientHandler> allClients = new ConcurrentHashMap<>();

    private final Socket socket;
    private final RoomManger roomManager;
    private DataInputStream in;
    private DataOutputStream out;
    private Client client;
    private String currentRoom = null;

    public ClientHandler(Socket socket, RoomManger roomManager) {
        this.socket = socket;
        this.roomManager = roomManager;
    }

    @Override
    public void run() {
        try {
            in = new DataInputStream(socket.getInputStream());
            out = new DataOutputStream(socket.getOutputStream());

            out.writeUTF("Enter your username:");
            String username = in.readUTF().trim();
            if (username.isEmpty()) username = "Anonymous";

            client = new Client(username, socket);
            allClients.put(username, this);
            FileStorageService.saveUser(username);

            out.writeUTF("Welcome " + username + "! Use /join <room>, /pm <user> <message>.");

            while (true) {
                String msg = in.readUTF();

                if (msg.startsWith("/join ")) {
                    String roomName = msg.substring(6).trim();
                    joinRoom(roomName);

                }

                else if (msg.equals("/rooms")) {
                    out.writeUTF("Available rooms: " + String.join(", ", roomManager.getAllRoomNames()));
                }

                else if (msg.startsWith("/pm ")) {
                    handlePrivateMessage(msg);
                }

                else if(msg.startsWith("/users")) {
                    String users = String.join(", ", allClients.keySet());
                    sendMessage("Online users: " + users);
                }

                else {
                    if (currentRoom != null) {
                        sendMessage("You: " + msg); // echo back to sender
                        String fullMessage = client.getUsername() + ": " + msg;
                        roomManager.broadcastToRoom(currentRoom, fullMessage, this);
                        FileStorageService.logMessage(currentRoom, client.getUsername(), msg);

                    } else {
                        out.writeUTF("[System] Join a room first with /join <room>");
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("[Disconnected] " + (client != null ? client.getUsername() : "unknown"));
        } finally {
            cleanup();
        }
    }

    private void joinRoom(String roomName) throws IOException {
        if (currentRoom != null) {
            // Notify the old room that this user left
            roomManager.broadcastToRoom(currentRoom, "[System] " + client.getUsername() + " left the room.", this);

            // Remove the user from the old room
            roomManager.leaveRoom(currentRoom, this);
        }

        // Check if the room exists, and create it if it doesn't
        if (!roomManager.roomExists(roomName)) {
            FileStorageService.saveRoom(roomName); // Save the new room to persistent storage
        }

        currentRoom = roomName;

        roomManager.joinRoom(currentRoom, this);
        out.writeUTF("/roomChanged " + currentRoom);
        roomManager.broadcastToRoom(currentRoom, "[System] " + client.getUsername() + " joined the room.", this);
    }

    private void handlePrivateMessage(String msg) throws IOException {
        String[] parts = msg.split(" ", 3);
        if (parts.length < 3) {
            sendMessage("[System] Usage: /pm <username> <message>");
            return;
        }

        String recipientName = parts[1];
        String privateMsg = parts[2];

        ClientHandler recipient = allClients.get(recipientName);
        if (recipient != null) {
            recipient.sendMessage("[PM from " + client.getUsername() + "]: " + privateMsg);
            sendMessage("[PM to " + recipientName + "]: " + privateMsg);
            FileStorageService.logMessage(currentRoom, client.getUsername(), "[PM from " + client.getUsername() + "]: " + privateMsg + " to "+ recipientName);
        } else {
            sendMessage("[System] User '" + recipientName + "' not found.");
        }
    }

    public void sendMessage(String message) {
        try {
            out.writeUTF(message); //utf-8 tipo zinute yra issunciama
        } catch (IOException e) {
            System.err.println("Failed to send message to " + client.getUsername());
        }
    }

    private void cleanup() {
        try {
            allClients.remove(client.getUsername());

            if (currentRoom != null) {
                roomManager.leaveRoom(currentRoom, this);
                roomManager.broadcastToRoom(currentRoom, "[System] " + client.getUsername() + " left the room.", this);
            }

            if (!socket.isClosed()) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Client getClient() {
        return client;
    }
}
