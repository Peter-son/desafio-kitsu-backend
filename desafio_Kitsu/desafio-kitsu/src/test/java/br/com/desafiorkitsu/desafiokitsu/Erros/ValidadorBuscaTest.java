package br.com.desafiorkitsu.desafiokitsu.Erros;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidadorBuscaTest {

    @Test
    void rejeitaIdentificadorQueNaoEInteiroPositivo() {
        assertThrows(BuscaInvalidaException.class, () -> ValidadorBusca.validarId("abc"));
        assertThrows(BuscaInvalidaException.class, () -> ValidadorBusca.validarId("0"));
        assertThrows(BuscaInvalidaException.class, () -> ValidadorBusca.validarId("-1"));
    }

    @Test
    void aceitaIdentificadorInteiroPositivo() {
        assertDoesNotThrow(() -> ValidadorBusca.validarId("1"));
        assertDoesNotThrow(() -> ValidadorBusca.validarId("28"));
    }

    @Test
    void rejeitaEscolhaAtributoEValorInesperados() {
        assertThrows(BuscaInvalidaException.class,
                () -> ValidadorBusca.validarFiltro("filme", "categories", "adventure"));
        assertThrows(BuscaInvalidaException.class,
                () -> ValidadorBusca.validarFiltro("anime", "naoexiste", "xyz"));
        assertThrows(BuscaInvalidaException.class,
                () -> ValidadorBusca.validarFiltro("manga", "chapterCount", "quatro"));
        assertThrows(BuscaInvalidaException.class,
                () -> ValidadorBusca.validarFiltro("anime", "season", "janeiro"));
    }

    @Test
    void aceitaFiltrosUsadosPelaApi() {
        assertDoesNotThrow(() -> ValidadorBusca.validarFiltro("anime", "categories", "adventure"));
        assertDoesNotThrow(() -> ValidadorBusca.validarFiltro("manga", "chapterCount", "4"));
    }
}
