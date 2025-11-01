package flyweight;

import java.io.Serializable;

public class StylizedCharacter implements Serializable {

    private CharacterProperties properties;

    private final java.lang.Character thisChar;

    public StylizedCharacter(java.lang.Character thisChar, CharacterProperties properties) {
        this.thisChar = thisChar;
        this.properties = properties;
    }

    public java.lang.Character getThisChar() {
        return thisChar;
    }

    public CharacterProperties getProperties() {
        return properties;
    }

    public void setProperties(CharacterProperties properties) {
        this.properties = properties;
    }

    public String toString() {
        return thisChar + " " + properties;
    }
}
