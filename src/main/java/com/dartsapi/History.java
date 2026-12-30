package com.dartsapi;

import java.util.Map;

/** Older championships and majors, from before or beside the match archive. Reached as {@code darts.history}. */
public final class History {
    private final DartsAPI client;

    History(DartsAPI client) { this.client = client; }

    /**
     * {@code GET /v1/history/world-championships}: the BDO's from 1978 to 2020 and the WDF's of 2023 and 2024. {@code draw} is {@code men} (when left out) or {@code women}. On the free key.
     *
     * @param options any of {@code draw}
     */
    public Response worldChampionships(Map<String, ?> options) {
        return client.get("/v1/history/world-championships", DartsAPI.with(options));
    }

    /** {@code GET /v1/history/world-championships}: the BDO's from 1978 to 2020 and the WDF's of 2023 and 2024. {@code draw} is {@code men} (when left out) or {@code women}. On the free key. */
    public Response worldChampionships() { return worldChampionships(Map.of()); }

    /**
     * {@code GET /v1/history/world-championships/{year}}: one of them in full, round by round.
     *
     * @param options any of {@code draw}
     */
    public Response worldChampionship(int year, Map<String, ?> options) {
        return client.get("/v1/history/world-championships/{year}", DartsAPI.with(options, "year", year));
    }

    /** {@code GET /v1/history/world-championships/{year}}: one of them in full, round by round. */
    public Response worldChampionship(int year) { return worldChampionship(year, Map.of()); }

    /**
     * {@code GET /v1/history/majors}: older televised majors, with their dates. On the free key.
     *
     * @param options any of {@code major}
     */
    public Response majors(Map<String, ?> options) {
        return client.get("/v1/history/majors", DartsAPI.with(options));
    }

    /** {@code GET /v1/history/majors}: older televised majors, with their dates. On the free key. */
    public Response majors() { return majors(Map.of()); }

    /**
     * {@code GET /v1/history/majors/{year}}: a year's older majors in full, with averages where published.
     *
     * @param options any of {@code major}
     */
    public Response majorsIn(int year, Map<String, ?> options) {
        return client.get("/v1/history/majors/{year}", DartsAPI.with(options, "year", year));
    }

    /** {@code GET /v1/history/majors/{year}}: a year's older majors in full, with averages where published. */
    public Response majorsIn(int year) { return majorsIn(year, Map.of()); }
}
