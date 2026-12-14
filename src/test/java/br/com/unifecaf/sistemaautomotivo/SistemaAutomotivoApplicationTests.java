package br.com.unifecaf.sistemaautomotivo;

import br.com.unifecaf.sistemaautomotivo.dto.VeiculoRequest;
import br.com.unifecaf.sistemaautomotivo.model.*;
import br.com.unifecaf.sistemaautomotivo.repository.*;
import br.com.unifecaf.sistemaautomotivo.service.VeiculoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SistemaAutomotivoApplicationTests {
  @Autowired MarcaRepository marcas;
  @Autowired ModeloRepository modelos;
  @Autowired VeiculoService veiculos;

  @Test
  void deveCadastrarCarroEMotoEFiltrarPorTipo() {
    Marca honda = marcas.save(new Marca("Honda"));
    Modelo civic = new Modelo(); civic.setNome("Civic"); civic.setMarca(honda); civic = modelos.save(civic);
    Modelo cb = new Modelo(); cb.setNome("CB 500"); cb.setMarca(honda); cb = modelos.save(cb);

    VeiculoRequest carro = base(TipoVeiculo.CARRO, civic.getId()); carro.setQuantidadePortas(4); carro.setTipoCombustivel("Flex");
    VeiculoRequest moto = base(TipoVeiculo.MOTO, cb.getId()); moto.setCilindradas(500); moto.setTipoPartida("Elétrica");

    Veiculo c = veiculos.salvar(carro); Veiculo m = veiculos.salvar(moto);
    assertThat(c).isInstanceOf(Carro.class);
    assertThat(m).isInstanceOf(Moto.class);
    assertThat(veiculos.listar(null,null,null,null,null,null,TipoVeiculo.CARRO)).hasSize(1);
    assertThat(veiculos.listar(null,null,null,null,null,null,TipoVeiculo.MOTO)).hasSize(1);
  }

  private VeiculoRequest base(TipoVeiculo tipo, Long modeloId){
    VeiculoRequest r=new VeiculoRequest(); r.setTipo(tipo); r.setModeloId(modeloId); r.setAno(2025); r.setCor("Preto"); r.setPreco(new BigDecimal("90000")); r.setQuilometragem(1000); r.setStatus(StatusVeiculo.DISPONIVEL); return r;
  }
}
