package com.dartsapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import org.junit.jupiter.api.Test;

class DartsAPITest {
    /** Answers what it is told to, and keeps what it was asked. No network and no key. */
    static final class Fake implements Transport {
        final Deque<Object> answers = new ArrayDeque<>();
        final List<String> asked = new ArrayList<>();
        final List<Map<String, String>> headers = new ArrayList<>();
        String body;

        Fake say(int status, String text, String... h) {
            Map<String, String> m = new java.util.HashMap<>();
            for (int i = 0; i < h.length; i += 2) m.put(h[i], h[i + 1]);
            answers.add(new Result(status, m, text.getBytes(StandardCharsets.UTF_8)));
            return this;
        }

        @Override public Result send(String method, String url, Map<String, String> h, byte[] b) throws IOException {
            asked.add(method + " " + url.replace(DartsAPI.BASE_URL, ""));
            headers.add(h);
            body = b == null ? null : new String(b, StandardCharsets.UTF_8);
            Object a = answers.isEmpty() ? new Result(200, null, "{\"data\":[],\"meta\":{}}".getBytes(StandardCharsets.UTF_8)) : answers.poll();
            if (a instanceof IOException) throw (IOException) a;
            return (Result) a;
        }
    }

    final Fake fake = new Fake();
    final DartsAPI client = DartsAPI.builder().key("test-key").longestWait(Duration.ofSeconds(2)).transport(fake).build();

    void asks(String wanted, Supplier<Response> call) {
        fake.asked.clear();
        call.get();
        assertEquals(wanted, fake.asked.get(0));
    }

    @Test void everyMethodAsksForItsOwnAddress() {
        asks("GET /v1/competitions", () -> client.competitions.list());
        asks("GET /v1/competitions?q=7", () -> client.competitions.list(Map.of("q", 7)));
        asks("GET /v1/competitions?q=q%2Fx", () -> client.competitions.list("q/x"));
        asks("GET /v1/competitions?q=q%2Fx&organiser=7", () -> client.competitions.list("q/x", Map.of("organiser", 7)));
        asks("GET /v1/competitions/competition_id%2Fx", () -> client.competitions.get("competition_id/x"));
        asks("GET /v1/organisers", () -> client.competitions.organisers());
        asks("GET /v1/calendar", () -> client.competitions.calendar());
        asks("GET /v1/calendar?from=7", () -> client.competitions.calendar(Map.of("from", 7)));
        asks("GET /v1/calendar?from=from%2Fx&to=to%2Fx", () -> client.competitions.calendar("from/x", "to/x"));
        asks("GET /v1/calendar?from=from%2Fx&to=to%2Fx&status=7", () -> client.competitions.calendar("from/x", "to/x", Map.of("status", 7)));
        asks("GET /v1/major-editions", () -> client.competitions.majors());
        asks("GET /v1/major-editions?major=major%2Fx", () -> client.competitions.majors("major/x"));
        asks("GET /v1/major-editions/2026", () -> client.competitions.majorsIn(2026));
        asks("GET /v1/major-editions/2026?major=7", () -> client.competitions.majorsIn(2026, Map.of("major", 7)));
        asks("GET /v1/coverage", () -> client.competitions.coverage());
        asks("GET /v1/coverage?season=7", () -> client.competitions.coverage(Map.of("season", 7)));
        asks("GET /v1/editions/edition_id%2Fx", () -> client.editions.get("edition_id/x"));
        asks("GET /v1/editions/edition_id%2Fx/standings", () -> client.editions.standings("edition_id/x"));
        asks("GET /v1/editions/edition_id%2Fx/outrights", () -> client.editions.titleChances("edition_id/x"));
        asks("POST /v1/simulate/bracket", () -> client.editions.simulate(List.of("pl_VEB8HM", "pl_PMAW5J"), List.of(Map.of("legs", 6))));
        asks("GET /v1/players", () -> client.players.search());
        asks("GET /v1/players?q=7", () -> client.players.search(Map.of("q", 7)));
        asks("GET /v1/players?q=q%2Fx", () -> client.players.search("q/x"));
        asks("GET /v1/players?q=q%2Fx&country_code=7", () -> client.players.search("q/x", Map.of("country_code", 7)));
        asks("GET /v1/players/player_id%2Fx", () -> client.players.get("player_id/x"));
        asks("GET /v1/players/player_id%2Fx/matches", () -> client.players.matches("player_id/x"));
        asks("GET /v1/players/player_id%2Fx/matches?from=7", () -> client.players.matches("player_id/x", Map.of("from", 7)));
        asks("GET /v1/players/player_id%2Fx/form", () -> client.players.form("player_id/x"));
        asks("GET /v1/players/player_id%2Fx/form?matches=7", () -> client.players.form("player_id/x", Map.of("matches", 7)));
        asks("GET /v1/players/player_id%2Fx/splits", () -> client.players.splits("player_id/x"));
        asks("GET /v1/players/player_id%2Fx/splits?by=7", () -> client.players.splits("player_id/x", Map.of("by", 7)));
        asks("GET /v1/players/player_id%2Fx/scoring", () -> client.players.scoring("player_id/x"));
        asks("GET /v1/players/player_id%2Fx/scoring?from=7", () -> client.players.scoring("player_id/x", Map.of("from", 7)));
        asks("GET /v1/players/player_id%2Fx/ratings", () -> client.players.ratings("player_id/x"));
        asks("GET /v1/players/player_id%2Fx/ratings?from=7", () -> client.players.ratings("player_id/x", Map.of("from", 7)));
        asks("GET /v1/head-to-head?player_id=player_id%2Fx&opponent_id=opponent_id%2Fx", () -> client.players.headToHead("player_id/x", "opponent_id/x"));
        asks("GET /v1/head-to-head?player_id=player_id%2Fx&opponent_id=opponent_id%2Fx&from=7", () -> client.players.headToHead("player_id/x", "opponent_id/x", Map.of("from", 7)));
        asks("GET /v1/players/player_id%2Fx/titles", () -> client.players.titles("player_id/x"));
        asks("GET /v1/players/player_id%2Fx/titles?from=7", () -> client.players.titles("player_id/x", Map.of("from", 7)));
        asks("GET /v1/leaders", () -> client.players.leaders());
        asks("GET /v1/leaders?metric=7", () -> client.players.leaders(Map.of("metric", 7)));
        asks("GET /v1/leaders?metric=metric%2Fx", () -> client.players.leaders("metric/x"));
        asks("GET /v1/leaders?metric=metric%2Fx&season=7", () -> client.players.leaders("metric/x", Map.of("season", 7)));
        asks("GET /v1/performances", () -> client.players.performances());
        asks("GET /v1/performances?metric=7", () -> client.players.performances(Map.of("metric", 7)));
        asks("GET /v1/performances?metric=metric%2Fx", () -> client.players.performances("metric/x"));
        asks("GET /v1/performances?metric=metric%2Fx&min_value=7", () -> client.players.performances("metric/x", Map.of("min_value", 7)));
        asks("GET /v1/results/yesterday", () -> client.matches.yesterday());
        asks("GET /v1/results/yesterday?competition_id=7", () -> client.matches.yesterday(Map.of("competition_id", 7)));
        asks("GET /v1/results", () -> client.matches.results());
        asks("GET /v1/results?from=7", () -> client.matches.results(Map.of("from", 7)));
        asks("GET /v1/results?from=from%2Fx&to=to%2Fx", () -> client.matches.results("from/x", "to/x"));
        asks("GET /v1/results?from=from%2Fx&to=to%2Fx&competition_id=7", () -> client.matches.results("from/x", "to/x", Map.of("competition_id", 7)));
        asks("GET /v1/fixtures", () -> client.matches.fixtures());
        asks("GET /v1/fixtures?from=7", () -> client.matches.fixtures(Map.of("from", 7)));
        asks("GET /v1/live", () -> client.matches.live());
        asks("GET /v1/live?competition_id=7", () -> client.matches.live(Map.of("competition_id", 7)));
        asks("GET /v1/upsets", () -> client.matches.upsets());
        asks("GET /v1/upsets?date=7", () -> client.matches.upsets(Map.of("date", 7)));
        asks("GET /v1/matches/match_id%2Fx", () -> client.matches.get("match_id/x"));
        asks("GET /v1/matches/match_id%2Fx/preview", () -> client.matches.preview("match_id/x"));
        asks("GET /v1/matches/match_id%2Fx/statistics", () -> client.matches.statistics("match_id/x"));
        asks("GET /v1/changes", () -> client.matches.changes());
        asks("GET /v1/changes?since=7", () -> client.matches.changes(Map.of("since", 7)));
        asks("GET /v1/changes?since=since%2Fx", () -> client.matches.changes("since/x"));
        asks("GET /v1/changes?since=since%2Fx&kind=7", () -> client.matches.changes("since/x", Map.of("kind", 7)));
        asks("GET /v1/matches/match_id%2Fx/prices", () -> client.matches.prices("match_id/x"));
        asks("GET /v1/matches/match_id%2Fx/prices?market=7", () -> client.matches.prices("match_id/x", Map.of("market", 7)));
        asks("GET /v1/order-of-merit", () -> client.rankings.orderOfMerit());
        asks("GET /v1/order-of-merit?date=date%2Fx", () -> client.rankings.orderOfMerit("date/x"));
        asks("GET /v1/order-of-merit/seasons", () -> client.rankings.seasons());
        asks("GET /v1/order-of-merit/seasons/2026", () -> client.rankings.season(2026));
        asks("GET /v1/order-of-merit/lists", () -> client.rankings.lists());
        asks("GET /v1/order-of-merit/lists/list%2Fx", () -> client.rankings.list("list/x"));
        asks("GET /v1/order-of-merit/lists/list%2Fx?season=7", () -> client.rankings.list("list/x", Map.of("season", 7)));
        asks("GET /v1/ratings", () -> client.ratings.table());
        asks("GET /v1/ratings?limit=7", () -> client.ratings.table(Map.of("limit", 7)));
        asks("GET /v1/ratings/snapshot", () -> client.ratings.snapshot());
        asks("GET /v1/ratings/snapshot?on=7", () -> client.ratings.snapshot(Map.of("on", 7)));
        asks("GET /v1/ratings/snapshot?on=on%2Fx", () -> client.ratings.snapshot("on/x"));
        asks("GET /v1/ratings/snapshot?on=on%2Fx&limit=7", () -> client.ratings.snapshot("on/x", Map.of("limit", 7)));
        asks("GET /v1/ratings/movers", () -> client.ratings.movers());
        asks("GET /v1/ratings/movers?days=7", () -> client.ratings.movers(Map.of("days", 7)));
        asks("GET /v1/history/world-championships", () -> client.history.worldChampionships());
        asks("GET /v1/history/world-championships?draw=7", () -> client.history.worldChampionships(Map.of("draw", 7)));
        asks("GET /v1/history/world-championships/2026", () -> client.history.worldChampionship(2026));
        asks("GET /v1/history/world-championships/2026?draw=7", () -> client.history.worldChampionship(2026, Map.of("draw", 7)));
        asks("GET /v1/history/majors", () -> client.history.majors());
        asks("GET /v1/history/majors?major=7", () -> client.history.majors(Map.of("major", 7)));
        asks("GET /v1/history/majors/2026", () -> client.history.majorsIn(2026));
        asks("GET /v1/history/majors/2026?major=7", () -> client.history.majorsIn(2026, Map.of("major", 7)));
        asks("GET /v1/probability?player_id=player_id%2Fx&opponent_id=opponent_id%2Fx", () -> client.probability.pairing("player_id/x", "opponent_id/x"));
        asks("GET /v1/probability?player_id=player_id%2Fx&opponent_id=opponent_id%2Fx&legs=7", () -> client.probability.pairing("player_id/x", "opponent_id/x", Map.of("legs", 7)));
        asks("GET /v1/matches/match_id%2Fx/probability", () -> client.probability.match("match_id/x"));
        asks("GET /v1/props/180s?player_id=player_id%2Fx&opponent_id=opponent_id%2Fx", () -> client.probability.maximums("player_id/x", "opponent_id/x"));
        asks("GET /v1/props/180s?player_id=player_id%2Fx&opponent_id=opponent_id%2Fx&line=7", () -> client.probability.maximums("player_id/x", "opponent_id/x", Map.of("line", 7)));
        asks("GET /v1/props/finishing?player_id=player_id%2Fx&opponent_id=opponent_id%2Fx", () -> client.probability.finishing("player_id/x", "opponent_id/x"));
        asks("GET /v1/props/finishing?player_id=player_id%2Fx&opponent_id=opponent_id%2Fx&legs=7", () -> client.probability.finishing("player_id/x", "opponent_id/x", Map.of("legs", 7)));
        asks("GET /v1/markets/calibration", () -> client.markets.calibration());
        asks("GET /v1/markets/calibration?from=7", () -> client.markets.calibration(Map.of("from", 7)));
        asks("GET /v1/markets/favourites", () -> client.markets.favourites());
        asks("GET /v1/markets/favourites?from=7", () -> client.markets.favourites(Map.of("from", 7)));
        asks("GET /v1/markets/upsets", () -> client.markets.upsets());
        asks("GET /v1/markets/upsets?from=7", () -> client.markets.upsets(Map.of("from", 7)));
        asks("GET /v1/markets/value", () -> client.markets.disagreements());
        asks("GET /v1/markets/value?from=7", () -> client.markets.disagreements(Map.of("from", 7)));
        asks("GET /v1/markets/formats", () -> client.markets.formats());
        asks("GET /v1/markets/formats?from=7", () -> client.markets.formats(Map.of("from", 7)));
        asks("GET /v1/usage", () -> client.account.usage());
    }

    @Test void theKeyGoesInAHeader() {
        client.get("/v1/anything");
        assertEquals("Bearer " + "test-key", fake.headers.get(0).get("Authorization"));
        assertFalse(fake.asked.get(0).contains("test-key"));
        assertFalse(client.toString().contains("test-key"));
    }

    @Test void theKeyIsNeededAndNeverSentInTheOpen() {
        assertThrows(IllegalArgumentException.class, () -> new DartsAPI("  "));
        assertThrows(IllegalArgumentException.class, () -> DartsAPI.builder().key("k").baseUrl("http://example.com").build());
        assertThrows(IllegalArgumentException.class, () -> DartsAPI.builder().key("k").baseUrl("http://localhost.example.com").build());
    }

    @Test void aMissingIdIsSaidBeforeAnythingIsSent() {
        assertThrows(IllegalArgumentException.class, () -> client.get("/v1/x/{id}"));
        assertThrows(IllegalArgumentException.class, () -> client.get("/v1/x/{id}", Map.of("id", " ")));
        assertTrue(fake.asked.isEmpty());
    }

    @Test void fieldsAreReadByName() {
        fake.say(200, "{\"data\":{\"name\":\"Zo\\u00eb \\\"Z\\\"\",\"age\":31,\"avg\":98.5,\"live\":true,\"gone\":null,\"in\":{\"list\":[{\"a\":1},{\"a\":2}]}},\"meta\":{\"request_id\":\"r1\"}}", "x-ratelimit-remaining", "59");
        Response r = client.get("/v1/x");
        Row d = r.data();
        assertEquals("Zoë \"Z\"", d.text("name"));
        assertEquals(Long.valueOf(31), d.whole("age"));
        assertEquals(Double.valueOf(98.5), d.decimal("avg"));
        assertEquals(Long.valueOf(2), d.whole("in.list.1.a"));
        assertEquals(Long.valueOf(2), Long.valueOf(d.rows("in.list").size()));
        assertTrue(d.flag("live") && !d.has("gone") && d.has("age"));
        assertTrue(d.text("nowhere.at.all") == null && d.whole("name") == null && d.decimal("gone") == null && d.text("in.list.9.a") == null);
        assertTrue(d.row("nowhere").isEmpty() && d.rows("name").isEmpty() && r.rows().isEmpty());
        assertEquals("r1", r.requestId());
        assertEquals(Long.valueOf(59), r.rateLimit().remaining());
        assertTrue(r.rateLimit().allowance() == null);
        assertEquals(d.toString(), Row.of(Json.parse(d.toString())).toString());
    }

    @Test void listsPageThemselves() {
        fake.say(200, "{\"data\":[{\"n\":1},{\"n\":2}],\"meta\":{\"next_cursor\":\"c/2\"}}").say(200, "{\"data\":[{\"n\":3}],\"meta\":{\"next_cursor\":null}}");
        StringBuilder got = new StringBuilder();
        for (Row r : client.get("/v1/x", Map.of("limit", 2, "page", 1)).items()) got.append(r.whole("n"));
        assertEquals("123", got.toString());
        assertEquals("GET /v1/x?limit=2&cursor=c%2F2", fake.asked.get(1));
    }

    @Test void noPageIsFetchedBeyondWhatIsWanted() {
        fake.say(200, "{\"data\":[{\"n\":1},{\"n\":2}],\"meta\":{\"next_cursor\":\"c\"}}");
        int n = 0;
        for (Row r : client.get("/v1/x").items(2)) n++;
        assertEquals(2, n);
        assertEquals(1, fake.asked.size());
    }

    @Test void aCursorThatStandsStillEndsTheWalk() {
        for (int i = 0; i < 5; i++) fake.say(200, "{\"data\":[],\"meta\":{\"next_cursor\":\"same\"}}");
        int pages = 0;
        for (Response r : client.get("/v1/x").pages()) pages++;
        assertEquals(1, pages);
        assertEquals(2, fake.asked.size());
    }

    @Test void theChangesFeedSaysWhenItIsDone() {
        fake.say(200, "{\"data\":[{\"n\":1}],\"meta\":{\"next_cursor\":\"keep\",\"has_more\":false}}");
        Response r = client.get("/v1/changes");
        assertTrue(!r.hasMore() && r.nextPage() == null);
        assertEquals("keep", r.nextCursor());
    }

    @Test void everyProblemHasItsOwnKind() {
        fake.say(401, "{\"error\":{\"code\":\"unknown_key\",\"message\":\"No.\"}}").say(402, "{\"error\":{\"code\":\"upgrade_required\",\"message\":\"Bigger plan.\",\"needs\":\"pro\",\"request_id\":\"r9\"}}")
            .say(404, "{}").say(400, "<html>").say(302, "").say(200, "not json");
        assertThrows(DartsException.Authentication.class, () -> client.get("/v1/x"));
        DartsException.UpgradeRequired e = assertThrows(DartsException.UpgradeRequired.class, () -> client.get("/v1/x"));
        assertEquals("pro r9 Bigger plan. (request r9)", e.planNeeded() + " " + e.requestId() + " " + e.getMessage());
        assertEquals("http_404", assertThrows(DartsException.NotFound.class, () -> client.get("/v1/x")).code());
        assertThrows(DartsException.Validation.class, () -> client.get("/v1/x"));
        assertEquals(302, assertThrows(DartsException.class, () -> client.get("/v1/x")).status());
        assertEquals("bad_answer", assertThrows(DartsException.class, () -> client.get("/v1/x")).code());
        assertEquals(6, fake.asked.size());
    }

    @Test void whatIsTriedAgain() {
        fake.say(429, "{\"error\":{\"code\":\"rate_limited\",\"message\":\"Wait.\"}}", "retry-after", "0").say(503, "{}", "retry-after", "0").say(200, "{\"data\":{\"ok\":true}}");
        assertTrue(client.get("/v1/x").data().flag("ok"));
        fake.answers.add(new IOException("gone"));
        assertTrue(client.get("/v1/x").rows().isEmpty());
        assertEquals(5, fake.asked.size());
    }

    @Test void whatIsNotTriedAgain() {
        fake.say(429, "{\"error\":{\"code\":\"allowance_used\",\"message\":\"Used up.\"}}", "retry-after", "0").say(429, "{\"error\":{\"code\":\"rate_limited\",\"message\":\"Wait.\"}}", "retry-after", "41").say(500, "{}", "retry-after", "0");
        assertThrows(DartsException.AllowanceUsed.class, () -> client.get("/v1/x"));
        assertEquals(Long.valueOf(41), assertThrows(DartsException.RateLimited.class, () -> client.get("/v1/x")).retryAfter());
        assertThrows(DartsException.Server.class, () -> client.request("POST", "/v1/x", Map.of(), Map.of("a", Arrays.asList("b", null)), "cursor"));
        assertEquals(3, fake.asked.size());
        assertEquals("{\"a\":[\"b\",null]}", fake.body);
    }

    @Test void aTextCutShortIsAnErrorOfOurs() {
        for (String s : new String[] {"", "{", "[1,", "\"a", "\"a\\", "\"\\u00", "{\"a\"", "nul", "1 2"}) assertThrows(IllegalArgumentException.class, () -> Json.parse(s));
        assertEquals("[1,-2.5,\"\\t\",{}]", Json.write(Json.parse(" [ 1 , -2.5 , \"\\t\" , { } ] ")));
    }
}
