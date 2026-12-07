package org.agendador.gerenciadordetarefas.controller;

import org.agendador.gerenciadordetarefas.dto.request.UsuarioRequestDTO;
import org.agendador.gerenciadordetarefas.dto.response.UsuarioResponseDTO;
import org.agendador.gerenciadordetarefas.entity.Usuario;
import org.agendador.gerenciadordetarefas.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UsuarioController.class)
class UsuarioControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UsuarioService usuarioService;

    @Test
    void deveCriarUsuarioComSucesso() throws Exception {

        UsuarioResponseDTO response =
                new UsuarioResponseDTO(
                        1L,
                        "Ana",
                        "ana@gmail.com",
                        "4899675035",
                        Collections.emptyList()
                );

        when(usuarioService.criar(any()))
                .thenReturn(response);

        String json = """
                {
                  "nome":"Ana",
                  "email":"ana@gmail.com",
                  "telefone":"4899675035"
                }
                """;

        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome")
                        .value("Ana"));

    }

    @Test
    void deveBuscarUsuarioPorIdComSucesso() throws Exception {
        UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO(
                1L,
                "Jessica",
                "jessicamb@gmail.com",
                "48999677865",
                Collections.emptyList()
        );

        when(usuarioService.listarPorId(1L))
                .thenReturn(usuarioResponseDTO);

        mockMvc.perform(get("/usuarios/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id")
                        .value(1))
                .andExpect(jsonPath("$.nome")
                        .value("Jessica"));

    }

    @Test
    void deveListarUsuariosComSucesso() throws Exception {
        List<UsuarioResponseDTO> usuariosDto = new ArrayList<>();
        UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO(
                2L,
                "Bruna",
                "bruna@gmail.com",
                "48996045674",
                Collections.emptyList()
        );
        usuariosDto.add(usuarioResponseDTO);
        when(usuarioService.listarUsuarios())
                .thenReturn(usuariosDto);

        mockMvc.perform(get("/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id")
                        .value(2))
                .andExpect(jsonPath("$[0].nome")
                        .value("Bruna"));
    }

    @Test
    void deveAlterarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setId(12L);
        usuario.setNome("Carlos");

        UsuarioRequestDTO usuarioRequestDTO = new UsuarioRequestDTO(
                "Ana",
                "anab@gmail.com",
                "48999675840"
        );
        UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO(
                12L,
                "Ana",
                "anab@gmail.com",
                "48999675840",
                Collections.emptyList()
        );
        when(usuarioService.alterar(
                eq(12L),
                any(UsuarioRequestDTO.class)))
                .thenReturn(usuarioResponseDTO);
        String json = """
                {
                  "nome": "Ana",
                  "email": "anab@gmail.com",
                  "telefone": "48999675840"
                }
                """;


        mockMvc.perform(put("/usuarios/12")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(12))
                .andExpect(jsonPath("$.nome").value("Ana"));
    }


}