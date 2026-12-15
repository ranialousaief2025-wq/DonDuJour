package view;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class InscriptionView {

    private DonDuJourApp app;

    public InscriptionView(DonDuJourApp app) {
        this.app = app;
    }

    public StackPane getView() {

        Label titre = new Label("DonDuJour");
        titre.setStyle(Style.TITRE);

        Label sousTitre = new Label("Créer un compte");

        sousTitre.setStyle(
                "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;"
        );

        TextField nom = new TextField();
        nom.setPromptText("Nom complet");
        nom.setStyle(Style.CHAMP);

        TextField email = new TextField();
        email.setPromptText("Adresse e-mail");
        email.setStyle(Style.CHAMP);

        PasswordField motDePasse = new PasswordField();
        motDePasse.setPromptText("Mot de passe");
        motDePasse.setStyle(Style.CHAMP);

        PasswordField confirmation = new PasswordField();
        confirmation.setPromptText("Confirmer le mot de passe");
        confirmation.setStyle(Style.CHAMP);

        RadioButton donateur = new RadioButton("Donateur");

        RadioButton beneficiaire =
                new RadioButton("Bénéficiaire");

        ToggleGroup groupe = new ToggleGroup();

        donateur.setToggleGroup(groupe);
        beneficiaire.setToggleGroup(groupe);

        donateur.setSelected(true);

        HBox roles = new HBox(
                20, donateur, beneficiaire
        );

        roles.setAlignment(Pos.CENTER);

        TextField adresse = new TextField();
        adresse.setPromptText("Adresse du donateur");
        adresse.setStyle(Style.CHAMP);

        ComboBox<String> typeBeneficiaire =
                new ComboBox<>();

        typeBeneficiaire.getItems().addAll(
                "Association",
                "Éleveur",
                "Composteur"
        );

        typeBeneficiaire.setPromptText(
                "Type de bénéficiaire"
        );

        typeBeneficiaire.setMaxWidth(Double.MAX_VALUE);

        typeBeneficiaire.setVisible(false);
        typeBeneficiaire.setManaged(false);

        donateur.setOnAction(e -> {

            adresse.setVisible(true);
            adresse.setManaged(true);

            typeBeneficiaire.setVisible(false);
            typeBeneficiaire.setManaged(false);
        });

        beneficiaire.setOnAction(e -> {

            adresse.setVisible(false);
            adresse.setManaged(false);

            typeBeneficiaire.setVisible(true);
            typeBeneficiaire.setManaged(true);
        });

        Label message = new Label();
        message.setWrapText(true);

        Button inscrire = new Button("Créer mon compte");

        inscrire.setStyle(Style.BOUTON);
        inscrire.setMaxWidth(Double.MAX_VALUE);

        inscrire.setOnAction(e -> {

            message.setStyle("-fx-text-fill: red;");

            if (nom.getText().isBlank()
                    || email.getText().isBlank()
                    || motDePasse.getText().isBlank()
                    || confirmation.getText().isBlank()) {

                message.setText(
                        "Veuillez remplir tous les champs."
                );

            } else if (!email.getText().contains("@")) {

                message.setText("Adresse e-mail invalide.");

            } else if (!motDePasse.getText().equals(
                    confirmation.getText())) {

                message.setText(
                        "Les mots de passe sont différents."
                );

            } else if (donateur.isSelected()
                    && adresse.getText().isBlank()) {

                message.setText(
                        "Veuillez renseigner votre adresse."
                );

            } else if (beneficiaire.isSelected()
                    && typeBeneficiaire.getValue() == null) {

                message.setText(
                        "Veuillez choisir un type de bénéficiaire."
                );

            } else {

                try {
                    model.Utilisateur u;
                    int id = Contexte.utilisateurId++;
                    if (donateur.isSelected()) {
                        u = new model.Donateur(id, nom.getText().trim(), email.getText().trim(), motDePasse.getText(), adresse.getText().trim());
                    } else {
                        model.TypeBeneficiaire t = switch(typeBeneficiaire.getValue()) {
                            case "Association" -> model.TypeBeneficiaire.association;
                            case "Éleveur" -> model.TypeBeneficiaire.eleveur;
                            default -> model.TypeBeneficiaire.composteur;
                        };
                        u = new model.Beneficiaire(id, nom.getText().trim(), email.getText().trim(), motDePasse.getText(), t);
                    }
                    Contexte.auth.inscrire(u);
                    Contexte.auth.connecter(u.getEmail(), motDePasse.getText());
                    app.afficherUtilisateur();
                } catch(Exception ex) { message.setText(ex.getMessage()); }
            }
        });

        Hyperlink retour = new Hyperlink(
                "Déjà inscrit ? Se connecter"
        );

        retour.setStyle(Style.LIEN);

        retour.setOnAction(
                e -> app.afficherConnexion()
        );

        VBox carte = new VBox(
                12,
                titre,
                sousTitre,
                nom,
                email,
                motDePasse,
                confirmation,
                new Label("Type de compte"),
                roles,
                adresse,
                typeBeneficiaire,
                inscrire,
                message,
                retour
        );

        carte.setAlignment(Pos.CENTER);
        carte.setMaxWidth(450);
        carte.setMaxHeight(640);
        carte.setStyle(Style.CARTE);

        StackPane root = new StackPane(carte);

        root.setStyle(
                "-fx-background-color: " + Style.FOND
        );

        return root;
    }
}