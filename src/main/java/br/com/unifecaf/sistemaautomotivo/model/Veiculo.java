package br.com.unifecaf.sistemaautomotivo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name="veiculos")
@Inheritance(strategy=InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="tipo", discriminatorType=DiscriminatorType.STRING)
public abstract class Veiculo {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch=FetchType.EAGER, optional=false)
    @JoinColumn(name="modelo_id", nullable=false)
    private Modelo modelo;

    @Min(1900) @Max(2100)
    @Column(nullable=false)
    private Integer ano;

    @NotBlank
    @Column(nullable=false, length=40)
    private String cor;

    @NotNull @DecimalMin(value="0.0", inclusive=false)
    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal preco;

    @NotNull @PositiveOrZero
    @Column(nullable=false)
    private Integer quilometragem;

    @NotNull @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20)
    private StatusVeiculo status;

    protected Veiculo() {}

    public abstract TipoVeiculo getTipo();

    public String descricaoResumida() {
        return getTipo() + " - " + modelo.getMarca().getNome() + " " + modelo.getNome() + " (" + ano + ")";
    }

    public Long getId(){return id;}
    public Modelo getModelo(){return modelo;} public void setModelo(Modelo modelo){this.modelo=modelo;}
    public Integer getAno(){return ano;} public void setAno(Integer ano){this.ano=ano;}
    public String getCor(){return cor;} public void setCor(String cor){this.cor=cor;}
    public BigDecimal getPreco(){return preco;} public void setPreco(BigDecimal preco){this.preco=preco;}
    public Integer getQuilometragem(){return quilometragem;} public void setQuilometragem(Integer q){this.quilometragem=q;}
    public StatusVeiculo getStatus(){return status;} public void setStatus(StatusVeiculo status){this.status=status;}
}
