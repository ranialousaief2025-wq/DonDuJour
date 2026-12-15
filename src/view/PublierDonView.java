package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class PublierDonView {

    private final Runnable retour;

    public PublierDonView(Runnable retour) {
        this.retour = retour;
    }

    public ScrollPane getView() {

        Label titre = new Label("Publier un don");
        titre.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #2E7D32;"
        );

        Label description = new Label(
                "Renseignez les informations de votre don alimentaire."
        );
        description.setWrapText(true);

        ComboBox<String> type = new ComboBox<>();
        type.getItems().addAll(
                "Pain",
                "Plat préparé",
                "Fruits et légumes",
                "Produit sec"
        );
        type.setPromptText("Choisir le type de don");
        type.setMaxWidth(Double.MAX_VALUE);
        type.setStyle(Style.CHAMP);

        TextField quantite = new TextField();
        quantite.setPromptText("Ex : 5.5");
        quantite.setStyle(Style.CHAMP);

        DatePicker dateProduction = new DatePicker(LocalDate.now());
        dateProduction.setMaxWidth(Double.MAX_VALUE);

        TextField heureProduction = new TextField();
        heureProduction.setPromptText("HH:mm (ex : 08:30)");
        heureProduction.setStyle(Style.CHAMP);

        DatePicker dateExpiration = new DatePicker();
        dateExpiration.setPromptText("Date de péremption");
        dateExpiration.setMaxWidth(Double.MAX_VALUE);

        CheckBox moisi = new CheckBox(
                "Présence de moisissures"
        );

        CheckBox conserveFroid = new CheckBox(
                "Conservé au froid"
        );

        ComboBox<String> etat = new ComboBox<>();
        etat.getItems().addAll(
                "Bon état",
                "Abîmé",
                "Moisi"
        );
        etat.setPromptText("Sélectionner l'état du produit");
        etat.setMaxWidth(Double.MAX_VALUE);

        VBox champsSpecifiques = new VBox(12);

        type.setOnAction(e -> {

            champsSpecifiques.getChildren().clear();

            switch (type.getValue()) {

                case "Pain":
                    champsSpecifiques.getChildren().addAll(
                            new Label("Date de production"),
                            dateProduction,
                            new Label("Heure de production"),
                            heureProduction,
                            moisi
                    );
                    break;

                case "Plat préparé":
                    champsSpecifiques.getChildren().addAll(
                            new Label("Date de préparation"),
                            dateProduction,
                            new Label("Heure de préparation"),
                            heureProduction,
                            conserveFroid
                    );
                    break;

                case "Fruits et légumes":
                    champsSpecifiques.getChildren().addAll(
                            new Label("État du produit"),
                            etat
                    );
                    break;

                case "Produit sec":
                    champsSpecifiques.getChildren().addAll(
                            new Label("Date de péremption"),
                            dateExpiration
                    );
                    break;
            }
        });

        Label message = new Label();
        message.setWrapText(true);

        Button publier = new Button("Publier le don");
        publier.setStyle(Style.BOUTON);
        publier.setMaxWidth(Double.MAX_VALUE);

        publier.setOnAction(e -> {

            message.setStyle("-fx-text-fill: red;");

            if (type.getValue() == null) {
                message.setText(
                        "Veuillez sélectionner un type de don."
                );
                return;
            }

            double poids;

            try {
                poids = Double.parseDouble(
                        quantite.getText().trim().replace(',', '.')
                );

                if (!Double.isFinite(poids) || poids <= 0) {
                    message.setText(
                            "La quantité doit être positive."
                    );
                    return;
                }

            } catch (NumberFormatException ex) {
                message.setText(
                        "Veuillez saisir une quantité valide."
                );
                return;
            }

            String categorie = type.getValue();

            if (categorie.equals("Pain")
                    || categorie.equals("Plat préparé")) {

                if (dateProduction.getValue() == null) {
                    message.setText(
                            "Veuillez renseigner la date."
                    );
                    return;
                }

                try {
                    LocalTime heure = LocalTime.parse(
                            heureProduction.getText().trim()
                    );

                    LocalDateTime dateHeure = LocalDateTime.of(
                            dateProduction.getValue(), heure
                    );

                    if (dateHeure.isAfter(LocalDateTime.now())) {
                        message.setText(
                                "La date et l'heure ne peuvent pas être futures."
                        );
                        return;
                    }

                } catch (Exception ex) {
                    message.setText(
                            "Veuillez saisir une heure valide (HH:mm)."
                    );
                    return;
                }
            }

            if (categorie.equals("Fruits et légumes")
                    && etat.getValue() == null) {

                message.setText(
                        "Veuillez sélectionner l'état du produit."
                );
                return;
            }

            if (categorie.equals("Produit sec")
                    && dateExpiration.getValue() == null) {

                message.setText(
                        "Veuillez renseigner la date de péremption."
                );
                return;
            }

            try {
                model.Donateur d = Contexte.donateur();
                int id = Contexte.donId++;
                model.Don don = switch(categorie) {
                    case "Pain" -> new model.Pain(id, categorie, poids, d, LocalDateTime.of(dateProduction.getValue(), LocalTime.parse(heureProduction.getText().trim())), moisi.isSelected());
                    case "Plat préparé" -> new model.PlatPrepare(id, categorie, poids, d, LocalDateTime.of(dateProduction.getValue(), LocalTime.parse(heureProduction.getText().trim())), conserveFroid.isSelected());
                    case "Fruits et légumes" -> new model.FruitsLegumes(id, categorie, poids, d, LocalDateTime.now(), switch(etat.getValue()) { case "Bon état" -> model.EtatProduit.BON; case "Abîmé" -> model.EtatProduit.ABIME; default -> model.EtatProduit.MOISI; });
                    default -> new model.DonSec(id, categorie, poids, d, dateExpiration.getValue());
                };
                Contexte.dons.publierDon(d, don);
                message.setStyle("-fx-text-fill: #2E7D32;");
                message.setText("Don publié avec succès. Filière : " + don.determinerFiliere());
                quantite.clear();
            } catch(Exception ex) { message.setText(ex.getMessage()); }
        });

        Button annuler = new Button("Annuler");
        annuler.setMaxWidth(Double.MAX_VALUE);
        annuler.setStyle(
                "-fx-background-color: #E8F5E9;" +
                        "-fx-text-fill: #2E7D32;" +
                        "-fx-padding: 12;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        annuler.setOnAction(e -> retour.run());

        VBox formulaire = new VBox(
                12,
                new Label("Type de don"),
                type,
                new Label("Quantité (kg)"),
                quantite,
                champsSpecifiques,
                publier,
                annuler,
                message
        );

        formulaire.setPadding(new Insets(25));
        formulaire.setMaxWidth(650);
        formulaire.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;"
        );

        VBox contenu = new VBox(
                20, titre, description, formulaire
        );

        contenu.setAlignment(Pos.TOP_LEFT);
        contenu.setPadding(new Insets(35));
        contenu.setStyle(
                "-fx-background-color: #F0F7EF;"
        );

        ScrollPane scroll = new ScrollPane(contenu);
        scroll.setFitToWidth(true);
        scroll.setStyle(
                "-fx-background: #F0F7EF;" +
                        "-fx-background-color: #F0F7EF;"
        );

        return scroll;
    }
}