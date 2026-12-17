package com.view;

import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.event.*;

public class SideBar extends FlowPane{
    private Scene scene;
    public SideBar(Scene scene){
        this.scene = scene;
        this.setPrefWidth(300);
        this.setStyle("-fx-background-color:#5bbcab;");

        Software.mainPanel.setCenter(Software.contacts);

        String buttonStyle = "-fx-font-size:20;";

        Button documents = new Button("Documents");
        documents.setPrefWidth(300);
        documents.setPrefHeight(100);
        documents.setStyle(buttonStyle);
        documents.setOnAction(new EventHandler<ActionEvent>(){
            @Override
            public void handle(ActionEvent e){
                Software.mainPanel.setCenter(Software.documents);
            }
        });
        
        Button contacts = new Button("Contacts");
        contacts.setPrefWidth(300);
        contacts.setPrefHeight(100);
        contacts.setStyle(buttonStyle);
        contacts.setOnAction(new EventHandler<ActionEvent>(){
            @Override
            public void handle(ActionEvent e){
                Software.mainPanel.setCenter(Software.contacts);
            }
        });

        Button cases = new Button("Affaires");
        cases.setPrefWidth(300);
        cases.setPrefHeight(100);
        cases.setStyle(buttonStyle);
        cases.setOnAction(new EventHandler<ActionEvent>(){
            @Override
            public void handle(ActionEvent e){
                Software.mainPanel.setCenter(Software.cases);
            }
        });

        Button notes = new Button("Notes");
        notes.setPrefWidth(300);
        notes.setPrefHeight(100);
        notes.setStyle(buttonStyle);
        notes.setOnAction(new EventHandler<ActionEvent>(){
            @Override
            public void handle(ActionEvent e){
                Software.mainPanel.setCenter(Software.notes);
            }
        });

        Button emails = new Button("E-mails");
        emails.setPrefWidth(300);
        emails.setPrefHeight(100);
        emails.setStyle(buttonStyle);
        emails.setOnAction(new EventHandler<ActionEvent>(){
            @Override
            public void handle(ActionEvent e){
                Software.mainPanel.setCenter(Software.emails);
            }
        });

        this.getChildren().addAll(contacts, cases, notes, documents, emails);
    }


}
