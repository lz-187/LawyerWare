package com.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.*;
import javafx.scene.input.*;

import java.util.List;

import com.model.Contact;
import com.model.Case;
import com.service.CaseService;
import com.model.CcLink;
import com.service.ContactService;
import com.useful.InteractionType;


public class ContactsTable extends BorderPane{
    private String filter = "fullName";
    private TableView<Contact> table = new TableView<Contact>();
    private ContactService contactService;

    private Contact searchedContact = null;
    private BorderPane searchedContactPane = new BorderPane();

    public ContactsTable(ContactService contactService){
        this.contactService = contactService;
        List<Contact> contacts = contactService.getContactsFiltered(filter, true);
        ObservableList<Contact> data = FXCollections.observableArrayList(contacts);
        table.setItems(data);

        ChoiceBox filterBox = new ChoiceBox(FXCollections.observableArrayList(
            "Par ordre alphabétique","De la plus récente à la plus ancienne", "De la plus ancienne à la plus récente")
        );
        filterBox.setValue("Par ordre alphabétique");
        Button filterBtn = new Button("filtrer");
        filterBtn.setOnAction(e->{
            String selected = filterBox.getValue().toString();
            Boolean croissant;
            if(selected=="De la plus récente à la plus ancienne"){
                filter="id";
                croissant = true;
            }
            else if(selected=="De la plus ancienne à la plus récente"){
                filter="id";
                croissant = false;
            }
            else{
                filter="fullName";
                croissant = true;
            }
            List<Contact> filteredcontacts = contactService.getContactsFiltered(filter, croissant);
            ObservableList<Contact> filteredData = FXCollections.observableArrayList(filteredcontacts);
            table.setItems(filteredData); 
        });

        FlowPane filterPane = new FlowPane();
        filterPane.getChildren().addAll(filterBox, filterBtn);


        FlowPane searchPane = new FlowPane();
        Image searchImage = new Image(getClass().getResourceAsStream("/media/loupe.png"));
        ImageView searchIcon = new ImageView(searchImage);
        searchIcon.setFitHeight(30); 
        searchIcon.setPreserveRatio(true);
        TextField searchBar = new TextField();
        searchBar.textProperty().addListener((observable, oldValue, newValue)->{
            List<Contact> contactsLike = contactService.getContactsLike(searchBar.getText());
            ObservableList<Contact> dataLike = FXCollections.observableArrayList(contactsLike);
            table.setItems(dataLike);
        });
        
        searchPane.getChildren().addAll(searchIcon, searchBar);


        
        TableColumn<Contact,Double> idCol = new TableColumn<Contact,Double>("Id");
        idCol.setCellValueFactory(new PropertyValueFactory("id"));
        TableColumn<Contact,String> fullNameCol = new TableColumn<Contact,String>("Nom");
        fullNameCol.setCellValueFactory(new PropertyValueFactory("fullName"));
        TableColumn<Contact,String> emailCol = new TableColumn<Contact,String>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory("email"));
        TableColumn<Contact,String> telCol = new TableColumn<Contact,String>("Tel");
        telCol.setCellValueFactory(new PropertyValueFactory("phoneNumber"));
        TableColumn<Contact,String> teamsCol = new TableColumn<Contact,String>("Teams");
        teamsCol.setCellValueFactory(new PropertyValueFactory("teamsEmail"));


        table.setRowFactory(yourTable -> {
            TableRow<Contact> row = new TableRow<Contact>() {
                @Override
                protected void updateItem(Contact item, boolean empty) {
                    super.updateItem(item, empty);
                }
            };

            row.setOnMouseClicked(me -> {
                if (me.getButton() == MouseButton.PRIMARY) {
                    if (me.getClickCount() == 1) {
                        searchedContact=row.getItem();
                        this.refreshSearch();
                    }
                }
            });

            return row;
        });
        
        table.getColumns().setAll(idCol, fullNameCol, emailCol, telCol, teamsCol);

        table.setPrefHeight(300);
        table.setPrefWidth(1000); //les colonnes prennent pas la taille

        FlowPane dataActions = new FlowPane();
        dataActions.getChildren().addAll(filterPane, searchPane);
        this.setTop(dataActions);
        this.setCenter(table);
    }

    public void refreshTable(){
        List<Contact> contacts = contactService.getContactsFiltered(filter, true);
        ObservableList<Contact> data = FXCollections.observableArrayList(contacts);
        table.setItems(data); 
    }

    public void refreshSearch(){
        if(searchedContact!=null){
            searchedContactPane.getChildren().clear();
            
            GridPane northPane = new GridPane();
            FlowPane titlePane = new FlowPane();
            Label titleLabel = new Label(searchedContact.getFullName());
            titlePane.getChildren().add(titleLabel);
            GridPane infosPane = new GridPane();
            infosPane.add(new Label(searchedContact.getId().toString()), 0, 0);
            infosPane.add(new Label("Date : 2026-03-31"), 1, 0);
            northPane.add(titlePane, 0, 0);
            northPane.add(infosPane, 0, 1);

            GridPane centerPane = new GridPane();
            Button contactMailBtn = new Button("Mail");
            contactMailBtn.setOnAction(e->{
                contactService.hostServices.showDocument("mailto:" + searchedContact.getEmail());
            });
            Button contactTelBtn = new Button("Tel");
            contactTelBtn.setOnAction(e->{
                contactService.hostServices.showDocument("tel:" + searchedContact.getPhoneNumber());
            });
            Button contactTeamsBtn = new Button("Teams");
            contactTeamsBtn.setOnAction(e->{
                contactService.hostServices.showDocument("msteams:/l/chat/0/0?users="+searchedContact.getTeamsEmail());
            });
            centerPane.add(contactMailBtn, 0, 0);
            centerPane.add(contactTelBtn, 1, 0);
            centerPane.add(contactTeamsBtn, 2, 0);

            GridPane southPane = new GridPane();
            Label assignLabel = new Label("Assignations");
            FlowPane assignPane = new FlowPane();
            List<CcLink> contactLinks = contactService.getContactsCases(searchedContact.getId());
            contactLinks.forEach(link->{
                FlowPane linkPane = new FlowPane();
                Label caseName = new Label(CaseService.findCaseByIdStatic(link.getCaseId()).getName());
                Label linkType = new Label(link.getType().toString());
                linkPane.getChildren().addAll(caseName, linkType);
                assignPane.getChildren().add(linkPane);
            });
            ScrollPane scrollPane = new ScrollPane(assignPane);
            southPane.add(assignLabel, 0, 0);
            southPane.add(scrollPane, 0, 1);

            GridPane eastPane = new GridPane();
            Button updateBtn = new Button("modifier");
            updateBtn.setOnAction(e->{
                ContactIntPanel updatePanel = new ContactIntPanel(InteractionType.UPDATE, contactService);
                updatePanel.setToUpdate(searchedContact);
                updatePanel.showAndWait();
                this.refreshTable();
                this.refreshSearch();
            });
            Button addAssignBtn = new Button("Assigner à une mission");
            addAssignBtn.setOnAction(e->{
                ContactIntPanel assignPanel = new ContactIntPanel(InteractionType.ASSIGN, contactService);
                assignPanel.setToAssign(searchedContact);
                assignPanel.showAndWait();
                this.refreshSearch();
            });
            Button delAssignBtn = new Button("Désassginer d'une mission");
            delAssignBtn.setOnAction(e->{
                ContactIntPanel unAssignPanel = new ContactIntPanel(InteractionType.UNASSIGN, contactService);
                unAssignPanel.setToUnAssign(searchedContact);
                unAssignPanel.showAndWait();
                this.refreshSearch();
            });
            eastPane.add(updateBtn, 0, 0);
            eastPane.add(addAssignBtn, 0, 1);
            eastPane.add(delAssignBtn, 0, 2);

            
            searchedContactPane.setTop(northPane);
            searchedContactPane.setCenter(centerPane);
            searchedContactPane.setBottom(southPane);
            searchedContactPane.setRight(eastPane);
            this.setBottom(searchedContactPane);
        }
    }
}
