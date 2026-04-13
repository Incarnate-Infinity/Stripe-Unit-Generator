package org.castagno.devon.service;

import org.castagno.devon.model.StripeUnit;

import java.time.Instant;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class RandomFactory {
    private static final List<String> TYPES = List.of(
            "Meteorology", "Oil/Gas", "Motor racing", "Transportation", "Agriculture",
            "Water management", "Space science", "Rocketry", "Energy monitoring", "Healthcare"
    );

    private static final List<String> NAMES = List.of(
            "Alpha", "Beta", "Gamma", "Delta", "Omega"
    );

    private final Random random = new Random();
    private final String stackName;

    private String randomName() {
        return NAMES.get(random.nextInt(NAMES.size()))
                + "-" + random.nextInt(1000);
    }

    public RandomFactory(String stackName) {
        this.stackName = stackName;
    }

    private String randomType() {
        return TYPES.get(random.nextInt(TYPES.size()));
    }

    public StripeUnit generate() {
        return new StripeUnit(
                UUID.randomUUID().toString(),
                randomName(),
                Instant.now(),
                stackName,
                randomType()
        );
    }
}
