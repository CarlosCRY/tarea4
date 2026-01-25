package org.ies.tierno.M3.readers;

import lombok.AllArgsConstructor;
import org.ies.tierno.M3.models.Archive;
import org.ies.tierno.M3.models.Audio;
import org.ies.tierno.M3.models.Image;
import org.ies.tierno.M3.models.Text;
import org.ies.tierno.M3.readers.Reader;

import java.util.Random;

@AllArgsConstructor
public class ArchRanDer implements Reader<Archive> {
    private final Random random;
    private final Reader<Audio> audioReader;
    private final Reader<Image> imageReader;
    private final Reader<Text> textReader;

    public Archive read() {
        int suich = random.nextInt(0, 2);
        if (suich == 0) {
            return audioReader.read();
        } else if (suich == 1) {
            return imageReader.read();
        } else {
            return textReader.read();
        }
    }
}

