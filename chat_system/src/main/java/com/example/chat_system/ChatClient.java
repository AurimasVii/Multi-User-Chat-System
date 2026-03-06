package com.example.chat_system;

import javafx.application.Platform;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.function.Consumer;

public class ChatClient {
    private Socket socket;
    private DataInputStream in;
    private DataOutputStream out;
    private Consumer<String> messageHandler;

    public ChatClient(String host, int port, String username, Consumer<String> initialHandler) throws IOException {
        this.socket = new Socket(host, port);
        this.in = new DataInputStream(socket.getInputStream());
        this.out = new DataOutputStream(socket.getOutputStream());

        this.messageHandler = initialHandler;

        out.writeUTF(username);  //i serveri siuncia


        listenForMessages();
    }

    public void sendMessage(String message) {
        try {
            out.writeUTF(message);
        } catch (IOException e) {
            System.out.println("Failed to send message: " + e.getMessage());
        }
    }

    public void setMessageHandler(Consumer<String> handler) {
        this.messageHandler = handler;
    }

    private void listenForMessages() {
        new Thread(() -> {
            try {
                while (true) {
                    String msg = in.readUTF();
                    if (messageHandler != null) {
                        Platform.runLater(() -> messageHandler.accept(msg));
                    }
                }
            } catch (IOException e) {
                Platform.runLater(() -> {
                    if (messageHandler != null) messageHandler.accept("[Disconnected]");
                });
            }
        }).start();
    }

    public void joinRoom(String roomName) {
        sendMessage("/join " + roomName);
    }

    public void close() {
        try {
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
