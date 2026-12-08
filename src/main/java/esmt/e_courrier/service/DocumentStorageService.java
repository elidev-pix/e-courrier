package esmt.e_courrier.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

@Service
public class DocumentStorageService {
    private static final long MAX_SIZE=10L*1024*1024;
    private static final Set<String> TYPES=Set.of("application/pdf","image/jpeg","image/png");
    private final Path root;
    public DocumentStorageService(@Value("${app.storage.location:./uploads}") String location) throws IOException {
        this.root=Paths.get(location).toAbsolutePath().normalize();Files.createDirectories(root);
    }
    public StoredDocument store(MultipartFile file) throws IOException {
        if(file==null||file.isEmpty())throw new IllegalArgumentException("Le fichier est vide");
        if(file.getSize()>MAX_SIZE)throw new IllegalArgumentException("Un document ne peut pas dépasser 10 Mo");
        String type=file.getContentType()==null?"":file.getContentType().toLowerCase(Locale.ROOT);
        if(!TYPES.contains(type))throw new IllegalArgumentException("Format refusé : seuls PDF, JPG et PNG sont acceptés");
        String original=Paths.get(file.getOriginalFilename()==null?"document":file.getOriginalFilename()).getFileName().toString();
        String stored=UUID.randomUUID().toString();
        Path destination=root.resolve(stored).normalize();
        if(!destination.startsWith(root))throw new IllegalArgumentException("Nom de fichier invalide");
        Files.copy(file.getInputStream(),destination,StandardCopyOption.REPLACE_EXISTING);
        return new StoredDocument(original,stored,destination.toString(),type,file.getSize());
    }
    public Path resolve(String storedName){
        Path path=root.resolve(storedName).normalize();
        if(!path.startsWith(root))throw new IllegalArgumentException("Chemin de document invalide");
        return path;
    }
    public void delete(String storedName){try{Files.deleteIfExists(resolve(storedName));}catch(IOException ignored){}}
    public record StoredDocument(String originalName,String storedName,String path,String mimeType,long size){}
}