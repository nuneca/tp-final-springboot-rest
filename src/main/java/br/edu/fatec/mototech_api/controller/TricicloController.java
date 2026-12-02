package br.edu.fatec.mototech_api.controller;

import br.edu.fatec.mototech_api.model.Triciclo;
import br.edu.fatec.mototech_api.repository.TricicloRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/triciclos")
public class TricicloController {

    private final TricicloRepository repo;

    public TricicloController(TricicloRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Triciclo criar(@RequestBody Triciclo triciclo) {
        return repo.save(triciclo);
    }

    @GetMapping
    public List<Triciclo> listarTodos() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Triciclo> buscarPorId(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Triciclo> atualizar(@PathVariable Long id, @RequestBody Triciclo dados) {
        return repo.findById(id).map(t -> {
            t.setPlaca(dados.getPlaca());
            t.setModelo(dados.getModelo());
            t.setPossuiBauCarga(dados.getPossuiBauCarga());
            t.setCliente(dados.getCliente());
            return ResponseEntity.ok(repo.save(t));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}