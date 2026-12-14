package br.com.unifecaf.sistemaautomotivo.controller;
import br.com.unifecaf.sistemaautomotivo.model.Marca;
import br.com.unifecaf.sistemaautomotivo.service.MarcaService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
@RestController @RequestMapping("/api/marcas") @CrossOrigin(origins="*")
public class MarcaController {
  private final MarcaService service; public MarcaController(MarcaService s){service=s;}
  @GetMapping public List<Marca> listar(){return service.listar();}
  @PostMapping public ResponseEntity<Marca> criar(@Valid @RequestBody Marca m){Marca salvo=service.criar(m);return ResponseEntity.created(URI.create("/api/marcas/"+salvo.getId())).body(salvo);}
}
