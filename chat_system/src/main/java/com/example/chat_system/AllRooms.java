package com.example.chat_system;

import java.util.ArrayList;
import java.util.List;

public class AllRooms {
    private static final List<String> roomList = new ArrayList<>();

    public static void addRoom(String roomName) {
        if (!roomList.contains(roomName)) {
            roomList.add(roomName);
            FileStorageService.saveRoom(roomName);
        }
    }

    public static List<String> getRooms() {
        return new ArrayList<>(roomList); // Return a copy
    }

    public static void loadSavedRooms() {
        List<String> saved = FileStorageService.getSavedRooms();
        for (String room : saved) {
            if (!roomList.contains(room)) {
                roomList.add(room);
            }
        }
    }
}
