package org.castagno.devon.model;

import java.time.Instant;

public class StripeUnit {
    private final String id;
    private final String name;
    private final Instant timestamp;
    private final String stack;
    private final String type;

    public StripeUnit(String id, String name, Instant timestamp,
                    String stack, String type) {
        this.id = id;
        this.name = name;
        this.timestamp = timestamp;
        this.stack = stack;
        this.type = type;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Instant getTimestamp() { return timestamp; }
    public String getStack() { return stack; }
    public String getType() { return type; }
}
