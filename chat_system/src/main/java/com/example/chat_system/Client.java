package com.example.chat_system;

import java.net.Socket;

public class Client {
    private final String username;
    private final Socket socket;

    public Client(String username, Socket socket) {
        this.username = username;
        this.socket = socket;
    }

    public String getUsername() {
        return username;
    }

    public Socket getSocket() {
        return socket;
    }
}
