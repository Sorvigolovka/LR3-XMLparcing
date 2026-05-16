package babynames;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.List;
import java.util.Set;

/**
 * Головний клас для виконання всіх завдань лабораторної роботи №3.
 * Парсинг, фільтрація та валідація XML-документів (SAX + DOM).
 */
public class Main {

    // Шляхи до файлів
    private static final String DATASET_PATH = "data/Popular_Baby_Names_NY.xml";
    private static final String FRAGMENT_PATH = "data/fragment.xml";
    private static final String SCHEMA_PATH = "data/schema.xsd";
    private static final String OUTPUT_PATH = "data/Filtered_Baby_Names.xml";

    // Параметри фільтрації
    private static final String TARGET_ETHNICITY = "ASIAN AND PACIFIC ISLANDER";
    private static final int TOP_N = 15;

    public static void main(String[] args) {
        try {
            // === Крок 1: Аналіз структури та збір унікальних тегів (SAX) ===
            System.out.println("--- Завдання №0 (Крок 1): Аналіз структури та збір тегів (SAX) ---");
            System.out.println();
            System.out.println("[ЧАСТИНА ДОКУМЕНТА]:");

            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();

            SaxStructureHandler structureHandler = new SaxStructureHandler(30);
            saxParser.parse(new File(DATASET_PATH), structureHandler);

            Set<String> tags = structureHandler.getUniqueTags();
            System.out.println();
            System.out.println("[УНІКАЛЬНІ ТЕГИ] (" + tags.size() + " шт.):");
            for (String tag : tags) {
                System.out.println("  - " + tag);
            }
            System.out.println();

            // === Крок 2: Валідація XML за XSD-схемою ===
            System.out.println("--- Завдання №0 (Крок 2): Валідація XML за XSD-схемою ---");
            System.out.println();
            XmlValidator.validate(FRAGMENT_PATH, SCHEMA_PATH);
            System.out.println();

            // === Крок 3: Отримання переліку етнічних груп (SAX) ===
            System.out.println("--- Завдання №0 (Крок 3): Отримання переліку етнічних груп (SAX) ---");
            System.out.println();
            System.out.println("Читання документа...");
            System.out.println();

            SaxEthnicityHandler ethnicityHandler = new SaxEthnicityHandler();
            saxParser.parse(new File(DATASET_PATH), ethnicityHandler);

            Set<String> ethnicities = ethnicityHandler.getEthnicities();
            System.out.println("[ПРЕДСТАВЛЕНІ ЕТНІЧНІ ГРУПИ]:");
            for (String eth : ethnicities) {
                System.out.println("  - " + eth);
            }
            System.out.println();
            System.out.println("Крок 3 успішно завершено!");
            System.out.println();

            // === Крок 4: Фільтрація, сортування та збереження (SAX + DOM) ===
            System.out.println("--- Завдання №0 (Крок 4): Фільтрація та збереження у XML (SAX + DOM) ---");
            System.out.println();
            System.out.println("Цільова група: " + TARGET_ETHNICITY);
            System.out.println("Кількість імен: " + TOP_N);
            System.out.println();

            SaxFilterHandler filterHandler = new SaxFilterHandler(TARGET_ETHNICITY, TOP_N);
            saxParser.parse(new File(DATASET_PATH), filterHandler);

            List<BabyName> sortedNames = filterHandler.getSortedNames();
            System.out.println("Знайдено та відсортовано " + sortedNames.size() + " імен.");

            DomWriter.writeToXml(sortedNames, OUTPUT_PATH);
            System.out.println();

            // === Крок 5: Читання згенерованого XML (DOM) ===
            System.out.println("--- Завдання №0 (Крок 5): Читання згенерованого XML (DOM) ---");
            System.out.println();
            DomReader.readFromXml(OUTPUT_PATH);
            System.out.println();
            System.out.println("Крок 5 успішно завершено! Всі завдання виконано.");

        } catch (Exception e) {
            System.err.println("Критична помилка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
