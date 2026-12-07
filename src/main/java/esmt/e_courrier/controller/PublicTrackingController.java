package esmt.e_courrier.controller;
import esmt.e_courrier.dto.CourrierDto;
import esmt.e_courrier.service.CourrierService;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/suivi")
public class PublicTrackingController {
 private final CourrierService service;
 public PublicTrackingController(CourrierService s){service=s;}
 @GetMapping("/{recepisse}") public CourrierDto suivre(@PathVariable String recepisse){return service.suiviPublic(recepisse);}
}