
package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BeneficiaireView {

    private final Stage stage;
    private final Runnable deconnexion;
    private final BorderPane root = new BorderPane();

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

    private void tableauDeBord() {

        VBox contenu = page(
                "Bienvenue !",
                "Consultez les dons disponibles et gérez vos collectes."
        );

        HBox statistiques = new HBox(
                15,
                statistique("0", "Dons disponibles"),
                statistique("0", "Mes réservations"),
                statistique("0", "Dons collectés")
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

        contenu.getChildren().addAll(
                statistiques,
                consulter,
                titre,
                messageVide("Aucune réservation pour le moment.")
        );

        root.setCenter(contenu);
    }

    private void donsDisponibles() {

        TableauView vue = new TableauView(
                "Dons disponibles",
                "Consultez les dons alimentaires disponibles.",
                "Aucun don disponible pour le moment.",
                "Type de don",
                "Donateur",
                "Quantité (kg)",
                "Date de péremption",
                "Statut"
        );

        VBox contenu = vue.getView();

        TextField recherche = new TextField();

        recherche.setPromptText("Rechercher un don...");
        recherche.setStyle(Style.CHAMP);

        ComboBox<String> filtre = new ComboBox<>();

        filtre.getItems().addAll(
                "Toutes les catégories",
                "Pain",
                "Fruits et légumes",
                "Plats préparés",
                "Produit sec"
        );

        filtre.setValue("Toutes les catégories");

        HBox filtres = new HBox(15, recherche, filtre);

        filtres.setAlignment(Pos.CENTER_LEFT);

        HBox.setHgrow(recherche, Priority.ALWAYS);

        contenu.getChildren().add(2, filtres);

        root.setCenter(contenu);
    }

    private void reservations() {

        TableauView vue = new TableauView(
                "Mes réservations",
                "Retrouvez les dons que vous avez réservés.",
                "Vous n'avez aucune réservation.",
                "Don",
                "Donateur",
                "Quantité (kg)",
                "Date de réservation",
                "Statut"
        );

        root.setCenter(vue.getView());
    }

    private void collectes() {

        TableauView vue = new TableauView(
                "Mes collectes",
                "Suivez vos collectes alimentaires.",
                "Aucune collecte enregistrée.",
                "Don",
                "Donateur",
                "Quantité (kg)",
                "Date de collecte",
                "Statut"
        );

        root.setCenter(vue.getView());
    }

    private void notifications() {

        NotificationsView vue = new NotificationsView();

        root.setCenter(vue.getView());
    }
}
