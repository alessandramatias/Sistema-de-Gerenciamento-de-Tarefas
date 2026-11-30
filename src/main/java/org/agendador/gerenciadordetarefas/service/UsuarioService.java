package org.agendador.gerenciadordetarefas.service;

import lombok.AllArgsConstructor;
import org.agendador.gerenciadordetarefas.dto.request.UsuarioRequestDTO;
import org.agendador.gerenciadordetarefas.dto.response.UsuarioResponseDTO;
import org.agendador.gerenciadordetarefas.entity.Usuario;
import org.agendador.gerenciadordetarefas.mapper.UsuarioMapper;
import org.agendador.gerenciadordetarefas.repository.UsuarioRepository;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    public UsuarioResponseDTO criar(UsuarioRequestDTO usuarioRequestDTO) {
        if (repository.existsByEmail(usuarioRequestDTO.email())) {
            throw new RuntimeException("Esse email já está sendo usado !");
        } else {

            Usuario usuario = mapper.toEntity(usuarioRequestDTO);
            Usuario usuarioSalvo = repository.save(usuario);

            return mapper.toResponseDto(usuarioSalvo);
        }

    }

    public void deletar(Long id,UsuarioRequestDTO usuario) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Usuário não encontrado !");
        } else {
            repository.deleteById(id);
        }
    }

    public UsuarioResponseDTO alterar(Long id, UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado !"));

        mapper.updateUsuarioFromDto(usuarioRequestDTO, usuario);
        Usuario usuarioAtualizado = repository.save(usuario);

        return mapper.toResponseDto(usuarioAtualizado);

    }

    public List<UsuarioResponseDTO> listarUsuarios() {
        List<Usuario> usuarios = repository.findAll();

        return mapper.toDtoList(usuarios);
    }

    public UsuarioResponseDTO listarPorId(Long id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado !"));

        return mapper.toResponseDto(usuario);


    }
}
