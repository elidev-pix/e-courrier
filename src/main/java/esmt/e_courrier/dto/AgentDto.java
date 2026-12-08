package esmt.e_courrier.dto;
import esmt.e_courrier.entity.ProfilAgent;
public record AgentDto(Long id,String matricule,String nom,String prenom,String email,ProfilAgent profil,String service){}