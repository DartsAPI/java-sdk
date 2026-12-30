package com.dartsapi;

import java.util.Map;

/** How past match prices compared with what happened, from 2016. Reached as {@code darts.markets}. */
public final class Markets {
    private final DartsAPI client;

    Markets(DartsAPI client) { this.client = client; }

    /**
     * {@code GET /v1/markets/calibration}: implied probability against what happened, in bands of 5 or 10 points.
     *
     * @param options any of {@code from}, {@code to}, {@code bucket}, {@code tier}
     */
    public Response calibration(Map<String, ?> options) {
        return client.get("/v1/markets/calibration", DartsAPI.with(options));
    }

    /** {@code GET /v1/markets/calibration}: implied probability against what happened, in bands of 5 or 10 points. */
    public Response calibration() { return calibration(Map.of()); }

    /**
     * {@code GET /v1/markets/favourites}: how often favourites won, by price and match length.
     *
     * @param options any of {@code from}, {@code to}, {@code tier}
     */
    public Response favourites(Map<String, ?> options) {
        return client.get("/v1/markets/favourites", DartsAPI.with(options));
    }

    /** {@code GET /v1/markets/favourites}: how often favourites won, by price and match length. */
    public Response favourites() { return favourites(Map.of()); }

    /**
     * {@code GET /v1/markets/upsets}: the longest-priced winners, and how often outsiders won.
     *
     * @param options any of {@code from}, {@code to}, {@code min_price}, {@code limit}
     */
    public Response upsets(Map<String, ?> options) {
        return client.get("/v1/markets/upsets", DartsAPI.with(options));
    }

    /** {@code GET /v1/markets/upsets}: the longest-priced winners, and how often outsiders won. */
    public Response upsets() { return upsets(Map.of()); }

    /**
     * {@code GET /v1/markets/value}: past matches where the model and the market disagreed, and which was right.
     *
     * @param options any of {@code from}, {@code to}, {@code edge}, {@code limit}
     */
    public Response disagreements(Map<String, ?> options) {
        return client.get("/v1/markets/value", DartsAPI.with(options));
    }

    /** {@code GET /v1/markets/value}: past matches where the model and the market disagreed, and which was right. */
    public Response disagreements() { return disagreements(Map.of()); }

    /**
     * {@code GET /v1/markets/formats}: how the length of a match changes how often the favourite wins.
     *
     * @param options any of {@code from}, {@code to}
     */
    public Response formats(Map<String, ?> options) {
        return client.get("/v1/markets/formats", DartsAPI.with(options));
    }

    /** {@code GET /v1/markets/formats}: how the length of a match changes how often the favourite wins. */
    public Response formats() { return formats(Map.of()); }
}
