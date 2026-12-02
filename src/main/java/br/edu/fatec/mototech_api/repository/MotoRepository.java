// MotoRepository.java
package br.edu.fatec.mototech_api.repository;
import br.edu.fatec.mototech_api.model.Moto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MotoRepository extends JpaRepository<Moto, Long> {}