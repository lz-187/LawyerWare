package com.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;
import com.model.Case;
import com.service.CaseService;

public class CasesTable extends BorderPane{ 
    private String filter = "name";
    private TableView<Case> table = new TableView<Case>();
    private CaseService caseService;

    public CasesTable(CaseService caseService){
        this.caseService = caseService;
        List<Case> cases = caseService.getCasesFiltered(filter, true);
        ObservableList<Case> data = FXCollections.observableArrayList(cases);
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
                filter="startDate";
                croissant = true;
            }
            else if(selected=="De la plus ancienne à la plus récente"){
                filter="startDate";
                croissant = false;
            }
            else{
                filter="name";
                croissant = true;
            }
            List<Case> filteredCases = caseService.getCasesFiltered(filter, croissant);
            ObservableList<Case> filteredData = FXCollections.observableArrayList(filteredCases);
            table.setItems(filteredData); 
        });

        FlowPane filterPane = new FlowPane();
        filterPane.getChildren().addAll(filterBox, filterBtn);

        
        TableColumn<Case,Double> idCol = new TableColumn<Case,Double>("Id");
        idCol.setCellValueFactory(new PropertyValueFactory("id"));
        TableColumn<Case,String> nameCol = new TableColumn<Case,String>("Nom");
        nameCol.setCellValueFactory(new PropertyValueFactory("name"));
        TableColumn<Case,String> startCol = new TableColumn<Case,String>("Début");
        startCol.setCellValueFactory(new PropertyValueFactory("startDate"));
        TableColumn<Case,String> endCol = new TableColumn<Case,String>("Fin");
        endCol.setCellValueFactory(new PropertyValueFactory("endDate"));
        
        table.getColumns().setAll(idCol, nameCol, startCol, endCol);

        table.setPrefHeight(300);
        table.setPrefWidth(1000); //les colonnes prennent pas la taille

        this.setTop(filterPane);
        this.setCenter(table);
    }

    public void refreshTable(){
        List<Case> cases = caseService.getCasesFiltered(filter, true);
        ObservableList<Case> data = FXCollections.observableArrayList(cases);
        table.setItems(data); 
    }
}
