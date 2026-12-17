package com.view;

import java.util.ArrayList;
import java.util.List;

import com.model.Case;
import com.model.CcLink;
import com.model.Contact;
import com.service.ContactService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;

import com.service.CaseService;

public class ContactAssignation extends FlowPane{
    // FlowPane assignPane = new FlowPane();
    //     Label caseLabel = new Label("Affaire : ");
    //     List<Case> cases = caseService.getCases();
    //     List<String> casesNames = new ArrayList<>();
    //     cases.forEach(case1->{
    //         casesNames.add(case1.getName());
    //     });
    //     ObservableList<String> casesData = FXCollections.observableArrayList(casesNames);
    //     ChoiceBox caseBox = new ChoiceBox(casesData);

    //     Label contactLabel = new Label("Contact : ");
    //     List<Contact> contacts = ContactService.getContacts();
    //     List<String> contactsNames = new ArrayList<>();
    //     contacts.forEach(contact1->{
    //         contactsNames.add(contact1.getEmail());
    //     });
    //     ObservableList<String> contactData = FXCollections.observableArrayList(contactsNames);
    //     ChoiceBox contactBox = new ChoiceBox(contactData);
    //     //LinkType

    //     Button assignBtn = new Button("assigner");
    //     assignBtn.setOnAction(e->{
    //         CcLink newLink = new CcLink();
    //         Contact contactToAssign = ContactService.findContactByEmail(contactBox.getValue().toString());
    //         Case caseToBeAssigned = caseService.findCaseByName(caseBox.getValue().toString());
    //         newLink.setCaseId(caseToBeAssigned.getId());
    //         newLink.setContactId(contactToAssign.getId());


    //     });
    //     assignPane.getChildren().addAll(caseLabel, caseBox, contactLabel, contactBox, assignBtn);

    //ajouter la partie sur l'enum
}
