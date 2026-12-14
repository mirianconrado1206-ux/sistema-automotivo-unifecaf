package br.com.unifecaf.sistemaautomotivo.repository;
import br.com.unifecaf.sistemaautomotivo.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
public interface VeiculoRepository extends JpaRepository<Veiculo,Long>, JpaSpecificationExecutor<Veiculo> {}
