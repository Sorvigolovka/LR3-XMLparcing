package babynames;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * SAX-обробник для аналізу структури XML-документа.
 * Збирає унікальні теги та виводить частину документа.
 */
public class SaxStructureHandler extends DefaultHandler {
    private final Set<String> uniqueTags = new LinkedHashSet<>();
    private final StringBuilder currentText = new StringBuilder();
    private int elementCount = 0;
    private final int maxElements;
    private boolean printing;

    public SaxStructureHandler(int maxElements) {
        this.maxElements = maxElements;
        this.printing = true;
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        uniqueTags.add(qName);
        elementCount++;
        if (elementCount > maxElements) {
            printing = false;
        }
        if (printing) {
            StringBuilder sb = new StringBuilder();
            sb.append("<").append(qName);
            for (int i = 0; i < attributes.getLength(); i++) {
                sb.append(" ").append(attributes.getQName(i))
                  .append("=\"").append(attributes.getValue(i)).append("\"");
            }
            sb.append(">");
            System.out.print(sb);
        }
        currentText.setLength(0);
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        currentText.append(ch, start, length);
    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        if (printing) {
            System.out.print(currentText.toString().trim());
            System.out.print("</" + qName + ">\n");
        }
        currentText.setLength(0);
    }

    public Set<String> getUniqueTags() {
        return uniqueTags;
    }
}
