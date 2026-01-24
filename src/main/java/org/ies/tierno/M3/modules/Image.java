package org.ies.tierno.M3.modules;

import java.util.Objects;

public class Image extends Archive {
    private int iWidth;
    private int iHeight;

    public Image(int size, String path, int iWidth, int iHeight) {
        super(size, path);
        this.iWidth = iWidth;
        this.iHeight = iHeight;
    }

    public int getiWidth() {
        return iWidth;
    }

    public void setiWidth(int iWidth) {
        this.iWidth = iWidth;
    }

    public int getiHeight() {
        return iHeight;
    }

    public void setiHeight(int iHeight) {
        this.iHeight = iHeight;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Image image = (Image) o;
        return iWidth == image.iWidth && iHeight == image.iHeight;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), iWidth, iHeight);
    }

    @Override
    public String toString() {
        return "Text{" +
                "size='" + size + '\'' +
                ", path='" + path + '\'' +
                ", width='" + iWidth + '\'' +
                ", height='" + iHeight + '\'' +
                '}';
    }
    public void open() {
        archiveInfo();
        System.out.println("Ancho: " + iWidth + ", Alto: " + iHeight + "\n");
    }
}
