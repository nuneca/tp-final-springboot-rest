// ClienteRepository.java
package br.edu.fatec.mototech_api.repository;
import br.edu.fatec.mototech_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}