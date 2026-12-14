package br.com.unifecaf.sistemaautomotivo.service;
import br.com.unifecaf.sistemaautomotivo.exception.*;
import br.com.unifecaf.sistemaautomotivo.model.Marca;
import br.com.unifecaf.sistemaautomotivo.repository.MarcaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class MarcaService {
  private final MarcaRepository repo;
  public MarcaService(MarcaRepository repo){ this.repo=repo; }
  public List<Marca> listar(){ return repo.findAll(); }
  public Marca criar(Marca marca){
    if(repo.existsByNomeIgnoreCase(marca.getNome().trim())) throw new BusinessException("Já existe uma marca com esse nome.");
    marca.setNome(marca.getNome().trim());
    return repo.save(marca);
  }
  public Marca buscar(Long id){ return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Marca não encontrada: "+id)); }
}
