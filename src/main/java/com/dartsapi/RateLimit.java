package com.dartsapi;

import java.util.Map;

/** The key's limits as an answer reported them. A figure is null where the answer did not say. */
public final class RateLimit {
    private final Map<String, String> headers;

    RateLimit(Map<String, String> headers) { this.headers = headers; }

    /** Calls a minute on this plan. */
    public Long limit() { return number("x-ratelimit-limit"); }
    /** Calls left this minute. */
    public Long remaining() { return number("x-ratelimit-remaining"); }
    /** Seconds until the minute starts again. */
    public Long resetsIn() { return number("x-ratelimit-reset"); }
    /** Calls in the whole period: a day on the free key, a month on a paid plan. */
    public Long allowance() { return number("x-allowance-limit"); }
    /** Calls left in that period. */
    public Long allowanceRemaining() { return number("x-allowance-remaining"); }
    /** Seconds until that period starts again. */
    public Long allowanceResetsIn() { return number("x-allowance-reset"); }

    private Long number(String name) {
        String v = headers.get(name);
        return v != null && v.matches("\\d{1,18}") ? Long.valueOf(v) : null;
    }

    @Override public String toString() {
        return remaining() + " of " + limit() + " calls left this minute, " + allowanceRemaining() + " of " + allowance() + " in the whole period";
    }
}
