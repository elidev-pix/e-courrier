package esmt.e_courrier.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="courriers")
@Inheritance(strategy=InheritanceType.JOINED)
public abstract class Courrier {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,unique=true,length=40) private String numeroOrdre;
    @Column(unique=true,length=40) private String numeroRecepisse;
    @Column(nullable=false) private LocalDate dateEnregistrement;
    @Column(nullable=false,length=255) private String objet;
    @Column(length=100) private String reference;
    @Column(nullable=false) private boolean confidentiel;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private EtatCourrier etat=EtatCourrier.ENREGISTRE;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="expediteur_id") private Correspondant expediteur;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="destinataire_id") private Correspondant destinataire;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="dossier_archives_id") private DossierArchives dossierArchives;
    @OneToMany(mappedBy="courrier",cascade=CascadeType.ALL,orphanRemoval=true) private List<PieceJointe> piecesJointes=new ArrayList<>();
    @OneToMany(mappedBy="courrier",cascade=CascadeType.ALL) @OrderBy("dateImputation ASC") private List<Imputation> imputations=new ArrayList<>();
    @Column(nullable=false) private LocalDateTime creeLe=LocalDateTime.now();
    protected Courrier() {}
    protected Courrier(String numeroOrdre,LocalDate dateEnregistrement,String objet,String reference,boolean confidentiel){
        this.numeroOrdre=numeroOrdre;this.dateEnregistrement=dateEnregistrement;this.objet=objet;this.reference=reference;this.confidentiel=confidentiel;
    }
    public void changerEtat(EtatCourrier nouvelEtat){if(nouvelEtat==null)throw new IllegalArgumentException("État obligatoire");this.etat=nouvelEtat;}
    public void ajouterPieceJointe(PieceJointe piece){piecesJointes.add(piece);piece.setCourrier(this);}
    public void ajouterImputation(Imputation imputation){imputations.add(imputation);imputation.setCourrier(this);}
    public Long getId(){return id;} public String getNumeroOrdre(){return numeroOrdre;} public void setNumeroOrdre(String v){numeroOrdre=v;}
    public String getNumeroRecepisse(){return numeroRecepisse;} public void setNumeroRecepisse(String v){numeroRecepisse=v;}
    public LocalDate getDateEnregistrement(){return dateEnregistrement;} public void setDateEnregistrement(LocalDate v){dateEnregistrement=v;}
    public String getObjet(){return objet;} public void setObjet(String v){objet=v;} public String getReference(){return reference;} public void setReference(String v){reference=v;}
    public boolean isConfidentiel(){return confidentiel;} public void setConfidentiel(boolean v){confidentiel=v;}
    public EtatCourrier getEtat(){return etat;} public void setEtat(EtatCourrier v){etat=v;}
    public Correspondant getExpediteur(){return expediteur;} public void setExpediteur(Correspondant v){expediteur=v;}
    public Correspondant getDestinataire(){return destinataire;} public void setDestinataire(Correspondant v){destinataire=v;}
    public DossierArchives getDossierArchives(){return dossierArchives;} public void setDossierArchives(DossierArchives v){dossierArchives=v;}
    public List<PieceJointe> getPiecesJointes(){return piecesJointes;} public List<Imputation> getImputations(){return imputations;}
    public LocalDateTime getCreeLe(){return creeLe;}
}