
package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class NotificationsView {

    public VBox getView() {

        Label titre = new Label("Notifications");

        titre.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #2E7D32;"
        );

        Label description = new Label(
                "Retrouvez toutes vos notifications."
        );

        description.setStyle(
                "-fx-font-size: 15px;" +
                        "-fx-text-fill: #666666;"
        );

        Label symbole = new Label("Notifications");

        symbole.setStyle(
                "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #2E7D32;"
        );

        Label message = new Label(
                "Vous n'avez aucune nouvelle notification."
        );

        Label information = new Label(
                "Les informations concernant vos activités " +
                        "apparaîtront ici."
        );

        information.setWrapText(true);
        information.setStyle("-fx-text-fill: #777777;");

        VBox carte = new VBox(
                20, symbole, message, information
        );

        carte.setAlignment(Pos.CENTER);
        carte.setPadding(new Insets(50));
        carte.setMinHeight(300);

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

