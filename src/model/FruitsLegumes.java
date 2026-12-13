package model;
import java.time.LocalDateTime;
// classe fille de la classe mere donperissable pour les fruits et les legumes
public class FruitsLegumes extends DonPerissable {
    private static final long serialVersionUID = 1L;

    private EtatProduit etat; // letat actuel du produit (BON ; ABIME ; MOISI)

    // constructeur
    public FruitsLegumes(int id, String description, double quantiteKg, Donateur donateur,
                         LocalDateTime datePreparation, EtatProduit etat) {
        super(id, description, quantiteKg, donateur, datePreparation);
        setEtat(etat);
    }

    // on determine la filiere selon letat des fruits et des legumes
    // BON -> PERSONNES, ABIME -> ANIMAUX, MOISI -> COMPOST

    public Filiere determinerFiliere() {
        switch (etat) {
            case BON:
                return Filiere.PERSONNES;
            case ABIME:
                return Filiere.ANIMAUX;
            case MOISI:
            default:
                return Filiere.COMPOST;
        }
    }
    public EtatProduit getEtat() { // retourne letat actuel
        return etat;
    }

    public void setEtat(EtatProduit etat) { // la modifie
        if (etat == null) {
            throw new IllegalArgumentException("L'état du produit est obligatoire.");
        }
        this.etat = etat;
    }
}
