package com.example.chat_system;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class newRoomController {
    private HelloController parentController;

    public void setParentController(HelloController controller) {
        this.parentController = controller;
    }

    @FXML
    private TextField newRoomName;
    @FXML
    private AnchorPane newRoomScreen;
    @FXML
    void createNewRoom(ActionEvent event) {
        String room = newRoomName.getText().trim();
        if (!room.isEmpty()) {
            AllRooms.addRoom(room);


            if (parentController != null) {
                parentController.searchNew();
            }


            ((Stage) newRoomScreen.getScene().getWindow()).close();
        }
    }

}



