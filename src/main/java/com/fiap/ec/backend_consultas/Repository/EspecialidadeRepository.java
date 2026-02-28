package com.fiap.ec.backend_consultas.Repository;

import com.fiap.ec.backend_consultas.Model.Especialidade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspecialidadeRepository extends JpaRepository<Especialidade, Long> {
}