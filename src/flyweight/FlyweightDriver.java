package flyweight;

import java.io.*;

public class FlyweightDriver {
    public static void main(String[] args) {

        final FlyWeightPropertiesFactory factory = FlyWeightPropertiesFactory.getInstance();

        System.out.println("Creating Document with String HelloWorldCS5800");
        final Document myDoc = new Document("mydoc", factory);
        myDoc.addStylizedString("Hello", "Arial", "Red", 12);
        myDoc.addStylizedString("World", "Calibri", "Green", 14);
        myDoc.addStylizedString("CS", "Verdana", "Black", 16);
        myDoc.addStylizedString("5800", "Calibri", "Blue", 12);
        System.out.println(myDoc);

        System.out.println("As you can see the CharacterProperties Objects are being shared amongst the same stylized characters");
        myDoc.saveDocument();

        System.out.println("Saved Doc. Now Loading again");
        final Document retrievedDoc = Document.loadDocument("mydoc", factory);

        System.out.println(retrievedDoc);

        System.out.println("Document is the same!");
    }
}
