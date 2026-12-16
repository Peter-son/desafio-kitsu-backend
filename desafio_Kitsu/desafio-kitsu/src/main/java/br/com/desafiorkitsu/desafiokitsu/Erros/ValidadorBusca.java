package br.com.desafiorkitsu.desafiokitsu.Erros;

import java.util.Set;

public final class ValidadorBusca {

    private static final Set<String> ESCOLHAS = Set.of("anime", "manga");
    private static final Set<String> ATRIBUTOS_ANIME = Set.of(
            "id", "text", "season", "seasonYear", "streamers", "year", "genres", "categories",
            "ageRating", "averageRating", "episodeCount", "episodeLength", "totalLength",
            "subtype", "status", "slug");
    private static final Set<String> ATRIBUTOS_MANGA = Set.of(
            "id", "text", "year", "averageRating", "genres", "categories", "ageRating",
            "subtype", "status", "chapterCount", "volumeCount", "serialization", "slug");
    private static final Set<String> TEMPORADAS = Set.of("winter", "spring", "summer", "fall");
    private static final Set<String> CLASSIFICACOES = Set.of("G", "PG", "R", "R18");
    private static final Set<String> STATUS = Set.of("current", "finished", "tba", "unreleased", "upcoming");
    private static final Set<String> SUBTIPOS_ANIME = Set.of("ONA", "OVA", "TV", "movie", "music", "special");
    private static final Set<String> SUBTIPOS_MANGA = Set.of(
            "doujin", "manga", "manhua", "manhwa", "novel", "oel", "oneshot");

    private ValidadorBusca() {
    }

    public static void validarId(String id) {
        if (id == null || !id.matches("[1-9]\\d{0,9}")) {
            throw new BuscaInvalidaException("O identificador deve ser um número inteiro positivo.");
        }
    }

    public static void validarFiltro(String escolha, String atributo, String valor) {
        if (escolha == null || !ESCOLHAS.contains(escolha)) {
            throw new BuscaInvalidaException("A escolha deve ser anime ou manga.");
        }
        Set<String> atributos = "anime".equals(escolha) ? ATRIBUTOS_ANIME : ATRIBUTOS_MANGA;
        if (atributo == null || !atributos.contains(atributo)) {
            throw new BuscaInvalidaException("O atributo informado não é aceito para esta busca.");
        }
        if (!valorAceito(escolha, atributo, valor)) {
            throw new BuscaInvalidaException("O valor informado não é aceito para o atributo selecionado.");
        }
    }

    public static void validarPaginacao(String limite, String deslocamento) {
        if (limite != null && !limite.matches("([1-9]|1[0-9]|20)")) {
            throw new BuscaInvalidaException("O limite da página deve ser um número inteiro de 1 a 20.");
        }
        if (deslocamento != null && !deslocamento.matches("0|[1-9]\\d{0,7}")) {
            throw new BuscaInvalidaException("O deslocamento da página deve ser um número inteiro entre 0 e 99999999.");
        }
    }

    private static boolean valorAceito(String escolha, String atributo, String valor) {
        if (valor == null || valor.isBlank() || valor.length() > 80) {
            return false;
        }
        switch (atributo) {
            case "season":
                return TEMPORADAS.contains(valor);
            case "ageRating":
                return CLASSIFICACOES.contains(valor);
            case "status":
                return STATUS.contains(valor);
            case "subtype":
                return "anime".equals(escolha) ? SUBTIPOS_ANIME.contains(valor) : SUBTIPOS_MANGA.contains(valor);
            case "averageRating":
                return valor.matches("\\d{1,3}(\\.\\d{1,2})?");
            case "id":
            case "seasonYear":
            case "year":
            case "episodeCount":
            case "episodeLength":
            case "totalLength":
            case "chapterCount":
            case "volumeCount":
                return valor.matches("\\d{1,9}");
            default:
                return valor.matches("[\\p{L}\\p{N}][\\p{L}\\p{N} ._'+-]{0,79}");
        }
    }
}
