package org.ies.tierno.M3.modules;

import lombok.Data;

@Data
public abstract class Archive {
    protected int size;
    protected String path;

    public Archive(int size, String path) {
        this.size = size;
        this.path = path;
    }

    public abstract void open();

    protected void move(String newPath) {
        if (path.equals(newPath)) {
            System.out.println("\nNo hay cambios\n");
        } else {
            path = newPath;
            System.out.println("\nSe ha movido el fichero a " + newPath + "\n");
        }
    }

    protected void archiveInfo() {
        System.out.println();
        if (size >= 1024) {
            double sizer = (double)size / 1024;
            if (sizer >= 1024.0) {
                sizer /= 1024;
                if (sizer >= 1024.0) {
                    sizer /= 1024;
                    System.out.println("Peso del archivo: " + sizer + "GB");
                        // Sí, todos sabemos que son Gibibytes, no Gigabytes.
                        // Lo mismo con el resto, pero es lo que manda Microsoft.
                } else {
                    System.out.println("Peso del archivo: " + sizer + "MB");
                }
            } else {
                System.out.println("Peso del archivo: " + sizer + "KB");
            }
        } else {
            System.out.println("Peso del archivo: " + size + "bytes");
        }
        System.out.println("Dirección: " + path);
    }



}
