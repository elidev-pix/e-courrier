package esmt.e_courrier.service;
import esmt.e_courrier.entity.Agent;
import esmt.e_courrier.repository.AgentRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
@Service
public class AgentUserDetailsService implements UserDetailsService {
    private final AgentRepository agents;
    public AgentUserDetailsService(AgentRepository agents){this.agents=agents;}
    @Override public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        return agents.findByEmailIgnoreCase(email).orElseThrow(()->new UsernameNotFoundException("Compte introuvable"));
    }
}