package br.com.unifecaf.sistemaautomotivo.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
@Entity @Table(name="modelos", uniqueConstraints=@UniqueConstraint(columnNames={"nome","marca_id"}))
public class Modelo {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank @Column(nullable=false, length=100) private String nome;
    @NotNull @ManyToOne(fetch=FetchType.EAGER, optional=false) @JoinColumn(name="marca_id", nullable=false) private Marca marca;
    public Modelo() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public Marca getMarca(){return marca;} public void setMarca(Marca marca){this.marca=marca;}
}
