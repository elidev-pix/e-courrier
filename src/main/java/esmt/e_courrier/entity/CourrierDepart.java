package esmt.e_courrier.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="courriers_departs")
public class CourrierDepart extends Courrier {
    @Column(nullable=false) private LocalDate dateEnvoi;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="courrier_origine_id") private CourrierArrive courrierOrigine;
    protected CourrierDepart() {}
    public CourrierDepart(String numeroOrdre,LocalDate dateEnregistrement,String objet,String reference,LocalDate dateEnvoi){
        super(numeroOrdre,dateEnregistrement,objet,reference,false);this.dateEnvoi=dateEnvoi;
    }
    public LocalDate getDateEnvoi(){return dateEnvoi;} public void setDateEnvoi(LocalDate v){dateEnvoi=v;}
    public CourrierArrive getCourrierOrigine(){return courrierOrigine;} public void setCourrierOrigine(CourrierArrive v){courrierOrigine=v;}
}