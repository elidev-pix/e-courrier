package esmt.e_courrier.repository;
import esmt.e_courrier.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface ServiceRepository extends JpaRepository<Service,Long>{
 Optional<Service> findByCodeIgnoreCase(String code);
}