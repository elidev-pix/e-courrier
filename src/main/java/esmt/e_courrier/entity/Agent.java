package esmt.e_courrier.entity;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name="agents")
@Inheritance(strategy=InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="type_agent")
public class Agent implements UserDetails {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=40) private String matricule;
    @Column(nullable=false, length=100) private String nom;
    @Column(nullable=false, length=100) private String prenom;
    @Column(nullable=false, unique=true, length=180) private String email;
    @Column(length=30) private String telephone;
    @Column(name="mot_de_passe", nullable=false) private String passwordHash;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=30) private ProfilAgent profil;
    @Column(nullable=false) private boolean actif=true;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="service_id") private Service service;

    protected Agent() {}
    public Agent(String matricule,String nom,String prenom,String email,String passwordHash,ProfilAgent profil){
        this.matricule=matricule;this.nom=nom;this.prenom=prenom;this.email=email;this.passwordHash=passwordHash;this.profil=profil;
    }
    public Long getId(){return id;} public String getMatricule(){return matricule;} public void setMatricule(String v){matricule=v;}
    public String getNom(){return nom;} public void setNom(String v){nom=v;} public String getPrenom(){return prenom;} public void setPrenom(String v){prenom=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getTelephone(){return telephone;} public void setTelephone(String v){telephone=v;}
    public ProfilAgent getProfil(){return profil;} public void setProfil(ProfilAgent v){profil=v;} public boolean isActif(){return actif;} public void setActif(boolean v){actif=v;}
    public Service getService(){return service;} public void setService(Service v){service=v;}
    public String getNomComplet(){return prenom+" "+nom;}
    @Override public String getUsername(){return email;} @Override public String getPassword(){return passwordHash;}
    public void setPasswordHash(String v){passwordHash=v;}
    @Override public Collection<? extends GrantedAuthority> getAuthorities(){return List.of(new SimpleGrantedAuthority("ROLE_"+profil.name()));}
    @Override public boolean isAccountNonExpired(){return true;} @Override public boolean isAccountNonLocked(){return actif;}
    @Override public boolean isCredentialsNonExpired(){return true;} @Override public boolean isEnabled(){return actif;}
}