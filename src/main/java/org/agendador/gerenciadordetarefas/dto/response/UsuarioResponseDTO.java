package org.agendador.gerenciadordetarefas.dto.response;

import org.agendador.gerenciadordetarefas.entity.Tarefa;

import java.util.List;

public record UsuarioResponseDTO(
        Long id,

        String nome,

        String email,

        String telefone ,

        List<TarefaResponseDTO> tarefas



) {
}
