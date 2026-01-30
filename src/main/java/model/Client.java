
package model;

/**
 *
 * @author isalm
 */
public class Client {

    private int id;
    private String nom;
    private String categorie;
    private String ville;

    public Client(String nom, String categorie, String ville) {
        this.nom = nom;
        this.categorie = categorie;
        this.ville = ville;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    

    public String getNom() {
        return nom;
    }

    public String getCategorie() {
        return categorie;
    }

    public String getVille() {
        return ville;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    @Override
    public String toString() {
        return nom;
    }

}
