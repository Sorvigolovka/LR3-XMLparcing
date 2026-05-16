package babynames;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.File;

/**
 * Валідатор XML-документів за XSD-схемою.
 */
public class XmlValidator {

    /**
     * Перевіряє відповідність XML-документа до XSD-схеми.
     *
     * @param xmlPath шлях до XML-файлу
     * @param xsdPath шлях до XSD-схеми
     * @return true, якщо документ валідний
     */
    public static boolean validate(String xmlPath, String xsdPath) {
        System.out.println("Перевірка файлу: " + xmlPath);
        System.out.println("За правилами схеми: " + xsdPath);
        System.out.println();

        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new File(xsdPath));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new File(xmlPath)));

            System.out.println("\u2705 УСПІХ! Структура XML-документа повністю відповідає XSD-схемі.");
            return true;
        } catch (Exception e) {
            System.out.println("\u274C ПОМИЛКА валідації: " + e.getMessage());
            return false;
        }
    }
}
