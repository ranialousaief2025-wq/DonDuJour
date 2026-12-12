package model;
import java.util.ArrayList;
import java.util.List;

public class Beneficiaire extends Utilisateur implements Notifiable{
    private TypeBeneficiaire type;
    private List<String> notifications;

    public Beneficiaire(int id, String nom, String email, String motDePasseHache, TypeBeneficiaire type) {
        super(id, nom, email, motDePasseHache);
        this.type = type;
        this.notifications = new ArrayList<>();
    }

    // Règle métier : chaque type de bénéficiaire n'accepte que la filière qui lui correspond
    public boolean accepte(Filiere f) {
        if (f == null) return false;

        switch (this.type) {
            case ASSOCIATION:
                return f == Filiere.PERSONNES;
            case ELEVEUR:
                return f == Filiere.ANIMAUX;
            case COMPOSTEUR:
                return f == Filiere.COMPOST;
            default:
                return false;
        }
    }

    @Override
    public void notifier(String message) {
        this.notifications.add(message);
        System.out.println("[Notification Bénéficiaire - " + this.nom + "] : " + message);
    }

    @Override
    public String getRole() {
        return "BENEFICIAIRE";
    }

    public TypeBeneficiaire getType() {
        return type;
    }

    public List<String> getNotifications() {
        return notifications;
    }
}


