package esmt.e_courrier.service;
import esmt.e_courrier.entity.Agent;
import esmt.e_courrier.repository.AgentRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
@Service
public class CurrentAgentService {
    private final AgentRepository agents;
    public CurrentAgentService(AgentRepository agents){this.agents=agents;}
    public Agent get(){
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        if(auth==null||!auth.isAuthenticated())throw new IllegalStateException("Authentification requise");
        return agents.findByEmailIgnoreCase(auth.getName()).orElseThrow(()->new IllegalStateException("Agent connecté introuvable"));
    }
    public boolean isDirection(Agent agent){return agent.getProfil()==esmt.e_courrier.entity.ProfilAgent.DIRECTEUR||agent.getProfil()==esmt.e_courrier.entity.ProfilAgent.SECRETAIRE_GENERAL;}
}