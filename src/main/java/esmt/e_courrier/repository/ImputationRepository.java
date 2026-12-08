package esmt.e_courrier.repository;
import esmt.e_courrier.entity.Imputation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ImputationRepository extends JpaRepository<Imputation,Long>{
 List<Imputation> findByAgentTraitantIdOrderByDateImputationDesc(Long agentId);
}