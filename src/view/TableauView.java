
package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class TableauView {

    private final String titre;
    private final String description;
    private final String messageVide;
    private final String[] colonnes;

    public TableauView(String titre,
                       String description,
                       String messageVide,
                       String... colonnes) {

        this.titre = titre;
        this.description = description;
        this.messageVide = messageVide;
        this.colonnes = colonnes;
    }

    public VBox getView() {

        Label labelTitre = new Label(titre);

        labelTitre.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #2E7D32;"
        );

        Label labelDescription = new Label(description);
        labelDescription.setWrapText(true);

        labelDescription.setStyle(
                "-fx-font-size: 15px;" +
                        "-fx-text-fill: #666666;"
        );

        TableView<String[]> tableau = new TableView<>();

        for (int i = 0; i < colonnes.length; i++) {

            final int index = i;

            TableColumn<String[], String> colonne =
                    new TableColumn<>(colonnes[i]);

            colonne.setCellValueFactory(data ->
                    new SimpleStringProperty(
                            data.getValue()[index]
                    )
            );

            tableau.getColumns().add(colonne);
        }

        tableau.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        tableau.setPlaceholder(new Label(messageVide));

        tableau.setPrefHeight(380);

        tableau.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #DCE8DC;" +
                        "-fx-font-size: 13px;"
        );

        VBox carte = new VBox(tableau);

        carte.setPadding(new Insets(25));

        carte.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;"
        );

        VBox contenu = new VBox(
                25, labelTitre, labelDescription, carte
        );

        contenu.setPadding(new Insets(35));

        return contenu;
    }
}

