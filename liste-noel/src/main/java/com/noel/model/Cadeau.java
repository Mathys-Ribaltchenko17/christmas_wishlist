package com.noel.model;

public class Cadeau {
    private int id;
    private String nom;
    private String description;
    private String lien;
    private double prix;
    private boolean reserve;

    public Cadeau(int id, String nom, String description, String lien, double prix) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.lien = lien;
        this.prix = prix;
        this.reserve = false;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public String getLien() {
        return lien;
    }

    public double getPrix() {
        return prix;
    }

    public boolean isReserve() {
        return reserve;
    }

    public void setReserve(boolean reserve) {
        this.reserve = reserve;
    }
}