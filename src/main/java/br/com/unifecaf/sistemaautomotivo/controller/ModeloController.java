package br.com.unifecaf.sistemaautomotivo.controller;
import br.com.unifecaf.sistemaautomotivo.model.Modelo;
import br.com.unifecaf.sistemaautomotivo.service.ModeloService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
@RestController @RequestMapping("/api/modelos") @CrossOrigin(origins="*")
public class ModeloController {
  private final ModeloService service; public ModeloController(ModeloService s){service=s;}
  @GetMapping public List<Modelo> listar(@RequestParam(required=false) Long marcaId){return service.listar(marcaId);}
  @PostMapping public ResponseEntity<Modelo> criar(@Valid @RequestBody Modelo m){Modelo salvo=service.criar(m);return ResponseEntity.created(URI.create("/api/modelos/"+salvo.getId())).body(salvo);}
}
