package edu.ifam.dad2025.aula.app.spring.demografia.repository;

import edu.ifam.dad2025.aula.app.spring.demografia.model.Cidade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CidadeRepository extends JpaRepository<Cidade,Long> {
}
