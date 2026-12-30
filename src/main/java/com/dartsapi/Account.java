package com.dartsapi;

import java.util.Map;

/** The key's own figures. Reached as {@code darts.account}. */
public final class Account {
    private final DartsAPI client;

    Account(DartsAPI client) { this.client = client; }

    /** {@code GET /v1/usage}: the plan, what it reaches, its limits and what is left of them. On the free key. */
    public Response usage() {
        return client.get("/v1/usage", DartsAPI.with(null));
    }
}
