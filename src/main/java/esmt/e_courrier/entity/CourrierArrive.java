package esmt.e_courrier.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="courriers_arrives")
public class CourrierArrive extends Courrier {
    @Column(nullable=false) private LocalDate dateReception;
    protected CourrierArrive() {}
    public CourrierArrive(String numeroOrdre,LocalDate dateEnregistrement,String objet,String reference,boolean confidentiel,LocalDate dateReception){
        super(numeroOrdre,dateEnregistrement,objet,reference,confidentiel);this.dateReception=dateReception;
    }
    public LocalDate getDateReception(){return dateReception;} public void setDateReception(LocalDate v){dateReception=v;}
}