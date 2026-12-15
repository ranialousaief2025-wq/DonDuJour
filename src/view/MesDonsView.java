
package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import model.Don;
import model.DonSec;

import java.time.LocalDate;
import java.util.Map;
import java.util.IdentityHashMap;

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
                "-fx-font-size: 15px;" +
                        "-fx-text-fill: #666666;"
        );

        // Bouton de publication

        Button nouveauDon = new Button(
                "+ Publier un nouveau don"
        );

        nouveauDon.setStyle(Style.BOUTON);
        nouveauDon.setOnAction(e -> publierDon.run());

        // Bouton de modification

        Button modifier = new Button("Modifier le don");

        modifier.setStyle(
                "-fx-background-color: #E8F5E9;" +
                        "-fx-text-fill: #2E7D32;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 12;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        // Bouton de retrait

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

        // Tableau des dons

        TableView<String[]> tableau = new TableView<>();

        TableColumn<String[], String> type =
                new TableColumn<>("Type de don");

        type.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue()[0])
        );

        TableColumn<String[], String> quantite =
                new TableColumn<>("Quantité (kg)");

        quantite.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue()[1])
        );

        TableColumn<String[], String> date =
                new TableColumn<>("Date de péremption");

        date.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue()[2])
        );

        TableColumn<String[], String> filiere =
                new TableColumn<>("Filière");

        filiere.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue()[4])
        );

        TableColumn<String[], String> statut =
                new TableColumn<>("Statut");

        statut.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue()[3])
        );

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

        // Activation de la sélection

        tableau.setDisable(false);
        tableau.setMouseTransparent(false);
        tableau.setFocusTraversable(true);

        tableau.getSelectionModel().setSelectionMode(
                SelectionMode.SINGLE
        );

        tableau.getSelectionModel().setCellSelectionEnabled(false);

        Map<String[], Don> objets = new IdentityHashMap<>();

        Label message = new Label();
        message.setWrapText(true);

        Label information = new Label(
                "Sélectionnez un don pour le modifier ou le retirer."
        );

        information.setWrapText(true);
        information.setStyle("-fx-text-fill: #666666;");

        // Gestion de l'état des boutons

        Runnable actualiserBoutons = () -> {

            String[] ligne = tableau.getSelectionModel()
                    .getSelectedItem();

            Don donSelectionne = objets.get(ligne);

            boolean disponible =
                    donSelectionne != null
                            && donSelectionne.estDisponible();

            modifier.setDisable(!disponible);
            retirer.setDisable(!disponible);

            if (donSelectionne == null) {

                information.setText(
                        "Sélectionnez un don pour le modifier ou le retirer."
                );

            } else if (!disponible) {

                information.setText(
                        "Ce don ne peut plus être modifié ou retiré."
                );

            } else {

                information.setText(
                        "Don sélectionné : "
                                + donSelectionne.getDescription()
                );
            }
        };

        // Chargement et actualisation des dons

        Runnable actualiser = () -> {

            tableau.getSelectionModel().clearSelection();
            tableau.getItems().clear();
            objets.clear();

            int premierDisponible = -1;

            for (Don d : Contexte.dons.getDonsParDonateur(
                    Contexte.donateur())) {

                String dateLimite = "—";

                if (d instanceof DonSec sec
                        && sec.getDateLimite() != null) {

                    dateLimite = sec.getDateLimite().toString();
                }

                String[] ligne = {
                        d.getDescription(),
                        String.valueOf(d.getQuantiteKg()),
                        dateLimite,
                        d.getStatut().toString(),
                        d.determinerFiliere().toString()
                };

                objets.put(ligne, d);
                tableau.getItems().add(ligne);

                if (premierDisponible == -1
                        && d.estDisponible()) {

                    premierDisponible =
                            tableau.getItems().size() - 1;
                }
            }

            // Sélection automatique du premier don disponible

            if (premierDisponible >= 0) {

                tableau.getSelectionModel().select(
                        premierDisponible
                );

                tableau.scrollTo(premierDisponible);

            } else if (!tableau.getItems().isEmpty()) {

                tableau.getSelectionModel().selectFirst();
            }

            actualiserBoutons.run();
        };

        // Détection du changement de sélection

        tableau.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, ancien, nouveau) -> {

                    actualiserBoutons.run();
                });

        // Sélection manuelle d'une ligne

        tableau.setRowFactory(tv -> {

            TableRow<String[]> ligne = new TableRow<>();

            ligne.setOnMouseClicked(e -> {

                if (!ligne.isEmpty()) {

                    tableau.getSelectionModel().select(
                            ligne.getIndex()
                    );

                    actualiserBoutons.run();
                }
            });

            return ligne;
        });

        // Action : modifier un don

        modifier.setOnAction(e -> {

            String[] ligne = tableau.getSelectionModel()
                    .getSelectedItem();

            Don don = objets.get(ligne);

            if (don == null) {

                message.setStyle("-fx-text-fill: red;");
                message.setText("Veuillez sélectionner un don.");
                return;
            }

            if (!don.estDisponible()) {

                message.setStyle("-fx-text-fill: red;");
                message.setText(
                        "Ce don ne peut plus être modifié."
                );

                return;
            }

            Dialog<ButtonType> dialogue = new Dialog<>();

            dialogue.setTitle("Modifier un don");

            dialogue.setHeaderText(
                    "Modifier les informations du don"
            );

            TextField nouvelleQuantite = new TextField(
                    String.valueOf(don.getQuantiteKg())
            );

            nouvelleQuantite.setStyle(Style.CHAMP);

            DatePicker nouvelleDate = new DatePicker();

            nouvelleDate.setMaxWidth(Double.MAX_VALUE);

            VBox formulaire = new VBox(
                    12,
                    new Label("Type : " + don.getDescription()),
                    new Label("Quantité (kg)"),
                    nouvelleQuantite
            );

            // Date de péremption pour les produits secs

            if (don instanceof DonSec sec) {

                nouvelleDate.setValue(sec.getDateLimite());

                formulaire.getChildren().addAll(
                        new Label("Date de péremption"),
                        nouvelleDate
                );
            }

            Label erreur = new Label();

            erreur.setWrapText(true);
            erreur.setStyle("-fx-text-fill: red;");

            formulaire.getChildren().add(erreur);
            formulaire.setPadding(new Insets(20));

            dialogue.getDialogPane().setContent(formulaire);

            ButtonType enregistrer = new ButtonType(
                    "Enregistrer",
                    ButtonBar.ButtonData.OK_DONE
            );

            dialogue.getDialogPane().getButtonTypes()
                    .addAll(enregistrer, ButtonType.CANCEL);

            Button boutonEnregistrer = (Button)
                    dialogue.getDialogPane()
                            .lookupButton(enregistrer);

            // Validation avant la fermeture du dialogue

            boutonEnregistrer.addEventFilter(
                    javafx.event.ActionEvent.ACTION,
                    event -> {

                        try {

                            double q = Double.parseDouble(
                                    nouvelleQuantite.getText()
                                            .trim()
                                            .replace(',', '.')
                            );

                            if (!Double.isFinite(q) || q <= 0) {

                                erreur.setText(
                                        "La quantité doit être positive."
                                );

                                event.consume();
                                return;
                            }

                            if (!don.estDisponible()) {

                                erreur.setText(
                                        "Ce don n'est plus disponible."
                                );

                                event.consume();
                                return;
                            }

                            if (don instanceof DonSec) {

                                LocalDate limite =
                                        nouvelleDate.getValue();

                                if (limite == null) {

                                    erreur.setText(
                                            "Veuillez renseigner la date."
                                    );

                                    event.consume();
                                    return;
                                }

                                if (limite.isBefore(LocalDate.now())) {

                                    erreur.setText(
                                            "La date de péremption est dépassée."
                                    );

                                    event.consume();
                                }
                            }

                        } catch (NumberFormatException ex) {

                            erreur.setText(
                                    "Veuillez saisir une quantité valide."
                            );

                            event.consume();
                        }
                    }
            );

            dialogue.showAndWait().ifPresent(reponse -> {

                if (reponse == enregistrer) {

                    double ancienneQuantite =
                            don.getQuantiteKg();

                    LocalDate ancienneDate =
                            don instanceof DonSec sec
                                    ? sec.getDateLimite()
                                    : null;

                    try {

                        if (!don.estDisponible()) {

                            throw new Exception(
                                    "Ce don n'est plus disponible."
                            );
                        }

                        double q = Double.parseDouble(
                                nouvelleQuantite.getText()
                                        .trim()
                                        .replace(',', '.')
                        );

                        don.setQuantiteKg(q);

                        if (don instanceof DonSec sec) {

                            sec.setDateLimite(
                                    nouvelleDate.getValue()
                            );
                        }

                        Contexte.donateur().modifierDon(don);

                    } catch (Exception ex) {

                        don.setQuantiteKg(ancienneQuantite);

                        if (don instanceof DonSec sec) {

                            sec.setDateLimite(ancienneDate);
                        }

                        message.setStyle("-fx-text-fill: red;");

                        message.setText(
                                "Modification impossible : "
                                        + ex.getMessage()
                        );

                        return;
                    }

                    actualiser.run();

                    message.setStyle(
                            "-fx-text-fill: #2E7D32;"
                    );

                    message.setText(
                            "Don modifié avec succès."
                    );
                }
            });
        });

        // Action : retirer un don

        retirer.setOnAction(e -> {

            String[] ligne = tableau.getSelectionModel()
                    .getSelectedItem();

            Don don = objets.get(ligne);

            if (don == null) {

                message.setStyle("-fx-text-fill: red;");
                message.setText("Veuillez sélectionner un don.");
                return;
            }

            if (!don.estDisponible()) {

                message.setStyle("-fx-text-fill: red;");

                message.setText(
                        "Impossible de retirer un don non disponible."
                );

                return;
            }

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

                    try {

                        Contexte.dons.retirerDon(
                                Contexte.donateur(),
                                don
                        );

                        actualiser.run();

                        message.setStyle(
                                "-fx-text-fill: #2E7D32;"
                        );

                        message.setText(
                                "Don retiré avec succès."
                        );

                    } catch (Exception ex) {

                        message.setStyle("-fx-text-fill: red;");

                        message.setText(
                                "Retrait impossible : "
                                        + ex.getMessage()
                        );
                    }
                }
            });
        });

        // Chargement initial

        actualiser.run();

        // Mise en page

        VBox carte = new VBox(
                20,
                actions,
                tableau,
                information,
                message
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
