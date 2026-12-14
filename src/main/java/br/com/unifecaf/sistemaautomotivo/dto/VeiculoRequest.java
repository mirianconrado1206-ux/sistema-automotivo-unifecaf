package br.com.unifecaf.sistemaautomotivo.dto;
import br.com.unifecaf.sistemaautomotivo.model.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class VeiculoRequest {
  @NotNull private TipoVeiculo tipo;
  @NotNull private Long modeloId;
  @NotNull @Min(1900) @Max(2100) private Integer ano;
  @NotBlank private String cor;
  @NotNull @DecimalMin(value="0.0", inclusive=false) private BigDecimal preco;
  @NotNull @PositiveOrZero private Integer quilometragem;
  @NotNull private StatusVeiculo status;
  private Integer quantidadePortas;
  private String tipoCombustivel;
  private Integer cilindradas;
  private String tipoPartida;

  public TipoVeiculo getTipo(){return tipo;} public void setTipo(TipoVeiculo v){tipo=v;}
  public Long getModeloId(){return modeloId;} public void setModeloId(Long v){modeloId=v;}
  public Integer getAno(){return ano;} public void setAno(Integer v){ano=v;}
  public String getCor(){return cor;} public void setCor(String v){cor=v;}
  public BigDecimal getPreco(){return preco;} public void setPreco(BigDecimal v){preco=v;}
  public Integer getQuilometragem(){return quilometragem;} public void setQuilometragem(Integer v){quilometragem=v;}
  public StatusVeiculo getStatus(){return status;} public void setStatus(StatusVeiculo v){status=v;}
  public Integer getQuantidadePortas(){return quantidadePortas;} public void setQuantidadePortas(Integer v){quantidadePortas=v;}
  public String getTipoCombustivel(){return tipoCombustivel;} public void setTipoCombustivel(String v){tipoCombustivel=v;}
  public Integer getCilindradas(){return cilindradas;} public void setCilindradas(Integer v){cilindradas=v;}
  public String getTipoPartida(){return tipoPartida;} public void setTipoPartida(String v){tipoPartida=v;}
}
