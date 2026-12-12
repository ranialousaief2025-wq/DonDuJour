package model;

public abstract class Utilisateur {
        protected int id;
        protected String nom;
        protected String email;
        protected String motDePasseHache;
        protected boolean actif; // Utile pour l'administrateur (activer/désactiver)

    public Utilisateur(int id, String nom, String email, String motDePasseHache) {

        this.id = id;
        this.nom = nom;
        this.email = email;
        this.motDePasseHache = motDePasseHache;
        this.actif =true;
    }
    public boolean verifierMotDePasse(String mdp) {
        return this.motDePasseHache != null && this.motDePasseHache.equals(mdp);
    }
    // Méthode abstraite : chaque classe fille définira son propre rôle
    public abstract String getRole();
// les getters utilies
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActif() {
        return actif;
    }
    public void setActif(boolean actif) {
        this.actif = actif;
    }
}
