package tn.essat.smartlib.entity;

import jakarta.persistence.*;

@Entity
public class Livre {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String isbn;
    @Column(nullable = false)
    private String titre;
    @Column(nullable = false)
    private String auteur;
    private String categorie;
    private int nbExemplaires;

    public Livre() {}
    public Livre(String isbn, String titre, String auteur, String categorie, int nbExemplaires) {
        this.isbn = isbn; this.titre = titre; this.auteur = auteur;
        this.categorie = categorie; this.nbExemplaires = nbExemplaires;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getAuteur() { return auteur; }
    public void setAuteur(String auteur) { this.auteur = auteur; }
    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
    public int getNbExemplaires() { return nbExemplaires; }
    public void setNbExemplaires(int nbExemplaires) { this.nbExemplaires = nbExemplaires; }
}
