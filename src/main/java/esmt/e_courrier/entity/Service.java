package esmt.e_courrier.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="services")
public class Service {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=30) private String code;
    @Column(nullable=false, length=180) private String libelle;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="direction_id") private Direction direction;
    @OneToMany(mappedBy="service") private List<Agent> agents = new ArrayList<>();
    protected Service() {}
    public Service(String code,String libelle){this.code=code;this.libelle=libelle;}
    public Long getId(){return id;} public String getCode(){return code;} public void setCode(String v){code=v;}
    public String getLibelle(){return libelle;} public void setLibelle(String v){libelle=v;}
    public Direction getDirection(){return direction;} public void setDirection(Direction v){direction=v;}
    public List<Agent> getAgents(){return agents;}
}