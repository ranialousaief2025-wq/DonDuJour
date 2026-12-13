package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class DonService {
    // La liste de tous les dons publiés dans la ville
    private List<Don> dons = new ArrayList<>();

    // 1. Publier un don (Besoin BF2)
    public void publierDon(Donateur donateur, Don don) {
        donateur.publier(don); // Appelle la méthode du diagramme de classes
        dons.add(don);
    }

    // 2. Retirer un don (Besoin BF2) : interdit si quelqu'un l'a déjà réservé
    public void retirerDon(Donateur donateur, Don don) throws Exception {
        if (don.getStatut() != StatutDon.DISPONIBLE) {
            throw new Exception("Impossible de retirer un don déjà réservé ou collecté.");
        }
        donateur.retirerDon(don);
        don.setStatut(StatutDon.RETIRE);
    }

    // 3. Afficher le catalogue compatible avec le bénéficiaire connecté (Besoin BF4)
    public List<Don> getDonsCompatibles(Beneficiaire beneficiaire) {
        List<Don> resultat = new ArrayList<>();

        for (Don don : dons) {
            if (don.estDisponible()) {
                // POLYMORPHISME : chaque type de don calcule sa propre filière
                Filiere filiereDuDon = don.determinerFiliere();

                // On vérifie si le bénéficiaire accepte cette filière (ex: Association -> PERSONNES)
                if (beneficiaire.accepte(filiereDuDon)) {
                    resultat.add(don);
                }
            }
        }
        return resultat;
    }

    // 4. Récupérer uniquement les dons d'un donateur précis (pour l'écran "Mes dons")
    public List<Don> getDonsParDonateur(Donateur donateur) {
        List<Don> mesDons = new ArrayList<>();
        for (Don don : dons) {
            if (don.getDonateur().getId() == donateur.getId()) {
                mesDons.add(don);
            }
        }
        return mesDons;
    }

    public List<Don> getTousLesDons() {
        return dons;
    }
}