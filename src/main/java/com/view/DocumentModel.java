package com.view;

import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.*;

public class DocumentModel extends FlowPane{

    public DocumentModel(){};
    
    public DocumentModel(Scene scene){
        TabPane tabs = new TabPane();

        Tab creation = new Tab("Créer un modèle");
        Tab generation = new Tab("Générer un document");

        creation.setContent(new ModelCreation(scene));
        creation.setClosable(false);
        generation.setContent(new ModelCreation(scene));
        generation.setClosable(false);
        
        tabs.getTabs().addAll(creation, generation);

        this.getChildren().add(tabs);
    }
}
