package esmt.e_courrier.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="pieces_jointes")
public class PieceJointe {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String nomFichier;
    @Column(nullable=false,unique=true) private String nomStockage;
    @Column(nullable=false) private String cheminStockage;
    @Column(nullable=false,length=120) private String typeMime;
    @Column(nullable=false) private long taille;
    @Column(nullable=false) private LocalDateTime dateAjout=LocalDateTime.now();
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="courrier_id") private Courrier courrier;
    protected PieceJointe() {}
    public PieceJointe(String nomFichier,String nomStockage,String cheminStockage,String typeMime,long taille){
        this.nomFichier=nomFichier;this.nomStockage=nomStockage;this.cheminStockage=cheminStockage;this.typeMime=typeMime;this.taille=taille;
    }
    public Long getId(){return id;} public String getNomFichier(){return nomFichier;} public String getNomStockage(){return nomStockage;}
    public String getCheminStockage(){return cheminStockage;} public String getTypeMime(){return typeMime;} public long getTaille(){return taille;}
    public LocalDateTime getDateAjout(){return dateAjout;} public Courrier getCourrier(){return courrier;} public void setCourrier(Courrier v){courrier=v;}
}