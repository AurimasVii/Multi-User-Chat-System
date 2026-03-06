package com.example.chat_system;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileStorageService {
    private static final String ROOMS_FILE = "rooms.txt";
    private static final String USERS_FILE = "users.txt";
    private static final String MESSAGES_FILE = "messages.txt";

    public static synchronized void saveRoom(String roomName) {
        if (!getSavedRooms().contains(roomName)) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(ROOMS_FILE, true))) {
                writer.write(roomName);
                writer.newLine();
            } catch (IOException e) {
                System.err.println("Failed to save room: " + roomName);
            }
        }
    }

    public static synchronized void saveUser(String userName) {
        if (!getSavedUsers().contains(userName)) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE, true))) {
                writer.write(userName);
                writer.newLine();
            } catch (IOException e) {
                System.err.println("Failed to save user: " + userName);
            }
        }
    }

    public static synchronized void logMessage(String room, String from, String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MESSAGES_FILE, true))) {
            String line = String.format("[%s] %s: %s", room, from, message);
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Failed to log message");
        }
    }

    public static List<String> getSavedRooms() {
        try {
            return Files.readAllLines(Paths.get(ROOMS_FILE));
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public static List<String> getSavedUsers() {
        try {
            return Files.readAllLines(Paths.get(USERS_FILE));
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
}
