package esmt.e_courrier.controller;
import esmt.e_courrier.dto.DossierArchivesDto;
import esmt.e_courrier.service.ArchiveService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/archives")
public class ArchiveController {
 private final ArchiveService service;
 public ArchiveController(ArchiveService s){service=s;}
 @GetMapping public List<DossierArchivesDto> lister(){return service.lister();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public DossierArchivesDto creer(@RequestBody ArchiveRequest request){return service.creer(request.titre(),request.description(),request.emplacement(),request.courrierId());}
 public record ArchiveRequest(String titre,String description,String emplacement,Long courrierId){}
}