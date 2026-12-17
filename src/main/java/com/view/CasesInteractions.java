package com.view;

import javafx.scene.layout.*;
import com.service.CaseService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.model.Contact;
import com.model.Case;
import com.useful.Useful;
import com.service.ContactService;
import com.model.CcLink;

public class CasesInteractions extends FlowPane{
    private CaseService caseService;
    private Case caseToUpdate=null;
    private CasesTable casesTable;

    public CasesInteractions(CaseService caseService, CasesTable casesTable){
        this.caseService=caseService;
        this.casesTable = casesTable;
        this.addComponent();
    }

    private void addComponent(){
        this.getChildren().clear();
        FlowPane createPane = new FlowPane();
        Label nameLabel = new Label("Nom : ");
        TextField nameField = new TextField();
        Label descLabel = new Label("Description : ");
        TextArea descField = new TextArea();
        Label startLabel = new Label("Date de début : ");
        DatePicker startField = new DatePicker();
        startField.setEditable(false);
        Label endLabel = new Label("Date de fin : ");
        DatePicker endField = new DatePicker();
        endField.setEditable(false);
        Button createBtn = new Button("ajouter");
        createBtn.setOnAction(e->{
            if(nameField.getText().length()!=0){
                if(descField.getText().length()!=0){
                    if(startField.getValue()!=null){
                        if(endField.getValue()!=null){
                            if(startField.getValue().isBefore(endField.getValue())){
                                Case createdCase = new Case(null, nameField.getText(), descField.getText(), startField.getValue().toString(), endField.getValue().toString());
                                caseService.createCase(createdCase);
                                Useful.showAlert("confirmation","Affaire créée avec succès !");
                                casesTable.refreshTable();

                                this.addComponent();
                                
                            }
                            else{
                                Useful.showAlert("erreur","La date de fin saisie est plus récente que la date de début.");
                            }
                        }
                        else{
                            Case createdCase = new Case(null, nameField.getText(), descField.getText(), startField.getValue().toString(), endField.getValue().toString());
                            caseService.createCase(createdCase);
                            Useful.showAlert("confirmation","Affaire créée avec succès !");
                            casesTable.refreshTable();

                            this.addComponent();
                        }
                    }
                    else{
                        Useful.showAlert("erreur","Date de début non définie.");
                    }
                }
                else{
                    Useful.showAlert("erreur","Description de l'affaire non saisie.");
                }
            }
            else{
                Useful.showAlert("erreur","Nom de l'affaire non saisie");
            }
        });
        createPane.getChildren().addAll(nameLabel,nameField,descLabel,descField,startLabel,startField,endLabel,endField, createBtn);


        FlowPane updatePane = new FlowPane();

        FlowPane selectPane = new FlowPane();
        Label caseLabel = new Label("Affaire : ");
        List<Case> cases = caseService.getCases();
        List<String> casesNames = new ArrayList<>();
        cases.forEach(case1->{
            casesNames.add(case1.getName());
        });
        ObservableList<String> casesData = FXCollections.observableArrayList(casesNames);
        ChoiceBox caseBox = new ChoiceBox(casesData);
        Button caseBtn = new Button("modifier");

        selectPane.getChildren().addAll(caseLabel,caseBox,caseBtn);

        FlowPane validatePane = new FlowPane();
        Label caseTuLabel = new Label("Nom : ");
        TextField nameTuField = new TextField();
        Label descTuLabel = new Label("Description : ");
        TextArea descTuField = new TextArea();
        Label startTuLabel = new Label("Date de début : ");
        DatePicker startTuField = new DatePicker();
        startTuField.setEditable(false);
        Label endTuLabel = new Label("Date de fin : ");
        DatePicker endTuField = new DatePicker();
        endTuField.setEditable(false);
        Button validateBtn = new Button("valider");

        validatePane.getChildren().addAll(caseTuLabel, nameTuField, descTuLabel, descTuField, startTuLabel, startTuField, endTuLabel, endTuField, validateBtn);

        updatePane.getChildren().add(selectPane);
        caseBtn.setOnAction(e->{
            if(caseBox.getValue()!=null){
                caseToUpdate = caseService.findCaseByName(caseBox.getValue().toString());
                this.addComponent();
                
            }
            else{
                Useful.showAlert("erreur","Veuillez spécifier une affaire à modifier.");
            }
        });
        if(caseToUpdate!=null){
            nameTuField.setText(caseToUpdate.getName());
            descTuField.setText(caseToUpdate.getDescription());
            startTuField.setValue(LocalDate.parse(caseToUpdate.getStartDate()));
            endTuField.setValue(LocalDate.parse(caseToUpdate.getEndDate()));
            updatePane.getChildren().add(validatePane);
        }

        validateBtn.setOnAction(e->{
            if(nameTuField.getText().length()!=0){
                if(descTuField.getText().length()!=0){
                    if(startTuField.getValue()!=null){
                        if(endTuField.getValue()!=null){
                            if(startTuField.getValue().isBefore(endTuField.getValue())){
                                caseToUpdate.setName(nameTuField.getText());
                                caseToUpdate.setDescription(descTuField.getText());
                                caseToUpdate.setStartDate(startTuField.getValue().toString());
                                caseToUpdate.setEndDate(endTuField.getValue().toString());
                                caseService.updateCase(caseToUpdate);
                                Useful.showAlert("confirmation","Affaire "+caseToUpdate.getId().toString()+" modifiée avec succès !");
                                casesTable.refreshTable();

                                this.addComponent();
                                
                            }
                            else{
                                Useful.showAlert("erreur","La date de fin saisie est plus récente que la date de début.");
                            }
                        }
                        else{
                            caseToUpdate.setName(nameTuField.getText());
                            caseToUpdate.setDescription(descTuField.getText());
                            caseToUpdate.setStartDate(startTuField.getValue().toString());
                            caseToUpdate.setEndDate(endTuField.getValue().toString());
                            caseService.updateCase(caseToUpdate);
                            Useful.showAlert("confirmation","Affaire "+caseToUpdate.getId().toString()+" modifiée avec succès !");
                            casesTable.refreshTable();

                            this.addComponent();
                        }
                    }
                    else{
                        Useful.showAlert("erreur","Date de début non définie.");
                    }
                }
                else{
                    Useful.showAlert("erreur","Description de l'affaire non saisie.");
                }
            }
            else{
                Useful.showAlert("erreur","Nom de l'affaire non saisie");
            }
        });
        

        FlowPane delPane = new FlowPane();
        Label deleteLabel = new Label("Affaire ");
        ChoiceBox caseBoxDelete = new ChoiceBox(casesData);
        Button delBtn = new Button("Supprimer");
        delBtn.setOnAction(e->{
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("confirmation");
            alert.setHeaderText(null);
            alert.setContentText("Voumez-vous vraiment supprimer l'affaire "+caseBoxDelete.getValue().toString()+" ?");
            alert.showAndWait();
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                caseService.deleteCase(caseService.findCaseByName(caseBoxDelete.getValue().toString()).getId());
                casesTable.refreshTable();
            }
        });


        delPane.getChildren().addAll(deleteLabel,caseBoxDelete,delBtn);


        this.getChildren().addAll(createPane, updatePane, delPane);
    }
}
