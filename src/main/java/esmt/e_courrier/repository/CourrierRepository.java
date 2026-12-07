package esmt.e_courrier.repository;
import esmt.e_courrier.entity.Courrier;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface CourrierRepository extends JpaRepository<Courrier,Long>{
 Optional<Courrier> findByNumeroRecepisse(String numeroRecepisse);
 Optional<Courrier> findByNumeroOrdre(String numeroOrdre);
 List<Courrier> findAllByOrderByDateEnregistrementDescIdDesc();
}