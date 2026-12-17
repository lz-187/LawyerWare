package com.view;

import java.util.List;
import com.useful.Useful;

import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.scene.image.*;

import com.model.Contact;
import com.model.CcLink;
import com.model.Case;
import com.service.CaseService;

public class CasesSearch extends BorderPane{
    private Case searchedCase = null;
    private FlowPane targetCasePane = new FlowPane();
    public CasesSearch(CaseService caseService){
        FlowPane searchPane = new FlowPane();
        Image searchImage = new Image(getClass().getResourceAsStream("/media/loupe.png"));
        ImageView searchIcon = new ImageView(searchImage);
        searchIcon.setFitHeight(30); 
        searchIcon.setPreserveRatio(true);
        TextField searchField = new TextField();
        Button searchButton = new Button("rechercher");
        searchButton.setOnAction(e->{
            String caseName = searchField.getText();
            if(caseName!=null && !caseName.isBlank()){
                searchedCase = caseService.findCaseByName(caseName);
                if(searchedCase==null){
                    Useful.showAlert("Erreur","L'affaire recherchée n'existe pas.");
                }
                else{
                    this.refreshTargetPane(caseService);
                    this.setCenter(targetCasePane);
                }
            }
            else{
                Useful.showAlert("Erreur","Veuillez entrez un nom d'affaire.");
            }
        });

        searchPane.getChildren().addAll(searchIcon, searchField, searchButton);

        //rafraichir le panel imperativement après avoir trouvé quelquechose
        this.setTop(searchPane);
        this.refreshTargetPane(caseService);
        this.setCenter(targetCasePane);
    }

    private void refreshTargetPane(CaseService caseService){
        targetCasePane.getChildren().clear();

        if(searchedCase!=null){ 
            Label caseName = new Label(searchedCase.getName());
            //styliser le label

            FlowPane caseInfos = new FlowPane();
            Label caseId = new Label("Id : "+searchedCase.getId().toString());
            Label caseSDate = new Label("Début : "+searchedCase.getStartDate());
            Label caseEDate = new Label("Fin : "+searchedCase.getEndDate());
            caseInfos.getChildren().addAll(caseId, caseSDate, caseEDate);

            Label caseDesc = new Label(searchedCase.getDescription());
            targetCasePane.getChildren().addAll(caseName, caseInfos, caseDesc);

            FlowPane caseContactsPane = new FlowPane();
            List<CcLink> caseCcLink = caseService.getCasesContacts(searchedCase.getId());
            if(caseCcLink.size()!=0){
                caseCcLink.forEach(contact->{
                    Contact contact1 = caseService.getCaseContactById(contact.getContactId());

                    if(contact1!=null){
                        FlowPane contactPane = new FlowPane();
                        Label contactName = new Label(contact1.getFullName());
                        Button contactMailBtn = new Button("Mail");
                        contactMailBtn.setOnAction(e->{
                            caseService.hostServices.showDocument("mailto:" + contact1.getEmail());
                        });

                        Button contactTelBtn = new Button("Tel");
                        contactTelBtn.setOnAction(e->{
                            caseService.hostServices.showDocument("tel:" + contact1.getPhoneNumber());
                        });

                        Button contactTeamsBtn = new Button("Teams");
                        contactTeamsBtn.setOnAction(e->{
                            caseService.hostServices.showDocument("msteams:/l/chat/0/0?users="+contact1.getTeamsEmail());
                        });

                        contactPane.getChildren().addAll(contactName, contactMailBtn, contactTelBtn, contactTeamsBtn);
                        caseContactsPane.getChildren().add(contactPane);
                    }

                    targetCasePane.getChildren().add(caseContactsPane);
                });
            }
        }
        else{
            Label caseNotFound = new Label("Aucune affaire trouvée");
            targetCasePane.getChildren().add(caseNotFound);
        }
    }
}
