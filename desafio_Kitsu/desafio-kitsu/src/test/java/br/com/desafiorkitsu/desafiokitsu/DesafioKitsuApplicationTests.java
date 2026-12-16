package br.com.desafiorkitsu.desafiokitsu;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DesafioKitsuApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void identificadorInvalidoResponde422() throws Exception {
        mockMvc.perform(get("/desafio/anime/abc"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.status").value(422))
                .andExpect(jsonPath("$.erro").value("Unprocessable Entity"))
                .andExpect(jsonPath("$.mensagem").value("O identificador deve ser um número inteiro positivo."));
    }

    @Test
    void escolhaInesperadaResponde422() throws Exception {
        mockMvc.perform(get("/desafio/filtrando/filme/categories/adventure"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.mensagem").value("A escolha deve ser anime ou manga."));
    }

    @Test
    void atributoInesperadoResponde422() throws Exception {
        mockMvc.perform(get("/desafio/filtrando/anime/naoexiste/xyz"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.mensagem").value("O atributo informado não é aceito para esta busca."));
    }

    @Test
    void valorInesperadoResponde422() throws Exception {
        mockMvc.perform(get("/desafio/filtrando/manga/chapterCount/quatro"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.mensagem").value("O valor informado não é aceito para o atributo selecionado."));
    }

    @Test
    void limiteInvalidoEmAnimesAltaResponde422() throws Exception {
        mockMvc.perform(get("/desafio/animesAlta").param("page[limit]", "21"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.erro").value("Unprocessable Entity"))
                .andExpect(jsonPath("$.mensagem").value("O limite da página deve ser um número inteiro de 1 a 20."));
    }

    @Test
    void deslocamentoInvalidoEmMangasAltaResponde422() throws Exception {
        mockMvc.perform(get("/desafio/mangasAlta").param("page[offset]", "-1"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.mensagem")
                        .value("O deslocamento da página deve ser um número inteiro entre 0 e 99999999."));
    }

    @Test
    void paginacaoInvalidaNoFiltroResponde422() throws Exception {
        mockMvc.perform(get("/desafio/filtrando/anime/categories/adventure").param("page[limit]", "abc"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.mensagem").value("O limite da página deve ser um número inteiro de 1 a 20."));
    }

    @Test
    void relatorioDePesquisasResponde200() throws Exception {
        mockMvc.perform(get("/desafio/itensPesquisados"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }
}
