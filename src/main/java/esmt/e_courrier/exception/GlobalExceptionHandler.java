package esmt.e_courrier.exception;

import esmt.e_courrier.dto.ApiError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import java.time.Instant;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NoSuchElementException.class) ResponseEntity<ApiError> notFound(Exception e,HttpServletRequest r){return error(HttpStatus.NOT_FOUND,e.getMessage(),r);}
    @ExceptionHandler({SecurityException.class,AccessDeniedException.class}) ResponseEntity<ApiError> forbidden(Exception e,HttpServletRequest r){return error(HttpStatus.FORBIDDEN,e.getMessage(),r);}
    @ExceptionHandler(IllegalArgumentException.class) ResponseEntity<ApiError> badRequest(Exception e,HttpServletRequest r){return error(HttpStatus.BAD_REQUEST,e.getMessage(),r);}
    @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<ApiError> validation(MethodArgumentNotValidException e,HttpServletRequest r){
        String message=e.getBindingResult().getFieldErrors().stream().map(f->f.getField()+": "+f.getDefaultMessage()).collect(Collectors.joining("; "));
        return error(HttpStatus.BAD_REQUEST,message,r);
    }
    @ExceptionHandler(MaxUploadSizeExceededException.class) ResponseEntity<ApiError> tooLarge(Exception e,HttpServletRequest r){return error(HttpStatus.PAYLOAD_TOO_LARGE,"Fichier trop volumineux (maximum 10 Mo par document)",r);}
    @ExceptionHandler(Exception.class) ResponseEntity<ApiError> unexpected(Exception e,HttpServletRequest r){return error(HttpStatus.INTERNAL_SERVER_ERROR,"Une erreur interne est survenue",r);}
    private ResponseEntity<ApiError> error(HttpStatus s,String m,HttpServletRequest r){return ResponseEntity.status(s).body(new ApiError(Instant.now(),s.value(),s.getReasonPhrase(),m,r.getRequestURI()));}
}