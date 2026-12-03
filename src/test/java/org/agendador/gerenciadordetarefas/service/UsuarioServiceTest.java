package org.agendador.gerenciadordetarefas.service;

import org.agendador.gerenciadordetarefas.dto.request.UsuarioRequestDTO;
import org.agendador.gerenciadordetarefas.dto.response.TarefaResponseDTO;
import org.agendador.gerenciadordetarefas.dto.response.UsuarioResponseDTO;
import org.agendador.gerenciadordetarefas.entity.Status;
import org.agendador.gerenciadordetarefas.entity.Tarefa;
import org.agendador.gerenciadordetarefas.entity.Usuario;
import org.agendador.gerenciadordetarefas.mapper.UsuarioMapper;
import org.agendador.gerenciadordetarefas.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @InjectMocks
    UsuarioService usuarioService;

    @Mock
    UsuarioRepository usuarioRepository;

    @Mock
    UsuarioMapper usuarioMapper;

    @Test
    void deveCriarUsuarioComSucesso() {

        UsuarioRequestDTO request = new UsuarioRequestDTO("João", "joao@gmail.com", "48997685740");
        List<Tarefa> tarefas = new ArrayList<>();
        Tarefa tarefa = new Tarefa();
        tarefa.setId(12L);
        tarefas.add(tarefa);
        List<TarefaResponseDTO> listaTarefa = new ArrayList<>();
        TarefaResponseDTO tarefaResponseDTO = new TarefaResponseDTO(12L, "estudar", "estudar Junit", Status.PENDENTE, 1L);
        listaTarefa.add(tarefaResponseDTO);


        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("João");
        usuario.setEmail("joao@email.com");
        usuario.setTarefas(tarefas);

        UsuarioResponseDTO response =
                new UsuarioResponseDTO(
                        1L,
                        "João",
                        "joao@email.com",
                        "48997685740",
                        listaTarefa


                );

        when(usuarioMapper.toEntity(request))
                .thenReturn(usuario);

        when(usuarioRepository.save(usuario))
                .thenReturn(usuario);

        when(usuarioMapper.toResponseDto(usuario))
                .thenReturn(response);

        UsuarioResponseDTO resultado =
                usuarioService.criar(request);

        assertNotNull(resultado);
        assertEquals(1L, resultado.id());
        assertEquals("João", resultado.nome());

        verify(usuarioMapper).toEntity(request);
        verify(usuarioRepository).save(usuario);
        verify(usuarioMapper).toResponseDto(usuario);
    }

@Test
void deveLancarEmailJaCadastradoExceptionQuandoForCriarUsuarioComEmailJaCadastrado(){

}

@Test
void deletar() {
}

@Test
void alterar() {
}

@Test
void listarPorId() {
}
}