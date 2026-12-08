package esmt.e_courrier.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="imputations")
public class Imputation {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private LocalDateTime dateImputation=LocalDateTime.now();
    @Column(nullable=false,length=1000) private String instructions;
    private LocalDate delai;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private EtatImputation etat=EtatImputation.EN_ATTENTE;
    @Column(nullable=false) private boolean accesRestreint;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="courrier_id") private Courrier courrier;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="directeur_id") private Directeur directeur;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="agent_traitant_id") private Agent agentTraitant;
    protected Imputation() {}
    public Imputation(Courrier courrier,Directeur directeur,Agent agent,String instructions,LocalDate delai){
        this.courrier=courrier;this.directeur=directeur;this.agentTraitant=agent;this.instructions=instructions;this.delai=delai;
    }
    public Long getId(){return id;} public LocalDateTime getDateImputation(){return dateImputation;}
    public String getInstructions(){return instructions;} public void setInstructions(String v){instructions=v;}
    public LocalDate getDelai(){return delai;} public void setDelai(LocalDate v){delai=v;}
    public EtatImputation getEtat(){return etat;} public void setEtat(EtatImputation v){etat=v;}
    public boolean isAccesRestreint(){return accesRestreint;} public void setAccesRestreint(boolean v){accesRestreint=v;}
    public Courrier getCourrier(){return courrier;} public void setCourrier(Courrier v){courrier=v;}
    public Directeur getDirecteur(){return directeur;} public Agent getAgentTraitant(){return agentTraitant;}
}