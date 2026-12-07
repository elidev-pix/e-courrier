package esmt.e_courrier.repository;
import esmt.e_courrier.entity.PieceJointe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;
public interface PieceJointeRepository extends JpaRepository<PieceJointe,Long>{
 @Query("select p from PieceJointe p join fetch p.courrier where p.id=:id")
 Optional<PieceJointe> findWithCourrierById(@Param("id") Long id);
}