// OrdemServicoRepository.java
package br.edu.fatec.mototech_api.repository;
import br.edu.fatec.mototech_api.model.OrdemServico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Long> {}