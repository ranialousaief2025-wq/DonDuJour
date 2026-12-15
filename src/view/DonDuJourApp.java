
package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DonDuJourApp extends Application {

    private Stage stage;

    @Override
    public void start(Stage stage) {

        this.stage = stage;
        stage.setTitle("DonDuJour");

        afficherConnexion();
    }

    public void afficherConnexion() {
        Contexte.auth.deconnecter();

        ConnexionView connexion = new ConnexionView(this);

        Scene scene = new Scene(
                connexion.getView(), 1000, 750
        );

        stage.setTitle("DonDuJour - Connexion");
        stage.setScene(scene);
        stage.show();
    }

    public void afficherInscription() {

        InscriptionView inscription = new InscriptionView(this);

        Scene scene = new Scene(
                inscription.getView(), 1000, 750
        );

        stage.setTitle("DonDuJour - Inscription");
        stage.setScene(scene);
        stage.show();
    }

    public void afficherUtilisateur() {
        model.Utilisateur u = Contexte.auth.getUtilisateurConnecte();
        if (u instanceof model.Donateur) afficherDonateur();
        else if (u instanceof model.Beneficiaire) afficherBeneficiaire();
        else if (u instanceof model.Administrateur) afficherAdministrateur();
    }

    public void afficherDonateur() {

        DonateurView donateur = new DonateurView(
                stage, this::afficherConnexion
        );

        donateur.afficher();
    }

    public void afficherBeneficiaire() {

        BeneficiaireView beneficiaire = new BeneficiaireView(
                stage, this::afficherConnexion
        );

        beneficiaire.afficher();
    }

    public void afficherAdministrateur() {

        AdministrateurView administrateur =
                new AdministrateurView(
                        stage, this::afficherConnexion
                );

        administrateur.afficher();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


