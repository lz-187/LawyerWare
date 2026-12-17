package com.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;

import javafx.scene.layout.GridPane;


import com.useful.*;

import java.util.ArrayList;
import java.util.List;

import com.model.Contact;
import com.model.Case;
import com.model.LinkType;
import com.model.CcLink;
import com.service.ContactService;
import com.service.CaseService;

public class ContactIntPanel extends Dialog<Void> {
    private Contact contactToUpdate;
    private Contact contactToDelete;
    private Contact contactToAssign;
    private Case caseToAssign;
    private Contact contactToUnAssign;
    private LinkType assignType;

    private InteractionType type;
    private GridPane grid = new GridPane();
    private ContactService contactService;
    public ContactIntPanel(InteractionType type, ContactService contactService) {
        this.type=type;
        this.contactService=contactService;

        grid.setHgap(400);
        grid.setVgap(100);

        if(type!=InteractionType.UPDATE){
            this.setComponents();
        }
    }

    public void setComponents(){
        grid.getChildren().clear();
        switch(type){
            case CREATE:

            setTitle("Ajouter un contact");
            setHeaderText("Entrer les informations du contact");

            ButtonType addButton = new ButtonType("Ajouter", ButtonBar.ButtonData.OK_DONE);
            getDialogPane().getButtonTypes().addAll(addButton, ButtonType.CANCEL);
            TextField fullNameField = new TextField();
            TextField emailField = new TextField();
            TextField phoneField = new TextField();
            TextField teamsField = new TextField();

            grid.add(new Label("Prénom Nom:"), 0, 0);
            grid.add(fullNameField, 1, 0);
            grid.add(new Label("Email:"), 0, 1);
            grid.add(emailField, 1, 1);
            grid.add(new Label("Téléphone:"), 0, 2);
            grid.add(phoneField, 1, 2);
            grid.add(new Label("Email Teams:"), 0, 3);
            grid.add(teamsField, 1, 3);

            setResultConverter(button -> {
                if (button == addButton) {

                    String fullName = fullNameField.getText();
                    String phone = phoneField.getText();
                    String email = emailField.getText();
                    String teams = teamsField.getText();

                    if(fullName!=""){
                        Contact newContact = new Contact(fullName, null, phone, teams, email);
                        contactService.createContact(newContact);
                    }
                    else{
                        Useful.showAlert("Vous devez au minimum entrer un Nom Prénom pour créer un contact.","erreur");
                    }

                }
                return null;
            });

                break;
            case UPDATE:
                setTitle("Modifier un contact");
                setHeaderText("Modifier les informations du contact");

                ButtonType updateButton = new ButtonType("Modifier", ButtonBar.ButtonData.OK_DONE);
                getDialogPane().getButtonTypes().addAll(updateButton, ButtonType.CANCEL);

                //grid.add();

                Label nameTuLabel = new Label("Prénom Nom : ");
                TextField nameTuField = new TextField();
                nameTuField.setText(contactToUpdate.getFullName());
                Label emailTuLabel = new Label("Email : ");
                TextField emailTuField = new TextField();
                emailTuField.setText(contactToUpdate.getEmail());
                Label phoneTuLabel = new Label("Téléphone : ");
                TextField phoneTuField = new TextField();
                phoneTuField.setText(contactToUpdate.getPhoneNumber());
                Label teamsTuLabel = new Label("Teams : ");
                TextField teamsTuField = new TextField();
                teamsTuField.setText(contactToUpdate.getTeamsEmail());

                grid.add(nameTuLabel, 0, 0);
                grid.add(nameTuField, 1, 0);
                grid.add(emailTuLabel, 0, 1);
                grid.add(emailTuField, 1, 1);
                grid.add(phoneTuLabel, 0, 2);
                grid.add(phoneTuField, 1, 2);
                grid.add(teamsTuLabel, 0, 3);
                grid.add(teamsTuField, 1, 3);
                

                setResultConverter(button -> {
                    if (button == updateButton) {

                        String fullName = nameTuField.getText();
                        String phone = phoneTuField.getText();
                        String email = teamsTuField.getText();
                        String teams = teamsTuField.getText();

                        if(fullName!=""){
                            contactToUpdate.setFullName(fullName);
                            contactToUpdate.setPhoneNumber(phone);
                            contactToUpdate.setEmail(email);
                            contactToUpdate.setTeamsEmail(teams);

                            contactService.updateContact(contactToUpdate);
                            contactToUpdate=null;
                        }
                        else{
                            Useful.showAlert("Vous devez au minimum entrer un Nom Prénom pour créer un contact.","erreur");
                        }

                    }
                    return null;
                });

                break;
            case DELETE:
                ButtonType deleteButton = new ButtonType("Supprimer", ButtonBar.ButtonData.OK_DONE);
                getDialogPane().getButtonTypes().addAll(deleteButton, ButtonType.CANCEL);

                Label contactTdLabel = new Label("Contact à supprimer : ");
                List<Contact> contacts = ContactService.getContacts();
                List<String> contactsNames = new ArrayList<>();
                contacts.forEach(contact1->{
                    contactsNames.add(contact1.getFullName());
                });
                ObservableList<String> contactsData = FXCollections.observableArrayList(contactsNames);
                ChoiceBox contactBox = new ChoiceBox(contactsData);

                contactBox.setOnAction(e->{
                    this.setToDelete(contactService.findContactByFullName(contactBox.getValue().toString()));
                });

                grid.add(contactTdLabel, 0, 0);
                grid.add(contactBox, 1, 0);
                
                setResultConverter(button -> {
                    if (button == deleteButton) {

                        if(contactToDelete!=null){
                            contactService.deleteContact(contactToDelete.getId());
                        }
                        else{
                            Useful.showAlert("erreur", "vous devez spécifier un contact à supprimer.");
                        }

                    }
                    return null;
                });

                break;
            case ASSIGN:
                ButtonType assignButton = new ButtonType("Assigner", ButtonBar.ButtonData.OK_DONE);
                getDialogPane().getButtonTypes().addAll(assignButton, ButtonType.CANCEL);

                if(contactToAssign!=null){
                    Label contactLabel = new Label("Assigner une affaire à "+contactToAssign.getFullName());
                    grid.add(contactLabel, 0, 0);
                }
                else{
                    Label contactTaLabel = new Label("Contact : ");
                    List<Contact> allContacts = ContactService.getContacts();
                    List<String> allContactsNames = new ArrayList<>();
                    allContacts.forEach(contact1->{
                        allContactsNames.add(contact1.getFullName());
                    });
                    ObservableList<String> contactsTaData = FXCollections.observableArrayList(allContactsNames);
                    ChoiceBox contactTaBox = new ChoiceBox(contactsTaData);

                    contactTaBox.setOnAction(e->{
                        contactToAssign = contactService.findContactByFullName(contactTaBox.getValue().toString());
                    });

                    grid.add(contactTaLabel, 0, 0);
                    grid.add(contactTaBox, 1, 0);
                }
                Label caseLabel = new Label("Affaire à assigner : ");
                List<Case> cases = CaseService.getCasesStatic();
                List<String> casesNames = new ArrayList<>();
                cases.forEach(case1->{
                    casesNames.add(case1.getName());
                });
                ObservableList<String> casesData = FXCollections.observableArrayList(casesNames);
                ChoiceBox caseBox = new ChoiceBox(casesData);

                caseBox.setOnAction(e->{
                    caseToAssign = CaseService.findCaseByNameStatic(caseBox.getValue().toString());
                });

                grid.add(caseLabel, 0, 1);
                grid.add(caseBox, 1, 1);


                Label assignTypeLabel = new Label("Type d'assignation : ");
                ChoiceBox<LinkType> assignTypeBox = new ChoiceBox<>();
                assignTypeBox.getItems().addAll(LinkType.values());
                assignTypeBox.setOnAction(e -> {
                    assignType = assignTypeBox.getValue();
                });

                grid.add(assignTypeLabel, 0, 2);
                grid.add(assignTypeBox, 1, 2);

                setResultConverter(button -> {
                    if (button == assignButton) {

                        if(contactToAssign!=null && caseToAssign!=null && assignType!=null){
                            CcLink newLink = new CcLink(null, caseToAssign.getId(), contactToAssign.getId(), assignType);

                            newLink.save();
                        }
                        else{
                            Useful.showAlert("erreur", "vous devez spécifier un contact à supprimer.");
                        }

                    }
                    return null;
                });

                break;
            case UNASSIGN:
                ButtonType unAssignButton = new ButtonType("Désassigner", ButtonBar.ButtonData.OK_DONE);
                getDialogPane().getButtonTypes().addAll(unAssignButton, ButtonType.CANCEL);

                // if(contactToAssign!=null){
                //     Label contactLabel = new Label("Assigner une affaire à "+contactToAssign.getFullName());
                //     grid.add(contactLabel, 0, 0);
                // }
                // else{
                //     Label contactTaLabel = new Label("Contact : ");
                //     List<Contact> allContacts = ContactService.getContacts();
                //     List<String> allContactsNames = new ArrayList<>();
                //     allContacts.forEach(contact1->{
                //         allContactsNames.add(contact1.getFullName());
                //     });
                //     ObservableList<String> contactsTaData = FXCollections.observableArrayList(allContactsNames);
                //     ChoiceBox contactTaBox = new ChoiceBox(contactsTaData);

                //     contactTaBox.setOnAction(e->{
                //         contactToAssign = contactService.findContactByFullName(contactTaBox.getValue().toString());
                //     });

                //     grid.add(contactTaLabel, 0, 0);
                //     grid.add(contactTaBox, 1, 0);
                // }
                // Label caseLabel = new Label("Affaire à assigner : ");
                // List<Case> cases = CaseService.getCasesStatic();
                // List<String> casesNames = new ArrayList<>();
                // cases.forEach(case1->{
                //     casesNames.add(case1.getName());
                // });
                // ObservableList<String> casesData = FXCollections.observableArrayList(casesNames);
                // ChoiceBox caseBox = new ChoiceBox(casesData);

                // caseBox.setOnAction(e->{
                //     caseToAssign = CaseService.findCaseByNameStatic(caseBox.getValue().toString());
                // });

                // grid.add(caseLabel, 0, 1);
                // grid.add(caseBox, 1, 1);


                // Label assignTypeLabel = new Label("Type d'assignation : ");
                // ChoiceBox<LinkType> assignTypeBox = new ChoiceBox<>();
                // assignTypeBox.getItems().addAll(LinkType.values());
                // assignTypeBox.setOnAction(e -> {
                //     assignType = assignTypeBox.getValue();
                // });

                // grid.add(assignTypeLabel, 0, 2);
                // grid.add(assignTypeBox, 1, 2);

                // setResultConverter(button -> {
                //     if (button == assignButton) {

                //         if(contactToAssign!=null && caseToAssign!=null && assignType!=null){
                //             CcLink newLink = new CcLink(null, caseToAssign.getId(), contactToAssign.getId(), assignType);

                //             newLink.save();
                //         }
                //         else{
                //             Useful.showAlert("erreur", "vous devez spécifier un contact à supprimer.");
                //         }

                //     }
                //     return null;
                // });

                break;
        }


        getDialogPane().setContent(grid);
    }
    public void setToUpdate(Contact contact){
        contactToUpdate=contact;
        this.setComponents();
    }
    public void setToDelete(Contact contact){
        contactToDelete=contact;
    }
    public void setToAssign(Contact contact){
        contactToAssign=contact;
    }
    public void setToUnAssign(Contact contact){
        contactToUnAssign=contact;
    }
}