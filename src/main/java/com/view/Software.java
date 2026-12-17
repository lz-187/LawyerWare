package com.view;

import javafx.application.Application;
import javafx.application.HostServices;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.*;

import com.service.*;

public class Software extends Application{
    private HostServices hostServices = getHostServices();
    private String currentPane = "missions";
    static BorderPane mainPanel = new BorderPane();

    static DocumentModel documents;
    static CasesManagement cases;
    static ContactsManagement contacts;
    static NotesManagement notes;
    static EmailsManagement emails;

    
    private CaseService caseService = new CaseService(hostServices);
    private ContactService contactService = new ContactService();

    @Override
    public void start(Stage mainStage) throws Exception{
        mainStage.getIcons().add(new Image(getClass().getResourceAsStream("/media/icon.png")));

        Scene mainScene = new Scene(mainPanel);

        documents = new DocumentModel(mainScene);
        cases = new CasesManagement(mainScene, caseService);
        contacts = new ContactsManagement(mainScene, contactService);
        notes = new NotesManagement(mainScene);
        emails = new EmailsManagement(mainScene);

        
        SideBar sidebar = new SideBar(mainScene);
        mainPanel.setLeft(sidebar);
        mainPanel.setTop(new TopBar(mainScene));


        mainStage.setTitle("LawyerWare");
        mainStage.setScene(mainScene);
        mainStage.setMaximized(true);
        mainStage.setResizable(false);
        mainStage.show();
    }
}
