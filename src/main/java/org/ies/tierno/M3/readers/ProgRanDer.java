package org.ies.tierno.M3.readers;

import lombok.AllArgsConstructor;
import org.ies.tierno.M3.models.Archive;
import org.ies.tierno.M3.models.Program;

import java.util.Random;

@AllArgsConstructor
public class ProgRanDer <T extends Archive> implements Reader<Program<T>> {
    private final static String[] PRNAME = {
        "Mi Primer Programa", "Megruzopd Something Something", "Media Container", "Reproducer", "Auto Gallery"
    };
    private final Random random;
    private final Reader<T> archReader;

    @Override
    public Program<T> read() {
        T[] archives = (T[]) new Archive[random.nextInt(2, 5)];
        for (int i = 0; i < archives.length; i++) {
            archives[i] = archReader.read();
        }
        return new Program<> (
            PRNAME[random.nextInt(PRNAME.length)],
            archives
        );
    }
}

