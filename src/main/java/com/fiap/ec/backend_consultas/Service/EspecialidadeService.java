package com.fiap.ec.backend_consultas.Service;

import com.fiap.ec.backend_consultas.Model.Especialidade;
import com.fiap.ec.backend_consultas.Repository.EspecialidadeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EspecialidadeService {
    private final EspecialidadeRepository repository;
    public EspecialidadeService(EspecialidadeRepository repository) {
        this.repository = repository;
    }
    public Especialidade salvar(Especialidade especialidade) {
        return repository.save(especialidade);
    }
    public List<Especialidade> listar() {
        return repository.findAll();
    }
}