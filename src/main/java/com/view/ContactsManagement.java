package com.view;

import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.*;

import com.service.ContactService;

public class ContactsManagement extends FlowPane{
    
    public ContactsManagement(){}

    public ContactsManagement(Scene scene, ContactService contactService){
        TabPane tabs = new TabPane();

        Tab contactView = new Tab("Vue des contacts");
        Tab contactInteractions = new Tab("Gestion des contacts");

        tabs.getTabs().addAll(contactView, contactInteractions);

        contactView.setClosable(false);
        contactInteractions.setClosable(false);

        this.getChildren().add(tabs);
        
        ContactsTable contactsTable = new ContactsTable(contactService);
        contactView.setContent(contactsTable);

        ContactInteractions contactInter = new ContactInteractions(contactService);
        contactInteractions.setContent(contactInter);


        //POUR CONTACTTABLE, JE VEUX FAIRE UNE BARRE DE RECHERCHE QUI APPELLE LA FONCTION GETCONTACTLIKE() ET SA SA MODIFIE LA TABLE EN LIVE, ET AUJOUTER UN EVENT POUR QU'UN CLIC SUR UNE CELLULE AFFICHE EN GRAND LE CONTACT JUSTE EN BAS AVEC DES ACTIONS DESSUS
    }
}
