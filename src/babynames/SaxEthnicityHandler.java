package babynames;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * SAX-обробник для збору унікальних етнічних груп з датасету.
 */
public class SaxEthnicityHandler extends DefaultHandler {
    private final Set<String> ethnicities = new LinkedHashSet<>();
    private final StringBuilder currentText = new StringBuilder();
    private boolean insideEthcty = false;

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        if ("ethcty".equals(qName)) {
            insideEthcty = true;
            currentText.setLength(0);
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        if (insideEthcty) {
            currentText.append(ch, start, length);
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        if ("ethcty".equals(qName)) {
            insideEthcty = false;
            String value = currentText.toString().trim();
            if (!value.isEmpty()) {
                ethnicities.add(value);
            }
        }
    }

    public Set<String> getEthnicities() {
        return ethnicities;
    }
}
