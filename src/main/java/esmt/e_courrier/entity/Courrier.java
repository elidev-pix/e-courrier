package esmt.e_courrier.entity;

import java.util.Date;

public abstract class Courrier {
    private String numeroOrdre;
    private Date dateEnregistrement;
    private String objet;
    private String reference;
    private Boolean confidentiel;
    private String EtatCourrier;

    private void enregistrer(){
    }
    private void changerEtat(){
    }
    private void ajouterPieceJointe(){
    }
}
