package model;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
// cest le niveau 2 de l hertiage
// cest aussi une classe abstraite pour les produits perissables ( Pain , PlatPrepare ,Fruits et Legumes)
public abstract class DonPerissable extends Don {
    private static final long serialVersionUID = 1L;

    protected LocalDateTime datePreparation; // les classes filles accede directement a cet attribut

    //constructeur

    protected DonPerissable(int id, String description, double quantiteKg,
                            Donateur donateur, LocalDateTime datePreparation) {

        //   le constructeur de la classe mere  Don
        super(id, description, quantiteKg, donateur);


        setDatePreparation(datePreparation); // initialisation dee date de preparation avec un setter
    }
    public long ageEnHeures() {
        long heures = ChronoUnit.HOURS.between(datePreparation, LocalDateTime.now());
        return Math.max(0, heures); // Évite un résultat négatif
    } // pour calculer le nombre dheure ecoule depuis la preparation
    // on recupere la date
    public LocalDateTime getDatePreparation() {
        return datePreparation;
    }
    // puis on modifie la date de prepaartion apres verifciation
    public void setDatePreparation(LocalDateTime datePreparation) {

        if (datePreparation == null) { // date ne doit pas etre nulle
            throw new IllegalArgumentException("La date de préparation est obligatoire.");
        }
        if (datePreparation.isAfter(LocalDateTime.now())) { // ne depasse pas la date actuelle
            throw new IllegalArgumentException("La date de préparation ne peut pas être dans le futur.");
        }
        this.datePreparation = datePreparation;
    }
}
