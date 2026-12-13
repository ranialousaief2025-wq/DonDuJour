
package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class MesDonsView {

    private final Runnable publierDon;

    public MesDonsView(Runnable publierDon) {
        this.publierDon = publierDon;
    }

    public VBox getView() {

        Label titre = new Label("Mes dons");
        titre.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #2E7D32;"
        );

        Label description = new Label(
                "Consultez et gérez vos dons alimentaires."
        );

        description.setStyle(
                "-fx-font-size: 15px; -fx-text-fill: #666666;"
        );

        Button nouveauDon = new Button("+ Publier un nouveau don");
        nouveauDon.setStyle(Style.BOUTON);
        nouveauDon.setOnAction(e -> publierDon.run());

        Button modifier = new Button("Modifier le don");

        modifier.setStyle(
                "-fx-background-color: #E8F5E9;" +
                        "-fx-text-fill: #2E7D32;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 12;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        Button retirer = new Button("Retirer le don");

        retirer.setStyle(
                "-fx-background-color: #FFEBEE;" +
                        "-fx-text-fill: #C62828;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 12;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        HBox actions = new HBox(
                12, nouveauDon, modifier, retirer
        );

        actions.setAlignment(Pos.CENTER_LEFT);

        TableView<String[]> tableau = new TableView<>();

        TableColumn<String[], String> type =
                new TableColumn<>("Type de don");

        type.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue()[0]));

        TableColumn<String[], String> quantite =
                new TableColumn<>("Quantité (kg)");

        quantite.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue()[1]));

        TableColumn<String[], String> date =
                new TableColumn<>("Date de péremption");

        date.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue()[2]));

        TableColumn<String[], String> filiere =
                new TableColumn<>("Filière");

        filiere.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().length > 4
                                ? data.getValue()[4]
                                : ""
                ));

        TableColumn<String[], String> statut =
                new TableColumn<>("Statut");

        statut.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue()[3]));

        tableau.getColumns().add(type);
        tableau.getColumns().add(quantite);
        tableau.getColumns().add(date);
        tableau.getColumns().add(filiere);
        tableau.getColumns().add(statut);

        tableau.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        tableau.setPrefHeight(350);

        tableau.setPlaceholder(
                new Label("Aucun don publié pour le moment.")
        );

        tableau.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #DCE8DC;" +
                        "-fx-font-size: 13px;"
        );

        modifier.disableProperty().bind(
                tableau.getSelectionModel()
                        .selectedItemProperty().isNull()
        );

        retirer.disableProperty().bind(
                tableau.getSelectionModel()
                        .selectedItemProperty().isNull()
        );

        Label message = new Label();
        message.setWrapText(true);

        modifier.setOnAction(e -> {

            String[] don = tableau.getSelectionModel()
                    .getSelectedItem();

            if (don != null) {

                Dialog<ButtonType> dialogue = new Dialog<>();

                dialogue.setTitle("Modifier un don");
                dialogue.setHeaderText(
                        "Modifier les informations du don"
                );

                TextField nouvelleQuantite =
                        new TextField(don[1]);

                nouvelleQuantite.setStyle(Style.CHAMP);

                TextField nouvelleDate =
                        new TextField(don[2]);

                nouvelleDate.setStyle(Style.CHAMP);

                VBox formulaire = new VBox(
                        12,
                        new Label("Type : " + don[0]),
                        new Label("Quantité (kg)"),
                        nouvelleQuantite,
                        new Label("Date de péremption"),
                        nouvelleDate
                );

                formulaire.setPadding(new Insets(20));

                dialogue.getDialogPane().setContent(formulaire);

                ButtonType enregistrer = new ButtonType(
                        "Enregistrer",
                        ButtonBar.ButtonData.OK_DONE
                );

                dialogue.getDialogPane().getButtonTypes()
                        .addAll(enregistrer, ButtonType.CANCEL);

                dialogue.showAndWait().ifPresent(reponse -> {

                    if (reponse == enregistrer) {

                        message.setStyle(
                                "-fx-text-fill: #666666;"
                        );

                        message.setText(
                                "Service de modification non encore intégré."
                        );
                    }
                });
            }
        });

        retirer.setOnAction(e -> {

            String[] don = tableau.getSelectionModel()
                    .getSelectedItem();

            if (don != null) {

                Alert confirmation = new Alert(
                        Alert.AlertType.CONFIRMATION
                );

                confirmation.setTitle("Retirer un don");

                confirmation.setHeaderText(
                        "Confirmer le retrait du don"
                );

                confirmation.setContentText(
                        "Voulez-vous vraiment retirer ce don ?"
                );

                confirmation.showAndWait().ifPresent(reponse -> {

                    if (reponse == ButtonType.OK) {

                        message.setStyle(
                                "-fx-text-fill: #666666;"
                        );

                        message.setText(
                                "Service de retrait non encore intégré."
                        );
                    }
                });
            }
        });

        Label information = new Label(
                "Les dons enregistrés apparaîtront ici " +
                        "après l'intégration des services."
        );

        information.setWrapText(true);
        information.setStyle("-fx-text-fill: #666666;");

        VBox carte = new VBox(
                20, actions, tableau, information, message
        );

        carte.setPadding(new Insets(25));

        carte.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;"
        );

        VBox contenu = new VBox(
                25, titre, description, carte
        );

        contenu.setPadding(new Insets(35));

        return contenu;
    }
}
