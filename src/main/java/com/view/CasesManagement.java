package com.view;

import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.*;

import com.service.CaseService;

public class CasesManagement extends FlowPane{
    
    public CasesManagement(){}

    public CasesManagement(Scene scene, CaseService caseService){
        //scrollpane -> flowpane -> flowpane de chaque case
        //gridPane -> champs de création d'affaire

        TabPane tabs = new TabPane();

        Tab casesView = new Tab("Vue des affaires");
        Tab casesInteraction = new Tab("Gestion des affaires");
        casesView.setClosable(false);
        casesInteraction.setClosable(false);

        BorderPane caseViewPane = new BorderPane();
        CasesTable casesTable = new CasesTable(caseService);
        caseViewPane.setTop(casesTable);
        caseViewPane.setCenter(new CasesSearch(caseService));

        casesInteraction.setContent(new CasesInteractions(caseService, casesTable));

        casesView.setContent(caseViewPane);
        tabs.getTabs().addAll(casesView, casesInteraction);
        this.getChildren().add(tabs);
    }
}
