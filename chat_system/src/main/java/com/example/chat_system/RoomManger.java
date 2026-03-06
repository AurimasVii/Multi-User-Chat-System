package com.example.chat_system;

import java.util.*;

public class RoomManger {
    private final Map<String, List<ClientHandler>> rooms = new HashMap<>();

    public synchronized void joinRoom(String room, ClientHandler client) {
        rooms.putIfAbsent(room, new ArrayList<>());
        rooms.get(room).add(client);
    }

    public synchronized void leaveRoom(String room, ClientHandler client) {
        List<ClientHandler> clients = rooms.get(room);
        if (clients != null) {
            clients.remove(client);
            if (clients.isEmpty()) {
                rooms.remove(room);
            }
        }
    }

    public synchronized void broadcastToRoom(String room, String message, ClientHandler sender) {
        List<ClientHandler> clients = rooms.get(room);
        if (clients != null) {
            for (ClientHandler client : clients) {
                if (client != sender) {
                    client.sendMessage(message);
                }
            }
        }
    }

    public synchronized Set<String> getAllRoomNames() {
        return rooms.keySet();
    }

    public synchronized boolean roomExists(String room) {
        return rooms.containsKey(room);
    }
}