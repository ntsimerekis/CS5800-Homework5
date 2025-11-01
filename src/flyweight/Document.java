package flyweight;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Document {

    private final String documentName;

    private final List<StylizedCharacter> characterList;

    private final FlyWeightPropertiesFactory propertiesFactory;

    public Document(String documentName, FlyWeightPropertiesFactory flyWeightPropertiesFactory) {
        if (documentName == null || flyWeightPropertiesFactory == null) {
            throw new NullPointerException();
        }

        this.documentName = documentName;
        this.propertiesFactory = flyWeightPropertiesFactory;
        this.characterList = new ArrayList<>();
    }

    private Document(String documentName, List<StylizedCharacter> characterList, FlyWeightPropertiesFactory flyWeightPropertiesFactory) {
        this.documentName = documentName;
        this.propertiesFactory = flyWeightPropertiesFactory;
        this.characterList = characterList;
    }

    public void addStylizedString(String stylizedString, String font, String color, Integer size) {

        if (stylizedString == null || font == null || color == null || size == null) {
            return;
        }

        stylizedString
            .chars()
            .forEachOrdered(character -> {
                characterList.add(new StylizedCharacter((char) character, propertiesFactory.getCharacterProperty(font, color, size)));
            });

    }

    public void saveDocument() {
        final File file = new File(documentName);

        try {
            final ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file));

            oos.writeObject(characterList);

            oos.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Document loadDocument(String documentName, FlyWeightPropertiesFactory flyWeightPropertiesFactory) {
        final File file = new File(documentName);

        final List<StylizedCharacter> characterList;

        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
            characterList = (List<StylizedCharacter>) ois.readObject();
            ois.close();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        return new Document(documentName, characterList, flyWeightPropertiesFactory);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(documentName)
                     .append(System.lineSeparator());
        characterList.forEach(character -> stringBuilder.append(character.toString()).append(System.lineSeparator()));

        return stringBuilder.toString();
    }
}
