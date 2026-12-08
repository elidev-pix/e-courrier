package esmt.e_courrier.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("SECRETAIRE_GENERAL")
public class SecretaireGeneral extends Directeur {
    protected SecretaireGeneral() {}
    public SecretaireGeneral(String matricule,String nom,String prenom,String email,String hash){super(matricule,nom,prenom,email,hash,ProfilAgent.SECRETAIRE_GENERAL);}
}