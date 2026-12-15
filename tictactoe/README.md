# Tic Tac Toe Web Service

SVI web service training – trainee project. A JAX-RS web service that saves every Tic Tac Toe
move to flat files and returns a player's game history.

- Java 8, Jakarta EE 8 (`javax.*`), Payara Micro 5.2022.5
- JAX-RS, JSON-B, CDI and Bean Validation come from Payara (no extra dependencies)

## How to run

Requires a **JDK 8** with `JAVA_HOME` set (the Maven wrapper needs it).

```
./mvnw clean package payara-micro:start
```

On Windows PowerShell, if `JAVA_HOME` is not set:

```
$env:JAVA_HOME = "C:\Program Files\Java\jdk-1.8"
.\mvnw.cmd clean package payara-micro:start
```

| Item     | Value                              |
|----------|------------------------------------|
| Port     | **8081** (the game frontend uses 8080) |
| Base URL | `http://localhost:8081/api/v1`     |
| Health   | `http://localhost:8081/api/v1/health` |

The port is set in `pom.xml` (`payara-micro-maven-plugin` → `commandLineOptions` → `--port 8081`).

## Records folder

Set in `src/main/webapp/WEB-INF/web.xml`:

```xml
<context-param>
    <param-name>records.path</param-name>
    <param-value>C:/tictactoe/records</param-value>
</context-param>
```

At startup a `@WebListener` reads this value and creates the folder if it is missing. If the folder is
deleted while the app runs, it is created again on the next save.

## File formats

All files are UTF-8 text. Files are only ever appended to, never overwritten.

**`records/<gameid>.txt`**: one move per line, comma-delimited:

```
gameid,playerid,playerName,symbol,location,datesave
```

```
e35f5f93-51f7-4854-af72-fccc6f13bb55,5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90,Alice,X,4,2021-11-11 01:00:00
e35f5f93-51f7-4854-af72-fccc6f13bb55,b7e2d9c4-3f1a-4e8b-a6d5-90c3f2e1a4b7,Bob,O,0,2021-11-11 01:00:05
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
| playerName | text   | required, trimmed, 1–20 characters, no comma or line break |
| symbol     | text   | `X` or `O` |
| location   | number | 0–8 |
| datesave   | text   | exactly `yyyy-MM-dd HH:mm:ss`, must be a real date |

## Endpoints

Every response is JSON and has a `msg` field.

| Method | Path | Purpose |
|--------|------|---------|
| GET  | `/api/v1/health` | Health check |
| POST | `/api/v1/games/save` | Save one move |
| GET  | `/api/v1/games/{gameid}` | Moves of a game, sorted by datesave ascending |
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
  "playerName": "Alice",
  "symbol": "X",
  "location": 4,
  "datesave": "2021-11-11 01:00:00"
}
```

| Code | Body | When |
|------|------|------|
| 200 | `{"msg":"Record saved."}` | saved |
| 400 | `{"msg":"Record could not be saved."}` | body missing or not JSON, field missing/blank, bad UUID, symbol not X/O, location not 0–8, bad date, bad playerName, **cell already taken in that game** |
| 500 | `{"msg":"The server ran into an unexpected exception."}` | e.g. a file could not be written |

Turn order is **not** checked (the frontend enforces it); otherwise one failed save would block every later move.

### GET /api/v1/games/{gameid}

```json
{
  "list": [
    {
      "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55",
      "playerid": "5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90",
      "playerName": "Alice",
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
| 404 | `{"msg":"Record not found."}` | no such game file (also if deleted while running, or the ID is not a UUID) |
| 500 | `{"msg":"The server ran into an unexpected exception."}` | unexpected error |

### GET /api/v1/players/{playerid}/games

Optional query parameters: `page` (default 1) and `size` (default 10). With neither, all games are
returned (`page` 1, `size` = total).

```
GET /api/v1/players/5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90/games?page=1&size=10
```

```json
{
  "list": [
    { "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55" },
    { "gameid": "0c6a4e2b-7d9f-4b1e-8a3c-5f2e9d7b6a14" }
  ],
  "page": 1,
  "size": 10,
  "total": 2,
  "msg": "Records found."
}
```

| Code | Body | When |
|------|------|------|
| 200 | as above | player file found (a page past the end gives an empty `list`) |
| 400 | `{"msg":"Record could not be saved."}` | `page` or `size` < 1 or not a whole number |
| 404 | `{"msg":"Record not found."}` | no such player file |
| 500 | `{"msg":"The server ran into an unexpected exception."}` | unexpected error |

### Other errors

| Case | Code | msg |
|------|------|-----|
| Unknown URL | 404 | Record not found. |
| Wrong HTTP method (e.g. DELETE) | 405 | Record could not be saved. |

## CORS

Allowed origins: `http://localhost:8080` and `http://127.0.0.1:5500`. Methods `GET, POST, OPTIONS`,
header `Content-Type`. `OPTIONS` preflight requests are answered with 200.

## Thread safety

Each record file has its own lock. Checking "is this cell free?" and appending the move happen under
the same game lock, so two simultaneous moves can never take the same cell, and a game ID is never
written twice to a player file.

## Postman

Import `postman/tictactoe.postman_collection.json` and run it with the Collection Runner (in order).
It covers every endpoint and the error cases; each run uses fresh UUIDs.

## Package structure

```
com.svi.tictactoe
├── config        TicTacToeApplication (@ApplicationPath "api"), RecordsPathListener (@WebListener),
│                 RecordsConfig (records folder holder), CorsFilter
├── constants     ApiPaths (URL segments), AppConstants (file format, limits, CORS)
├── controller    HealthController, GameController, PlayerController (no logic, only call services)
├── dto           SaveMoveRequest, MessageResponse, MoveResponse, GameMovesResponse,
│                 GameIdResponse, PlayerGamesResponse
├── enums         Symbol (X, O), ErrorMessage (status code + msg)
├── exceptions    InvalidRecordException (400), RecordNotFoundException (404)
├── mappers       ExceptionMappers = global error handling (400 / 404 / 500 as JSON)
├── model         Move
├── repository    GameRepository, PlayerRepository
│   └── impl      FileGameRepository, FilePlayerRepository (flat-file I/O only)
├── service       GameService, PlayerService
│   └── impl      GameServiceImpl, PlayerServiceImpl (all business logic and validation)
└── utils         DateUtils, FileUtils, LockUtils, ResponseUtils, ValidationUtils
```

Flow: controller → service → repository, wired with `@Inject`.
