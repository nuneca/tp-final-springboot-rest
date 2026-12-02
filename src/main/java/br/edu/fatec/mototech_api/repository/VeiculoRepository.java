// VeiculoRepository.java
package br.edu.fatec.mototech_api.repository;
import br.edu.fatec.mototech_api.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {}