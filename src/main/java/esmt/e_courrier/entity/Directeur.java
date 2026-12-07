package esmt.e_courrier.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("DIRECTEUR")
public class Directeur extends Agent {
    protected Directeur() {}
    public Directeur(String matricule,String nom,String prenom,String email,String hash,ProfilAgent profil){super(matricule,nom,prenom,email,hash,profil);}
    public Imputation imputer(Courrier courrier, Agent agent, String instructions, LocalDate delai){
        if(courrier==null || agent==null) throw new IllegalArgumentException("Courrier et agent traitant obligatoires");
        return new Imputation(courrier,this,agent,instructions,delai);
    }
    public void restreindreAcces(Courrier courrier){courrier.setConfidentiel(true);}
}