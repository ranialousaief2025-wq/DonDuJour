package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class AuthService {
    // La liste de tous les utilisateurs inscrits dans l'application
    private List<Utilisateur> utilisateurs = new ArrayList<>();

    // Garde en mémoire l'utilisateur qui est actuellement connecté
    private Utilisateur utilisateurConnecte = null;

    // 1. Inscription : ajoute un nouvel utilisateur s'il n'existe pas déjà
    public void inscrire(Utilisateur nouveau) throws Exception {
        for (Utilisateur u : utilisateurs) {
            if (u.getEmail().equalsIgnoreCase(nouveau.getEmail())) {
                throw new Exception("Cet email est déjà utilisé !");
            }
        }
        utilisateurs.add(nouveau);
    }

    // 2. Connexion : cherche l'email, vérifie si le compte est actif et teste le mot de passe
    public Utilisateur connecter(String email, String motDePasse) throws Exception {
        for (Utilisateur u : utilisateurs) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                if (!u.isActif()) {
                    throw new Exception("Compte désactivé par l'administrateur.");
                }
                if (u.verifierMotDePasse(motDePasse)) {
                    utilisateurConnecte = u; // On sauvegarde qui est connecté
                    return u;
                }
            }
        }
        throw new Exception("Email ou mot de passe incorrect.");
    }

    // 3. Déconnexion
    public void deconnecter() {
        utilisateurConnecte = null;
    }

    // 4. Gestion des comptes par l'administrateur
    public void changerStatutCompte(Administrateur admin, Utilisateur cible, boolean actif) {
        if (admin != null && cible != null) {
            if (actif) {
                admin.activerCompte(cible);
            } else {
                admin.desactiverCompte(cible);
            }
        }
    }

    // Getters utiles pour les écrans JavaFX et la sauvegarde
    public Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }

    public List<Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }
}