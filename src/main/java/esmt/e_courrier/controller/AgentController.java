package esmt.e_courrier.controller;
import esmt.e_courrier.dto.AgentDto;
import esmt.e_courrier.service.AgentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/agents")
public class AgentController {
 private final AgentService service;
 public AgentController(AgentService s){service=s;}
 @GetMapping public List<AgentDto> lister(){return service.lister();}
}