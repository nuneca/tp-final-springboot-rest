// TricicloRepository.java
package br.edu.fatec.mototech_api.repository;
import br.edu.fatec.mototech_api.model.Triciclo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TricicloRepository extends JpaRepository<Triciclo, Long> {}