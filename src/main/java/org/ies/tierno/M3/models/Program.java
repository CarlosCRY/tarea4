package org.ies.tierno.M3.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Program <T extends Archive> {
    private String name;
    private T[] archives;

    public void execute (String outputPath) {
        System.out.println(name);
        for (T archive: archives) {
            archive.open();
            archive.move(outputPath);
        }
    }
}
