package model;

public class Administrateur extends Utilisateur {
    public Administrateur(int id, String nom, String email, String motDePasseHache) {
        super(id, nom, email, motDePasseHache);
    }

    public void activerCompte(Utilisateur u) {
        if (u != null) {
            u.setActif(true);
            System.out.println("Compte de " + u.getNom() + " activé.");
        }
    }

    public void desactiverCompte(Utilisateur u) {
        if (u != null) {
            u.setActif(false);
            System.out.println("Compte de " + u.getNom() + " désactivé.");
        }
    }

    @Override
    public String getRole() {
        return "ADMINISTRATEUR";
    }
}

