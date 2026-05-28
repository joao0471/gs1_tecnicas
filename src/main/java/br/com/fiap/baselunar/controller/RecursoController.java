package br.com.fiap.baselunar.controller;

import br.com.fiap.baselunar.model.Recurso;
import br.com.fiap.baselunar.service.RecursoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recursos")
@CrossOrigin(origins = "*")
public class RecursoController {

    private final RecursoService service;

    public RecursoController(RecursoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Recurso>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recurso> buscarPorId(@PathVariable Long id) {
        Recurso recurso = service.buscarPorId(id);
        if (recurso != null) {
            return ResponseEntity.ok(recurso);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Recurso> criar(@RequestBody Recurso recurso) {
        return ResponseEntity.ok(service.salvar(recurso));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recurso> atualizar(@PathVariable Long id, @RequestBody Recurso recursoAtualizado) {
        Recurso recursoExistente = service.buscarPorId(id);
        if (recursoExistente != null) {
            recursoExistente.setNome(recursoAtualizado.getNome());
            recursoExistente.setTipo(recursoAtualizado.getTipo());
            recursoExistente.setNivelAtual(recursoAtualizado.getNivelAtual());
            recursoExistente.setCapacidadeMaxima(recursoAtualizado.getCapacidadeMaxima());
            return ResponseEntity.ok(service.salvar(recursoExistente));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        Recurso recursoExistente = service.buscarPorId(id);
        if (recursoExistente != null) {
            service.deletar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}