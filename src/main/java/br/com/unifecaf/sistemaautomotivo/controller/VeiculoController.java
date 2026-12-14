package br.com.unifecaf.sistemaautomotivo.controller;
import br.com.unifecaf.sistemaautomotivo.dto.VeiculoRequest;
import br.com.unifecaf.sistemaautomotivo.model.*;
import br.com.unifecaf.sistemaautomotivo.service.VeiculoService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.net.URI;
import java.util.List;
@RestController @RequestMapping("/api/veiculos") @CrossOrigin(origins="*")
public class VeiculoController {
  private final VeiculoService service; public VeiculoController(VeiculoService s){service=s;}
  @GetMapping public List<Veiculo> listar(
      @RequestParam(required=false) String marca,
      @RequestParam(required=false) String modelo,
      @RequestParam(required=false) BigDecimal precoMin,
      @RequestParam(required=false) BigDecimal precoMax,
      @RequestParam(required=false) Integer ano,
      @RequestParam(required=false) StatusVeiculo status,
      @RequestParam(required=false) TipoVeiculo tipo){
    return service.listar(marca,modelo,precoMin,precoMax,ano,status,tipo);
  }
  @GetMapping("/{id}") public Veiculo buscar(@PathVariable Long id){return service.buscar(id);}
  @PostMapping public ResponseEntity<Veiculo> criar(@Valid @RequestBody VeiculoRequest req){Veiculo salvo=service.salvar(req);return ResponseEntity.created(URI.create("/api/veiculos/"+salvo.getId())).body(salvo);}
  @PutMapping("/{id}") public Veiculo atualizar(@PathVariable Long id,@Valid @RequestBody VeiculoRequest req){return service.atualizar(id,req);}
  @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){service.excluir(id);return ResponseEntity.noContent().build();}
}
