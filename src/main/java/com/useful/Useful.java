package com.useful;

import java.util.Optional;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class Useful {
    public static void showAlert(String title, String message){
        Alert.AlertType type;

        switch(title.toLowerCase()){
            case "erreur":
                type = Alert.AlertType.ERROR;
                break;

            case "attention":
                type = Alert.AlertType.WARNING;
                break;

            case "information":
                type = Alert.AlertType.INFORMATION;
                break;

            case "confirmation":
                type = Alert.AlertType.CONFIRMATION;
                break;

            default:
                type = Alert.AlertType.NONE;
        }

        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        if(type==Alert.AlertType.CONFIRMATION){
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                System.out.println("Action confirmée");
            } else {
                System.out.println("Action annulée");
            }
        }
        else{
            alert.showAndWait();
        }
            
    }
}
