# Tic Tac Toe Web Service

SVI web service training – trainee project. A JAX-RS web service that saves every Tic Tac Toe
move to flat files and returns a player's game history.

- Java 8, Jakarta EE 8 (`javax.*`), Payara Micro 5.2022.5
- JAX-RS, JSON-B, CDI and Bean Validation come from Payara (no extra dependencies)

## Project structure

```
.
├── .mvn/wrapper/                 Maven wrapper settings
├── mvnw, mvnw.cmd                Maven wrapper scripts
├── pom.xml
├── postman/
│   └── tictactoe.postman_collection.json   Postman Collection v2.1
└── src/main/
    ├── java/com/svi/
    │   ├── config        TicTacToeApplication (@ApplicationPath "api/v1"), AppConfig, CorsFilter
    │   ├── constant      ApiPaths (URL segments), AppConstants (file format, limits, config keys)
    │   ├── controller    HealthController, GameController, PlayerController
    │   ├── dto
    │   │   ├── request   SaveMoveRequest (with Bean Validation constraints)
    │   │   └── response  MessageResponse, MoveResponse, GameMovesResponse,
    │   │                 GameIdResponse, PlayerGamesResponse
    │   ├── enums         Symbol (X, O), ResponseMessage (HTTP status + msg)
    │   ├── exception     InvalidRecordException (400), RecordNotFoundException (404)
    │   │   └── handler   JAX-RS ExceptionMappers: every error becomes {"msg": ...} JSON
    │   ├── mapper        MoveMapper, PlayerGamesMapper (request/model/response conversion)
    │   ├── model         Move
    │   ├── repository    GameRepository, PlayerRepository
    │   │   └── impl      FileGameRepository, FilePlayerRepository (flat-file I/O only)
    │   ├── service       GameService, PlayerService
    │   │   └── impl      GameServiceImpl, PlayerServiceImpl (business logic)
    │   ├── util          DateUtils, FileUtils, LockUtils, RecordUtils, ResponseUtils
    │   └── validation    @ValidDateTime + its validator (real date, yyyy-MM-dd HH:mm:ss)
    └── webapp/
        ├── WEB-INF/web.xml   default configuration (records folder, CORS origins)
        └── index.html
```

Flow: **controller → service → repository**, wired with CDI constructor injection.

| Layer | Does | Does not |
|-------|------|----------|
| Controller | binds the request, validates it (`@NotNull @Valid`, typed `UUID` path params, `@Min` query params), calls the service, returns a response DTO | contain business rules or file I/O |
| Service | business rules: cell already taken, one game ID per player, sorting by `datesave`, pagination | read or write files |
| Repository | reads and appends the `.txt` files | know about HTTP or DTOs |

## How to run

Requires a **JDK 8 or 11** with `JAVA_HOME` set (the Maven wrapper needs it).

```
./mvnw clean package payara-micro:start
```

On Windows PowerShell:

```
$env:JAVA_HOME = "C:\Program Files\Java\jdk-1.8"
.\mvnw.cmd clean package payara-micro:start
```

If Maven fails with `PKIX path building failed` (the network inspects HTTPS traffic), let Java use
the Windows certificate store (JDK 11 or newer):

```
$env:MAVEN_OPTS = "-Djavax.net.ssl.trustStoreType=Windows-ROOT"
```

| Item     | Value                                    |
|----------|------------------------------------------|
| Port     | **8081** (the game frontend uses 8080)   |
| Base URL | `http://localhost:8081/api/v1`           |
| Health   | `http://localhost:8081/api/v1/health`    |

The port is set in `pom.xml` (`payara-micro-maven-plugin` → `commandLineOptions` → `--port 8081`).

## Configuration

Nothing machine-specific is hard-coded in Java. Every setting is read once at startup, in this order
(the first one that is set wins):

1. JVM system property
2. Environment variable
3. `context-param` in `src/main/webapp/WEB-INF/web.xml`
4. Built-in default

| Setting | System property | Environment variable | web.xml param | Default |
|---------|-----------------|----------------------|---------------|---------|
| Records folder | `tictactoe.records.path` | `TICTACTOE_RECORDS_PATH` | `records.path` | `${user.home}/tictactoe-webservice/records` |
| Allowed CORS origins (comma-separated) | `tictactoe.cors.allowed-origins` | `TICTACTOE_CORS_ALLOWED_ORIGINS` | `cors.allowed-origins` | none |

`${name}` in a value is replaced by the system property or environment variable of that name.
`web.xml` ships with `http://localhost:8080,http://127.0.0.1:5500` as the approved frontend origins.

Example: use another records folder without changing any file (PowerShell):

```
$env:TICTACTOE_RECORDS_PATH = "D:\tictactoe\records"
.\mvnw.cmd clean package payara-micro:start
```

The records folder is created at startup if it is missing, and again on the next save if it is
deleted while the app runs.

## File formats

All files are UTF-8 text. Files are only ever appended to, never overwritten.

**`records/<gameid>.txt`**: one move per line, comma-delimited:

```
gameid,playerid,playerName,symbol,location,datesave
```

```
e35f5f93-51f7-4854-af72-fccc6f13bb55,5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90,Player 1,X,4,2021-11-11 01:00:00
e35f5f93-51f7-4854-af72-fccc6f13bb55,b7e2d9c4-3f1a-4e8b-a6d5-90c3f2e1a4b7,Player 2,O,0,2021-11-11 01:00:05
```

**`records/<playerid>.txt`**: one game ID per line. A game is written only once, however many moves
the player makes in it.

```
e35f5f93-51f7-4854-af72-fccc6f13bb55
0c6a4e2b-7d9f-4b1e-8a3c-5f2e9d7b6a14
```

| Field      | Type   | Rule |
|------------|--------|------|
| gameid     | text   | UUID (stored lower-case) |
| playerid   | text   | UUID (stored lower-case) |
| playerName | text   | required, 1–20 characters after trimming, no comma or line break (stored trimmed) |
| symbol     | text   | `X` or `O` |
| location   | number | 0–8 (cells numbered left to right, top to bottom, starting at 0) |
| datesave   | text   | exactly `yyyy-MM-dd HH:mm:ss`, must be a real date |

Game files and player files share the `records` folder and are both named `<id>.txt`, so one ID
can never be both a game and a player:

- `gameid` and `playerid` of a move must be different.
- A `gameid` that already names a player file, or a `playerid` that already names a game file, is
  refused with 400. The kind of an existing file is read from its first line (a bare UUID means a
  player file).
- Reading a player file as a game, or a game file as a player, gives 404.

## Endpoints

Every response is JSON and has a `msg` field.

| Method | Path | Purpose |
|--------|------|---------|
| GET  | `/api/v1/health` | Health check |
| POST | `/api/v1/games/save` | Save one move |
| GET  | `/api/v1/games/{gameid}` | Moves of a game, sorted by `datesave` ascending |
| GET  | `/api/v1/players/{playerid}/games` | Games of a player (optional `page`, `size`) |

### GET /api/v1/health

```
200 {"msg":"OK"}
```

### POST /api/v1/games/save

Headers: `Content-Type: application/json`, `Accept: application/json`

```json
{
  "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55",
  "playerid": "5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90",
  "playerName": "Player 1",
  "symbol": "X",
  "location": 4,
  "datesave": "2021-11-11 01:00:00"
}
```

| Code | Body | When |
|------|------|------|
| 200 | `{"msg":"Record saved."}` | saved |
| 400 | `{"msg":"Record could not be saved."}` | body missing or not JSON, field missing, bad UUID, bad playerName, symbol not X/O, location not 0–8, bad date, **cell already taken in that game**, `gameid` equal to `playerid`, `gameid` already used by a player, `playerid` already used by a game |
| 415 | `{"msg":"Unsupported media type. Use application/json."}` | `Content-Type` is not `application/json` |
| 500 | `{"msg":"The server ran into an unexpected exception."}` | e.g. a file could not be written |

Turn order is **not** checked (the frontend enforces it); otherwise one failed save would block every later move.

### GET /api/v1/games/{gameid}

```json
{
  "list": [
    {
      "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55",
      "playerid": "5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90",
      "playerName": "Player 1",
      "symbol": "X",
      "location": 4,
      "datesave": "2021-11-11 01:00:00"
    }
  ],
  "msg": "Records found."
}
```

| Code | Body | When |
|------|------|------|
| 200 | as above | game file found |
| 404 | `{"msg":"Record not found."}` | no such game file, `gameid` is not a UUID, or the ID belongs to a player |
| 500 | `{"msg":"The server ran into an unexpected exception."}` | unexpected error |

### GET /api/v1/players/{playerid}/games

```json
{
  "list": [
    { "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55" },
    { "gameid": "0c6a4e2b-7d9f-4b1e-8a3c-5f2e9d7b6a14" }
  ],
  "msg": "Records found."
}
```

Pagination is optional. With `page` (default 1) and/or `size` (default 10), only that page is
returned, and the body also has `page`, `size` and `total`:

```
GET /api/v1/players/5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90/games?page=1&size=10
```

| Code | Body | When |
|------|------|------|
| 200 | as above | player file found (a page past the end gives an empty `list`) |
| 400 | `{"msg":"Record could not be saved."}` | `page` or `size` is less than 1 |
| 404 | `{"msg":"Record not found."}` | no such player file, `playerid` is not a UUID, the ID belongs to a game, or `page`/`size` is not a number |
| 500 | `{"msg":"The server ran into an unexpected exception."}` | unexpected error |

### Other errors

JAX-RS errors keep their HTTP status; only the body is replaced by `{"msg": ...}`.

| Case | Code | msg |
|------|------|-----|
| Unknown URL | 404 | Record not found. |
| Wrong HTTP method (e.g. DELETE) | 405 | Method Not Allowed |
| Wrong `Content-Type` | 415 | Unsupported media type. Use application/json. |

## CORS

Only the configured origins (see [Configuration](#configuration)) get CORS headers. Methods
`GET, POST, OPTIONS`, headers `Content-Type, Accept`. `OPTIONS` preflight requests are answered with 200.

## Thread safety

Each record file has its own lock, keyed by the file's ID (`LockUtils`). A save takes the locks of
both its game file and its player file, always in sorted order so two requests can never wait for
each other forever. Checking the IDs, checking "is this cell free?" and appending happen under those
locks, so two simultaneous moves can never take the same cell, a game ID is never written twice to
a player file, and a game and a player can never end up in the same file.

A lock lives only while it is in use: `LockUtils` counts the threads holding or waiting for each lock
and removes it from memory when the count drops to zero, so the lock map does not grow with every
game and player ever saved.

## Postman

The whole collection is one file: `postman/tictactoe.postman_collection.json` (Collection v2.1).

1. In Postman click **Import**, then choose `postman/tictactoe.postman_collection.json`.
2. The collection variable `baseUrl` is `http://localhost:8081/api/v1`. Change it if your port differs.
3. Start the service, then run the collection with the **Collection Runner** in order.

`2. Save a move` creates fresh UUIDs on every run, which the later folders use. The 39 requests
cover every endpoint, every 400/404/415 case and the CORS behaviour, and each request has tests.
