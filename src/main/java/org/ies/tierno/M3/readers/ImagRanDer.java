package org.ies.tierno.M3.readers;

import lombok.AllArgsConstructor;
import org.ies.tierno.M3.models.Image;

import java.util.Random;

@AllArgsConstructor
public class ImagRanDer implements Reader<Image> {
    private final static String[] IAPATH = {
        "/images", "/gallery", "/archive", "/", "/media"
    };

    private final Random random;

    @Override
    public Image read() {
        return new Image (
            random.nextInt(5000,5000000),
            IAPATH[random.nextInt(IAPATH.length)],
            random.nextInt(1000,2000),
            random.nextInt(1000,2000)
        );
    }
}
