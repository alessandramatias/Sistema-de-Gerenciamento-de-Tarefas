package org.agendador.gerenciadordetarefas.service;

import org.agendador.gerenciadordetarefas.entity.Tarefa;
import org.agendador.gerenciadordetarefas.mapper.TarefaMapper;
import org.agendador.gerenciadordetarefas.repository.TarefaRepository;
import org.agendador.gerenciadordetarefas.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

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
    void deveCriarTarefaComSucesso() {
    }

    @Test
    void deveBuscarTarefaPorId() {
    }

    @Test
    void deveLancarExcecaoQuandoTarefaNaoExiste() {
    }

    @Test
    void deletar() {
    }

    @Test
    void atualizarStatus() {
    }
}