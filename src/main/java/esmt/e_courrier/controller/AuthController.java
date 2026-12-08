package esmt.e_courrier.controller;

import esmt.e_courrier.dto.*;
import esmt.e_courrier.entity.Agent;
import esmt.e_courrier.service.CourrierMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager; private final SecurityContextRepository contextRepository; private final CourrierMapper mapper;
    public AuthController(AuthenticationManager a,SecurityContextRepository c,CourrierMapper m){authenticationManager=a;contextRepository=c;mapper=m;}
    @PostMapping("/login") public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req,HttpServletRequest request,HttpServletResponse response){
        Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(),req.password()));
        request.getSession(true);request.changeSessionId();
        SecurityContext context=SecurityContextHolder.createEmptyContext();context.setAuthentication(authentication);SecurityContextHolder.setContext(context);
        contextRepository.saveContext(context,request,response);
        return ResponseEntity.ok(new LoginResponse(mapper.toDto((Agent)authentication.getPrincipal()),"Connexion réussie"));
    }
    @GetMapping("/csrf") public ResponseEntity<Void> csrf(CsrfToken token){token.getToken();return ResponseEntity.noContent().build();}
    @GetMapping("/me") public LoginResponse me(Authentication auth){
        if(auth==null||!(auth.getPrincipal() instanceof Agent agent))throw new org.springframework.security.access.AccessDeniedException("Authentification requise");
        return new LoginResponse(mapper.toDto(agent),"Session active");
    }
    @PostMapping("/logout") public ResponseEntity<Void> logout(Authentication auth,HttpServletRequest request,HttpServletResponse response){
        new SecurityContextLogoutHandler().logout(request,response,auth);return ResponseEntity.noContent().build();
    }
}