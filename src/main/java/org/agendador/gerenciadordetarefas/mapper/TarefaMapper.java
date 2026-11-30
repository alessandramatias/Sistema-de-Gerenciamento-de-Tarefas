package org.agendador.gerenciadordetarefas.mapper;

import org.agendador.gerenciadordetarefas.dto.request.TarefaRequestDTO;
import org.agendador.gerenciadordetarefas.dto.request.UsuarioRequestDTO;
import org.agendador.gerenciadordetarefas.dto.response.TarefaResponseDTO;
import org.agendador.gerenciadordetarefas.entity.Tarefa;
import org.agendador.gerenciadordetarefas.entity.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TarefaMapper {
    TarefaResponseDTO toDto(Tarefa tarefa);

    Tarefa toEntity(TarefaRequestDTO dto);

    @Mapping(target = "id", ignore = true)

    void updateTarefaFromDto(
            TarefaRequestDTO dto,
            @MappingTarget Tarefa tarefa);
}
