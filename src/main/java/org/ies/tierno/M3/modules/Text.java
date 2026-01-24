package org.ies.tierno.M3.modules;

import java.util.Objects;

public class Text extends Archive {
    private String content;

    public Text (int size, String path, String content) {
        super(size, path);
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Text text = (Text) o;
        return Objects.equals(content, text.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), content);
    }

    @Override
    public String toString() {
        return "Text{" +
                "size='" + size + '\'' +
                ", path='" + path + '\'' +
                ", content='" + content + '\'' +
                '}';
    }

    @Override
    public void open() {
        archiveInfo();
        System.out.println(content + "\n");
    }
}
