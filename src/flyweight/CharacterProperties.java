package flyweight;

import java.io.Serializable;

public class CharacterProperties implements Serializable {

    private final String font;

    private final String color;

    private final Integer size;


    public CharacterProperties(String font, String color, Integer size) {
        this.font = font;
        this.color = color;
        this.size = size;
    }

    public String getFont() {
        return font;
    }

    public String getColor() {
        return color;
    }

    public Integer getSize() {
        return size;
    }

    @Override
    public String toString() {
        return font + " " + color + " " + size + " " + super.toString();
    }
}
