package com.dartsapi;

import java.util.Map;

/** Results, fixtures, live scores and everything held about one match. Reached as {@code darts.matches}. */
public final class Matches {
    private final DartsAPI client;

    Matches(DartsAPI client) { this.client = client; }

    /**
     * {@code GET /v1/results/yesterday}: every match finished yesterday in UTC. On the free key.
     *
     * @param options any of {@code competition_id}, {@code organiser}, {@code player_id}, {@code limit}, {@code cursor}
     */
    public Response yesterday(Map<String, ?> options) {
        return client.get("/v1/results/yesterday", DartsAPI.with(options));
    }

    /** {@code GET /v1/results/yesterday}: every match finished yesterday in UTC. On the free key. */
    public Response yesterday() { return yesterday(Map.of()); }

    /**
     * {@code GET /v1/results}: finished matches by date. A free key reads yesterday's, and a paid plan reads further.
     *
     * @param options any of {@code from}, {@code to}, {@code competition_id}, {@code organiser}, {@code player_id},
     * {@code limit}, {@code page}, {@code cursor}
     */
    public Response results(Map<String, ?> options) {
        return client.get("/v1/results", DartsAPI.with(options));
    }

    /** {@code GET /v1/results}: finished matches by date. A free key reads yesterday's, and a paid plan reads further. */
    public Response results() { return results(Map.of()); }

    /**
     * {@code GET /v1/results}: finished matches by date. A free key reads yesterday's, and a paid plan reads further.
     *
     * @param options any of {@code competition_id}, {@code organiser}, {@code player_id}, {@code limit}, {@code page}, {@code cursor}
     */
    public Response results(String from, String to, Map<String, ?> options) {
        return client.get("/v1/results", DartsAPI.with(options, "from", from, "to", to));
    }

    /** {@code GET /v1/results}: finished matches by date. A free key reads yesterday's, and a paid plan reads further. */
    public Response results(String from, String to) { return results(from, to, Map.of()); }

    /**
     * {@code GET /v1/fixtures}: the matches to come. {@code player_id} with {@code limit} 1 gives a player's next
     * match.
     *
     * @param options any of {@code from}, {@code to}, {@code competition_id}, {@code player_id}, {@code limit},
     * {@code cursor}
     */
    public Response fixtures(Map<String, ?> options) {
        return client.get("/v1/fixtures", DartsAPI.with(options));
    }

    /**
     * {@code GET /v1/fixtures}: the matches to come. {@code player_id} with {@code limit} 1 gives a player's next
     * match.
     */
    public Response fixtures() { return fixtures(Map.of()); }

    /**
     * {@code GET /v1/live}: matches in play, with scores, averages and how fresh they are.
     *
     * @param options any of {@code competition_id}
     */
    public Response live(Map<String, ?> options) {
        return client.get("/v1/live", DartsAPI.with(options));
    }

    /** {@code GET /v1/live}: matches in play, with scores, averages and how fresh they are. */
    public Response live() { return live(Map.of()); }

    /**
     * {@code GET /v1/upsets}: the biggest upsets of a day, or of a range of up to 31 days, and why each was one.
     *
     * @param options any of {@code date}, {@code from}, {@code to}, {@code competition_id}, {@code max_chance},
     * {@code limit}
     */
    public Response upsets(Map<String, ?> options) {
        return client.get("/v1/upsets", DartsAPI.with(options));
    }

    /** {@code GET /v1/upsets}: the biggest upsets of a day, or of a range of up to 31 days, and why each was one. */
    public Response upsets() { return upsets(Map.of()); }

    /** {@code GET /v1/matches/{match_id}}: one match in full. */
    public Response get(String matchId) {
        return client.get("/v1/matches/{match_id}", DartsAPI.with(null, "match_id", matchId));
    }

    /** {@code GET /v1/matches/{match_id}/preview}: form, averages and head to head as they stood before the match. */
    public Response preview(String matchId) {
        return client.get("/v1/matches/{match_id}/preview", DartsAPI.with(null, "match_id", matchId));
    }

    /** {@code GET /v1/matches/{match_id}/statistics}: each player's averages, 180s, checkouts and legs. */
    public Response statistics(String matchId) {
        return client.get("/v1/matches/{match_id}/statistics", DartsAPI.with(null, "match_id", matchId));
    }

    /**
     * {@code GET /v1/changes}: everything added or changed since a cursor, oldest first; the last day without one.
     * {@code kind} is {@code match}, {@code player}, {@code event} or {@code correction}. Keep the last page's {@code next_cursor} and pass it as {@code since} next time.
     *
     * @param options any of {@code since}, {@code kind}, {@code limit}
     */
    public Response changes(Map<String, ?> options) {
        return client.request("GET", "/v1/changes", DartsAPI.with(options), null, "since");
    }

    /**
     * {@code GET /v1/changes}: everything added or changed since a cursor, oldest first; the last day without one.
     * {@code kind} is {@code match}, {@code player}, {@code event} or {@code correction}. Keep the last page's {@code next_cursor} and pass it as {@code since} next time.
     */
    public Response changes() { return changes(Map.of()); }

    /**
     * {@code GET /v1/changes}: everything added or changed since a cursor, oldest first; the last day without one.
     * {@code kind} is {@code match}, {@code player}, {@code event} or {@code correction}. Keep the last page's {@code next_cursor} and pass it as {@code since} next time.
     *
     * @param options any of {@code kind}, {@code limit}
     */
    public Response changes(String since, Map<String, ?> options) {
        return client.request("GET", "/v1/changes", DartsAPI.with(options, "since", since), null, "since");
    }

    /**
     * {@code GET /v1/changes}: everything added or changed since a cursor, oldest first; the last day without one.
     * {@code kind} is {@code match}, {@code player}, {@code event} or {@code correction}. Keep the last page's {@code next_cursor} and pass it as {@code since} next time.
     */
    public Response changes(String since) { return changes(since, Map.of()); }

    /**
     * {@code GET /v1/matches/{match_id}/prices}: every price reading held for a match, from 2016.
     *
     * @param options any of {@code market}
     */
    public Response prices(String matchId, Map<String, ?> options) {
        return client.get("/v1/matches/{match_id}/prices", DartsAPI.with(options, "match_id", matchId));
    }

    /** {@code GET /v1/matches/{match_id}/prices}: every price reading held for a match, from 2016. */
    public Response prices(String matchId) { return prices(matchId, Map.of()); }
}
