package org.agendador.gerenciadordetarefas.service;

import lombok.AllArgsConstructor;
import org.agendador.gerenciadordetarefas.dto.request.UsuarioRequestDTO;
import org.agendador.gerenciadordetarefas.dto.response.UsuarioResponseDTO;
import org.agendador.gerenciadordetarefas.entity.Status;
import org.agendador.gerenciadordetarefas.entity.Usuario;
import org.agendador.gerenciadordetarefas.exception.EmailJaCadastradoException;
import org.agendador.gerenciadordetarefas.exception.LimiteDeTarefasAtingidoException;
import org.agendador.gerenciadordetarefas.exception.UsuarioNaoEncontradoException;
import org.agendador.gerenciadordetarefas.exception.UsuarioPossuiTarefasAbertasException;
import org.agendador.gerenciadordetarefas.mapper.UsuarioMapper;
import org.agendador.gerenciadordetarefas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    public UsuarioResponseDTO criar(UsuarioRequestDTO usuarioRequestDTO) {

        if (repository.existsByEmail(usuarioRequestDTO.email())) {
            throw new EmailJaCadastradoException("Esse email já está sendo usado !");
        } else {

            Usuario usuario = mapper.toEntity(usuarioRequestDTO);
            if (usuario.getTarefas().size() >= 20) {
                throw new LimiteDeTarefasAtingidoException(
                        "Limite de tarefas atingido");
            }
            Usuario usuarioSalvo = repository.save(usuario);

            return mapper.toResponseDto(usuarioSalvo);
        }

    }

    public void deletar(Long id) {

        Usuario usuario = repository.findById(id)
                .orElseThrow(() ->
                        new UsuarioNaoEncontradoException("Usuário não encontrado"));

        boolean possuiTarefasAbertas = usuario.getTarefas()
                .stream()
                .anyMatch(tarefa ->
                        tarefa.getStatus() != Status.FINALIZADO);

        if (possuiTarefasAbertas) {
            throw new UsuarioPossuiTarefasAbertasException(
                    "Não é possível excluir usuário com tarefas pendentes");
        }

        repository.delete(usuario);
    }

    public UsuarioResponseDTO alterar(Long id, UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado !"));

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
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado !"));

        return mapper.toResponseDto(usuario);


    }
}
