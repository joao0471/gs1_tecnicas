package br.com.fiap.baselunar.service;

import br.com.fiap.baselunar.model.Recurso;
import br.com.fiap.baselunar.repository.RecursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecursoService {

    private final RecursoRepository repository;

    public RecursoService(RecursoRepository repository) {
        this.repository = repository;
    }

    public List<Recurso> listarTodos() {
        return repository.findAll();
    }

    public Recurso buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Recurso salvar(Recurso recurso) {
        if (recurso.getCapacidadeMaxima() != null && recurso.getNivelAtual() != null) {
            double porcentagem = (recurso.getNivelAtual() / recurso.getCapacidadeMaxima()) * 100;
            recurso.setStatusCritico(porcentagem <= 20.0);
        } else {
            recurso.setStatusCritico(false);
        }
        return repository.save(recurso);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}