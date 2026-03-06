package com.example.chat_system;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SplitMenuButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class HelloController {
    @FXML
    private TextField newRoomName;
    @FXML
    private AnchorPane mainScreen;
    @FXML
    private AnchorPane roomSelect;
    @FXML
    private SplitMenuButton roomChoice;
    private String selectedRoom;
    @FXML
    private TextField userName;

    public boolean show = false;

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = userName.getText().trim();
        if (username.isEmpty()) {
            return;
        }

        try {
            ChatClient chatClient = new ChatClient("localhost", 12345, username, msg -> {
            });

            show = true;
            roomSelect.setVisible(true);
            searchNew();

        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public void searchNew() {
        roomChoice.getItems().clear();

        for(String room : AllRooms.getRooms()) {
            MenuItem item = new MenuItem(room);
            item.setOnAction(event -> {
                selectedRoom = room;
                roomChoice.setText(room);
                goToChatRoom();
            });
            roomChoice.getItems().add(item);
        }

        MenuItem newRoomItem = new MenuItem("New Room");
        //kas darom kai paspaudziam new room
        newRoomItem.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("newRoom-screen.fxml"));
                Parent newRoomView = loader.load();

                newRoomController controller = loader.getController();
                controller.setParentController(this);

                Stage stage = new Stage();
                stage.setTitle("New Room");
                stage.setScene(new Scene(newRoomView));
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        roomChoice.getItems().add(newRoomItem);
    }

    public void initialize() {
        AllRooms.loadSavedRooms();
        roomSelect.setVisible(show);
        searchNew();
    }

    @FXML
    private void goToChatRoom() {
        if (userName.getText().isEmpty() || selectedRoom == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("room-screen.fxml"));
            Parent chatUI = loader.load();

            ChatRoomController controller = loader.getController();
            ChatClient client = new ChatClient("localhost", 12345, userName.getText(), msg -> {});
            controller.initializeChat(userName.getText(), selectedRoom, client);

            Stage stage = new Stage();
            stage.setTitle("Chat Room");
            stage.setScene(new Scene(chatUI));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}