package com.view;
import javafx.scene.layout.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;

import com.useful.*;

import java.util.ArrayList;
import java.util.List;

import com.model.Contact;
import com.service.ContactService;

public class ContactInteractions extends FlowPane{
    public ContactInteractions(ContactService contactService){
        Button addContact = new Button("ajouter contact");
        addContact.setOnAction(e->{
            ContactIntPanel panel = new ContactIntPanel(InteractionType.CREATE, contactService);
            panel.showAndWait();
        });

        

        FlowPane updatePane = new FlowPane();
        Label contactLabel = new Label("Contact : ");
        List<Contact> contacts = ContactService.getContacts();
        List<String> contactsNames = new ArrayList<>();
        contacts.forEach(contact1->{
            contactsNames.add(contact1.getFullName());
        });
        ObservableList<String> contactsData = FXCollections.observableArrayList(contactsNames);
        ChoiceBox contactBox = new ChoiceBox(contactsData);
        Button updateButton = new Button("modifier contact");
        updateButton.setOnAction(e->{
            if(contactBox.getValue()!=null){
                ContactIntPanel panel = new ContactIntPanel(InteractionType.UPDATE, contactService);
                panel.setToUpdate(contactService.findContactByFullName(contactBox.getValue().toString()));
                panel.showAndWait();
            }
            else{
                Useful.showAlert("erreur", "vous devez spécifier un contact à modifier.");
            }
        });
        updatePane.getChildren().addAll(contactLabel, contactBox, updateButton);

        Button assignContact = new Button("assigner contact");
        assignContact.setOnAction(e->{
            ContactIntPanel panel = new ContactIntPanel(InteractionType.ASSIGN, contactService);
            panel.showAndWait();
        });

        Button delContact = new Button("supprimer contact");
        delContact.setOnAction(e->{
            ContactIntPanel panel = new ContactIntPanel(InteractionType.DELETE, contactService);
            panel.showAndWait();
        });
        this.getChildren().addAll(addContact, updatePane, delContact);
    }
}