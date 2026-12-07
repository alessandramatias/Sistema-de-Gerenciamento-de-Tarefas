package org.agendador.gerenciadordetarefas.service;

import org.agendador.gerenciadordetarefas.dto.request.UsuarioRequestDTO;
import org.agendador.gerenciadordetarefas.dto.response.TarefaResponseDTO;
import org.agendador.gerenciadordetarefas.dto.response.UsuarioResponseDTO;
import org.agendador.gerenciadordetarefas.entity.Status;
import org.agendador.gerenciadordetarefas.entity.Tarefa;
import org.agendador.gerenciadordetarefas.entity.Usuario;
import org.agendador.gerenciadordetarefas.exception.EmailJaCadastradoException;
import org.agendador.gerenciadordetarefas.exception.TarefaNaoEncontradaException;
import org.agendador.gerenciadordetarefas.exception.UsuarioNaoEncontradoException;
import org.agendador.gerenciadordetarefas.exception.UsuarioPossuiTarefasAbertasException;
import org.agendador.gerenciadordetarefas.mapper.UsuarioMapper;
import org.agendador.gerenciadordetarefas.repository.UsuarioRepository;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @InjectMocks
    UsuarioService usuarioService;

    @Mock
    UsuarioRepository usuarioRepository;

    @Mock
    private UsuarioMapper mapper;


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

        when(mapper.toEntity(request))
                .thenReturn(usuario);

        when(usuarioRepository.save(usuario))
                .thenReturn(usuario);

        when(mapper.toResponseDto(usuario))
                .thenReturn(response);

        UsuarioResponseDTO resultado =
                usuarioService.criar(request);

        assertNotNull(resultado);
        assertEquals(1L, resultado.id());
        assertEquals("João", resultado.nome());

        verify(mapper).toEntity(request);
        verify(usuarioRepository).save(usuario);
        verify(mapper).toResponseDto(usuario);
    }

    @Test
    void deveLancarEmailJaCadastradoExceptionQuandoForCriarUsuarioComEmailJaCadastrado() {

        UsuarioRequestDTO request = new UsuarioRequestDTO(
                "Ana",
                "ana@email.com",
                "48996032476");

        when(usuarioRepository.existsByEmail("ana@email.com"))
                .thenReturn(true);

        assertThrows(
                EmailJaCadastradoException.class,
                () -> usuarioService.criar(request)
        );

        verify(usuarioRepository)
                .existsByEmail("ana@email.com");

        verify(usuarioRepository, never())
                .save(any());

        verify(mapper, never())
                .toEntity(any());

    }

    @Test
    void deveDeletarUsuarioComSucesso() {
        Usuario usuario = new Usuario();
        usuario.setId(23L);


        when(usuarioRepository.findById(23L))
                .thenReturn(Optional.of(usuario));

        usuarioService.deletar(23L);

        verify(usuarioRepository).delete(usuario);


    }

    @Test
    void deveLancarUsuarioPossuiTarefasAbertasExceptionQuandoForDeletarUsuarioComTarefasPendentes() {
        List<Tarefa> tarefas = new ArrayList<>();
        Tarefa tarefa = new Tarefa();
        tarefa.setId(20L);
        tarefa.setStatus(Status.PENDENTE);
        tarefas.add(tarefa);

        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setTarefas(tarefas);

        when(usuarioRepository.findById(1L))
                .thenReturn(Optional.of(usuario));

        assertThrows(
                UsuarioPossuiTarefasAbertasException.class,
                () -> usuarioService.deletar(1L));


    }

    @Test
    void deveLancarUsuarioNaoEncontradoExceptionAoTentarExcluirUsuarioInexistente() {
        when(usuarioRepository.findById(10L))
                .thenReturn(Optional.empty());
        assertThrows(
                UsuarioNaoEncontradoException.class,
                () -> usuarioService.deletar(10L));
    }


    @Test
    void deveAlterarUsuarioComSucesso() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Ana");
        UsuarioRequestDTO usuarioRequestDTO = new UsuarioRequestDTO(
                "Alessandra",
                "alessandrambonifacio@gmail.com",
                "48995864583");
        UsuarioResponseDTO responseDTO = new UsuarioResponseDTO(
                1L,
                "Alessandra",
                "alessandrambonifacio@gmail.com",
                "48995864583",
                Collections.emptyList());

        when(usuarioRepository.findById(1L))
                .thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(Usuario.class)))
                .thenReturn(usuario);
        when(mapper.toResponseDto(any(Usuario.class)))
                .thenReturn(responseDTO);

        UsuarioResponseDTO resultado =
                usuarioService.alterar(1L, usuarioRequestDTO);


        assertEquals(1L, resultado.id());
        assertEquals("Alessandra", resultado.nome());

        verify(usuarioRepository).findById(1L);
        verify(mapper).toResponseDto(any(Usuario.class));

    }


    @Test
    void deveLancarUsuarioNaoEncontradoExceptionAoTentarAlterarUsuarioInexistente() {
        UsuarioRequestDTO usuarioRequestDTO = new UsuarioRequestDTO("Ana", "ana@gmail.com", "48997687548");
        when(usuarioRepository.findById(1L))
                .thenReturn(Optional.empty());
        assertThrows(UsuarioNaoEncontradoException.class,
                () -> usuarioService.alterar(1L, usuarioRequestDTO));

    }


    @Test
    void deveListarUsuariosComSucesso() {

        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Ana");

        UsuarioResponseDTO dto = new UsuarioResponseDTO(
                1L,
                "Ana",
                "ana@gmail.com",
                "48999999999",
                Collections.emptyList()
        );

        when(usuarioRepository.findAll())
                .thenReturn(List.of(usuario));
        when(mapper.toDtoList(List.of(usuario)))
                .thenReturn(List.of(dto));


        List<UsuarioResponseDTO> resultado =
                usuarioService.listarUsuarios();

        assertEquals(1, resultado.size());
        assertEquals("Ana", resultado.get(0).nome());

        verify(usuarioRepository).findAll();
        verify(mapper).toDtoList(anyList());
    }


    @Test
    void deveListarUsuarioPorIdComSucesso() {
        Usuario usuario = new Usuario();
        usuario.setId(23L);
        usuario.setNome("Ana");
        List<Tarefa> tarefas = new ArrayList<>();
        Tarefa tarefa = new Tarefa();
        tarefa.setId(22L);
        tarefa.setStatus(Status.PENDENTE);
        tarefa.setTitulo("estudar");
        tarefa.setDescricao("estudar testes unitários");
        tarefas.add(tarefa);
        UsuarioResponseDTO usuarioResponseDTO = getUsuarioResponseDTO();
        when(usuarioRepository.findById(23L))
                .thenReturn(Optional.of(usuario));
        when(mapper.toResponseDto(any(Usuario.class)))
                .thenReturn(usuarioResponseDTO);


        UsuarioResponseDTO result = usuarioService.listarPorId(23L);

        assertEquals(23L, result.id());

    }

    private static @NonNull UsuarioResponseDTO getUsuarioResponseDTO() {
        List<TarefaResponseDTO> tarefaResponseDTO = new ArrayList<>();
        TarefaResponseDTO tarefaResponseDTO1 = new TarefaResponseDTO(
                22L,
                "estudar",
                "estudar testes unitários",
                Status.PENDENTE,
                23L);
        tarefaResponseDTO.add(tarefaResponseDTO1);

        UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO(
                23L,
                "Ana",
                "ana@gmail.com",
                "48996953376",
                tarefaResponseDTO
        );
        return usuarioResponseDTO;

    }

    @Test
    void deveLancarUsuarioNaoEncontradoExceptionAoTentarBuscarPorIdUsuarioInexistente() {
        UsuarioRequestDTO usuarioRequestDTO = new UsuarioRequestDTO("Ana", "ana@gmail.com", "48997687548");
        when(usuarioRepository.findById(1L))
                .thenReturn(Optional.empty());
        assertThrows(UsuarioNaoEncontradoException.class,
                () -> usuarioService.listarPorId(1L));


    }

}