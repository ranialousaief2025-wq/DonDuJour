package model;
import java.time.LocalDateTime;
// classe fille de la classe mere donperissable qui represente les plats prepares


public class PlatPrepare extends DonPerissable{
    private static final long serialVersionUID = 1L;
    private boolean auFroid; // indique si le plat a ete conserve au froid

    // constructeur
    public PlatPrepare(int id, String description, double quantiteKg, Donateur donateur,
                       LocalDateTime datePreparation, boolean auFroid) {
        super(id, description, quantiteKg, donateur, datePreparation);
        this.auFroid = auFroid;
    }

    // on va determiner la filier du plat selon sa conservation et son age:
    // Un plat prepare va aux PERSONNES seulement s'il est conserve au froid et a <= 24h
    // Dans tous les autres cas -> COMPOST et jamais ANIMAUX
    @Override
    public Filiere determinerFiliere() {
        if (auFroid && ageEnHeures() <= 24) {
            return Filiere.PERSONNES;
        }
        return Filiere.COMPOST;
    }

    public boolean isAuFroid() { // retourne letat de conservation de plat
        return auFroid;
    }

    public void setAuFroid(boolean auFroid) { // modifie letat de conservation
        this.auFroid = auFroid;
    }
}

