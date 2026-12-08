package esmt.e_courrier.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="dossiers_archives")
public class DossierArchives {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=160) private String titre;
    @Column(length=1000) private String description;
    @Column(length=255) private String emplacement;
    @Column(nullable=false) private LocalDate dateCreation=LocalDate.now();
    @OneToMany(mappedBy="dossierArchives") private List<Courrier> courriers=new ArrayList<>();
    protected DossierArchives() {}
    public DossierArchives(String titre,String description,String emplacement){this.titre=titre;this.description=description;this.emplacement=emplacement;}
    public Long getId(){return id;} public String getTitre(){return titre;} public void setTitre(String v){titre=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getEmplacement(){return emplacement;} public void setEmplacement(String v){emplacement=v;}
    public LocalDate getDateCreation(){return dateCreation;} public List<Courrier> getCourriers(){return courriers;}
    public void ajouterCourrier(Courrier courrier){courriers.add(courrier);courrier.setDossierArchives(this);courrier.changerEtat(EtatCourrier.ARCHIVE);}
}