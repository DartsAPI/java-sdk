package com.dartsapi;

import java.util.Map;

/** The Order of Merit and the other official ranking tables. Reached as {@code darts.rankings}. */
public final class Rankings {
    private final DartsAPI client;

    Rankings(DartsAPI client) { this.client = client; }

    /** {@code GET /v1/order-of-merit}: the table on a day, or the newest held. On the free key. */
    public Response orderOfMerit() {
        return client.get("/v1/order-of-merit", DartsAPI.with(null));
    }

    /** {@code GET /v1/order-of-merit}: the table on a day, or the newest held. On the free key. */
    public Response orderOfMerit(String date) {
        return client.get("/v1/order-of-merit", DartsAPI.with(null, "date", date));
    }

    /** {@code GET /v1/order-of-merit/seasons}: the seasons whose starting list is held, from 2017. On the free key. */
    public Response seasons() {
        return client.get("/v1/order-of-merit/seasons", DartsAPI.with(null));
    }

    /** {@code GET /v1/order-of-merit/seasons/{season}}: every Tour Card holder at the start of a season. */
    public Response season(int season) {
        return client.get("/v1/order-of-merit/seasons/{season}", DartsAPI.with(null, "season", season));
    }

    /** {@code GET /v1/order-of-merit/lists}: every other ranking table held, with its seasons. On the free key. */
    public Response lists() {
        return client.get("/v1/order-of-merit/lists", DartsAPI.with(null));
    }

    /**
     * {@code GET /v1/order-of-merit/lists/{list}}: one ranking table, such as {@code challenge_tour}.
     *
     * @param options any of {@code season}
     */
    public Response list(String list, Map<String, ?> options) {
        return client.get("/v1/order-of-merit/lists/{list}", DartsAPI.with(options, "list", list));
    }

    /** {@code GET /v1/order-of-merit/lists/{list}}: one ranking table, such as {@code challenge_tour}. */
    public Response list(String list) { return list(list, Map.of()); }
}
