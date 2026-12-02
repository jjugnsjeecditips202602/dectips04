package io.github.futokiyo.dectips04.ejb.timer;

import java.time.Instant;
import java.util.function.Consumer;

import jakarta.ejb.Timer;

/**
 * Timeout handler that logs timer info.
 */
public enum TimeoutHandler implements Consumer<Timer> {
    INSTANCE;

    @Override
    public void accept(Timer timer) {
        Instant now = Instant.now();
        System.out.println(String.format("Timeout received for %s[%d] at %s", timer.getInfo(), timer.hashCode(), now));
    }
}
