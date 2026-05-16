package babynames;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Читач згенерованого XML-документа за допомогою DOM-парсера.
 */
public class DomReader {

    /**
     * Читає XML-файл та повертає список об'єктів BabyName.
     */
    public static List<BabyName> readFromXml(String filePath) throws Exception {
        List<BabyName> names = new ArrayList<>();

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new File(filePath));
        doc.getDocumentElement().normalize();

        Element root = doc.getDocumentElement();
        String ethnicity = root.getAttribute("ethnicity");

        System.out.println("Читання даних для етнічної групи: " + ethnicity);
        System.out.println("------------------------------------------------------");

        NodeList babyNodes = doc.getElementsByTagName("baby");
        for (int i = 0; i < babyNodes.getLength(); i++) {
            Element babyEl = (Element) babyNodes.item(i);

            String name = getTagValue("nm", babyEl);
            String gender = getTagValue("gndr", babyEl);
            int count = Integer.parseInt(getTagValue("cnt", babyEl));
            int rank = Integer.parseInt(getTagValue("rnk", babyEl));

            BabyName baby = new BabyName(name, gender, ethnicity, count, rank);
            names.add(baby);
            System.out.println(baby);
        }

        System.out.println("------------------------------------------------------");
        return names;
    }

    private static String getTagValue(String tag, Element element) {
        NodeList nodeList = element.getElementsByTagName(tag);
        if (nodeList.getLength() > 0 && nodeList.item(0).getFirstChild() != null) {
            return nodeList.item(0).getFirstChild().getNodeValue();
        }
        return "";
    }
}
