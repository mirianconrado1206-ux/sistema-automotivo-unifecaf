package br.com.unifecaf.sistemaautomotivo.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@DiscriminatorValue("MOTO")
public class Moto extends Veiculo {
    @NotNull @Positive
    @Column(name="cilindradas")
    private Integer cilindradas;

    @NotBlank
    @Column(name="tipo_partida", length=30)
    private String tipoPartida;

    public Moto() {}
    @Override public TipoVeiculo getTipo(){ return TipoVeiculo.MOTO; }
    @Override public String descricaoResumida(){ return super.descricaoResumida() + " - " + cilindradas + " cc"; }
    public Integer getCilindradas(){return cilindradas;} public void setCilindradas(Integer v){this.cilindradas=v;}
    public String getTipoPartida(){return tipoPartida;} public void setTipoPartida(String v){this.tipoPartida=v;}
}
