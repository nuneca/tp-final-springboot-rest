package br.edu.fatec.mototech_api.controller;

import br.edu.fatec.mototech_api.model.OrdemServico;
import br.edu.fatec.mototech_api.repository.OrdemServicoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ordens-servico")
public class OrdemServicoController {

    private final OrdemServicoRepository repo;

    public OrdemServicoController(OrdemServicoRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public OrdemServico criar(@RequestBody OrdemServico os) {
        return repo.save(os);
    }

    @GetMapping
    public List<OrdemServico> listarTodas() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdemServico> buscarPorId(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrdemServico> atualizar(@PathVariable Long id, @RequestBody OrdemServico dados) {
        return repo.findById(id).map(os -> {
            os.setDescricaoProblema(dados.getDescricaoProblema());
            os.setStatus(dados.getStatus());
            os.setVeiculo(dados.getVeiculo());
            os.setPecas(dados.getPecas());
            return ResponseEntity.ok(repo.save(os));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}