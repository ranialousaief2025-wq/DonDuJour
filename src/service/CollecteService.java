package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class CollecteService {
    private List<Collecte> collectes = new ArrayList<>();
    private int prochainId = 1;

    // 1. Réserver un don (Diagramme de séquence)
    public Collecte reserver(Don don, Beneficiaire benef) throws Exception {
        // Règle BF5 : une seule réservation active à la fois
        for (Collecte c : collectes) {
            if (c.getBeneficiaire().getId() == benef.getId()
                    && c.getStatut() == StatutCollecte.planifiee) {
                throw new Exception("Vous avez déjà une collecte en cours !");
            }
        }

        // Vérifier que le don est disponible
        if (!don.estDisponible()) {
            throw new Exception("Ce don n'est plus disponible.");
        }

        // Vérifier que la filière du don est acceptée par le bénéficiaire
        Filiere filiere = don.determinerFiliere();
        if (!benef.accepte(filiere)) {
            throw new Exception("Votre profil n'accepte pas la filière : " + filiere);
        }

        // Création de la collecte (constructeur à 3 paramètres de Collecte.java)
        Collecte nouvelleCollecte = new Collecte(prochainId++, benef, don);
        collectes.add(nouvelleCollecte);
        don.setStatut(StatutDon.RESERVE);

        // Notification via l'interface Notifiable
        notifierLesDeux(don, benef, "Le don '" + don.getDescription() + "' a été réservé.");

        return nouvelleCollecte;
    }

    // 2. Confirmer la collecte (met déjà à jour Collecte -> TERMINEE et Don -> COLLECTE)
    public void confirmerCollecte(Collecte collecte) {
        collecte.confirmer();
        notifierLesDeux(collecte.getDon(), collecte.getBeneficiaire(),
                "Collecte terminée pour : " + collecte.getDon().getDescription());
    }

    // 3. Annuler la collecte (remet déjà Don -> DISPONIBLE)
    public void annulerCollecte(Collecte collecte) {
        collecte.annuler();
        notifierLesDeux(collecte.getDon(), collecte.getBeneficiaire(),
                "Collecte annulée : le don '" + collecte.getDon().getDescription() + "' est de nouveau disponible.");
    }

    private void notifierLesDeux(Don don, Beneficiaire benef, String message) {
        Notifiable n1 = don.getDonateur();
        Notifiable n2 = benef;
        if (n1 != null) n1.notifier(message);
        if (n2 != null) n2.notifier(message);
    }

    public List<Collecte> getCollectesParBeneficiaire(Beneficiaire benef) {
        List<Collecte> mesCollectes = new ArrayList<>();
        for (Collecte c : collectes) {
            if (c.getBeneficiaire().getId() == benef.getId()) {
                mesCollectes.add(c);
            }
        }
        return mesCollectes;
    }

    public List<Collecte> getToutesLesCollectes() {
        return collectes;
    }
}