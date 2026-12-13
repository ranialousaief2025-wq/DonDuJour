package service;

import model.*;
import java.util.List;

public class StatService {

    // 1. Calcule le total de kilos sauvés pour UNE filière donnée (PERSONNES, ANIMAUX ou COMPOST)
    public double getKgCollectesParFiliere(List<Don> dons, Filiere filiereRecherchee) {
        double totalKg = 0;

        for (Don don : dons) {
            // On ne compte que les dons qui ont vraiment été collectés
            if (don.getStatut() == StatutDon.COLLECTE && don.determinerFiliere() == filiereRecherchee) {
                totalKg += don.getQuantiteKg();
            }
        }
        return totalKg;
    }

    // 2. Calcule le total général de kilos sauvés toutes filières confondues
    public double getTotalKgSauves(List<Don> dons) {
        double total = 0;
        for (Don don : dons) {
            if (don.getStatut() == StatutDon.COLLECTE) {
                total += don.getQuantiteKg();
            }
        }
        return total;
    }

    // 3. Compte combien de dons sont dans un état précis (ex: combien de dons DISPONIBLE)
    public int compterDonsParStatut(List<Don> dons, StatutDon statut) {
        int compteur = 0;
        for (Don don : dons) {
            if (don.getStatut() == statut) {
                compteur++;
            }
        }
        return compteur;
    }
}