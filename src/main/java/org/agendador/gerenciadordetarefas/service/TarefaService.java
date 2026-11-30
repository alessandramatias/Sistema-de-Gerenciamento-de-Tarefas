package org.agendador.gerenciadordetarefas.service;

import lombok.AllArgsConstructor;
import org.agendador.gerenciadordetarefas.dto.request.TarefaRequestDTO;
import org.agendador.gerenciadordetarefas.dto.response.TarefaResponseDTO;
import org.agendador.gerenciadordetarefas.entity.Status;
import org.agendador.gerenciadordetarefas.entity.Tarefa;
import org.agendador.gerenciadordetarefas.entity.Usuario;
import org.agendador.gerenciadordetarefas.mapper.TarefaMapper;
import org.agendador.gerenciadordetarefas.repository.TarefaRepository;
import org.agendador.gerenciadordetarefas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final UsuarioRepository usuarioRepository;
    private final TarefaMapper tarefaMapper;


    public TarefaResponseDTO criar(TarefaRequestDTO tarefaRequestDTO) {
        Usuario usuario = usuarioRepository.findById(tarefaRequestDTO.usuarioId())
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));
        Tarefa tarefa = tarefaMapper.toEntity(tarefaRequestDTO);
        tarefa.setUsuario(usuario);
        tarefa.setStatus(Status.PENDENTE);
        Tarefa tarefaSalva = tarefaRepository.save(tarefa);

        return tarefaMapper.toDto(tarefaSalva);
    }

    public TarefaResponseDTO buscarPorId(Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada !"));
        return tarefaMapper.toDto(tarefa);
    }

    public List<TarefaResponseDTO> listarTodas() {
        return tarefaRepository.findAll()
                .stream().map(tarefaMapper::toDto)
                .toList();
    }

    public TarefaResponseDTO alterar(Long id, TarefaRequestDTO tarefaRequestDTO) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada !  "));
        Usuario usuario = usuarioRepository.findById(tarefaRequestDTO.usuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado !  "));

        tarefaMapper.updateTarefaFromDto(tarefaRequestDTO, tarefa);
        Tarefa tarefaAtualizada = tarefaRepository.save(tarefa);

        return tarefaMapper.toDto(tarefaAtualizada);


    }

    public void deletar(Long id) {
        if (!tarefaRepository.existsById(id)) {
            throw new RuntimeException("Tarefa não encontrada !");
        } else {
            tarefaRepository.deleteById(id);
        }


    }
    public TarefaResponseDTO atualizarStatus(
            Long id,
            Status status) {

        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Tarefa não encontrada"));
        if (tarefa.getStatus() == Status.FINALIZADO) {
            throw new RuntimeException(
                    "Uma tarefa concluída não pode ser alterada");
        }


        tarefa.setStatus(status);

        return tarefaMapper.toDto(
                tarefaRepository.save(tarefa)
        );
    }

}
