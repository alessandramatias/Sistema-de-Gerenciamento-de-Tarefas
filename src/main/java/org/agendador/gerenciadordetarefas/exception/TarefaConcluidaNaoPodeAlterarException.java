package org.agendador.gerenciadordetarefas.exception;

public class TarefaConcluidaNaoPodeAlterarException extends RuntimeException {
    public TarefaConcluidaNaoPodeAlterarException(String mensagem) {
        super(mensagem);
    }
}
