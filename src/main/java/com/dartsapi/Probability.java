package com.dartsapi;

import java.util.Map;

/** The model: what each player's results say about a match. Reached as {@code darts.probability}. */
public final class Probability {
    private final DartsAPI client;

    Probability(DartsAPI client) { this.client = client; }

    /**
     * {@code GET /v1/probability}: any two players over any length: {@code legs} alone, or {@code format} as {@code sets} with {@code sets} and {@code legs}.
     *
     * @param options any of {@code legs}, {@code sets}, {@code format}
     */
    public Response pairing(String playerId, String opponentId, Map<String, ?> options) {
        return client.get("/v1/probability", DartsAPI.with(options, "player_id", playerId, "opponent_id", opponentId));
    }

    /** {@code GET /v1/probability}: any two players over any length: {@code legs} alone, or {@code format} as {@code sets} with {@code sets} and {@code legs}. */
    public Response pairing(String playerId, String opponentId) { return pairing(playerId, opponentId, Map.of()); }

    /** {@code GET /v1/matches/{match_id}/probability}: the same for a real match, as things stood before it. */
    public Response match(String matchId) {
        return client.get("/v1/matches/{match_id}/probability", DartsAPI.with(null, "match_id", matchId));
    }

    /**
     * {@code GET /v1/props/180s}: how many 180s a pairing is expected to bring.
     *
     * @param options any of {@code line}, {@code legs}, {@code sets}, {@code format}
     */
    public Response maximums(String playerId, String opponentId, Map<String, ?> options) {
        return client.get("/v1/props/180s", DartsAPI.with(options, "player_id", playerId, "opponent_id", opponentId));
    }

    /** {@code GET /v1/props/180s}: how many 180s a pairing is expected to bring. */
    public Response maximums(String playerId, String opponentId) { return maximums(playerId, opponentId, Map.of()); }

    /**
     * {@code GET /v1/props/finishing}: the chance of a big checkout or a nine-darter.
     *
     * @param options any of {@code legs}, {@code sets}, {@code format}
     */
    public Response finishing(String playerId, String opponentId, Map<String, ?> options) {
        return client.get("/v1/props/finishing", DartsAPI.with(options, "player_id", playerId, "opponent_id", opponentId));
    }

    /** {@code GET /v1/props/finishing}: the chance of a big checkout or a nine-darter. */
    public Response finishing(String playerId, String opponentId) { return finishing(playerId, opponentId, Map.of()); }
}
