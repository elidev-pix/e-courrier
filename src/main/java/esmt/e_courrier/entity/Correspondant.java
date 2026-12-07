package esmt.e_courrier.entity;

import jakarta.persistence.*;

@Entity
@Table(name="correspondants")
@Inheritance(strategy=InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="type_correspondant")
public abstract class Correspondant {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(length=180) private String email;
    @Column(length=30) private String telephone;
    @Column(length=255) private String adresse;
    protected Correspondant() {}
    public Long getId(){return id;} public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getTelephone(){return telephone;} public void setTelephone(String v){telephone=v;}
    public String getAdresse(){return adresse;} public void setAdresse(String v){adresse=v;}
    public abstract String getNomAffichage();
}