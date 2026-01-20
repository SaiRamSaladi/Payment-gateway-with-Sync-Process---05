package com.gateway.utils;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class RetryUtil {

    public static Instant nextRetry(int attempt, boolean testMode) {
        if (testMode) {
            return Instant.now().plusSeconds(
                switch (attempt) {
                    case 1 -> 5;
                    case 2 -> 10;
                    case 3 -> 15;
                    case 4 -> 20;
                    default -> 0;
                }
            );
        }

        return Instant.now().plus(
            switch (attempt) {
                case 1 -> 1;
                case 2 -> 5;
                case 3 -> 30;
                case 4 -> 120;
                default -> 0;
            },
            ChronoUnit.MINUTES
        );
    }
}
