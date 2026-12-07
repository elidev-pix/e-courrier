package esmt.e_courrier.service;
import esmt.e_courrier.dto.AgentDto;
import esmt.e_courrier.entity.Agent;
import esmt.e_courrier.repository.AgentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class AgentService {
 private final AgentRepository agents; private final CurrentAgentService current; private final CourrierMapper mapper;
 public AgentService(AgentRepository a,CurrentAgentService c,CourrierMapper m){agents=a;current=c;mapper=m;}
 @Transactional(readOnly=true) public List<AgentDto> lister(){
  Agent user=current.get();if(!current.isDirection(user))throw new SecurityException("Accès réservé à la direction");
  return agents.findAll().stream().map(mapper::toDto).toList();
 }
}