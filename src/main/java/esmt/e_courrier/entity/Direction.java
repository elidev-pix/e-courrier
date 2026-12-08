package esmt.e_courrier.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="directions")
public class Direction {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=120) private String sigle;
    @Column(nullable=false, length=180) private String libelle;
    @OneToMany(mappedBy="direction", cascade=CascadeType.ALL, orphanRemoval=true)
    private List<Service> services = new ArrayList<>();
    protected Direction() {}
    public Direction(String sigle, String libelle) { this.sigle=sigle; this.libelle=libelle; }
    public Long getId(){return id;} public String getSigle(){return sigle;} public void setSigle(String v){sigle=v;}
    public String getLibelle(){return libelle;} public void setLibelle(String v){libelle=v;}
    public List<Service> getServices(){return services;}
    public void ajouterService(Service service){services.add(service);service.setDirection(this);}
}