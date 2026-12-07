package esmt.e_courrier.controller;

import esmt.e_courrier.entity.PieceJointe;
import esmt.e_courrier.repository.PieceJointeRepository;
import esmt.e_courrier.service.CourrierService;
import esmt.e_courrier.service.DocumentStorageService;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/pieces-jointes")
public class DocumentController {
    private final PieceJointeRepository pieces; private final DocumentStorageService storage; private final CourrierService courriers;
    public DocumentController(PieceJointeRepository p,DocumentStorageService s,CourrierService c){pieces=p;storage=s;courriers=c;}
    @GetMapping("/{id}")
    public ResponseEntity<Resource> telecharger(@PathVariable Long id){
        PieceJointe piece=pieces.findWithCourrierById(id).orElseThrow(()->new NoSuchElementException("Document introuvable"));
        courriers.detail(piece.getCourrier().getId());
        Path path=storage.resolve(piece.getNomStockage());
        if(!Files.exists(path))throw new NoSuchElementException("Fichier documentaire indisponible");
        Resource resource=new FileSystemResource(path);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(piece.getTypeMime()))
            .header(HttpHeaders.CONTENT_DISPOSITION,ContentDisposition.attachment().filename(piece.getNomFichier()).build().toString())
            .body(resource);
    }
}