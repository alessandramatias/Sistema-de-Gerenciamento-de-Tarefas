package org.agendador.gerenciadordetarefas.service;

import org.agendador.gerenciadordetarefas.mapper.UsuarioMapper;
import org.agendador.gerenciadordetarefas.repository.UsuarioRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @InjectMocks
    UsuarioService usuarioService;

    @Mock
    UsuarioRepository usuarioRepository;

    @Mock
    UsuarioMapper usuarioMapper;

    @Test
    void criar() {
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