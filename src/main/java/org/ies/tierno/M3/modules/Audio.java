package org.ies.tierno.M3.modules;

import java.util.Objects;

public class Audio extends Archive {
    private int lengthSecs;

    public Audio(int size, String path, int lengthSecs) {
        super(size, path);
        this.lengthSecs = lengthSecs;
    }

    public int getLengthSecs() {
        return lengthSecs;
    }

    public void setLengthSecs(int lengthSecs) {
        this.lengthSecs = lengthSecs;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Audio text = (Audio) o;
        return Objects.equals(lengthSecs, text.lengthSecs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), lengthSecs);
    }

    @Override
    public String toString() {
        return "Text{" +
                "size='" + size + '\'' +
                ", path='" + path + '\'' +
                ", content='" + lengthSecs + '\'' +
                '}';
    }

    public void open() {
        archiveInfo();
        if (lengthSecs >= 60) {
            int lengthMin = lengthSecs / 60;
            double restSecs = lengthSecs % 60;
            if (lengthMin >= 60) {
                int lengthHour = lengthMin / 60;
                lengthMin %= 60;
                System.out.println("Tiempo del audio: " + lengthHour + ":" + lengthMin + ":" + restSecs + "\n");
            } else {
                System.out.println("Tiempo del audio: " + lengthMin + ":" + restSecs + "\n");
            }
        } else {
            System.out.println("Tiempo del audio: " + lengthSecs + "\n");
        }
    }
}
