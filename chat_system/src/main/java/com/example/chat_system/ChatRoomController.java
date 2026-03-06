package com.example.chat_system;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;

public class ChatRoomController {
    @FXML private Label userName;
    @FXML private Label roomName;
    @FXML private ListView<String> messageList;
    @FXML private TextField messageInput;

    private ChatClient chatClient;

    public void initializeChat(String user, String room, ChatClient client) {
        this.chatClient = client;
        userName.setText(user);
        roomName.setText(room);


        chatClient.sendMessage("/join " + room); //issiunciama zinute i serveri "/join"

        chatClient.setMessageHandler(msg -> {
            if (msg.startsWith("/roomChanged ")) {
                String newRoom = msg.substring(13); // after "/roomChanged "
                Platform.runLater(() -> roomName.setText(newRoom)); // update label in UI
            } else {
                Platform.runLater(() -> {
                    messageList.getItems().add(msg);
                    messageList.scrollTo(messageList.getItems().size() - 1);
                });
            }
        });




        messageInput.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) sendMessage();
        });
    }

    @FXML
    private void sendMessage() {
        String msg = messageInput.getText().trim();
        if (!msg.isEmpty()) {
            chatClient.sendMessage(msg);
            messageInput.clear();
        }
    }


}
