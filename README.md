# Gerenciador de Tarefas

API REST desenvolvida com Java e Spring Boot para gerenciamento de usuários e tarefas.

O sistema permite cadastrar usuários, criar tarefas, acompanhar o status de execução e aplicar regras de negócio para garantir a integridade dos dados.

>  **Projeto em Desenvolvimento**
>
> O desenvolvimento ativo está sendo realizado na branch **`desenvolvimento`**.
>
> A branch **`main`** contém apenas versões estáveis do projeto. Novas funcionalidades, melhorias e testes são implementados e validados na branch de desenvolvimento antes de serem integrados à branch principal.


##  Objetivo do Projeto

Este projeto foi criado com o objetivo de praticar conceitos importantes do ecossistema Java, incluindo:

- Programação Orientada a Objetos
- Arquitetura em Camadas
- Desenvolvimento de APIs REST
- Spring Boot
- Persistência de dados com Spring Data JPA
- Mapeamento de DTOs com MapStruct
- Testes Unitários com JUnit e Mockito
- Tratamento Global de Exceções
- Boas práticas de desenvolvimento


## Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- Lombok
- MapStruct
- JUnit 5
- Mockito


##  Estrutura do Projeto

src
├── controller
│   ├── UsuarioController
│   └── TarefaController
│
├── dto
│   ├── request
│   └── response
│
├── entity
│   ├── Usuario
│   ├── Tarefa
│   └── Status
│
├── exception
│
├── mapper
│   ├── UsuarioMapper
│   └── TarefaMapper
│
├── repository
│   ├── UsuarioRepository
│   └── TarefaRepository
│
├── service
│   ├── UsuarioService
│   └── TarefaService
│
└── GerenciadorDeTarefasApplication
```

---

# Funcionalidades de Usuário

-  Criar usuário
-  Buscar usuário por ID
-  Listar todos os usuários
-  Atualizar usuário
-  Excluir usuário
-  Validação de e-mail duplicado



# Funcionalidades de Tarefas

-  Criar tarefa
-  Buscar tarefa por ID
-  Listar tarefas
-  Atualizar tarefa
-  Excluir tarefa
-  Alterar status das tarefas
-  Associação entre usuários e tarefas

# Regras de Negócio Implementadas

O sistema possui validações para garantir consistência dos dados:

- Não permitir cadastro de e-mails duplicados.
- Não permitir exclusão de usuários com tarefas pendentes.
- Não permitir alteração de tarefas concluídas.
- Validação de status inválidos.
- Controle do limite de tarefas pendentes.


# Tratamento de Exceções

Exceções personalizadas implementadas:

- EmailJaCadastradoException
- UsuarioNaoEncontradoException
- TarefaNaoEncontradaException
- UsuarioPossuiTarefasAbertasException
- LimiteDeTarefasPendentesAtingidoException
- TarefaConcluidaNaoPodeAlterarException
- StatusInvalidoException

Além disso, o projeto utiliza um `GlobalExceptionHandler` para padronizar as respostas de erro da API.

# Testes Unitários

O projeto possui testes unitários desenvolvidos com:

- JUnit 5
- Mockito

Atualmente estão sendo testados:

- Criação de usuários
- Atualização de usuários
- Exclusão de usuários
- Busca por ID
- Regras de negócio
- Operações com tarefas

---

# Como Executar o Projeto

### Clonar o repositório

```bash
git clone https://github.com/SEU-USUARIO/gerenciador-de-tarefas.git
```

### Acessar o diretório

```bash
cd gerenciador-de-tarefas
```

### Executar a aplicação

```bash
mvn spring-boot:run
```

Ou:

```bash
./mvnw spring-boot:run
```

---

## 📈 Próximas Melhorias

- Documentação com Swagger/OpenAPI
- Testes de integração
- Dockerização da aplicação
- Paginação de resultados
- Autenticação e autorização com Spring Security
- Cobertura de testes ampliada

---

## 👩‍💻 Desenvolvedora

**Alessandra Matias**

Projeto desenvolvido para aprimoramento técnico em Java e Spring Boot, com foco em boas práticas de desenvolvimento backend, testes unitários e arquitetura de aplicações REST.
