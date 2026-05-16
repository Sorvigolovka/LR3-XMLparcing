package babynames;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.List;

/**
 * Генератор XML-документа на основі відфільтрованих Java-об'єктів (DOM).
 */
public class DomWriter {

    /**
     * Створює XML-файл з відфільтрованими іменами.
     *
     * @param names    список об'єктів BabyName
     * @param filePath шлях до файлу для збереження
     */
    public static void writeToXml(List<BabyName> names, String filePath) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.newDocument();

        // Кореневий елемент
        Element root = doc.createElement("filtered_names");
        root.setAttribute("ethnicity", names.isEmpty() ? "" : names.get(0).getEthnicity());
        root.setAttribute("total", String.valueOf(names.size()));
        doc.appendChild(root);

        // Додаємо кожне ім'я як елемент
        for (BabyName baby : names) {
            Element nameElement = doc.createElement("baby");

            Element nm = doc.createElement("nm");
            nm.setTextContent(baby.getName());
            nameElement.appendChild(nm);

            Element gndr = doc.createElement("gndr");
            gndr.setTextContent(baby.getGender());
            nameElement.appendChild(gndr);

            Element cnt = doc.createElement("cnt");
            cnt.setTextContent(String.valueOf(baby.getCount()));
            nameElement.appendChild(cnt);

            Element rnk = doc.createElement("rnk");
            rnk.setTextContent(String.valueOf(baby.getRank()));
            nameElement.appendChild(rnk);

            root.appendChild(nameElement);
        }

        // Запис у файл
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");

        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File(filePath));
        transformer.transform(source, result);

        System.out.println("XML-файл успішно збережено: " + filePath);
    }
}
