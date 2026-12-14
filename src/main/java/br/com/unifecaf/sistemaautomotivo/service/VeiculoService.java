package br.com.unifecaf.sistemaautomotivo.service;
import br.com.unifecaf.sistemaautomotivo.dto.VeiculoRequest;
import br.com.unifecaf.sistemaautomotivo.exception.*;
import br.com.unifecaf.sistemaautomotivo.model.*;
import br.com.unifecaf.sistemaautomotivo.repository.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;

@Service
public class VeiculoService {
  private final VeiculoRepository veiculos; private final ModeloRepository modelos;
  public VeiculoService(VeiculoRepository v, ModeloRepository m){this.veiculos=v;this.modelos=m;}

  public List<Veiculo> listar(String marca,String modelo,BigDecimal precoMin,BigDecimal precoMax,Integer ano,StatusVeiculo status,TipoVeiculo tipo){
    Specification<Veiculo> s=(root,q,cb)->cb.conjunction();
    if(marca!=null&&!marca.isBlank()) s=s.and((r,q,cb)->cb.like(cb.lower(r.get("modelo").get("marca").get("nome")),"%"+marca.toLowerCase()+"%"));
    if(modelo!=null&&!modelo.isBlank()) s=s.and((r,q,cb)->cb.like(cb.lower(r.get("modelo").get("nome")),"%"+modelo.toLowerCase()+"%"));
    if(precoMin!=null) s=s.and((r,q,cb)->cb.greaterThanOrEqualTo(r.get("preco"),precoMin));
    if(precoMax!=null) s=s.and((r,q,cb)->cb.lessThanOrEqualTo(r.get("preco"),precoMax));
    if(ano!=null) s=s.and((r,q,cb)->cb.equal(r.get("ano"),ano));
    if(status!=null) s=s.and((r,q,cb)->cb.equal(r.get("status"),status));
    if(tipo!=null) s=s.and((r,q,cb)->tipo==TipoVeiculo.CARRO ? cb.equal(r.type(), Carro.class) : cb.equal(r.type(), Moto.class));
    return veiculos.findAll(s);
  }

  public Veiculo buscar(Long id){return veiculos.findById(id).orElseThrow(()->new ResourceNotFoundException("Veículo não encontrado: "+id));}

  public Veiculo salvar(VeiculoRequest req){
    Veiculo v = criarPorTipo(req);
    preencherCampos(v, req);
    return veiculos.save(v);
  }

  public Veiculo atualizar(Long id, VeiculoRequest req){
    Veiculo atual=buscar(id);
    if(atual.getTipo()!=req.getTipo()) throw new BusinessException("O tipo do veículo não pode ser alterado após o cadastro.");
    preencherCampos(atual, req);
    return veiculos.save(atual);
  }

  public void excluir(Long id){veiculos.delete(buscar(id));}

  private Veiculo criarPorTipo(VeiculoRequest req){
    if(req.getTipo()==null) throw new BusinessException("tipo é obrigatório.");
    return req.getTipo()==TipoVeiculo.CARRO ? new Carro() : new Moto();
  }

  private void preencherCampos(Veiculo v, VeiculoRequest req){
    Modelo modelo = modelos.findById(req.getModeloId()).orElseThrow(()->new ResourceNotFoundException("Modelo não encontrado: "+req.getModeloId()));
    v.setModelo(modelo); v.setAno(req.getAno()); v.setCor(req.getCor().trim()); v.setPreco(req.getPreco()); v.setQuilometragem(req.getQuilometragem()); v.setStatus(req.getStatus());
    if(v instanceof Carro carro){
      if(req.getQuantidadePortas()==null || req.getQuantidadePortas()<2 || req.getQuantidadePortas()>5) throw new BusinessException("Carro deve informar quantidadePortas entre 2 e 5.");
      if(req.getTipoCombustivel()==null || req.getTipoCombustivel().isBlank()) throw new BusinessException("Carro deve informar tipoCombustivel.");
      carro.setQuantidadePortas(req.getQuantidadePortas()); carro.setTipoCombustivel(req.getTipoCombustivel().trim());
    } else if(v instanceof Moto moto){
      if(req.getCilindradas()==null || req.getCilindradas()<=0) throw new BusinessException("Moto deve informar cilindradas maior que zero.");
      if(req.getTipoPartida()==null || req.getTipoPartida().isBlank()) throw new BusinessException("Moto deve informar tipoPartida.");
      moto.setCilindradas(req.getCilindradas()); moto.setTipoPartida(req.getTipoPartida().trim());
    }
  }
}
