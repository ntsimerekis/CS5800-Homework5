package flyweight.test;

import flyweight.CharacterProperties;
import flyweight.FlyWeightPropertiesFactory;

public class TestFlyWeightPropertiesFactory {

    private FlyWeightPropertiesFactory flyWeightPropertiesFactory = new FlyWeightPropertiesFactory();

    public void testAll() {
        System.out.println("Testing FlyWeightPropertiesFactory");
        System.out.println("Null Checks: " + testNull());
        System.out.println("Flyweight Check: " + testFlyweight());
    }

    public boolean testNull() {
        return null != flyWeightPropertiesFactory.getCharacterProperty(null, null, null);
    }

    public boolean testFlyweight() {
        CharacterProperties characterProperties1 = flyWeightPropertiesFactory.getCharacterProperty("Arial", "Red", 12);
        CharacterProperties characterProperties2 = flyWeightPropertiesFactory.getCharacterProperty("Arial", "Red", 12);

        return characterProperties1 == characterProperties2;
    }
}
