package esmt.e_courrier.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PERSONNE_PHYSIQUE")
public class PersonnePhysique extends Correspondant {
    private String nom;
    private String prenom;
    protected PersonnePhysique() {}
    public PersonnePhysique(String nom,String prenom){this.nom=nom;this.prenom=prenom;}
    public String getNom(){return nom;} public void setNom(String v){nom=v;}
    public String getPrenom(){return prenom;} public void setPrenom(String v){prenom=v;}
    @Override public String getNomAffichage(){return ((prenom==null?"":prenom+" ")+(nom==null?"":nom)).trim();}
}