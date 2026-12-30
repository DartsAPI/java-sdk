package com.dartsapi;

import java.util.Map;

/** Player ratings worked out from results. Reached as {@code darts.ratings}. */
public final class Ratings {
    private final DartsAPI client;

    Ratings(DartsAPI client) { this.client = client; }

    /**
     * {@code GET /v1/ratings}: the current table, and how well it has forecast.
     *
     * @param options any of {@code limit}, {@code cursor}
     */
    public Response table(Map<String, ?> options) {
        return client.get("/v1/ratings", DartsAPI.with(options));
    }

    /** {@code GET /v1/ratings}: the current table, and how well it has forecast. */
    public Response table() { return table(Map.of()); }

    /**
     * {@code GET /v1/ratings/snapshot}: the table as it stood on a date, from matches before it only.
     *
     * @param options any of {@code on}, {@code limit}
     */
    public Response snapshot(Map<String, ?> options) {
        return client.get("/v1/ratings/snapshot", DartsAPI.with(options));
    }

    /** {@code GET /v1/ratings/snapshot}: the table as it stood on a date, from matches before it only. */
    public Response snapshot() { return snapshot(Map.of()); }

    /**
     * {@code GET /v1/ratings/snapshot}: the table as it stood on a date, from matches before it only.
     *
     * @param options any of {@code limit}
     */
    public Response snapshot(String on, Map<String, ?> options) {
        return client.get("/v1/ratings/snapshot", DartsAPI.with(options, "on", on));
    }

    /** {@code GET /v1/ratings/snapshot}: the table as it stood on a date, from matches before it only. */
    public Response snapshot(String on) { return snapshot(on, Map.of()); }

    /**
     * {@code GET /v1/ratings/movers}: the biggest risers and fallers over 7 to 365 days (30 when left out).
     *
     * @param options any of {@code days}, {@code limit}
     */
    public Response movers(Map<String, ?> options) {
        return client.get("/v1/ratings/movers", DartsAPI.with(options));
    }

    /** {@code GET /v1/ratings/movers}: the biggest risers and fallers over 7 to 365 days (30 when left out). */
    public Response movers() { return movers(Map.of()); }
}
