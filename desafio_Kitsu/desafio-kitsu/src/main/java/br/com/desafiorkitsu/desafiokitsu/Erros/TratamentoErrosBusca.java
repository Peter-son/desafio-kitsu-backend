package br.com.desafiorkitsu.desafiokitsu.Erros;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@RestControllerAdvice
public class TratamentoErrosBusca {

    @ExceptionHandler(BuscaInvalidaException.class)
    public ResponseEntity<ErroResposta> parametroInvalido(BuscaInvalidaException ex) {
        return resposta(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage());
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResposta> naoEncontrado(RecursoNaoEncontradoException ex) {
        return resposta(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<ErroResposta> respostaKitsu(WebClientResponseException ex) {
        return respostaRemota(ex.getRawStatusCode());
    }

    @ExceptionHandler(RestClientResponseException.class)
    public ResponseEntity<ErroResposta> respostaKitsuRest(RestClientResponseException ex) {
        return respostaRemota(ex.getRawStatusCode());
    }

    @ExceptionHandler({ WebClientRequestException.class, ResourceAccessException.class })
    public ResponseEntity<ErroResposta> kitsuIndisponivel() {
        return resposta(HttpStatus.BAD_GATEWAY, "Não foi possível consultar a API Kitsu.");
    }

    private ResponseEntity<ErroResposta> respostaRemota(int status) {
        if (status == HttpStatus.NOT_FOUND.value()) {
            return resposta(HttpStatus.NOT_FOUND, "Nenhum resultado encontrado para a busca informada.");
        }
        if (status >= 400 && status < 500) {
            return resposta(HttpStatus.UNPROCESSABLE_ENTITY, "Os parâmetros informados não são aceitos nesta busca.");
        }
        return resposta(HttpStatus.BAD_GATEWAY, "Não foi possível consultar a API Kitsu.");
    }

    private ResponseEntity<ErroResposta> resposta(HttpStatus status, String mensagem) {
        ErroResposta corpo = new ErroResposta(status.value(), status.getReasonPhrase(), mensagem);
        return ResponseEntity.status(status).body(corpo);
    }
}
