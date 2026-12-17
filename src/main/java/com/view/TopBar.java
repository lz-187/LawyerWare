package com.view;

import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.event.*;
import javafx.scene.image.*;

public class TopBar extends FlowPane{
    public TopBar(Scene scene){
        this.setPrefHeight(80);
        this.setStyle("-fx-background-color:#e5e5e5");

        Image logo = new Image(getClass().getResourceAsStream("/media/logo.png"));
        ImageView logoView = new ImageView(logo);
        logoView.setFitHeight(80); 
        logoView.setPreserveRatio(true);

        this.getChildren().add(logoView);
    }
}
