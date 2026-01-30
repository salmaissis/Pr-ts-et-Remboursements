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
public class Remboursement {

    private int id;
    private Pret pret;
    private Date date;
    private double montant;

    public Remboursement() {
    }

    public Remboursement(Pret pret, Date date, double montant, int comp) {
        this.pret = pret;
        this.date = date;
        this.montant = montant;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Pret getPret() {
        return pret;
    }

    public Date getDate() {
        return date;
    }

    public double getMontant() {
        return montant;
    }

    public void setPret(Pret pret) {
        this.pret = pret;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    @Override
    public String toString() {
        return "Remboursement{" + "pret=" + pret.getId() + ", date=" + date + ", montant=" + montant + '}';
    }

}
