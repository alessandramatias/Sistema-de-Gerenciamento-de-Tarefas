package org.agendador.gerenciadordetarefas.dto.request;

import jakarta.validation.constraints.NotNull;
import org.agendador.gerenciadordetarefas.entity.Status;

public record AtualizarStatusRequestDTO(
        @NotNull(message = "O staus é obrigatório ")
        Status status
) {
}
