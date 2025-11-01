package flyweight.test;

public class TestAll {

    public static void main(String[] args) {
        TestDocument testDoc = new TestDocument();
        TestFlyWeightPropertiesFactory testFlyWeightPropertiesFactory = new TestFlyWeightPropertiesFactory();

        testDoc.testAll();
        testFlyWeightPropertiesFactory.testAll();
    }
}
