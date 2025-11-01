package flyweight;

import java.util.HashMap;

public class FlyWeightPropertiesFactory {

    private static final FlyWeightPropertiesFactory instance = new FlyWeightPropertiesFactory();

    private final HashMap<String, CharacterProperties> properties = new HashMap<>();

    public static FlyWeightPropertiesFactory getInstance() {
        return instance;
    }

    private static String canonicalKey(String font, String color, Integer size) {
       return font + '$' + color + '$' + size;
    }

    public CharacterProperties getCharacterProperty(String font, String color, Integer size) {
        if (font == null || color == null || size == null) {
            return new CharacterProperties("","",0);
        }

        if (properties.containsKey(canonicalKey(font, color, size))) {
            return properties.get(canonicalKey(font, color, size));
        }

        final CharacterProperties newProperty = new CharacterProperties(font, color, size);
        properties.put(canonicalKey(font, color, size), newProperty);

        return newProperty;
    }
}
