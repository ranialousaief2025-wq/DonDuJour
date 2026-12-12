package model;
import java.util.ArrayList;
import java.util.List;

 public class Donateur extends Utilisateur implements Notifiable {
        private String adresse;
        private List<String> notifications;
        private List<Don> donsPublies; // Représente l'association 1..0..* "publie"

        public Donateur(int id, String nom, String email, String motDePasseHache, String adresse) {
            super(id, nom, email, motDePasseHache);
            this.adresse = adresse;
            this.notifications = new ArrayList<>();
            this.donsPublies = new ArrayList<>();
        }

        public void publier(Don don) {
            if (don != null && !donsPublies.contains(don)) {
                donsPublies.add(don);
                System.out.println("Don publié avec succès par " + this.nom);
            }
        }

        public void modifierDon(Don don) {
            if (donsPublies.contains(don)) {
                System.out.println("Le don #" + don.getId() + " a été modifié.");
            }
        }

        public void retirerDon(Don don) {
            if (donsPublies.contains(don)) {
                don.setStatut(StatutDon.RETIRE);
                System.out.println("Le don #" + don.getId() + " a été retiré du catalogue.");
            }
        }

        @Override
        public void notifier(String message) {
            this.notifications.add(message);
            System.out.println("[Notification Donateur - " + this.nom + "] : " + message);
        }

        @Override
        public String getRole() {
            return "DONATEUR";
        }

        public String getAdresse() {
            return adresse;
        }

        public List<String> getNotifications() {
            return notifications;
        }

        public List<Don> getDonsPublies() {
            return donsPublies;
        }
    }
}
