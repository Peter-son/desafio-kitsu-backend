package br.com.desafiorkitsu.desafiokitsu.Services;

import java.net.URI;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsultaPaginadaTest {

    @Test
    void listaPopularEncaminhaLimiteEDeslocamento() {
        URI uri = apiService.montarListaPopular("https://kitsu.io/api/edge", "/anime", "20", "40");

        assertTrue(uri.toString().startsWith("https://kitsu.io/api/edge/anime?"));
        String consulta = uri.getRawQuery();
        assertTrue(consulta.contains("sort=popularityRank"));
        assertTrue(consulta.contains("page%5Blimit%5D=20") || consulta.contains("page[limit]=20"));
        assertTrue(consulta.contains("page%5Boffset%5D=40") || consulta.contains("page[offset]=40"));
    }

    @Test
    void listaPopularSemPaginaNaoEnviaParametrosVazios() {
        URI uri = apiService.montarListaPopular("https://kitsu.io/api/edge", "/manga", null, null);

        assertTrue(uri.getRawQuery().contains("sort=popularityRank"));
        assertFalse(uri.getRawQuery().contains("page"));
    }

    @Test
    void filtroEncaminhaAtributoEPagina() {
        URI uri = apiService.montarFiltro("https://kitsu.io/api/edge", "anime", "categories", "adventure", "2", "4");
        String consulta = uri.getRawQuery();

        assertTrue(uri.getPath().endsWith("/anime"));
        assertTrue(consulta.contains("filter%5Bcategories%5D=adventure") || consulta.contains("filter[categories]=adventure"));
        assertTrue(consulta.contains("page%5Blimit%5D=2") || consulta.contains("page[limit]=2"));
        assertTrue(consulta.contains("page%5Boffset%5D=4") || consulta.contains("page[offset]=4"));
    }
}
