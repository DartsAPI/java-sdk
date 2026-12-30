package com.dartsapi;

import java.util.Map;

/** Players: search, profiles, results, form, statistics and head to head. Reached as {@code darts.players}. */
public final class Players {
    private final DartsAPI client;

    Players(DartsAPI client) { this.client = client; }

    /**
     * {@code GET /v1/players}: search and list. Accents are folded, and home nations are {@code gb-eng}, {@code gb-sct}, {@code gb-wls} and {@code gb-nir}. On the free key.
     *
     * @param options any of {@code q}, {@code country_code}, {@code active}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response search(Map<String, ?> options) {
        return client.get("/v1/players", DartsAPI.with(options));
    }

    /** {@code GET /v1/players}: search and list. Accents are folded, and home nations are {@code gb-eng}, {@code gb-sct}, {@code gb-wls} and {@code gb-nir}. On the free key. */
    public Response search() { return search(Map.of()); }

    /**
     * {@code GET /v1/players}: search and list. Accents are folded, and home nations are {@code gb-eng}, {@code gb-sct}, {@code gb-wls} and {@code gb-nir}. On the free key.
     *
     * @param options any of {@code country_code}, {@code active}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response search(String q, Map<String, ?> options) {
        return client.get("/v1/players", DartsAPI.with(options, "q", q));
    }

    /** {@code GET /v1/players}: search and list. Accents are folded, and home nations are {@code gb-eng}, {@code gb-sct}, {@code gb-wls} and {@code gb-nir}. On the free key. */
    public Response search(String q) { return search(q, Map.of()); }

    /** {@code GET /v1/players/{player_id}}: a player's profile and record. On the free key. */
    public Response get(String playerId) {
        return client.get("/v1/players/{player_id}", DartsAPI.with(null, "player_id", playerId));
    }

    /**
     * {@code GET /v1/players/{player_id}/matches}: every finished match, newest first. {@code Map.of("include", "statistics")} puts both players' figures on every match.
     *
     * @param options any of {@code from}, {@code to}, {@code competition_id}, {@code organiser}, {@code opponent_id},
     * {@code edition_id}, {@code tier}, {@code include}, {@code limit}, {@code cursor}
     */
    public Response matches(String playerId, Map<String, ?> options) {
        return client.get("/v1/players/{player_id}/matches", DartsAPI.with(options, "player_id", playerId));
    }

    /** {@code GET /v1/players/{player_id}/matches}: every finished match, newest first. {@code Map.of("include", "statistics")} puts both players' figures on every match. */
    public Response matches(String playerId) { return matches(playerId, Map.of()); }

    /**
     * {@code GET /v1/players/{player_id}/form}: recent form over 5 to 100 matches (20 when left out), or as it stood
     * on a day with {@code as_of}.
     *
     * @param options any of {@code matches}, {@code tier}, {@code competition_id}, {@code as_of}
     */
    public Response form(String playerId, Map<String, ?> options) {
        return client.get("/v1/players/{player_id}/form", DartsAPI.with(options, "player_id", playerId));
    }

    /**
     * {@code GET /v1/players/{player_id}/form}: recent form over 5 to 100 matches (20 when left out), or as it stood
     * on a day with {@code as_of}.
     */
    public Response form(String playerId) { return form(playerId, Map.of()); }

    /**
     * {@code GET /v1/players/{player_id}/splits}: the record split by {@code year}, {@code tier}, {@code race_to} or
     * {@code round}.
     *
     * @param options any of {@code by}, {@code from}, {@code to}
     */
    public Response splits(String playerId, Map<String, ?> options) {
        return client.get("/v1/players/{player_id}/splits", DartsAPI.with(options, "player_id", playerId));
    }

    /**
     * {@code GET /v1/players/{player_id}/splits}: the record split by {@code year}, {@code tier}, {@code race_to} or
     * {@code round}.
     */
    public Response splits(String playerId) { return splits(playerId, Map.of()); }

    /**
     * {@code GET /v1/players/{player_id}/scoring}: averages, 180s, checkouts and legs on and against the throw.
     *
     * @param options any of {@code from}, {@code to}
     */
    public Response scoring(String playerId, Map<String, ?> options) {
        return client.get("/v1/players/{player_id}/scoring", DartsAPI.with(options, "player_id", playerId));
    }

    /** {@code GET /v1/players/{player_id}/scoring}: averages, 180s, checkouts and legs on and against the throw. */
    public Response scoring(String playerId) { return scoring(playerId, Map.of()); }

    /**
     * {@code GET /v1/players/{player_id}/ratings}: a player's rating, match by match.
     *
     * @param options any of {@code from}, {@code to}
     */
    public Response ratings(String playerId, Map<String, ?> options) {
        return client.get("/v1/players/{player_id}/ratings", DartsAPI.with(options, "player_id", playerId));
    }

    /** {@code GET /v1/players/{player_id}/ratings}: a player's rating, match by match. */
    public Response ratings(String playerId) { return ratings(playerId, Map.of()); }

    /**
     * {@code GET /v1/head-to-head}: two players' record and meetings. {@code items()} walks the meetings. On the free
     * key.
     *
     * @param options any of {@code from}, {@code to}, {@code limit}, {@code cursor}
     */
    public Response headToHead(String playerId, String opponentId, Map<String, ?> options) {
        return client.get("/v1/head-to-head", DartsAPI.with(options, "player_id", playerId, "opponent_id", opponentId));
    }

    /**
     * {@code GET /v1/head-to-head}: two players' record and meetings. {@code items()} walks the meetings. On the free
     * key.
     */
    public Response headToHead(String playerId, String opponentId) { return headToHead(playerId, opponentId, Map.of()); }

    /**
     * {@code GET /v1/players/{player_id}/titles}: every tournament a player has won and every final lost, newest
     * first, with totals by kind of event and by year. {@code result} is {@code won} or {@code runner_up}.
     *
     * @param options any of {@code from}, {@code to}, {@code tier}, {@code result}, {@code limit}, {@code cursor}
     */
    public Response titles(String playerId, Map<String, ?> options) {
        return client.get("/v1/players/{player_id}/titles", DartsAPI.with(options, "player_id", playerId));
    }

    /**
     * {@code GET /v1/players/{player_id}/titles}: every tournament a player has won and every final lost, newest
     * first, with totals by kind of event and by year. {@code result} is {@code won} or {@code runner_up}.
     */
    public Response titles(String playerId) { return titles(playerId, Map.of()); }

    /**
     * {@code GET /v1/leaders}: a leaderboard. {@code metric} is {@code wins}, {@code matches} or a statistic such as
     * {@code three_dart_avg}, {@code count_180} or {@code checkout_pct}.
     *
     * @param options any of {@code metric}, {@code season}, {@code tier}, {@code edition_id}, {@code round}, {@code min_matches}, {@code limit}
     */
    public Response leaders(Map<String, ?> options) {
        return client.get("/v1/leaders", DartsAPI.with(options));
    }

    /**
     * {@code GET /v1/leaders}: a leaderboard. {@code metric} is {@code wins}, {@code matches} or a statistic such as
     * {@code three_dart_avg}, {@code count_180} or {@code checkout_pct}.
     */
    public Response leaders() { return leaders(Map.of()); }

    /**
     * {@code GET /v1/leaders}: a leaderboard. {@code metric} is {@code wins}, {@code matches} or a statistic such as
     * {@code three_dart_avg}, {@code count_180} or {@code checkout_pct}.
     *
     * @param options any of {@code season}, {@code tier}, {@code edition_id}, {@code round}, {@code min_matches},
     * {@code limit}
     */
    public Response leaders(String metric, Map<String, ?> options) {
        return client.get("/v1/leaders", DartsAPI.with(options, "metric", metric));
    }

    /**
     * {@code GET /v1/leaders}: a leaderboard. {@code metric} is {@code wins}, {@code matches} or a statistic such as
     * {@code three_dart_avg}, {@code count_180} or {@code checkout_pct}.
     */
    public Response leaders(String metric) { return leaders(metric, Map.of()); }

    /**
     * {@code GET /v1/performances}: the best single match performances, highest first. {@code metric} is {@code three_dart_avg} when left out, and also {@code count_180}, {@code highest_checkout}, {@code checkout_pct} and
     * others.
     *
     * @param options any of {@code metric}, {@code min_value}, {@code player_id}, {@code competition_id}, {@code edition_id}, {@code tier}, {@code round}, {@code from}, {@code to}, {@code min_legs}, {@code limit}, {@code cursor}
     */
    public Response performances(Map<String, ?> options) {
        return client.get("/v1/performances", DartsAPI.with(options));
    }

    /**
     * {@code GET /v1/performances}: the best single match performances, highest first. {@code metric} is {@code three_dart_avg} when left out, and also {@code count_180}, {@code highest_checkout}, {@code checkout_pct} and
     * others.
     */
    public Response performances() { return performances(Map.of()); }

    /**
     * {@code GET /v1/performances}: the best single match performances, highest first. {@code metric} is {@code three_dart_avg} when left out, and also {@code count_180}, {@code highest_checkout}, {@code checkout_pct} and
     * others.
     *
     * @param options any of {@code min_value}, {@code player_id}, {@code competition_id}, {@code edition_id}, {@code tier}, {@code round}, {@code from}, {@code to}, {@code min_legs}, {@code limit}, {@code cursor}
     */
    public Response performances(String metric, Map<String, ?> options) {
        return client.get("/v1/performances", DartsAPI.with(options, "metric", metric));
    }

    /**
     * {@code GET /v1/performances}: the best single match performances, highest first. {@code metric} is {@code three_dart_avg} when left out, and also {@code count_180}, {@code highest_checkout}, {@code checkout_pct} and
     * others.
     */
    public Response performances(String metric) { return performances(metric, Map.of()); }
}
