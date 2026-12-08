package esmt.e_courrier.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ORGANISME")
public class Organisme extends Correspondant {
    private String raisonSociale;
    private String sigle;
    protected Organisme() {}
    public Organisme(String raisonSociale,String sigle){this.raisonSociale=raisonSociale;this.sigle=sigle;}
    public String getRaisonSociale(){return raisonSociale;} public void setRaisonSociale(String v){raisonSociale=v;}
    public String getSigle(){return sigle;} public void setSigle(String v){sigle=v;}
    @Override public String getNomAffichage(){return raisonSociale;}
}