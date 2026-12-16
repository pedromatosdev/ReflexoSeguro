# Reflexo Seguro

Jogo Android feito em Java e layouts XML. A pessoa joga por 30 segundos: toque nos alvos verdes para ganhar 10 pontos e evite bombas, que tiram 15 pontos. Os objetos aparecem em posições aleatórias e aceleram conforme a pontuação cresce. A partida termina ao zerar o cronômetro; é possível jogar novamente ou voltar à tela inicial.

## Funcionalidades da atividade

- Tela inicial com identidade do jogo, apelido, botão de partida, histórico e recorde.
- Pontuação e cronômetro em tempo real; feedback de acerto/erro; confirmação ao desistir.
- `SharedPreferences` guarda o apelido e o recorde entre execuções.
- `AlertDialog` oferece jogar novamente ou voltar para o início ao final da partida.
- Histórico usa `RecyclerView`: últimas 10 partidas e top 10, com destaques para as três melhores pontuações. Dados chegam da API.
- `HttpURLConnection` faz POST JSON ao encerrar e dois GET para atualizar o histórico. Falhas de rede não impedem jogar nem atualizam o histórico com dados inventados.

## Executar o WebService local

Requer Node.js 18+ e Android Studio com SDK Platform 37 e Build Tools 36.0.0 (configuração usada no build).

```sh
cd backend
npm start
```

A API inicia na porta 3000 e persiste os registros em `backend/games.json`. Endpoints:

- `POST /games` — body JSON: `{"player":"Ana","date":"2026-12-15T12:00:00-03:00","score":50,"duration":30,"newRecord":true}`; retorna 201 e o registro salvo.
- `GET /games/recent?limit=10` — partidas mais recentes.
- `GET /games/top?limit=10` — maiores pontuações.

O app aponta por padrão para `http://10.0.2.2:3000`, o endereço de loopback do computador visto pelo emulador Android. Mantenha a API rodando durante a demonstração. Em um celular físico, altere `BASE_URL` em `app/src/main/java/br/com/reflexoseguro/Api.java` para `http://IP-DO-COMPUTADOR-NA-REDE:3000`; ambos devem estar na mesma rede. Para servidor remoto, use HTTPS e ajuste essa constante. A configuração de cleartext está habilitada para facilitar o teste local.

## Abrir e demonstrar

1. Abra a pasta `ReflexoSeguro` no Android Studio e deixe o Gradle sincronizar as dependências.
2. Inicie o backend e rode o app no emulador.
3. Informe um apelido, jogue uma partida completa e veja o diálogo final.
4. Abra o histórico: os dois GET devem trazer o registro. O POST e as respostas JSON também aparecem nos logs do backend; erros de POST aparecem no Logcat com a tag `API`.
5. Feche e abra novamente o app para conferir o recorde local persistido.

O APK de debug compilado fica em `app/build/outputs/apk/debug/app-debug.apk`. O Android Studio também gerou os arquivos do Gradle Wrapper ao sincronizar o projeto.

O roteiro passo a passo para a demonstração está em [`DEMONSTRACAO.md`](DEMONSTRACAO.md).

## Estrutura

- `app/`: aplicação Android (Java, XML, AppCompat e RecyclerView).
- `backend/`: WebService HTTP Node.js e armazenamento JSON em arquivo.

## Repositório Git

O código-fonte está em [pedromatosdev/ReflexoSeguro](https://github.com/pedromatosdev/ReflexoSeguro). Para clonar o projeto:

```sh
git clone https://github.com/pedromatosdev/ReflexoSeguro.git
```

O arquivo `local.properties` não deve ser versionado, pois contém o caminho local do Android SDK.
