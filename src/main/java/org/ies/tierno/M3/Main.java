package org.ies.tierno.M3;

import org.ies.tierno.M3.models.*;
import org.ies.tierno.M3.readers.ArchRanDer;
import org.ies.tierno.M3.readers.AudiRanDer;
import org.ies.tierno.M3.readers.ImagRanDer;
import org.ies.tierno.M3.readers.ProgRanDer;
import org.ies.tierno.M3.readers.TextRanDer;


import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        AudiRanDer audioReader = new AudiRanDer(random);
        ImagRanDer imageReader = new ImagRanDer(random);
        TextRanDer textReader = new TextRanDer(random);
        ArchRanDer multiReader = new ArchRanDer(random, audioReader, imageReader, textReader);
        ProgRanDer<Audio> aProgReader = new ProgRanDer<Audio>(random, audioReader);
        ProgRanDer<Image> iProgReader = new ProgRanDer<Image>(random, imageReader);
        ProgRanDer<Text> tProgReader = new ProgRanDer<Text>(random, textReader);
        ProgRanDer<Archive> mProgReader = new ProgRanDer<Archive>(random, multiReader);

        Program mainProg;
        int suich = random.nextInt(0, 3);
        if (suich == 0) {
            mainProg = aProgReader.read();
        } else if (suich == 1) {
            mainProg = iProgReader.read();
        } else if (suich == 2) {
            mainProg = tProgReader.read();
        } else {
            mainProg = mProgReader.read();
        }
        System.out.println("Bienvenido a MeCrySoft Multi-Medium Manager 0.2.g ¿A donde quiere mover el programa?");
        mainProg.execute(scanner.nextLine());
    }
}
