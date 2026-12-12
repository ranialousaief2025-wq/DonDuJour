package model;
import java.time.LocalDateTime;

public class Collecte {
    private int id;
    private LocalDateTime dateReservation;
    private StatutCollecte statut;
    private Beneficiaire beneficiaire; // Association 1..0..* "réserve"
    private Don don;                   // Association 0..*..1 "concerne"

    public Collecte(int id, Beneficiaire beneficiaire, Don don) {
        this.id = id;
        this.dateReservation = LocalDateTime.now();
        this.statut = StatutCollecte.PLANIFIEE; // Statut initial décrit dans le diagramme de séquence
        this.beneficiaire = beneficiaire;
        this.don = don;
    }

    // Quand le bénéficiaire vient récupérer le don
    public void confirmer() {
        this.statut = StatutCollecte.TERMINEE;
        if (this.don != null) {
            this.don.setStatut(StatutDon.COLLECTE);
        }
    }

    // Quand le bénéficiaire annule sa réservation
    public void annuler() {
        this.statut = StatutCollecte.ANNULEE;
        if (this.don != null) {
            this.don.setStatut(StatutDon.DISPONIBLE); // Le don redevient disponible pour d'autres
        }
    }

    // Getters
    public int getId() {
        return id;
    }

    public LocalDateTime getDateReservation() {
        return dateReservation;
    }

    public StatutCollecte getStatut() {
        return statut;
    }

    public Beneficiaire getBeneficiaire() {
        return beneficiaire;
    }

    public Don getDon() {
        return don;
    }
}

