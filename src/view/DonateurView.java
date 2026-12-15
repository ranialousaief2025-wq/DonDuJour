
package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class DonateurView {

    private final Stage stage;
    private final BorderPane root = new BorderPane();
    private final Runnable deconnexion;

    public DonateurView(Stage stage, Runnable deconnexion) {
        this.stage = stage;
        this.deconnexion = deconnexion;
    }

    public void afficher() {

        root.setStyle("-fx-background-color: #F0F7EF;");

        Label logo = new Label("DonDuJour");

        logo.setStyle(
                "-fx-font-size: 26px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label espace = new Label("Espace donateur");

        espace.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;"
        );

        Region separation = new Region();
        HBox.setHgrow(separation, Priority.ALWAYS);

        HBox header = new HBox(logo, separation, espace);

        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(20));
        header.setStyle("-fx-background-color: #2E7D32;");

        Button accueil = boutonMenu("Tableau de bord");
        Button publier = boutonMenu("Publier un don");
        Button dons = boutonMenu("Mes dons");
        Button collectes = boutonMenu("Mes collectes");
        Button notifications = boutonMenu("Notifications");
        Button quitter = boutonMenu("Déconnexion");

        accueil.setOnAction(e -> tableauDeBord());

        publier.setOnAction(e -> afficherPublication());

        dons.setOnAction(e -> afficherMesDons());

        collectes.setOnAction(e -> afficherCollectes());

        notifications.setOnAction(e -> afficherNotifications());

        quitter.setOnAction(e -> deconnexion.run());

        VBox menu = new VBox(
                15, accueil, publier, dons,
                collectes, notifications, quitter
        );

        menu.setPadding(new Insets(25, 15, 25, 15));
        menu.setPrefWidth(220);
        menu.setStyle("-fx-background-color: white;");

        root.setTop(header);
        root.setLeft(menu);

        tableauDeBord();

        stage.setTitle("DonDuJour - Espace donateur");
        stage.setScene(new Scene(root, 1050, 700));
        stage.show();
    }

    private void afficherPublication() {

        PublierDonView publication =
                new PublierDonView(this::tableauDeBord);

        root.setCenter(publication.getView());
    }

    private void afficherMesDons() {

        MesDonsView mesDons =
                new MesDonsView(this::afficherPublication);

        root.setCenter(mesDons.getView());
    }

    private void afficherCollectes() {

        TableauView collectes = new TableauView(
                "Mes collectes",
                "Suivez les collectes de vos dons alimentaires.",
                "Aucune collecte pour le moment.",
                "Don",
                "Bénéficiaire",
                "Date de collecte",
                "Statut"
        );

        root.setCenter(collectes.getView());
    }

    private void afficherNotifications() {

        NotificationsView notifications =
                new NotificationsView();

        root.setCenter(notifications.getView());
    }

    private void tableauDeBord() {

        Label titre = new Label("Bienvenue !");

        titre.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #2E7D32;"
        );

        Label description = new Label(
                "Gérez vos dons et participez à la lutte " +
                        "contre le gaspillage alimentaire."
        );

        description.setWrapText(true);

        description.setStyle(
                "-fx-font-size: 15px;" +
                        "-fx-text-fill: #666666;"
        );

        var mesDons = Contexte.dons.getDonsParDonateur(Contexte.donateur());
        HBox statistiques = new HBox(
                15,
                carte("Mes dons", String.valueOf(mesDons.size())),
                carte("Disponibles", String.valueOf(mesDons.stream().filter(model.Don::estDisponible).count())),
                carte("Collectés", String.valueOf(mesDons.stream().filter(d -> d.getStatut() == model.StatutDon.COLLECTE).count()))
        );

        Button nouveauDon = new Button(
                "+ Publier un nouveau don"
        );

        nouveauDon.setMaxWidth(Double.MAX_VALUE);

        nouveauDon.setStyle(
                "-fx-background-color: #2E7D32;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 15;" +
                        "-fx-cursor: hand;"
        );

        nouveauDon.setOnAction(e -> afficherPublication());

        Label derniersDons = new Label("Mes derniers dons");

        derniersDons.setStyle(
                "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;"
        );

        Label vide = new Label(
                "Aucun don publié pour le moment."
        );

        VBox liste = new VBox(vide);
        if (!mesDons.isEmpty()) { liste.getChildren().clear(); mesDons.stream().skip(Math.max(0, mesDons.size()-5)).forEach(d -> liste.getChildren().add(new Label(d.toString()))); }

        liste.setAlignment(Pos.CENTER);
        liste.setPadding(new Insets(40));

        liste.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;"
        );

        VBox contenu = new VBox(
                25, titre, description, statistiques,
                nouveauDon, derniersDons, liste
        );

        contenu.setPadding(new Insets(35));

        root.setCenter(contenu);
    }

    private VBox carte(String titre, String valeur) {

        Label nombre = new Label(valeur);

        nombre.setStyle(
                "-fx-font-size: 32px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #2E7D32;"
        );

        Label nom = new Label(titre);
        nom.setStyle("-fx-font-size: 14px;");

        VBox carte = new VBox(10, nombre, nom);

        carte.setAlignment(Pos.CENTER);
        carte.setPadding(new Insets(25));
        carte.setMaxWidth(Double.MAX_VALUE);

        carte.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;"
        );

        HBox.setHgrow(carte, Priority.ALWAYS);

        return carte;
    }

    private Button boutonMenu(String texte) {

        Button bouton = new Button(texte);

        bouton.setMaxWidth(Double.MAX_VALUE);
        bouton.setAlignment(Pos.CENTER_LEFT);

        bouton.setStyle(
                "-fx-background-color: #E8F5E9;" +
                        "-fx-text-fill: #2E7D32;" +
                        "-fx-font-size: 14px;" +
                        "-fx-padding: 12;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        return bouton;
    }
}
