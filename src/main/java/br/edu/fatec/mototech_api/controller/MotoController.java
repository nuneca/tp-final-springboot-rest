package br.edu.fatec.mototech_api.controller;

import br.edu.fatec.mototech_api.model.Moto;
import br.edu.fatec.mototech_api.repository.MotoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/motos")
public class MotoController {

    private final MotoRepository repo;

    public MotoController(MotoRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Moto criar(@RequestBody Moto moto) {
        return repo.save(moto);
    }

    @GetMapping
    public List<Moto> listarTodas() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Moto> buscarPorId(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Moto> atualizar(@PathVariable Long id, @RequestBody Moto dados) {
        return repo.findById(id).map(m -> {
            m.setPlaca(dados.getPlaca());
            m.setModelo(dados.getModelo());
            m.setCilindradas(dados.getCilindradas());
            m.setCliente(dados.getCliente());
            return ResponseEntity.ok(repo.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}