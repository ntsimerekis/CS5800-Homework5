package flyweight.test;

import flyweight.Document;
import flyweight.FlyWeightPropertiesFactory;

public class TestDocument {

    private static FlyWeightPropertiesFactory propertiesFactory = new FlyWeightPropertiesFactory();

    public void testAll() {
        System.out.println("Document Tests");
        System.out.println("Null Check: " + testNull());
        System.out.println("TestNulLStylizedString" + testNullStylizedString());
        System.out.println("Test Saving: " + testSaveDocument());
        System.out.println("Test Load: " + testLoadDocument());
    }

    public boolean testNull() {
        try {
            Document d = new Document(null, null);
        } catch (NullPointerException e) {
            return true;
        }

        return false;
    }

    public boolean testNullStylizedString() {
        Document d = new Document("test", propertiesFactory);

        try {
            d.addStylizedString(null, null, null, null);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean testSaveDocument() {
        Document d = new Document("test", propertiesFactory);
        d.addStylizedString("teststring", "Arial", "Red", 12);
        try {
            d.saveDocument();
        } catch (Exception e) {
            return false;
        }

        return true;
    }

    public boolean testLoadDocument() {
        testSaveDocument();

        Document d = Document.loadDocument("test", propertiesFactory);

        return d != null;
    }

}
