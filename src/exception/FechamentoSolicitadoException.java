package exception;

public class FechamentoSolicitadoException extends RuntimeException {
    public FechamentoSolicitadoException() {
        super("Fechamento solicitado pelo usuário");
    }
}
