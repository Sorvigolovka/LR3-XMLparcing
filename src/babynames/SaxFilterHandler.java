package babynames;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * SAX-обробник для фільтрації імен за етнічною групою.
 * Збирає задану кількість найпопулярніших імен та сортує за рейтингом.
 */
public class SaxFilterHandler extends DefaultHandler {
    private final String targetEthnicity;
    private final int maxNames;
    private final List<BabyName> filteredNames = new ArrayList<>();

    private StringBuilder currentText = new StringBuilder();
    private String currentTag = "";

    // Тимчасові поля для поточного запису
    private String tempName;
    private String tempGender;
    private String tempEthnicity;
    private String tempCount;
    private String tempRank;
    private boolean matchesEthnicity = false;

    public SaxFilterHandler(String targetEthnicity, int maxNames) {
        this.targetEthnicity = targetEthnicity;
        this.maxNames = maxNames;
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        currentTag = qName;
        currentText.setLength(0);

        if ("row".equals(qName)) {
            tempName = null;
            tempGender = null;
            tempEthnicity = null;
            tempCount = null;
            tempRank = null;
            matchesEthnicity = false;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        currentText.append(ch, start, length);
    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        String value = currentText.toString().trim();

        switch (qName) {
            case "nm":      tempName = value; break;
            case "gndr":    tempGender = value; break;
            case "ethcty":
                tempEthnicity = value;
                matchesEthnicity = targetEthnicity.equalsIgnoreCase(value);
                break;
            case "cnt":     tempCount = value; break;
            case "rnk":     tempRank = value; break;
            case "row":
                if (matchesEthnicity && filteredNames.size() < maxNames) {
                    try {
                        BabyName baby = new BabyName(
                            tempName,
                            tempGender,
                            tempEthnicity,
                            Integer.parseInt(tempCount),
                            Integer.parseInt(tempRank)
                        );
                        filteredNames.add(baby);
                    } catch (NumberFormatException e) {
                        System.err.println("Помилка парсингу числа: " + e.getMessage());
                    }
                }
                break;
        }
        currentTag = "";
    }

    /**
     * Повертає відсортований список відфільтрованих імен.
     */
    public List<BabyName> getSortedNames() {
        Collections.sort(filteredNames);
        return filteredNames;
    }
}
