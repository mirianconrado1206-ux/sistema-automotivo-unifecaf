package br.com.unifecaf.sistemaautomotivo.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@DiscriminatorValue("CARRO")
public class Carro extends Veiculo {
    @NotNull @Min(2) @Max(5)
    @Column(name="quantidade_portas")
    private Integer quantidadePortas;

    @NotBlank
    @Column(name="tipo_combustivel", length=30)
    private String tipoCombustivel;

    public Carro() {}
    @Override public TipoVeiculo getTipo(){ return TipoVeiculo.CARRO; }
    @Override public String descricaoResumida(){ return super.descricaoResumida() + " - " + quantidadePortas + " portas"; }
    public Integer getQuantidadePortas(){return quantidadePortas;} public void setQuantidadePortas(Integer v){this.quantidadePortas=v;}
    public String getTipoCombustivel(){return tipoCombustivel;} public void setTipoCombustivel(String v){this.tipoCombustivel=v;}
}
