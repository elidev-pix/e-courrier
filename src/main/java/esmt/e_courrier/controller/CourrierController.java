package esmt.e_courrier.controller;

import esmt.e_courrier.dto.*;
import esmt.e_courrier.service.CourrierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/courriers")
public class CourrierController {
    private final CourrierService service;
    public CourrierController(CourrierService service){this.service=service;}
    @GetMapping public List<CourrierDto> lister(){return service.lister();}
    @GetMapping("/{id}") public CourrierDto detail(@PathVariable Long id){return service.detail(id);}
    @PostMapping(consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public CourrierDto creer(@Valid @RequestPart("courrier") CourrierCreateRequest request,
                             @RequestPart(value="files",required=false) List<MultipartFile> files) throws IOException {
        return service.creer(request,files);
    }
    @PostMapping("/{id}/imputations") public CourrierDto imputer(@PathVariable Long id,@Valid @RequestBody ImputationRequest request){return service.imputer(id,request);}
    @PatchMapping("/{id}/etat") public CourrierDto changerEtat(@PathVariable Long id,@Valid @RequestBody EtatRequest request){return service.changerEtat(id,request);}
}