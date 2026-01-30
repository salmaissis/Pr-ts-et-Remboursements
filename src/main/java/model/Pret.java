/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;

/**
 *
 * @author isalm
 */
public class Pret {

    private int id;
    private Client client;
    private double montant;
    private int taux;
    private Date dateDebut;

    public Pret() {
    }

    public Pret(Client client, double montant, int taux, Date dateDebut) {
        this.client = client;
        this.montant = montant;
        this.taux = taux;
        this.dateDebut = dateDebut;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public double getMontant() {
        return montant;
    }

    public int getTaux() {
        return taux;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public void setTaux(int taux) {
        this.taux = taux;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    @Override
    public String toString() {
        return "Pret du client " + client.getNom();
    }
    
    

}
