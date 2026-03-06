package com.example.chat_system;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private final String name;
    private final List<Client> clients = new ArrayList<>();

    public Room(String name) {
        this.name = name;
    }

    public void addClient(Client client) {
        if(!clients.contains(client)) {
            clients.add(client);
        }
    }

    public void removeClient(Client client) {
        clients.remove(client);
    }

    public List<Client> getClients() {
        return clients;
    }

    public String getName() {
        return name;
    }
}
