package model;
import java.time.LocalDateTime;

// classe fille de la classe DonPerissable
// represente un don de pain
public class Pain extends DonPerissable {
    private static final long serialVersionUID = 1L;

    private boolean moisi; // pain moisi ou non ?

    // constructeur
    public Pain(int id, String description, double quantiteKg, Donateur donateur,
                LocalDateTime datePreparation, boolean moisi) {

        // le constructeur de DonPerissable
        super(id, description, quantiteKg, donateur, datePreparation);
        this.moisi = moisi;
    }


    // on va determiner la filiere de pain selon son etat et son age
    @Override
    public Filiere determinerFiliere() {

        // Calculer le nombre d'heures ecoulees depuis la preparation
        long h = ageEnHeures();

        // si le pain est moisi ou s'il a plus de 96 heures, il va au compost
        if (moisi || h > 96) {
            return Filiere.COMPOST;
        }

        // Si le pain a 24 heures ou moins, il est destine aux personnes
        // sinon, il est destine aux animaux
        return h <= 24 ? Filiere.PERSONNES : Filiere.ANIMAUX;
    }

    // Retourner l'etat du pain (moisi ou non)
    public boolean isMoisi() {
        return moisi;
    }

    // Modifier l'etat du pain
    public void setMoisi(boolean moisi) {
        this.moisi = moisi;
    }
}


