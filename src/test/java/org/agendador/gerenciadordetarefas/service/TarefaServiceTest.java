package org.agendador.gerenciadordetarefas.service;

import org.agendador.gerenciadordetarefas.dto.request.TarefaRequestDTO;
import org.agendador.gerenciadordetarefas.dto.request.UsuarioRequestDTO;
import org.agendador.gerenciadordetarefas.dto.response.TarefaResponseDTO;
import org.agendador.gerenciadordetarefas.dto.response.UsuarioResponseDTO;
import org.agendador.gerenciadordetarefas.entity.Status;
import org.agendador.gerenciadordetarefas.entity.Tarefa;
import org.agendador.gerenciadordetarefas.entity.Usuario;
import org.agendador.gerenciadordetarefas.exception.*;
import org.agendador.gerenciadordetarefas.mapper.TarefaMapper;
import org.agendador.gerenciadordetarefas.repository.TarefaRepository;
import org.agendador.gerenciadordetarefas.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TarefaServiceTest {

    @InjectMocks
    TarefaService tarefaService;

    @Mock
    TarefaRepository tarefaRepository;

    @Mock
    UsuarioRepository usuarioRepository;

    @Mock
    TarefaMapper tarefaMapper;


    @Test
    void deveCriarTarefaComSucessoQuandoUsuarioTiverMenosDe10TarefasPendentes() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);

        List<Tarefa> tarefas = new ArrayList<>();

        for (int i = 0; i < 6; i++) {
            Tarefa tarefaExistente = new Tarefa();
            tarefaExistente.setStatus(Status.PENDENTE);
            tarefas.add(tarefaExistente);
        }

        usuario.setTarefas(tarefas);

        TarefaRequestDTO dto = new TarefaRequestDTO(
                "Estudar",
                "Estudar JUnit",
                1L,
                Status.PENDENTE
        );

        Tarefa tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setTitulo("Estudar");

        TarefaResponseDTO responseDTO = new TarefaResponseDTO(
                1L,
                "Estudar",
                "Estudar JUnit",
                Status.PENDENTE,
                1L
        );

        when(usuarioRepository.findById(1L))
                .thenReturn(Optional.of(usuario));

        when(tarefaMapper.toEntity(dto))
                .thenReturn(tarefa);

        when(tarefaRepository.save(any(Tarefa.class)))
                .thenReturn(tarefa);

        when(tarefaMapper.toDto(tarefa))
                .thenReturn(responseDTO);

        TarefaResponseDTO resultado = tarefaService.criar(dto);


        assertNotNull(resultado);

        assertEquals(1L, resultado.id());

        assertEquals(
                "Estudar",
                resultado.titulo()
        );

        verify(usuarioRepository)
                .findById(1L);

        verify(tarefaRepository)
                .save(any(Tarefa.class));
    }


    @Test
    void deveLancarUsuarioNaoEncontradoExceptionQuandoForCriarTarefa() {
        TarefaRequestDTO dto = new TarefaRequestDTO(
                "Estudar",
                "JUnit",
                1L,
                Status.PENDENTE
        );

        when(usuarioRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                UsuarioNaoEncontradoException.class,
                () -> tarefaService.criar(dto)
        );
    }

    @Test
    void deveTestarSeOLimiteDeTarefasPendentesPorUsuarioFoiAtingido() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        List<Tarefa> tarefas = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Tarefa tarefa = new Tarefa();
            tarefa.setStatus(Status.PENDENTE);
            tarefas.add(tarefa);

        }
        usuario.setTarefas(tarefas);

        when(usuarioRepository.findById(1L))
                .thenReturn(Optional.of(usuario));

        TarefaRequestDTO dto =
                new TarefaRequestDTO(
                        "Estudar",
                        "estudar Junit",
                        1L,
                        Status.PENDENTE
                );
        LimiteDeTarefasPendentesAtingidoException exception =
                assertThrows(
                        LimiteDeTarefasPendentesAtingidoException.class,
                        () -> tarefaService.criar(dto)
                );

        assertEquals(
                "Usuário atingiu o limite de tarefas pendentes",
                exception.getMessage()
        );


    }
    @Test
    void deveListarTodasAsTarefas() {

        Tarefa tarefa1 = new Tarefa();
        tarefa1.setId(1L);
        tarefa1.setTitulo("Estudar");

        Tarefa tarefa2 = new Tarefa();
        tarefa2.setId(2L);
        tarefa2.setTitulo("Treinar");

        TarefaResponseDTO dto1 = new TarefaResponseDTO(
                1L,
                "Estudar",
                null,
                null,
                null
        );

        TarefaResponseDTO dto2 = new TarefaResponseDTO(
                2L,
                "Treinar",
                null,
                null,
                null
        );

        when(tarefaRepository.findAll())
                .thenReturn(List.of(tarefa1, tarefa2));

        when(tarefaMapper.toDto(tarefa1))
                .thenReturn(dto1);

        when(tarefaMapper.toDto(tarefa2))
                .thenReturn(dto2);

        List<TarefaResponseDTO> resultado =
                tarefaService.listarTodasTarefas();

        assertEquals(2, resultado.size());
        assertEquals("Estudar", resultado.get(0).titulo());
        assertEquals("Treinar", resultado.get(1).titulo());

        verify(tarefaRepository).findAll();
        verify(tarefaMapper).toDto(tarefa1);
        verify(tarefaMapper).toDto(tarefa2);
    }


    @Test
    void deveBuscarTarefaPorId() {
        Tarefa tarefa = new Tarefa();
        tarefa.setId(23L);
        tarefa.setTitulo("estudar");

        TarefaResponseDTO tarefaResponseDTO = new TarefaResponseDTO(
                23L,
                "estudar",
                "estudar testes unitários",
                Status.EM_ANDAMENTO,
                23L
        );
        when(tarefaRepository.findById(23L))
                .thenReturn(Optional.of(tarefa));
        when(tarefaMapper.toDto(tarefa))
                .thenReturn(tarefaResponseDTO);
        TarefaResponseDTO result = tarefaService.buscarPorId(23L);

        assertEquals(23L, result.id());


    }

    @Test
    void deveLancarTarefaNaoEncontradaExceptionAoTentarBuscarPorIdTarefaInexistente() {
        when(tarefaRepository.findById(1L))
                .thenReturn(Optional.empty());
        assertThrows(TarefaNaoEncontradaException.class,
                () -> tarefaService.buscarPorId(1L));

    }

    @Test
    void deveAlterarTarefaComSucesso() {
        Usuario usuario = new Usuario();
        usuario.setId(2L);
        usuario.setNome("Ana");
        Tarefa tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setTitulo("estudar");
        TarefaRequestDTO tarefaRequestDTO = new TarefaRequestDTO(
                "ir ao médico",
                "ir ao cardiologista",
                2L,
                Status.PENDENTE);
        tarefa.setTitulo("ir ao médico");
        tarefa.setDescricao("ir ao cardiologista");

        when(usuarioRepository.findById(2L))
                .thenReturn(Optional.of(usuario));
        when(tarefaRepository.save(any(Tarefa.class)))
                .thenReturn(tarefa);

        when(tarefaRepository.findById(1L))
                .thenReturn(Optional.of(tarefa));
        tarefaService.alterar(1L, tarefaRequestDTO);
        assertEquals("ir ao médico", tarefa.getTitulo());
        assertEquals("ir ao cardiologista", tarefa.getDescricao());


    }

    @Test
    void deveLancarTarefaNaoEncontradaExceptionAoTentarAlterarTarefaInexistente() {
        Usuario usuario = new Usuario();
        usuario.setId(11L);
        TarefaRequestDTO tarefaRequestDTO = new TarefaRequestDTO(
                "estudar",
                "estudar testes unitários",
                11L,
                Status.PENDENTE);
        when(tarefaRepository.findById(1L))
                .thenReturn(Optional.empty());
        assertThrows(TarefaNaoEncontradaException.class,
                () -> tarefaService.alterar(1L, tarefaRequestDTO));
    }

    @Test
    void deveLancarUsuarioNaoEncontradoExceptionAoTentarAlterarTarefaComUsuarioInexistente() {
        TarefaRequestDTO tarefaRequestDTO = new TarefaRequestDTO(
                "estudar",
                "estudar testes unitários",
                11L,
                Status.EM_ANDAMENTO
        );
        Tarefa tarefa = new Tarefa();
        tarefa.setId(12L);
        tarefa.setTitulo("estudar");
        tarefa.setDescricao("estudar teste unitários");
        when(tarefaRepository.findById(12L))
                .thenReturn(Optional.of(tarefa));
        assertThrows(UsuarioNaoEncontradoException.class,
                () -> tarefaService.alterar(12L, tarefaRequestDTO));
    }

    @Test
    void deveLancarTarefaConcluidaNaoPodeAlterarExceptionAoTentarAlterarTarefaQueJaFoiConcluida() {
        Usuario usuario = new Usuario();
        usuario.setId(23L);
        Tarefa tarefa = new Tarefa();
        tarefa.setId(12L);
        tarefa.setStatus(Status.FINALIZADO);
        tarefa.setUsuario(usuario);
        TarefaRequestDTO tarefaRequestDTO = new TarefaRequestDTO(
                "Limpar o pátio",
                "limpar as sujeiras que tem no pátio ",
                23L,
                Status.PENDENTE
        );
        when(usuarioRepository.findById(23L))
                .thenReturn(Optional.of(usuario));
        when(tarefaRepository.findById(12L))
                .thenReturn(Optional.of(tarefa));
        assertThrows(TarefaConcluidaNaoPodeAlterarException.class,
                () -> tarefaService.alterar(12L, tarefaRequestDTO));


    }


    @Test
    void deveDeletarTarefaComSucesso() {
        Tarefa tarefa = new Tarefa();
        tarefa.setId(23L);
        tarefa.setStatus(Status.PENDENTE);

        when(tarefaRepository.existsById(23L))
                .thenReturn(true);

        tarefaService.deletar(23L);

        verify(tarefaRepository).deleteById(23L);


    }

    @Test
    void deveLancarTarefaNaoEncontradaAoTentarDeletarTarefaInexistente() {

        when(tarefaRepository.existsById(11L))
                .thenReturn(false);
        assertThrows(TarefaNaoEncontradaException.class,
                ()-> tarefaService.deletar(11L));
    }


    @Test
    void deveAtualizarStatusDaTarefaComSucesso() {

        Usuario usuario = new Usuario();
        usuario.setId(1L);

        Tarefa tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setStatus(Status.PENDENTE);

        TarefaResponseDTO dto = new TarefaResponseDTO(1L, "estudar", "estudar Junit", Status.PENDENTE, 1L);

        when(tarefaRepository.findById(1L))
                .thenReturn(Optional.of(tarefa));

        when(tarefaRepository.save(any(Tarefa.class)))
                .thenReturn(tarefa);

        when(tarefaMapper.toDto(any(Tarefa.class)))
                .thenReturn(dto);

        TarefaResponseDTO resultado =
                tarefaService.atualizarStatus(1L, Status.EM_ANDAMENTO);

        assertNotNull(resultado);
        assertEquals(Status.EM_ANDAMENTO, tarefa.getStatus());

        verify(tarefaRepository).findById(1L);
        verify(tarefaRepository).save(tarefa);
        verify(tarefaMapper).toDto(tarefa);


    }

    @Test
    void deveLancarExcecaoQuandoAlterarStatusDaTarefaEtarefaJaEstiverFinalizada() {

        Tarefa tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setStatus(Status.FINALIZADO);

        when(tarefaRepository.findById(1L))
                .thenReturn(Optional.of(tarefa));

        assertThrows(
                TarefaConcluidaNaoPodeAlterarException.class,
                () -> tarefaService.atualizarStatus(
                        1L,
                        Status.EM_ANDAMENTO
                )
        );

        verify(tarefaRepository).findById(1L);
        verify(tarefaRepository, never())
                .save(any());
    }

    @Test
    void deveLancarTarefaNaoEncontradaExceptionAoTentarAlterarStatusDeTarefaInexistente() {
        when(tarefaRepository.findById(1L))
                .thenReturn(Optional.empty());
        assertThrows(TarefaNaoEncontradaException.class,
                () -> tarefaService.atualizarStatus(1L, Status.PENDENTE));

    }
}
