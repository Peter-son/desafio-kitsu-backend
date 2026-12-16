# Desafio Kitsu - Firedev IT

## 🖥️⚙️ Tecnologias/Recursos:

![Java 17 Temurin](https://img.shields.io/badge/Java-17%20Temurin-orange?logo=openjdk&logoColor=white&link=https://adoptium.net/temurin/releases/?version=17)
![Spring Boot v2.5.2](https://img.shields.io/badge/Spring%20boot-v2.5.2-green?style=flat&logo=springboot?link=https://spring.io/blog/2022/09/22/spring-boot-2-6-12-available-now&link=https://spring.io/blog/2022/09/22/spring-boot-2-6-12-available-now)
![Swagger Springfox 3.0.0](https://img.shields.io/badge/Swagger-Springfox%203.0.0-85EA2D?logo=swagger&logoColor=white&link=https://springfox.github.io/springfox/)
![PostgreSQL 15](https://img.shields.io/badge/PostgreSQL-15-9cf?logo=PostgreSQL?link=https://www.postgresql.org/docs/current/release-15.html&link=https://www.postgresql.org/docs/current/release-15.html)
![Docker Compose](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white&link=https://docs.docker.com/compose/)
![Lombok v1.18.24](https://img.shields.io/badge/Lombok-v1.18.24-red?link=https://projectlombok.org/download&link=https://projectlombok.org/download)
![Visual Studio Code v1.72.0](https://img.shields.io/badge/Visual%20Studio%20Code-v1.72.0-blue?logo=Visual%20Studio%20Code&logoColor=blue&link=https://code.visualstudio.com/updates/v1_72)
![Thunder Client v1.20.0](https://img.shields.io/badge/Thunder%20Client-v1.20.0-blueviolet?link=https://marketplace.visualstudio.com/items?itemName=rangav.vscode-thunder-client&link=https://marketplace.visualstudio.com/items?itemName=rangav.vscode-thunder-client)

# Descrição:

Projeto desenvolvido com a linguagem de programação Java, orientada a objetos, para o desafio Kitsu, com foco em aplicação backend, da empresa Firedev IT. O sistema realiza consultas na API https://kitsu.docs.apiary.io, permitindo o acompanhamento de determinadas informações sobre animes, mangas e episódios.

# :hammer: Funcionalidades do projeto:

- `Descrição de um anime:` busca e retorno de informações de um anime;
- `Animes em alta:` busca e retorno de animes mais populares;
- `Filtragem de um anime ou manga:` busca e retorno de um anime ou manga com filtros;
- `Descrição de um manga:` busca e retorno de informações de um manga;
- `Mangas em alta:` busca e retorno dos mangas mais populares;
- `Descrição de um episódio de um anime:` busca e retorno de informações de um episódio específico;
- `Estrutura no banco de dados:` salva as buscas do usuário, bem como gera um relatório de itens mais pesquisados.

# 🎯 Inicialização do projeto:

- `Spring initializr:` [site usado para inicializar o projeto com as respectivas dependências](https://start.spring.io/);
![spring initializr](https://user-images.githubusercontent.com/75283449/198111889-eda0bff1-652c-407a-b36e-c31265383841.png)

## 📑 Dependências:

- `spring-boot-starter-parent 2.5.2:` fornece configurações iniciais e uma arquitetura com dependências essenciais para inicialização do Spring Boot, juntamente com um gerenciamento de plugins para aplicativos construídos com Maven;
- `spring-boot-starter-web:` para construção de aplicações web, incluindo RESTful, usando Spring MVC;
- `spring-boot-starter-webflux:` para construir aplicativos WebFlux usando o suporte Reactive Web do Spring Framework;
- `spring-boot-devtools:` para gerenciar melhor o tempo de desenvolvimento no Spring Boot, por meio de padrões de propriedade, reinicialização automática, liveReload, túnel de depuração remota, atualização e reinicialização remota;
- `Lombok v1.18.24:` biblioteca Java aplicável à redução de código, que, por meio de anotações, indica ao compilador, em meio a um processo, uma maneira de elaborar o código automaticamente;
- `postgresql:` o driver do PostgreSQL JDBC4;
- `spring-boot-starter-data-jpa:` para usar Spring Data JPA com Hibernate.

# 🛠️ Instruções necessárias para abrir e executar o projeto:

## 📥 Instalar:

- `Editor de código:` [Visual Studio Code v1.72.0](https://code.visualstudio.com/updates/v1_72);
- `Docker` e `Docker Compose`: a API sobe na imagem Eclipse Temurin 17 e o PostgreSQL 15 sobe no mesmo Compose. JDK e PostgreSQL locais não são necessários para executar o projeto.

### 🖇️ Extensões:

- `Spring Boot Extension Pack:` [coleção de extensões para desenvolver e implantar o aplicativo Spring Boot](https://marketplace.visualstudio.com/items?itemName=Pivotal.vscode-boot-dev-pack);
- `Extension Pack for Java:` [coleção de extensões populares que podem ajudar a escrever, testar e depurar aplicativos Java no Visual Studio Code](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack);
- `Thunder Client:` [é uma extensão de cliente leve para construir e testar APIs REST](https://marketplace.visualstudio.com/items?itemName=rangav.vscode-thunder-client).

## 📁 Acesso ao projeto:

### Para baixar o projeto, basta escolher uma das alternativas abaixo:

- `Git clone, copie o código a seguir:` https://github.com/Peter-son/desafio-kitsu-backend.git
- `Abrir com o GitHub para Desktop:` x-github-client://openRepo/https://github.com/Peter-son/desafio-kitsu-backend
- `Baixar a pasta do projeto compactado:` https://github.com/Peter-son/desafio-kitsu-backend/archive/refs/heads/main.zip

Após realizar o download do projeto, é necessário procurar o local onde o mesmo está (se o projeto estiver compactado em formato ZIP, é indispensável extraí-lo, para que o Visual Studio Code consiga reconhecê-lo).

## 🐳 Execução com Docker

Na raiz do repositório, copie o exemplo de variáveis e defina uma senha. `POSTGRES_PASSWORD` e `SPRING_DATASOURCE_PASSWORD` precisam ser iguais, assim como o usuário do banco e `SPRING_DATASOURCE_USERNAME`. O arquivo `.env` fica apenas na máquina.

```bash
cp .env.example .env
docker compose up --build
```

O Compose cria o banco `desafioKitsu`. A aplicação fica em http://localhost:8080 e o Swagger em http://localhost:8080/swagger-ui/index.html.

O PostgreSQL escuta em duas portas, com papéis diferentes:

- Na máquina, para um SGBD: `localhost` na porta `5432` (`POSTGRES_PORT` no `.env`). A publicação fica só em `127.0.0.1`.
- Na rede do Compose, para a API: hostname `postgres`, porta `5432`. A URL da aplicação é `jdbc:postgresql://postgres:5432/desafioKitsu` e não usa `localhost`.

Para conectar no DBeaver, pgAdmin ou outro cliente, use o host `localhost`, a porta `5432`, o banco `desafioKitsu`, o usuário `kitsu` e a senha de `POSTGRES_PASSWORD` no `.env`.

O botão Run do Spring Boot Dashboard ainda usa um JDK local, quando houver um configurado. A execução deste projeto é `docker compose up --build`.

## Testes

Na raiz do repositório, o comando abaixo executa todas as classes de teste com Java 17, sem JDK local. O banco desses testes é o H2 em memória; o PostgreSQL do Compose não é necessário.

```bash
docker run --rm -v "$PWD/desafio_Kitsu/desafio-kitsu":/src -w /src maven:3.9-eclipse-temurin-17 mvn -B test
```

## Tratamento de exceções

As buscas recusam parâmetros inesperados antes de consultar a Kitsu, para não estourar erros genéricos. O tratamento fica no pacote `br.com.desafiorkitsu.desafiokitsu.Erros` e segue esta ordem:

- `ValidadorBusca` confere o identificador, a escolha (`anime` ou `manga`), o atributo, o valor e a paginação das listas (`page[limit]` de 1 a 20 e `page[offset]` de 0 a 99999999).
- Um parâmetro recusado gera `BuscaInvalidaException`. Uma busca sem resultado gera `RecursoNaoEncontradoException`.
- `TratamentoErrosBusca` recebe essas exceções e também as falhas do cliente HTTP da Kitsu.
- A resposta sai em `ErroResposta`, com `status`, `erro` e `mensagem`.

Códigos usados:

- `422` quando o parâmetro não é aceito, ou quando a Kitsu recusa a consulta com outro erro 4xx;
- `404` quando o identificador é válido e não há resultado, inclusive se a Kitsu responder 404;
- `502` quando a Kitsu não responde ou devolve erro 5xx.

Exemplo de resposta para um identificador inválido:

```json
{
  "status": 422,
  "erro": "Unprocessable Entity",
  "mensagem": "O identificador deve ser um número inteiro positivo."
}
```

## 🔍 Funcionamento das consultas:

Após executar o projeto e esperar que o mesmo complete o processo de execução, é necessário abrir o link do Swagger http://localhost:8080/swagger-ui/index.html em um navegador, para uma consulta com uma interface simplificada.

> :construction: Na interface do Swagger, na opção de consulta '/desafio/filtrando/{escolha}/{atributo}/{valor}', por algum motivo, as informações são apresentadas em ordem alfabética (atributo, escolha e valor); entretanto, a ordem definida no método, que deve ser a ordem de preenchimento, é 'escolha, atributo e valor'. Exemplo: 'anime/categories/adventure' ou 'manga/chapterCount/4'. :construction:

> :construction: Para realizar as consultas na opção '/desafio/episodio/{id}', o id informado deverá ser um número acima de 27, pois não existem valores abaixo desse número disponíveis na API Kitsu. :construction:

Também é possível realizar as consultas (de uma maneira menos simplificada) na extensão do Thunder Client (na barra esquerda ou apertando o atalho 'Ctrl+shift+R'), adicionar um 'new request' (no botão azul superior esquerdo), aplicar um dos comandos de busca (que estão listados logo abaixo) e, por fim, clicar em 'send', para que a consulta seja aplicada. Demonstração a seguir:
![instruções](https://user-images.githubusercontent.com/75283449/198377786-d5a069c1-ca51-4ba4-84f7-da474ffdea8c.gif)

- `Para obter informações de um anime, é necessário executar o projeto e colocar o seguinte link no Thunder Client:` http://localhost:8080/desafio/anime/id (onde o {id} deverá ser substituído por um número inteiro)
![animeId](https://user-images.githubusercontent.com/75283449/197931017-e4cce527-d2cd-48fc-b189-0c192f84bad1.png)
- `Para obter os animes mais populares, é necessário executar o projeto e colocar o seguinte link no Thunder Client:` http://localhost:8080/desafio/animesAlta. A rota aceita os parâmetros opcionais `page[limit]` (de 1 a 20) e `page[offset]` (de 0 a 99999999) para pedir mais itens. Sem eles, a primeira página traz 10 itens. Exemplo: http://localhost:8080/desafio/animesAlta?page[limit]=20&page[offset]=20
![animesAlta](https://user-images.githubusercontent.com/75283449/198038239-9aade65d-79e3-4316-819a-c6aab30dbc00.png)
- `Para obter informações de um manga, é necessário executar o projeto e colocar o seguinte link no Thunder Client:` http://localhost:8080/desafio/manga/id (onde o {id} deverá ser substituído por um número inteiro)
![mangId](https://user-images.githubusercontent.com/75283449/198038728-1a09d2d4-d226-467d-8e24-e40985a71005.png)
- `Para obter os mangas mais populares, é necessário executar o projeto e colocar o seguinte link no Thunder Client:` http://localhost:8080/desafio/mangasAlta. A paginação usa os mesmos parâmetros `page[limit]` e `page[offset]`. Exemplo: http://localhost:8080/desafio/mangasAlta?page[limit]=10&page[offset]=10  
![mangasAlta](https://user-images.githubusercontent.com/75283449/198038868-a3f1ba4b-05dd-4a1c-8a02-be27126c5df1.png)
- `Para obter informações filtradas de um anime ou manga, é necessário executar o projeto e colocar o seguinte link no Thunder Client:` http://localhost:8080/desafio/anime/filtrando/escolha/atributo/valor ou http://localhost:8080/desafio/manga/filtrando/escolha/atributo/valor
(onde {escolha} deverá ser substituído pela palavra 'anime' ou 'manga', da mesma forma que {atributo} e {valor} correspondentes ao tipo escolhido). Os mesmos parâmetros `page[limit]` e `page[offset]` paginam o resultado. Exemplo: http://localhost:8080/desafio/filtrando/anime/categories/adventure?page[limit]=20&page[offset]=20. A estrutura utilizada para o retorno das informações (classes e variáveis) é a mesma abordada para o retorno de animes. Para fins de simplificação, é recuperada apenas parte das informações sobre 'manga'.

Exemplo de filtros por texto:

![filtroTexto](https://user-images.githubusercontent.com/75283449/198047017-963b4204-84b4-473e-9830-6d6b4822f3f6.png)

Exemplos de filtros para anime:

![filtrosAnime](https://user-images.githubusercontent.com/75283449/198041686-e0854c9f-341b-4ca2-87fe-989292a29fb5.png)

Exemplo de uso: http://localhost:8080/desafio/filtrando/anime/categories/adventure
![filtraAnime](https://user-images.githubusercontent.com/75283449/198044826-0b3ce64c-bc54-46fd-ac66-ae69592b9e74.png)

Exemplos de filtros para manga: 

![filtroManga](https://user-images.githubusercontent.com/75283449/198046265-68c69c05-5caa-4594-9fec-24770fe5d0f7.png)

Exemplo de uso: http://localhost:8080/desafio/filtrando/manga/chapterCount/4
![filtraManga](https://user-images.githubusercontent.com/75283449/198046398-21187a81-d8af-4716-a0e3-e0e71b129953.png)

- `Para obter informações de um episódio de um anime específico, é necessário executar o projeto e colocar o seguinte link no Thunder Client:` http://localhost:8080/desafio/episodio/id (onde o {id} deverá ser substituído por um número inteiro acima de 27). A estrutura utilizada para o retorno das informações (classes e variáveis) é a mesma abordada para o retorno de animes. Para fins de simplificação, é recuperada apenas parte das informações sobre 'episodes'.
![episodioId](https://user-images.githubusercontent.com/75283449/198101666-b2b0943b-ba66-4764-aa93-c31055c65a4b.png)
- `Para obter o relatório dos itens mais pesquisados (salvos no banco de dados), é necessário executar o projeto e colocar o seguinte link no Thunder Client:` http://localhost:8080/desafio/itensPesquisados
![itensPesquisados](https://user-images.githubusercontent.com/75283449/198048130-8e834be6-9f6e-4925-b432-2fd8de98220b.png)
- `Estrutura no banco de dados:` o Compose cria a base 'desafioKitsu'. Para abri-la em um SGBD, conecte-se em `localhost:5432` com o usuário e a senha do `.env`. A tabela e as colunas são geradas automaticamente pelo Hibernate, caso ainda não estejam disponíveis, gerando um identificador automático 'id' e registrando o momento em que as pesquisas são feitas, segundo o padrão internacional ISO 8601 para representação de data e hora. Elas são salvas conforme o horário de Greenwich; para saber o momento exato em que o registro foi feito, basta subtrair 3 horas, de acordo com o fuso horário de Brasília. Também são salvos o título e o tipo (anime, manga ou episódio), de acordo com a pesquisa realizada.
![banco de dados](https://user-images.githubusercontent.com/75283449/198049501-f1efd5bd-1bfd-4ad5-8139-5fd0f82b28b8.png)
