package br.com.unifecaf.sistemaautomotivo.service;
import br.com.unifecaf.sistemaautomotivo.exception.*;
import br.com.unifecaf.sistemaautomotivo.model.*;
import br.com.unifecaf.sistemaautomotivo.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ModeloService {
  private final ModeloRepository repo; private final MarcaRepository marcas;
  public ModeloService(ModeloRepository repo, MarcaRepository marcas){ this.repo=repo; this.marcas=marcas; }
  public List<Modelo> listar(Long marcaId){ return marcaId==null ? repo.findAll() : repo.findByMarcaId(marcaId); }
  public Modelo criar(Modelo modelo){
    if(modelo.getMarca()==null || modelo.getMarca().getId()==null) throw new BusinessException("marca.id é obrigatório.");
    Marca marca = marcas.findById(modelo.getMarca().getId()).orElseThrow(() -> new ResourceNotFoundException("Marca não encontrada."));
    String nome=modelo.getNome().trim();
    if(repo.existsByNomeIgnoreCaseAndMarcaId(nome, marca.getId())) throw new BusinessException("Esse modelo já está cadastrado para a marca informada.");
    modelo.setNome(nome); modelo.setMarca(marca); return repo.save(modelo);
  }
}
