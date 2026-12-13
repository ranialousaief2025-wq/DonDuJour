package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

//cest une classe mere abstraite pour tout types de dons
// on a implemente serializable pour pouvoir sauvegarder les dons dans un fichier DAtaStore
public abstract class Don implements Valorisable,Serializable {
    private static final long serialVersionUID = 1L; // id utilise pour la serialisation

    // infos des dons
    private int id;
    private String description;
    private double quantiteKg;
    private LocalDateTime datePublication;
    private StatutDon statut;
    private Donateur donateur;

    // constructeur
    protected Don(int id, String description, double quantiteKg, Donateur donateur) {

        // description non vide
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("La description ne peut pas être vide.");
        }
        // quantite doit etre positive
        if (quantiteKg <= 0) {
            throw new IllegalArgumentException("La quantité en kg doit être strictement positive.");
        }
        // chaque don doit etre associe a un donateur
        if (donateur == null) {
            throw new IllegalArgumentException("Un don doit être associé à un donateur.");
        }

        // initialisation

        this.id = id;
        this.description = description.trim();
        this.quantiteKg = quantiteKg;
        // auto enregistrement de la date et heure de publication du don
        this.datePublication = LocalDateTime.now();
        this.statut = StatutDon.DISPONIBLE;
        this.donateur = donateur;
    }


    @Override
    public abstract Filiere determinerFiliere();

    // on verife si le don est encore disponible
    public boolean estDisponible() {
        return this.statut == StatutDon.DISPONIBLE;
    }


    // les getters et setters


    public int getId() {
        return id;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("La description ne peut pas être vide.");
        }
        this.description = description;
    }

    public LocalDateTime getDatePublication() {
        return datePublication;
    }

    public double getQuantiteKg() {
        return quantiteKg;
    }

    public void setQuantiteKg(double quantiteKg) {
        if (quantiteKg <= 0) {
            throw new IllegalArgumentException("La quantité en kg doit être strictement positive.");
        }
        this.quantiteKg = quantiteKg;
    }

    public StatutDon getStatut() {
        return statut;
    }

    public void setStatut(StatutDon statut) {
        if (statut == null) {
            throw new IllegalArgumentException("Le statut ne peut pas être nul.");
        }
        this.statut = statut;
    }

    public Donateur getDonateur() {
        return donateur;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                " #" + id + " : " + description
                + " (" + quantiteKg + " kg) - "
                + statut + " -> " + determinerFiliere();
    }

}

