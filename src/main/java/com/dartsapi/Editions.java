package com.dartsapi;

import java.util.List;
import java.util.Map;

/** One staging of a competition: the 2026 World Championship, say. Reached as {@code darts.editions}. */
public final class Editions {
    private final DartsAPI client;

    Editions(DartsAPI client) { this.client = client; }

    /** {@code GET /v1/editions/{edition_id}}: the field, the winner and how complete it is. */
    public Response get(String editionId) {
        return client.get("/v1/editions/{edition_id}", DartsAPI.with(null, "edition_id", editionId));
    }

    /** {@code GET /v1/editions/{edition_id}/standings}: league and group tables, Premier League nights included. */
    public Response standings(String editionId) {
        return client.get("/v1/editions/{edition_id}/standings", DartsAPI.with(null, "edition_id", editionId));
    }

    /** {@code GET /v1/editions/{edition_id}/outrights}: each player's chance of the title and of reaching each round. */
    public Response titleChances(String editionId) {
        return client.get("/v1/editions/{edition_id}/outrights", DartsAPI.with(null, "edition_id", editionId));
    }

    /**
     * {@code POST /v1/simulate/bracket}: the same for a draw of your own. {@code draw} is player ids in draw order, a
     * power of two long, with null for a bye (use {@code Arrays.asList}); {@code rounds} gives each round's length,
     * such as {@code Map.of("legs", 6)}.
     */
    public Response simulate(List<String> draw, List<Map<String, Integer>> rounds) {
        return client.request("POST", "/v1/simulate/bracket", Map.of(), DartsAPI.with(null, "draw", draw, "rounds", rounds), "cursor");
    }
}
