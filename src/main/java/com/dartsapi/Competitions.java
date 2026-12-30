package com.dartsapi;

import java.util.Map;

/** Competitions, the calendar, the main tournaments and what is held. Reached as {@code darts.competitions}. */
public final class Competitions {
    private final DartsAPI client;

    Competitions(DartsAPI client) { this.client = client; }

    /**
     * {@code GET /v1/competitions}: every competition with its tier. On the free key.
     *
     * @param options any of {@code q}, {@code organiser}, {@code tier}, {@code limit}, {@code cursor}
     */
    public Response list(Map<String, ?> options) {
        return client.get("/v1/competitions", DartsAPI.with(options));
    }

    /** {@code GET /v1/competitions}: every competition with its tier. On the free key. */
    public Response list() { return list(Map.of()); }

    /**
     * {@code GET /v1/competitions}: every competition with its tier. On the free key.
     *
     * @param options any of {@code organiser}, {@code tier}, {@code limit}, {@code cursor}
     */
    public Response list(String q, Map<String, ?> options) {
        return client.get("/v1/competitions", DartsAPI.with(options, "q", q));
    }

    /** {@code GET /v1/competitions}: every competition with its tier. On the free key. */
    public Response list(String q) { return list(q, Map.of()); }

    /** {@code GET /v1/competitions/{competition_id}}: one competition and its editions. */
    public Response get(String competitionId) {
        return client.get("/v1/competitions/{competition_id}", DartsAPI.with(null, "competition_id", competitionId));
    }

    /** {@code GET /v1/organisers}: tour bodies and what each runs. */
    public Response organisers() {
        return client.get("/v1/organisers", DartsAPI.with(null));
    }

    /**
     * {@code GET /v1/calendar}: editions across a date range. {@code status} is {@code completed}, {@code scheduled}
     * or {@code no_results_held}. On the free key.
     *
     * @param options any of {@code from}, {@code to}, {@code status}, {@code organiser}, {@code limit}, {@code cursor}
     */
    public Response calendar(Map<String, ?> options) {
        return client.get("/v1/calendar", DartsAPI.with(options));
    }

    /**
     * {@code GET /v1/calendar}: editions across a date range. {@code status} is {@code completed}, {@code scheduled}
     * or {@code no_results_held}. On the free key.
     */
    public Response calendar() { return calendar(Map.of()); }

    /**
     * {@code GET /v1/calendar}: editions across a date range. {@code status} is {@code completed}, {@code scheduled}
     * or {@code no_results_held}. On the free key.
     *
     * @param options any of {@code status}, {@code organiser}, {@code limit}, {@code cursor}
     */
    public Response calendar(String from, String to, Map<String, ?> options) {
        return client.get("/v1/calendar", DartsAPI.with(options, "from", from, "to", to));
    }

    /**
     * {@code GET /v1/calendar}: editions across a date range. {@code status} is {@code completed}, {@code scheduled}
     * or {@code no_results_held}. On the free key.
     */
    public Response calendar(String from, String to) { return calendar(from, to, Map.of()); }

    /**
     * {@code GET /v1/major-editions}: every edition of the main tournaments since 1994, with venue and prize pool.
     * {@code major} is a key such as {@code world-championship} or {@code premier-league}. On the free key.
     */
    public Response majors() {
        return client.get("/v1/major-editions", DartsAPI.with(null));
    }

    /**
     * {@code GET /v1/major-editions}: every edition of the main tournaments since 1994, with venue and prize pool.
     * {@code major} is a key such as {@code world-championship} or {@code premier-league}. On the free key.
     */
    public Response majors(String major) {
        return client.get("/v1/major-editions", DartsAPI.with(null, "major", major));
    }

    /**
     * {@code GET /v1/major-editions/{year}}: a year's main tournaments, with the prize for each stage.
     *
     * @param options any of {@code major}
     */
    public Response majorsIn(int year, Map<String, ?> options) {
        return client.get("/v1/major-editions/{year}", DartsAPI.with(options, "year", year));
    }

    /** {@code GET /v1/major-editions/{year}}: a year's main tournaments, with the prize for each stage. */
    public Response majorsIn(int year) { return majorsIn(year, Map.of()); }

    /**
     * {@code GET /v1/coverage}: what is held, measured season by season. On the free key.
     *
     * @param options any of {@code season}, {@code competition_id}
     */
    public Response coverage(Map<String, ?> options) {
        return client.get("/v1/coverage", DartsAPI.with(options));
    }

    /** {@code GET /v1/coverage}: what is held, measured season by season. On the free key. */
    public Response coverage() { return coverage(Map.of()); }
}
