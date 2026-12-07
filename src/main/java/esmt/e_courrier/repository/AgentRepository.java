package esmt.e_courrier.repository;
import esmt.e_courrier.entity.Agent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface AgentRepository extends JpaRepository<Agent,Long>{
 Optional<Agent> findByEmailIgnoreCase(String email);
 Optional<Agent> findByMatricule(String matricule);
}