package org.agendador.gerenciadordetarefas.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.agendador.gerenciadordetarefas.dto.request.AtualizarStatusRequestDTO;
import org.agendador.gerenciadordetarefas.dto.request.TarefaRequestDTO;
import org.agendador.gerenciadordetarefas.dto.response.TarefaResponseDTO;
import org.agendador.gerenciadordetarefas.entity.Status;
import org.agendador.gerenciadordetarefas.service.TarefaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(name = "/tarefas")
@AllArgsConstructor
public class TarefaController {
    private final TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<TarefaResponseDTO> criar(@Valid @RequestBody TarefaRequestDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(tarefaService.criar(dto));

    }

    @GetMapping
    public ResponseEntity<List<TarefaResponseDTO>> listarTodas() {
        return ResponseEntity.ok(tarefaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tarefaService.buscarPorId(id));

    }

    @PutMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> alterar(@PathVariable Long id, @Valid @RequestBody TarefaRequestDTO dto) {
        return ResponseEntity.ok(tarefaService.alterar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        tarefaService.deletar(id);

        return ResponseEntity.noContent().build();

    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TarefaResponseDTO> atualizarStatus(@PathVariable Long id, @RequestBody AtualizarStatusRequestDTO dto) {
        return ResponseEntity.ok(tarefaService.atualizarStatus(id, dto.status()));
    }


}
