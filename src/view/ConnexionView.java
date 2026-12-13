
package view;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ConnexionView {

    private DonDuJourApp app;

    public ConnexionView(DonDuJourApp app) {
        this.app = app;
    }

    public StackPane getView() {

        Label titre = new Label("DonDuJour");
        titre.setStyle(Style.TITRE);

        Label slogan = new Label(
                "Rien ne se jette tant qu'il peut servir"
        );

        slogan.setStyle(Style.SOUS_TITRE);

        Label connexion = new Label("Connexion");

        connexion.setStyle(
                "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;"
        );

        TextField email = new TextField();
        email.setPromptText("Votre adresse e-mail");
        email.setStyle(Style.CHAMP);

        PasswordField motDePasse = new PasswordField();
        motDePasse.setPromptText("Votre mot de passe");
        motDePasse.setStyle(Style.CHAMP);

        Label message = new Label();
        message.setWrapText(true);

        Button btnConnexion = new Button("Se connecter");

        btnConnexion.setStyle(Style.BOUTON);
        btnConnexion.setMaxWidth(Double.MAX_VALUE);

        btnConnexion.setOnAction(e -> {

            String adresseEmail = email.getText().trim();
            String mdp = motDePasse.getText();

            message.setStyle("-fx-text-fill: red;");

            if (adresseEmail.isBlank() || mdp.isBlank()) {

                message.setText(
                        "Veuillez remplir tous les champs."
                );

            } else if (
                    adresseEmail.equalsIgnoreCase("admin@demo.test")
                            && mdp.equals("admin123")
            ) {

                app.afficherAdministrateur();

            } else if (
                    adresseEmail.equalsIgnoreCase("beneficiaire@demo.test")
                            && mdp.equals("demo123")
            ) {

                app.afficherBeneficiaire();

            } else if (
                    adresseEmail.equalsIgnoreCase("donateur@demo.test")
                            && mdp.equals("demo123")
            ) {

                app.afficherDonateur();

            } else {

                message.setText(
                        "Identifiants de démonstration incorrects."
                );
            }
        });

        Hyperlink inscription = new Hyperlink(
                "Pas encore de compte ? S'inscrire"
        );

        inscription.setStyle(Style.LIEN);

        inscription.setOnAction(
                e -> app.afficherInscription()
        );

        VBox carte = new VBox(
                15,
                titre,
                slogan,
                new Separator(),
                connexion,
                new Label("Adresse e-mail"),
                email,
                new Label("Mot de passe"),
                motDePasse,
                btnConnexion,
                message,
                inscription
        );

        carte.setAlignment(Pos.CENTER);
        carte.setMaxWidth(420);
        carte.setMaxHeight(520);
        carte.setStyle(Style.CARTE);

        StackPane root = new StackPane(carte);

        root.setStyle(
                "-fx-background-color: " + Style.FOND
        );

        return root;
    }
}
