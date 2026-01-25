package org.ies.tierno.M3.readers;

import lombok.AllArgsConstructor;
import org.ies.tierno.M3.models.Audio;

import java.util.Random;

@AllArgsConstructor
public class AudiRanDer implements Reader<Audio> {
    private final static String[] AAPATH = {
        "/sounds", "/music", "/archive", "/", "/media"
    };

    private final Random random;

    @Override
    public Audio read() {
        return new Audio (
            random.nextInt(50000,8000000),
            AAPATH[random.nextInt(AAPATH.length)],
            random.nextInt(1,6000)
        );
    }
}
