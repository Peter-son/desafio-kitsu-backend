package br.com.desafiorkitsu.desafiokitsu.Erros;

public class BuscaInvalidaException extends RuntimeException {

    public BuscaInvalidaException(String mensagem) {
        super(mensagem);
    }
}
