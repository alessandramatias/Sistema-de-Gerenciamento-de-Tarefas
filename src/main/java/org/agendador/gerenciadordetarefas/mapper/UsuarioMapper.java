package org.agendador.gerenciadordetarefas.mapper;

import org.agendador.gerenciadordetarefas.dto.request.UsuarioRequestDTO;
import org.agendador.gerenciadordetarefas.dto.response.UsuarioResponseDTO;
import org.agendador.gerenciadordetarefas.entity.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "tarefas", ignore = true)
    UsuarioResponseDTO toResponseDto(Usuario usuario);

    Usuario toEntity(UsuarioRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "tarefas", ignore = true)
    void updateUsuarioFromDto(
            UsuarioRequestDTO dto,
            @MappingTarget Usuario usuario);

    List<UsuarioResponseDTO> toDtoList(List<Usuario> usuarios);
}

