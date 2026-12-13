package model;
import java.time.LocalDate;

//les produits avec une date limite de consommation ( pates , riz ...)
// niveau 2 de l heritage
public class DonSec extends Don{
    private static final long serialVersionUID = 1L;
    private LocalDate dateLimite;  // date limite de consommation de produit

    //constructeur
    public DonSec(int id, String description, double quantiteKg,
                  Donateur donateur, LocalDate dateLimite) {

        //  initialisation des infos herites de la classe mere Don
        super(id, description, quantiteKg, donateur);

        // defintion de la date limite en utilisant le setter
        setDateLimite(dateLimite);
    }

    // Déterminer la filière selon la date limite du produit

    public Filiere determinerFiliere() { // on determine la filiere selon la date limite des produits

        // si la date limite est depassee, le don sera oriente vers le compost
        // sinon, il sera destine aux personnes

        return LocalDate.now().isAfter(dateLimite) ? Filiere.COMPOST : Filiere.PERSONNES;
    }

    public LocalDate getDateLimite() { //retourner la date limite
        return dateLimite;
    }

    public void setDateLimite(LocalDate dateLimite) { // puis modifeir la date limite apres verificiation
        if (dateLimite == null) { // ne doit pas etre nulle
            throw new IllegalArgumentException("La date limite est obligatoire.");
        }
        this.dateLimite = dateLimite;
    }


}
