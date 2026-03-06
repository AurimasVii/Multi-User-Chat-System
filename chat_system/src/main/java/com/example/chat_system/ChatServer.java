package com.example.chat_system;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {
    private static final int PORT = 12345;

    public static void main(String[] args) {
        RoomManger roomManager = new RoomManger();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket);

                ClientHandler handler = new ClientHandler(clientSocket, roomManager); //kiekvienam klientui sukuriamas handleris
                new Thread(handler).start(); //kiekvienam "klientui" sukuriamas naujas trheadas kad galetu aptarnauti ir nebutu uzblokuotas priejimas prie serverio kol tai vyksta
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}