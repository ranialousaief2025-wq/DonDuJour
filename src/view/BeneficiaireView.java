
package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import model.*;

import java.util.List;
import java.util.Map;
import java.util.IdentityHashMap;
import java.time.format.DateTimeFormatter;

public class BeneficiaireView {

    private final Stage stage;
    private final Runnable deconnexion;
    private final BorderPane root = new BorderPane();

    private final DateTimeFormatter formatDate =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public BeneficiaireView(Stage stage, Runnable deconnexion) {
        this.stage = stage;
        this.deconnexion = deconnexion;
    }

    public void afficher() {

        Label logo = new Label("DonDuJour");

        logo.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label espace = new Label("Espace bénéficiaire");

        espace.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;"
        );

        Region separation = new Region();
        HBox.setHgrow(separation, Priority.ALWAYS);

        HBox header = new HBox(logo, separation, espace);

        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(22));
        header.setStyle("-fx-background-color: #2E7D32;");

        VBox menu = new VBox(15);

        menu.setPadding(new Insets(25, 15, 25, 15));
        menu.setPrefWidth(220);
        menu.setStyle("-fx-background-color: white;");

        menu.getChildren().addAll(
                boutonMenu("Tableau de bord",
                        this::tableauDeBord),

                boutonMenu("Dons disponibles",
                        this::donsDisponibles),

                boutonMenu("Mes réservations",
                        this::reservations),

                boutonMenu("Mes collectes",
                        this::collectes),

                boutonMenu("Notifications",
                        this::notifications),

                boutonMenu("Déconnexion",
                        deconnexion)
        );

        root.setTop(header);
        root.setLeft(menu);
        root.setStyle("-fx-background-color: #EFF6EC;");

        tableauDeBord();

        stage.setTitle("DonDuJour - Espace bénéficiaire");
        stage.setScene(new Scene(root, 1100, 750));
        stage.show();
    }

    private Button boutonMenu(String texte, Runnable action) {

        Button bouton = new Button(texte);

        bouton.setMaxWidth(Double.MAX_VALUE);
        bouton.setAlignment(Pos.CENTER_LEFT);

        bouton.setStyle(
                "-fx-background-color: #E5F2E6;" +
                        "-fx-text-fill: #2E7D32;" +
                        "-fx-font-size: 14px;" +
                        "-fx-padding: 15px;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-cursor: hand;"
        );

        bouton.setOnAction(e -> action.run());

        return bouton;
    }

    private VBox page(String titre, String description) {

        Label labelTitre = new Label(titre);
        labelTitre.setStyle(Style.TITRE);

        Label labelDescription = new Label(description);
        labelDescription.setStyle(Style.SOUS_TITRE);
        labelDescription.setWrapText(true);

        VBox contenu = new VBox(
                25, labelTitre, labelDescription
        );

        contenu.setPadding(new Insets(35));

        return contenu;
    }

    private VBox statistique(String nombre, String texte) {

        Label valeur = new Label(nombre);

        valeur.setStyle(
                "-fx-font-size: 32px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #2E7D32;"
        );

        Label description = new Label(texte);

        VBox carte = new VBox(12, valeur, description);

        carte.setAlignment(Pos.CENTER);
        carte.setPadding(new Insets(25));
        carte.setMaxWidth(Double.MAX_VALUE);

        carte.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12px;"
        );

        HBox.setHgrow(carte, Priority.ALWAYS);

        return carte;
    }

    private StackPane messageVide(String texte) {

        Label message = new Label(texte);
        message.setWrapText(true);

        StackPane carte = new StackPane(message);

        carte.setPadding(new Insets(40));

        carte.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12px;"
        );

        return carte;
    }

    private void afficherMessage(
            String titre, String texte, boolean erreur) {

        Alert alert = new Alert(
                erreur
                        ? Alert.AlertType.ERROR
                        : Alert.AlertType.INFORMATION
        );

        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(texte);
        alert.showAndWait();
    }

    private boolean confirmer(String texte) {

        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        alert.setTitle("Confirmation");
        alert.setHeaderText(null);
        alert.setContentText(texte);

        return alert.showAndWait()
                .filter(reponse -> reponse == ButtonType.OK)
                .isPresent();
    }

    private String dateLimite(Don don) {

        if (don instanceof DonSec sec
                && sec.getDateLimite() != null) {

            return sec.getDateLimite().toString();
        }

        return "—";
    }

    private String nomDonateur(Don don) {

        return don.getDonateur() != null
                ? don.getDonateur().getNom()
                : "Non renseigné";
    }

    // TABLEAU DE BORD

    private void tableauDeBord() {

        Beneficiaire beneficiaire = Contexte.beneficiaire();

        List<Don> disponibles =
                Contexte.dons.getDonsCompatibles(beneficiaire);

        List<Collecte> mesCollectes =
                Contexte.collectes
                        .getCollectesParBeneficiaire(beneficiaire);

        long reservationsActives = mesCollectes.stream()
                .filter(c -> c.getStatut()
                        == StatutCollecte.planifiee)
                .count();

        long collectesTerminees = mesCollectes.stream()
                .filter(c -> c.getStatut()
                        == StatutCollecte.terminee)
                .count();

        VBox contenu = page(
                "Bienvenue, " + beneficiaire.getNom() + " !",
                "Consultez les dons disponibles et gérez vos collectes."
        );

        HBox statistiques = new HBox(
                15,

                statistique(
                        String.valueOf(disponibles.size()),
                        "Dons disponibles"
                ),

                statistique(
                        String.valueOf(reservationsActives),
                        "Mes réservations"
                ),

                statistique(
                        String.valueOf(collectesTerminees),
                        "Dons collectés"
                )
        );

        Button consulter = new Button(
                "Consulter les dons disponibles"
        );

        consulter.setStyle(Style.BOUTON);
        consulter.setMaxWidth(Double.MAX_VALUE);

        consulter.setOnAction(e -> donsDisponibles());

        Label titre = new Label("Mes dernières réservations");

        titre.setStyle(
                "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;"
        );

        VBox liste = new VBox(12);

        liste.setPadding(new Insets(25));

        liste.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;"
        );

        for (int i = mesCollectes.size() - 1;
             i >= 0 && i >= mesCollectes.size() - 5;
             i--) {

            Collecte c = mesCollectes.get(i);

            Label ligne = new Label(
                    c.getDon().getDescription()
                            + " — "
                            + c.getDon().getQuantiteKg()
                            + " kg — "
                            + c.getStatut()
            );

            liste.getChildren().add(ligne);
        }

        if (mesCollectes.isEmpty()) {

            liste.getChildren().add(
                    new Label("Aucune réservation pour le moment.")
            );
        }

        contenu.getChildren().addAll(
                statistiques,
                consulter,
                titre,
                liste
        );

        root.setCenter(contenu);
    }

    // DONS DISPONIBLES

    private void donsDisponibles() {

        TableauView vue = new TableauView(
                "Dons disponibles",
                "Consultez les dons compatibles avec votre profil.",
                "Aucun don disponible pour le moment.",
                "Type de don",
                "Donateur",
                "Quantité (kg)",
                "Date de péremption",
                "Filière",
                "Statut"
        );

        VBox contenu = vue.getView();

        TableView<String[]> tableau = vue.getTableau();

        tableau.getSelectionModel()
                .setSelectionMode(SelectionMode.SINGLE);

        tableau.getSelectionModel()
                .setCellSelectionEnabled(false);

        TextField recherche = new TextField();

        recherche.setPromptText("Rechercher un don...");
        recherche.setStyle(Style.CHAMP);

        ComboBox<String> filtre = new ComboBox<>();

        filtre.getItems().addAll(
                "Toutes les catégories",
                "Pain",
                "Fruits et légumes",
                "Plat préparé",
                "Produit sec"
        );

        filtre.setValue("Toutes les catégories");

        HBox filtres = new HBox(15, recherche, filtre);

        filtres.setAlignment(Pos.CENTER_LEFT);

        HBox.setHgrow(recherche, Priority.ALWAYS);

        contenu.getChildren().add(2, filtres);

        Map<String[], Don> objets =
                new IdentityHashMap<>();

        Button reserver = new Button("Réserver le don");

        reserver.setStyle(Style.BOUTON);
        reserver.setMaxWidth(Double.MAX_VALUE);

        reserver.disableProperty().bind(
                tableau.getSelectionModel()
                        .selectedItemProperty().isNull()
        );

        Runnable actualiser = () -> {

            tableau.getSelectionModel().clearSelection();
            tableau.getItems().clear();
            objets.clear();

            String texte = recherche.getText()
                    .trim().toLowerCase();

            String categorie = filtre.getValue();

            for (Don don : Contexte.dons.getDonsCompatibles(
                    Contexte.beneficiaire())) {

                String description = don.getDescription();

                boolean correspondRecherche =
                        description.toLowerCase().contains(texte)
                                || nomDonateur(don)
                                .toLowerCase().contains(texte);

                boolean correspondCategorie =
                        categorie == null
                                || categorie.equals("Toutes les catégories")
                                || description.toLowerCase().contains(
                                categorie.toLowerCase()
                        );

                if (!correspondRecherche
                        || !correspondCategorie) {

                    continue;
                }

                String[] ligne = {
                        description,
                        nomDonateur(don),
                        String.valueOf(don.getQuantiteKg()),
                        dateLimite(don),
                        don.determinerFiliere().toString(),
                        don.getStatut().toString()
                };

                objets.put(ligne, don);
                tableau.getItems().add(ligne);
            }

            if (!tableau.getItems().isEmpty()) {

                tableau.getSelectionModel().selectFirst();
            }
        };

        recherche.textProperty().addListener(
                (obs, ancien, nouveau) -> actualiser.run()
        );

        filtre.setOnAction(e -> actualiser.run());

        reserver.setOnAction(e -> {

            Don don = objets.get(
                    tableau.getSelectionModel().getSelectedItem()
            );

            if (don == null) {
                return;
            }

            if (!confirmer(
                    "Voulez-vous réserver ce don : "
                            + don.getDescription() + " ?")) {

                return;
            }

            try {

                Contexte.collectes.reserver(
                        don,
                        Contexte.beneficiaire()
                );

                afficherMessage(
                        "Réservation",
                        "Don réservé avec succès !",
                        false
                );

                reservations();

            } catch (Exception ex) {

                afficherMessage(
                        "Réservation impossible",
                        ex.getMessage(),
                        true
                );

                actualiser.run();
            }
        });

        contenu.getChildren().add(reserver);

        actualiser.run();

        root.setCenter(contenu);
    }

    // MES RESERVATIONS

    private void reservations() {

        TableauView vue = new TableauView(
                "Mes réservations",
                "Retrouvez et gérez vos réservations en cours.",
                "Vous n'avez aucune réservation active.",
                "Don",
                "Donateur",
                "Quantité (kg)",
                "Date de réservation",
                "Statut"
        );

        VBox contenu = vue.getView();

        TableView<String[]> tableau = vue.getTableau();

        tableau.getSelectionModel()
                .setSelectionMode(SelectionMode.SINGLE);

        Map<String[], Collecte> objets =
                new IdentityHashMap<>();

        for (Collecte collecte : Contexte.collectes
                .getCollectesParBeneficiaire(
                        Contexte.beneficiaire())) {

            if (collecte.getStatut()
                    != StatutCollecte.planifiee) {

                continue;
            }

            Don don = collecte.getDon();

            String[] ligne = {
                    don.getDescription(),
                    nomDonateur(don),
                    String.valueOf(don.getQuantiteKg()),
                    collecte.getDateReservation().format(formatDate),
                    collecte.getStatut().toString()
            };

            objets.put(ligne, collecte);
            tableau.getItems().add(ligne);
        }

        Button confirmerCollecte = new Button(
                "Confirmer la collecte"
        );

        confirmerCollecte.setStyle(Style.BOUTON);

        Button annuler = new Button(
                "Annuler la réservation"
        );

        annuler.setStyle(
                "-fx-background-color: #FFEBEE;" +
                        "-fx-text-fill: #C62828;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 12;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        confirmerCollecte.disableProperty().bind(
                tableau.getSelectionModel()
                        .selectedItemProperty().isNull()
        );

        annuler.disableProperty().bind(
                tableau.getSelectionModel()
                        .selectedItemProperty().isNull()
        );

        if (!tableau.getItems().isEmpty()) {

            tableau.getSelectionModel().selectFirst();
        }

        confirmerCollecte.setOnAction(e -> {

            Collecte collecte = objets.get(
                    tableau.getSelectionModel().getSelectedItem()
            );

            if (collecte == null
                    || collecte.getStatut()
                    != StatutCollecte.planifiee) {

                return;
            }

            if (!confirmer(
                    "Confirmez-vous avoir récupéré ce don ?")) {

                return;
            }

            try {

                Contexte.collectes.confirmerCollecte(collecte);

                afficherMessage(
                        "Collecte",
                        "Collecte confirmée avec succès !",
                        false
                );

                collectes();

            } catch (Exception ex) {

                afficherMessage(
                        "Erreur",
                        ex.getMessage(),
                        true
                );
            }
        });

        annuler.setOnAction(e -> {

            Collecte collecte = objets.get(
                    tableau.getSelectionModel().getSelectedItem()
            );

            if (collecte == null
                    || collecte.getStatut()
                    != StatutCollecte.planifiee) {

                return;
            }

            if (!confirmer(
                    "Voulez-vous annuler cette réservation ?")) {

                return;
            }

            try {

                Contexte.collectes.annulerCollecte(collecte);

                afficherMessage(
                        "Réservation",
                        "Réservation annulée avec succès.",
                        false
                );

                reservations();

            } catch (Exception ex) {

                afficherMessage(
                        "Erreur",
                        ex.getMessage(),
                        true
                );
            }
        });

        HBox actions = new HBox(
                15, confirmerCollecte, annuler
        );

        actions.setAlignment(Pos.CENTER_LEFT);

        contenu.getChildren().add(actions);

        root.setCenter(contenu);
    }

    // HISTORIQUE DES COLLECTES

    private void collectes() {

        TableauView vue = new TableauView(
                "Mes collectes",
                "Consultez l'historique de vos collectes.",
                "Aucune collecte enregistrée.",
                "Don",
                "Donateur",
                "Quantité (kg)",
                "Date de réservation",
                "Statut"
        );

        VBox contenu = vue.getView();

        TableView<String[]> tableau = vue.getTableau();

        for (Collecte collecte : Contexte.collectes
                .getCollectesParBeneficiaire(
                        Contexte.beneficiaire())) {

            if (collecte.getStatut()
                    == StatutCollecte.planifiee) {

                continue;
            }

            Don don = collecte.getDon();

            tableau.getItems().add(new String[]{
                    don.getDescription(),
                    nomDonateur(don),
                    String.valueOf(don.getQuantiteKg()),
                    collecte.getDateReservation().format(formatDate),
                    collecte.getStatut().toString()
            });
        }

        root.setCenter(contenu);
    }

    // NOTIFICATIONS

    private void notifications() {

        NotificationsView vue = new NotificationsView();

        root.setCenter(vue.getView());
    }
}
