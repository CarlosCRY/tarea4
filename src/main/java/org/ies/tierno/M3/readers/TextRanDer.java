package org.ies.tierno.M3.readers;

import org.ies.tierno.M3.models.Text;

import java.util.Random;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class TextRanDer implements Reader<Text> {
    private final static String[] TAPATH = {
        "/text", "/docs", "/archive", "/", "/media"
    };
    private final static String[] TATEXT = {
        "Érase en un lugar de la Mancha de cuyo nombre no me quiero acordar", "¡Pero me niego!", "Justo como lo planee",
        "Al despertar Gregorio Samsa una mañana, tras un sueño intranquilo," +
                " se encontró en su cama convertido en un monstruoso insecto.", "You shall be as gods", "La Li Lu Le Lo"
    };

    private final Random random;

    @Override
    public Text read() {
        return new Text (
            random.nextInt(100,5000),
            TAPATH[random.nextInt(TAPATH.length)],
            TATEXT[random.nextInt(TATEXT.length)]
        );
    }
}
