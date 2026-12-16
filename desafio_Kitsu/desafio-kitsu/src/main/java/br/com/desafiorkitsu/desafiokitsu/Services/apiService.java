package br.com.desafiorkitsu.desafiokitsu.Services;


import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import br.com.desafiorkitsu.desafiokitsu.Erros.RecursoNaoEncontradoException;
import br.com.desafiorkitsu.desafiokitsu.Erros.ValidadorBusca;
import br.com.desafiorkitsu.desafiokitsu.Model.Animes.Attributes;
import br.com.desafiorkitsu.desafiokitsu.Model.Animes.Root;
import br.com.desafiorkitsu.desafiokitsu.Model.Animes.RootListD;
import br.com.desafiorkitsu.desafiokitsu.Model.Animes.Titles;
import br.com.desafiorkitsu.desafiokitsu.Model.Mangas.Attributes_Mangas;
import br.com.desafiorkitsu.desafiokitsu.Model.Mangas.Root_Mangas;
import br.com.desafiorkitsu.desafiokitsu.Model.Mangas.Root_MangasListD;
import br.com.desafiorkitsu.desafiokitsu.Model.Pesquisas.buscasRealizadas;
import br.com.desafiorkitsu.desafiokitsu.Repositories.buscasRepository;
import reactor.core.publisher.Mono;


@Service // Anotação que indica a classe pertencente a camada de serviço
public class apiService {

    @Autowired // Anotação para injetar um Bean que gerencia o relacionamento com outros Beans
    private WebClient webClient; // Declaração de um objeto para realizar solicitações para uma api

    private final buscasRepository pesquisas;

    public apiService(buscasRepository pesquisas) {
    this.pesquisas = pesquisas;
}


    @Value("${url.api}") // Anotação que injeta o valor de uma propriedade definida no arquivo
                         // 'application.properties'                    
    private String urlApi;

    private RestTemplate rest = new RestTemplate(); // Declaração de um cliente REST usado para consumir a api

    public Root infoAnime(String id) { // Método que retorna um anime, conforme o identificador
        ValidadorBusca.validarId(id);
        Mono<Root> monoAnime = this.webClient // Representação do fluxo que realiza solicitações HTTP
                .method(HttpMethod.GET) // Determina uma solicitação para o arquivo HttpMethod
                .uri("/anime/{id}", id) // Passa a url adicional com as variável
                .retrieve() // Executa a solicitação HTTP e recupera o corpo da resposta
                .bodyToMono(Root.class); // Extrai o corpo para um Mono, conforme o argumento passado

        Root rta = monoAnime.block(); // Espera execução da requisição e devolve o tipo de objeto definido
        exigirResultado(rta == null ? null : rta.getData());
        Attributes atributos = rta.getData().getAttributes();
        registrarBusca(rta.getData().getType(), atributos == null ? rta.getData().getId() : primeiroTexto(atributos.getSlug(), atributos.getCanonicalTitle(), rta.getData().getId()));

        return rta;
    }

    public RootListD listaAnimesAlta() { // Método que retorna os animes em alta
        return rest.getForEntity(urlApi.concat("/trending/anime"), RootListD.class).getBody(); // Recupera a URI e o
                                                                                               // corpo da resposta, brm
                                                                                               // como obtem o código de
                                                                                               // status da resposta
    }

    // Método que retorna um anime ou manga, conforme o filtro estipulado para cada caso
       public RootListD filtraAnimeManga(String escolha, String atributo, String valor) {
        ValidadorBusca.validarFiltro(escolha, atributo, valor);
        Mono<RootListD> monoAM = this.webClient // Representação do fluxo que realiza solicitações HTTP
                .method(HttpMethod.GET) // Determina uma solicitação para o arquivo HttpMethod
                .uri("/{escolha}?filter[{atributo}]={valor}", escolha, atributo, valor) // Passa a url adicional com as
                                                                                        // variáveis
                .retrieve() // Executa a solicitação HTTP e recupera o corpo da resposta
                .bodyToMono(RootListD.class); // Extrai o corpo para um Mono, conforme o argumento passado
        RootListD  rtl = monoAM.block(); // Espera execução da requisição e devolve o tipo de objeto definido
            return rtl;
    }

    public Root_Mangas infoManga(String id) { // Método que retorna um manga, conforme o identificador
        ValidadorBusca.validarId(id);
        Mono<Root_Mangas> monoManga = this.webClient // Representação do fluxo que realiza solicitações HTTP
                .method(HttpMethod.GET) // Determina uma solicitação para o arquivo HttpMethod
                .uri("/manga/{id}", id) // Passa a url adicional com as variável
                .retrieve() // Executa a solicitação HTTP e recupera o corpo da resposta
                .bodyToMono(Root_Mangas.class); // Extrai o corpo para um Mono, conforme o argumento passado

        Root_Mangas rtm = monoManga.block(); // Espera execução da requisição e devolve o tipo de objeto definido
        exigirResultado(rtm == null ? null : rtm.getData());
        Attributes_Mangas atributos = rtm.getData().getAttributes();
        registrarBusca(rtm.getData().getType(), atributos == null ? rtm.getData().getId() : primeiroTexto(atributos.getSlug(), atributos.getCanonicalTitle(), rtm.getData().getId()));
        return rtm;
    }

    public Root_MangasListD listaMangasAlta() { // Método que retorna os mangas em alta
        return rest.getForEntity(urlApi.concat("/trending/manga"), Root_MangasListD.class).getBody(); // Recupera a URI
                                                                                                      // e o corpo da
                                                                                                      // resposta, bem
                                                                                                      // como obtem o
                                                                                                      // código de
                                                                                                      // status da
                                                                                                      // resposta
    }
    public Root infoEpisodio(String id) { // Método que retorna um episodio, conforme o identificador
        ValidadorBusca.validarId(id);
        Mono<Root> monoEpisodio = this.webClient // Representação do fluxo que realiza solicitações HTTP
                .method(HttpMethod.GET) // Determina uma solicitação para o arquivo HttpMethod
                .uri("/episodes/{id}", id) // Passa a url adicional com as variável
                .retrieve() // Executa a solicitação HTTP e recupera o corpo da resposta
                .bodyToMono(Root.class); // Extrai o corpo para um Mono, conforme o argumento passado

        Root rte = monoEpisodio.block(); // Espera execução da requisição e devolve o tipo de objeto definido
        exigirResultado(rte == null ? null : rte.getData());
        registrarBusca(rte.getData().getType(), tituloEpisodio(rte));
        return rte;
    }

    private void exigirResultado(Object resultado) {
        if (resultado == null) {
            throw new RecursoNaoEncontradoException("Nenhum resultado encontrado para a busca informada.");
        }
    }

    private String tituloEpisodio(Root resposta) {
        Attributes atributos = resposta.getData().getAttributes();
        if (atributos == null) {
            return resposta.getData().getId();
        }
        Titles titulos = atributos.getTitles();
        String tituloOriginal = titulos == null ? null : primeiroTexto(titulos.getEn_jp(), titulos.getEn(), titulos.getJa_jp());
        return primeiroTexto(tituloOriginal, atributos.getCanonicalTitle(), atributos.getSlug(), resposta.getData().getId());
    }

    private String primeiroTexto(String... candidatos) {
        if (candidatos == null) {
            return null;
        }
        for (String candidato : candidatos) {
            if (candidato != null && !candidato.isBlank()) {
                return candidato;
            }
        }
        return null;
    }

    private void registrarBusca(String type, String title) {
        if (type == null || title == null || type.isBlank() || title.isBlank()) {
            return;
        }
        String tipo = type.trim();
        String titulo = title.trim();
        if (tipo.length() > 10) {
            tipo = tipo.substring(0, 10);
        }
        if (titulo.length() > 80) {
            titulo = titulo.substring(0, 80);
        }
        buscasRealizadas busca = new buscasRealizadas();
        busca.setType(tipo);
        busca.setTitle(titulo);
        busca.setRegisterDateTime(LocalDateTime.now(ZoneId.of("UTC")));
        salvaBuscas(busca);
    }

    @Transactional // Anotação que garante a execução em um contexto transacional (CRUD), caso ocorra algum erro em determinado processo, a atividade é revertida 
    public void salvaBuscas(buscasRealizadas busca){
               pesquisas.save(busca);
    }

    public List<Object[]> listaPesquisas(){ // Método que retorna uma lista de objetos com elementos específicos do banco de dados
        return pesquisas.findResearches();
    }
}
