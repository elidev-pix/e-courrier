package esmt.e_courrier.service;
import esmt.e_courrier.entity.*;
import esmt.e_courrier.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class ArchiveService {
 private final DossierArchivesRepository dossiers; private final CourrierRepository courriers; private final CurrentAgentService current;
 public ArchiveService(DossierArchivesRepository d,CourrierRepository c,CurrentAgentService a){dossiers=d;courriers=c;current=a;}
 @Transactional public DossierArchives creer(String titre,String description,String emplacement,Long courrierId){
  Agent user=current.get();if(user.getProfil()!=ProfilAgent.ARCHIVISTE&&!current.isDirection(user))throw new SecurityException("Accès réservé à l’archiviste");
  DossierArchives dossier=dossiers.save(new DossierArchives(titre,description,emplacement));
  if(courrierId!=null){Courrier courrier=courriers.findById(courrierId).orElseThrow(()->new java.util.NoSuchElementException("Courrier introuvable"));dossier.ajouterCourrier(courrier);}
  return dossier;
 }
 @Transactional(readOnly=true) public List<DossierArchives> lister(){return dossiers.findAll();}
}