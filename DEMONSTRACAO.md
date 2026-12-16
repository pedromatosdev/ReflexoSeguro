# Roteiro de demonstração

## Preparação

1. Abra `ReflexoSeguro` no Android Studio e selecione um emulador Android ou conecte um aparelho com depuração USB.
2. Inicie o backend na pasta `backend` com `npm start`. Para o emulador padrão, o app usa `http://10.0.2.2:3000`; para um aparelho físico, configure o IP do computador em `Api.java` conforme o README.
3. Execute a configuração `app` no Android Studio.

## Apresentação (cerca de 1 minuto)

1. Na tela inicial, informe um apelido e mostre o recorde inicial.
2. Inicie uma partida. Toque em alvos verdes para ganhar pontos; evite as bombas. Mostre o feedback de acerto/erro e o cronômetro.
3. Aguarde o fim do tempo e mostre o diálogo com a pontuação. Escolha voltar à tela inicial.
4. Mostre o recorde atualizado na tela inicial.
5. Abra **Histórico de Jogadas**. Mostre a partida recém-registrada nas últimas partidas e o top 10.
6. No terminal onde o backend roda, mostre os registros `POST /games`, `GET /games/recent` e `GET /games/top`; o JSON persistido fica em `backend/games.json`.

## JSON enviado

```json
{
  "player": "apelido informado no app",
  "date": "data ISO 8601 da partida",
  "score": 50,
  "duration": 30,
  "newRecord": true
}
```

Use uma partida realmente jogada para a gravação da entrega. O app persiste o recorde local mesmo quando não há conexão; o histórico remoto só mostra partidas registradas pela API.
