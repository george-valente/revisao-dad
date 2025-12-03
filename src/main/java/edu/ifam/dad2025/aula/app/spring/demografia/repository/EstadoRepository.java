package edu.ifam.dad2025.aula.app.spring.demografia.repository;

import edu.ifam.dad2025.aula.app.spring.demografia.model.Estado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstadoRepository extends JpaRepository<Estado,Long> {
}
