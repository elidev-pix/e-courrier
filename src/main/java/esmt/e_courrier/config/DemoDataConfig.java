package esmt.e_courrier.config;

import esmt.e_courrier.entity.*;
import esmt.e_courrier.repository.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDate;

@Configuration
public class DemoDataConfig {
    @Bean CommandLineRunner demoData(AgentRepository agents,DirectionRepository directions,ServiceRepository services,
        CorrespondantRepository correspondants,CourrierRepository courriers,PasswordEncoder encoder,
        @Value("${app.demo.enabled:true}") boolean enabled,@Value("${app.demo.password:ChangeMe2026!}") String password){
        return args->{
            if(!enabled||agents.count()>0)return;
            Direction direction=directions.save(new Direction("DG","Direction générale"));
            esmt.e_courrier.entity.Service rh=services.save(new esmt.e_courrier.entity.Service("RH","Ressources humaines"));
            rh.setDirection(direction);services.save(rh);
            String hash=encoder.encode(password);
            agents.save(new Agent("BO-001","KABORÉ","Mariam","bureau@ecourrier.local",hash,ProfilAgent.BUREAU_ORDRE));
            Directeur directeur=new Directeur("DIR-001","DIALLO","Fatimata","directeur@ecourrier.local",hash,ProfilAgent.DIRECTEUR);
            directeur.setService(rh);agents.save(directeur);
            agents.save(new SecretaireGeneral("SG-001","OUÉDRAOGO","Issa","sg@ecourrier.local",hash));
            Agent traitant=new Agent("AT-001","COMPAORÉ","Rasmané","traitant@ecourrier.local",hash,ProfilAgent.AGENT_TRAITANT);
            traitant.setService(rh);agents.save(traitant);
            agents.save(new Agent("ARC-001","ZONGO","Salif","archiviste@ecourrier.local",hash,ProfilAgent.ARCHIVISTE));
            PersonnePhysique sender=correspondants.save(new PersonnePhysique("TRAORÉ","Moussa"));
            CourrierArrive sample=new CourrierArrive("CA-"+LocalDate.now().getYear()+"-000001",LocalDate.now(),"Demande de stage","MT/DRH/026",false,LocalDate.now());
            sample.setNumeroRecepisse("REC-DEMO-1187");sample.setExpediteur(sender);sample.setEtat(EtatCourrier.EN_ATTENTE);
            courriers.save(sample);
        };
    }
}