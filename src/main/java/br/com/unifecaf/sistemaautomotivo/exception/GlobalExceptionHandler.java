package br.com.unifecaf.sistemaautomotivo.exception;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import java.time.LocalDateTime;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException ex){ return build(HttpStatus.NOT_FOUND, ex.getMessage()); }
  @ExceptionHandler(BusinessException.class)
  public ResponseEntity<Map<String,Object>> business(BusinessException ex){ return build(HttpStatus.BAD_REQUEST, ex.getMessage()); }
  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<Map<String,Object>> integrity(DataIntegrityViolationException ex){ return build(HttpStatus.CONFLICT, "Registro duplicado ou relacionado a dados inválidos."); }
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex){
    Map<String,String> fields=new LinkedHashMap<>();
    ex.getBindingResult().getFieldErrors().forEach(e->fields.put(e.getField(),e.getDefaultMessage()));
    Map<String,Object> body=new LinkedHashMap<>(); body.put("timestamp", LocalDateTime.now()); body.put("status",400); body.put("erro","Dados inválidos"); body.put("campos",fields);
    return ResponseEntity.badRequest().body(body);
  }
  @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
  public ResponseEntity<Map<String,Object>> format(Exception ex){ return build(HttpStatus.BAD_REQUEST, "Algum campo foi enviado em formato inválido."); }
  @ExceptionHandler(NoResourceFoundException.class)
  public ResponseEntity<Map<String,Object>> noResource(NoResourceFoundException ex){ return build(HttpStatus.NOT_FOUND, "Endereço não encontrado."); }
  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String,Object>> generic(Exception ex){ return build(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno inesperado."); }
  private ResponseEntity<Map<String,Object>> build(HttpStatus s,String msg){ Map<String,Object>b=new LinkedHashMap<>(); b.put("timestamp",LocalDateTime.now());b.put("status",s.value());b.put("erro",msg);return ResponseEntity.status(s).body(b);}
}
