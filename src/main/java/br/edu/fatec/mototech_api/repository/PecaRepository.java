package br.edu.fatec.mototech_api.repository;

import br.edu.fatec.mototech_api.model.Peca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PecaRepository extends JpaRepository<Peca, Long> {}