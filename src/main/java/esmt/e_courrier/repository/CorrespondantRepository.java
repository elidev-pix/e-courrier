package esmt.e_courrier.repository;
import esmt.e_courrier.entity.Correspondant;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CorrespondantRepository extends JpaRepository<Correspondant,Long>{}