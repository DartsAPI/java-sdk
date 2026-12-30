# Darts API: Java client

The official Java client for the [Darts API](https://dartsapi.com): darts results back to 1994, with three-dart averages, 180s, checkouts, player statistics, head to head, ratings, the Order of Merit, fixtures and live scores.

[Website](https://dartsapi.com) · [Documentation](https://dartsapi.com/documentation) · [Get a free key](https://dartsapi.com/free-api-key) · [Plans](https://dartsapi.com/pricing) · [Support](https://dartsapi.com/support)

```java
DartsAPI darts = new DartsAPI("da_live_...");

for (Row match : darts.matches.yesterday().items()) {
    System.out.println(match.text("winner.name") + " beat " + match.text("loser.name") + " in the " + match.text("event.name"));
}
```

That runs on the free key.

## Contents

- [What the data covers](#what-the-data-covers)
- [Install](#install)
- [Quick start](#quick-start)
- [What the free key opens](#what-the-free-key-opens)
- [Recipes](#recipes): [find a player](#find-a-player) · [head to head](#head-to-head) · [averages, 180s and checkouts](#averages-180s-and-checkouts) · [the Order of Merit](#the-order-of-merit) · [fixtures and live scores](#fixtures-and-live-scores) · [keep a copy in sync](#keep-a-copy-in-sync)
- [Every method](#every-method)
- [Paging](#paging)
- [Errors](#errors)
- [Limits and retries](#limits-and-retries)
- [Settings](#settings)
- [Questions](#questions)

## What the data covers

| | |
|---|---|
| **Results** | Matches from 1994 to yesterday: the tour, the World Championship and other majors, the women's, youth, development and regional events |
| **Statistics** | Three-dart average, first nine, 180s, 140s, checkout percentage, highest checkout, legs won with and against the throw |
| **Players** | Profiles, records, form, splits by year, event level, match length and round, and head to head |
| **Rankings** | The Order of Merit day by day, each season's starting list, and the other ranking tables |
| **Ratings** | A rating for every established player, its history, and the table as it stood on any date |
| **Tournaments** | Every edition of the main tournaments since 1994, with dates, venue, field and prize money |
| **History** | World championships back to 1978 and older televised majors, round by round |
| **Now** | Fixtures with start times, and live scores with averages |

The [coverage page](https://dartsapi.com/documentation/endpoints/coverage) says what is held, season by season.

## Install

Java 11 or newer. Nothing else is installed: it uses Java's own HTTP client.

With Maven, through [JitPack](https://jitpack.io/#DartsAPI/java-sdk):

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.DartsAPI</groupId>
    <artifactId>java-sdk</artifactId>
    <version>v1.0.0</version>
</dependency>
```

With Gradle:

```groovy
repositories { maven { url 'https://jitpack.io' } }
dependencies { implementation 'com.github.DartsAPI:java-sdk:v1.0.0' }
```

## Quick start

1. Get a [free key](https://dartsapi.com/free-api-key). No card is needed.
2. Set it as `DARTS_API_KEY`, or pass it to `new DartsAPI("da_live_...")`.
3. Ask for something:

```java
import com.dartsapi.DartsAPI;
import com.dartsapi.Row;

public class Yesterday {
    public static void main(String[] args) {
        DartsAPI darts = new DartsAPI();
        for (Row m : darts.matches.yesterday().items()) {
            System.out.printf("%s, %s: %s %d - %d %s%n", m.text("event.name"), m.text("round"),
                    m.text("winner.name"), m.whole("winner.score"), m.whole("loser.score"), m.text("loser.name"));
        }
    }
}
```

An answer holds the data, and also tells you about the call. A dot in a name goes inside: `text("winner.name")`. A field that is missing comes back as null, and never stops the program:

```java
Response answer = darts.players.get("pl_VEB8HM");
Row player = answer.data();
player.text("name");                       // "Luke Littler"
player.toMap();                            // every field, as a Map
answer.meta();                             // paging, and what your plan reaches
answer.rateLimit().allowanceRemaining();   // calls left
answer.requestId();                        // quote it to support
```

There are more ready-to-run programs in [`examples/`](examples).

## What the free key opens

15 of the endpoints, marked **Free** in [the table below](#every-method), at 60 calls a minute and 50 a day. Match results on it are yesterday's (UTC). Rankings, tournaments, history lists and player search are open too.

A call your plan does not reach throws `DartsException.UpgradeRequired`, says which plan opens it, and is not counted.

## Recipes

### Find a player

```java
for (Row p : darts.players.search("van gerwen").rows()) {
    System.out.println(p.text("player_id") + " " + p.text("name") + " " + p.text("country_code"));
}
```

Accents and spellings such as "van" are handled for you. Every list and match gives the same `player_id`, so you only look it up once.

### Head to head

```java
Response rivalry = darts.players.headToHead("pl_VEB8HM", "pl_PMAW5J");
for (Row p : rivalry.data().rows("players")) {
    System.out.println(p.text("name") + ": " + p.whole("wins") + " wins");
}
for (Row m : rivalry.items(20)) {
    System.out.println(m.text("played_on") + " " + m.text("winner.name") + " " + m.whole("winner.score") + "-" + m.whole("loser.score"));
}
```

### Averages, 180s and checkouts

```java
Row stats = darts.players.scoring("pl_VEB8HM", Map.of("from", "2026-01-01")).data().row("statistics");
System.out.println(stats.decimal("scoring.three_dart_avg.value"));
System.out.println(stats.decimal("big_scores.count_180.per_match"));
System.out.println(stats.decimal("finishing.checkout_pct.value"));

// one match
for (Row p : darts.matches.statistics("mt_1MR7V3D39Q5CF7P0T4RV").data().rows("players")) {
    System.out.println(p.text("name") + " " + p.decimal("statistics.scoring.three_dart_avg"));
}

// the season's best averages
for (Row r : darts.players.leaders("three_dart_avg", Map.of("season", 2026, "limit", 10)).rows()) {
    System.out.println(r.whole("position") + " " + r.text("name") + " " + r.decimal("three_dart_avg"));
}

// the best single matches held, and a player's titles
for (Row r : darts.players.performances("count_180", Map.of("tier", "majors", "limit", 10)).rows()) {
    System.out.println(r.whole("value") + " 180s, " + r.text("played_on") + ", " + r.text("score"));
}
Row honours = darts.players.titles("pl_PMAW5J").data();
System.out.println(honours.text("name") + ": " + honours.whole("titles") + " titles, " + honours.whole("runner_up") + " finals lost");
```

### The Order of Merit

```java
Row table = darts.rankings.orderOfMerit().data();
for (Row r : table.rows("table").subList(0, 16)) {
    System.out.println(r.whole("position") + " " + r.text("name") + " " + r.whole("prize_money_gbp"));
}

darts.rankings.list("challenge_tour", Map.of("season", 2026));   // one of the other tables
```

### Fixtures and live scores

```java
Response next = darts.matches.fixtures(Map.of("player_id", "pl_VEB8HM", "limit", 1));
Response live = darts.matches.live();
System.out.println(live.meta().row("freshness"));                // when the scores were last read
```

### Keep a copy in sync

`changes` gives everything added or corrected since you last asked:

```java
Response last = null;
for (Response page : darts.matches.changes(savedCursor, Map.of("limit", 500)).pages()) {
    store(page.rows());
    last = page;
}
savedCursor = last.nextCursor();
```

## Every method

Everything but the ids is optional, and goes last as a map with the API's own names: `darts.players.search("van gerwen", Map.of("limit", 10))`. Days are written `2026-10-31`.

Each endpoint links to its own page in the documentation, with every parameter and a real answer. **Paid** is any plan, **Live** any plan with live scores, **Analyst** the Analyst plan, which adds the probability model.

### Competitions and calendar

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `competitions.list()` | [`GET /v1/competitions`](https://dartsapi.com/documentation/endpoints/competitions) | Every competition with its tier | Free |
| `competitions.get(competitionId)` | [`GET /v1/competitions/{competition_id}`](https://dartsapi.com/documentation/endpoints/competition) | One competition and its editions | Paid |
| `competitions.organisers()` | [`GET /v1/organisers`](https://dartsapi.com/documentation/endpoints/organisers) | Tour bodies and what each runs | Paid |
| `competitions.calendar()` | [`GET /v1/calendar`](https://dartsapi.com/documentation/endpoints/calendar) | Editions across a date range | Free |
| `competitions.majors()` | [`GET /v1/major-editions`](https://dartsapi.com/documentation/endpoints/major-editions) | Every edition of the main tournaments since 1994, with venue and prize pool | Free |
| `competitions.majorsIn(year)` | [`GET /v1/major-editions/{year}`](https://dartsapi.com/documentation/endpoints/major-edition-year) | A year's main tournaments, with the prize for each stage | Paid |
| `competitions.coverage()` | [`GET /v1/coverage`](https://dartsapi.com/documentation/endpoints/coverage) | What is held, measured season by season | Free |

### Matches, results and live scores

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `matches.yesterday()` | [`GET /v1/results/yesterday`](https://dartsapi.com/documentation/endpoints/results-yesterday) | Every match finished yesterday in UTC | Free |
| `matches.results()` | [`GET /v1/results`](https://dartsapi.com/documentation/endpoints/results) | Finished matches by date | Free |
| `matches.fixtures()` | [`GET /v1/fixtures`](https://dartsapi.com/documentation/endpoints/fixtures) | The matches to come | Paid |
| `matches.live()` | [`GET /v1/live`](https://dartsapi.com/documentation/endpoints/live) | Matches in play, with scores, averages and how fresh they are | Live |
| `matches.upsets()` | [`GET /v1/upsets`](https://dartsapi.com/documentation/endpoints/upsets) | The biggest upsets of a day, or of a range of up to 31 days, and why each was one | Analyst |
| `matches.get(matchId)` | [`GET /v1/matches/{match_id}`](https://dartsapi.com/documentation/endpoints/match) | One match in full | Paid |
| `matches.preview(matchId)` | [`GET /v1/matches/{match_id}/preview`](https://dartsapi.com/documentation/endpoints/match-preview) | Form, averages and head to head as they stood before the match | Paid |
| `matches.statistics(matchId)` | [`GET /v1/matches/{match_id}/statistics`](https://dartsapi.com/documentation/endpoints/match-statistics) | Each player's averages, 180s, checkouts and legs | Paid |
| `matches.prices(matchId)` | [`GET /v1/matches/{match_id}/prices`](https://dartsapi.com/documentation/endpoints/match-prices) | Every price reading held for a match, from 2016 | Paid |
| `matches.changes()` | [`GET /v1/changes`](https://dartsapi.com/documentation/endpoints/changes) | Everything added or changed since a cursor, oldest first; the last day without one | Paid |

### Players

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `players.search()` | [`GET /v1/players`](https://dartsapi.com/documentation/endpoints/players) | Search and list | Free |
| `players.get(playerId)` | [`GET /v1/players/{player_id}`](https://dartsapi.com/documentation/endpoints/player) | A player's profile and record | Free |
| `players.matches(playerId)` | [`GET /v1/players/{player_id}/matches`](https://dartsapi.com/documentation/endpoints/player-matches) | Every finished match, newest first | Paid |
| `players.form(playerId)` | [`GET /v1/players/{player_id}/form`](https://dartsapi.com/documentation/endpoints/player-form) | Recent form over 5 to 100 matches (20 when left out) | Paid |
| `players.splits(playerId)` | [`GET /v1/players/{player_id}/splits`](https://dartsapi.com/documentation/endpoints/player-splits) | The record split by `year`, `tier`, `race_to` or `round` | Paid |
| `players.scoring(playerId)` | [`GET /v1/players/{player_id}/scoring`](https://dartsapi.com/documentation/endpoints/player-scoring) | Averages, 180s, checkouts and legs on and against the throw | Paid |
| `players.ratings(playerId)` | [`GET /v1/players/{player_id}/ratings`](https://dartsapi.com/documentation/endpoints/player-ratings) | A player's rating, match by match | Paid |
| `players.headToHead(playerId, opponentId)` | [`GET /v1/head-to-head`](https://dartsapi.com/documentation/endpoints/head-to-head) | Two players' record and meetings | Free |
| `players.titles(playerId)` | [`GET /v1/players/{player_id}/titles`](https://dartsapi.com/documentation/endpoints/player-titles) | Every tournament a player has won and every final lost, with totals by kind of event and by year | Paid |
| `players.leaders()` | [`GET /v1/leaders`](https://dartsapi.com/documentation/endpoints/leaders) | A leaderboard | Paid |
| `players.performances()` | [`GET /v1/performances`](https://dartsapi.com/documentation/endpoints/performances) | The best single match performances: averages, 180s, checkouts and more | Paid |

### Rankings

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `rankings.orderOfMerit()` | [`GET /v1/order-of-merit`](https://dartsapi.com/documentation/endpoints/oom-table) | The table on a day, or the newest held | Free |
| `rankings.seasons()` | [`GET /v1/order-of-merit/seasons`](https://dartsapi.com/documentation/endpoints/oom-seasons) | The seasons whose starting list is held, from 2017 | Free |
| `rankings.season(season)` | [`GET /v1/order-of-merit/seasons/{season}`](https://dartsapi.com/documentation/endpoints/oom-season) | Every Tour Card holder at the start of a season | Paid |
| `rankings.lists()` | [`GET /v1/order-of-merit/lists`](https://dartsapi.com/documentation/endpoints/oom-lists) | Every other ranking table held, with its seasons | Free |
| `rankings.list(list)` | [`GET /v1/order-of-merit/lists/{list}`](https://dartsapi.com/documentation/endpoints/oom-list) | One ranking table, such as `challenge_tour` | Paid |

### Ratings

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `ratings.table()` | [`GET /v1/ratings`](https://dartsapi.com/documentation/endpoints/ratings) | The current table, and how well it has forecast | Paid |
| `ratings.snapshot()` | [`GET /v1/ratings/snapshot`](https://dartsapi.com/documentation/endpoints/ratings-snapshot) | The table as it stood on a date, from matches before it only | Analyst |
| `ratings.movers()` | [`GET /v1/ratings/movers`](https://dartsapi.com/documentation/endpoints/ratings-movers) | The biggest risers and fallers over 7 to 365 days (30 when left out) | Paid |

### Editions

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `editions.get(editionId)` | [`GET /v1/editions/{edition_id}`](https://dartsapi.com/documentation/endpoints/edition) | The field, the winner and how complete it is | Paid |
| `editions.standings(editionId)` | [`GET /v1/editions/{edition_id}/standings`](https://dartsapi.com/documentation/endpoints/edition-standings) | League and group tables, Premier League nights included | Paid |
| `editions.titleChances(editionId)` | [`GET /v1/editions/{edition_id}/outrights`](https://dartsapi.com/documentation/endpoints/edition-outrights) | Each player's chance of the title and of reaching each round | Analyst |
| `editions.simulate(draw, rounds)` | [`POST /v1/simulate/bracket`](https://dartsapi.com/documentation/endpoints/simulate-bracket) | The same for a draw of your own | Analyst |

### History

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `history.worldChampionships()` | [`GET /v1/history/world-championships`](https://dartsapi.com/documentation/endpoints/history-championships) | The BDO's from 1978 to 2020 and the WDF's of 2023 and 2024 | Free |
| `history.worldChampionship(year)` | [`GET /v1/history/world-championships/{year}`](https://dartsapi.com/documentation/endpoints/history-championship) | One of them in full, round by round | Paid |
| `history.majors()` | [`GET /v1/history/majors`](https://dartsapi.com/documentation/endpoints/history-majors) | Older televised majors, with their dates | Free |
| `history.majorsIn(year)` | [`GET /v1/history/majors/{year}`](https://dartsapi.com/documentation/endpoints/history-major) | A year's older majors in full, with averages where published | Paid |

### Probability

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `probability.pairing(playerId, opponentId)` | [`GET /v1/probability`](https://dartsapi.com/documentation/endpoints/probability) | Any two players over any length, in legs or in sets | Analyst |
| `probability.match(matchId)` | [`GET /v1/matches/{match_id}/probability`](https://dartsapi.com/documentation/endpoints/match-probability) | The same for a real match, as things stood before it | Analyst |
| `probability.maximums(playerId, opponentId)` | [`GET /v1/props/180s`](https://dartsapi.com/documentation/endpoints/props-180s) | How many 180s a pairing is expected to bring | Analyst |
| `probability.finishing(playerId, opponentId)` | [`GET /v1/props/finishing`](https://dartsapi.com/documentation/endpoints/props-finishing) | The chance of a big checkout or a nine-darter | Analyst |

### Past prices

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `markets.calibration()` | [`GET /v1/markets/calibration`](https://dartsapi.com/documentation/endpoints/markets-calibration) | Implied probability against what happened, in bands of 5 or 10 points | Paid |
| `markets.favourites()` | [`GET /v1/markets/favourites`](https://dartsapi.com/documentation/endpoints/markets-favourites) | How often favourites won, by price and match length | Paid |
| `markets.upsets()` | [`GET /v1/markets/upsets`](https://dartsapi.com/documentation/endpoints/markets-upsets) | The longest-priced winners, and how often outsiders won | Paid |
| `markets.disagreements()` | [`GET /v1/markets/value`](https://dartsapi.com/documentation/endpoints/markets-value) | Past matches where the model and the market disagreed, and which was right | Analyst |
| `markets.formats()` | [`GET /v1/markets/formats`](https://dartsapi.com/documentation/endpoints/markets-formats) | How the length of a match changes how often the favourite wins | Paid |

### Your key

| Call | Endpoint | What it gives | Plan |
|---|---|---|---|
| `account.usage()` | [`GET /v1/usage`](https://dartsapi.com/documentation/endpoints/usage) | The plan, what it reaches, its limits and what is left of them | Free |

Anything else can be reached by its path: `darts.get("/v1/players/{id}/form", Map.of("id", "pl_VEB8HM"))`.

## Paging

Lists come a page at a time. `items()` walks all of them, fetching as it goes, and `rows()` gives only the page in hand:

```java
for (Row m : darts.players.matches("pl_VEB8HM").items()) { ... }      // every match
for (Row m : darts.players.matches("pl_VEB8HM").items(100)) { ... }   // the last 100
for (Response page : darts.players.matches("pl_VEB8HM", Map.of("limit", 200)).pages()) { ... }
```

Each page is one call. `limit` can be up to 200, so ask for more at a time when you want a long list.

## Errors

Every problem is a `DartsException`, which is unchecked. It carries `status()`, `code()` and `requestId()`, and each kind is a class of its own inside it:

| Exception | When |
|---|---|
| `DartsException.Authentication` | No key, or one the API does not know |
| `DartsException.UpgradeRequired` | The endpoint is on a bigger plan (`planNeeded()` names it), or the date is outside your plan's window |
| `DartsException.NotFound` | No such player, match, competition or edition |
| `DartsException.Validation` | A parameter is missing, malformed or unknown; the message names it |
| `DartsException.RateLimited` | Too many calls this minute, and the retries ran out |
| `DartsException.AllowanceUsed` | The day's or month's calls are spent |
| `DartsException.Server` | Something went wrong on the API's side, or the ratings are being rebuilt |
| `DartsException.NoAnswer` | No answer came back |

```java
try {
    Row match = darts.matches.get("mt_1MR7V3D39Q5CF7P0T4RV").data();
} catch (DartsException.NotFound e) {
    System.out.println("No such match");
} catch (DartsException.UpgradeRequired e) {
    System.out.println(e.getMessage() + " " + e.planNeeded());
}
```

The API's own list is on the [errors page](https://dartsapi.com/documentation/guides/errors).

## Limits and retries

- Over the minute's limit, the client waits as long as the API asks, then tries again.
- Server errors and lost connections are tried twice more, with a growing wait.
- A spent allowance, a bad request or a missing plan is thrown at once.
- `rateLimit()` on any answer holds the limits it reported, and `darts.account.usage()` reads them in full.

The limits for each plan are on the [rate limits page](https://dartsapi.com/documentation/guides/rate-limits).

## Settings

```java
DartsAPI darts = DartsAPI.builder()
        .key("da_live_...")                      // or DARTS_API_KEY
        .timeout(Duration.ofSeconds(30))         // for one call
        .retries(2)
        .longestWait(Duration.ofSeconds(60))     // a longer wait is thrown instead
        .build();
```

`transport(...)` takes a sender of your own, for a proxy, another HTTP library, or tests with no network. One client can be shared between threads.

## Questions

**Is there a free darts API?** Yes. A [free key](https://dartsapi.com/free-api-key) reads yesterday's results, the Order of Merit, player profiles, tournaments and history lists, with no card.

**Does it have live darts scores?** Yes, on the plans with live scores, through `darts.matches.live()`. Each answer says how old the scores are.

**How far back do results go?** To 1994 for matches, and to 1978 for world championships.

**Can an AI assistant use it?** Yes. The API has its own [MCP server](https://dartsapi.com/documentation/mcp) for Claude and other assistants.

**Something is wrong or missing.** For the data or your account, use the [support page](https://dartsapi.com/support) and quote the `request_id`. For this client, open an [issue](https://github.com/DartsAPI/java-sdk/issues).

## Licence

The code is MIT licensed, see [LICENSE](LICENSE). The data is under the [API's terms](https://dartsapi.com/terms).
