package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;

public class LocatorReader {

    private final Document document;

    public LocatorReader(String fileName) {
        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream(fileName);
            if (is == null) {
                throw new RuntimeException("XML file is not found: " + fileName);
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            this.document = builder.parse(is);
            document.getDocumentElement().normalize();

        } catch (Exception e) {
            throw new RuntimeException("XML file could not be read: " + fileName, e);
        }
    }

    public By getLocator(String locatorName) {
        NodeList nodeList = document.getElementsByTagName("locator");

        for (int i = 0; i < nodeList.getLength(); i++) {
            Node node = nodeList.item(i);

            if (node.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) node;
                String name = element.getAttribute("name");

                if (name.equals(locatorName)) {
                    String type = element.getAttribute("type");
                    String value = element.getTextContent().trim();

                    return getBy(type, value);
                }
            }
        }

        throw new NoSuchElementException("inside XML '" + locatorName + "' named locator is not found.");


    }

    private By getBy(String type, String value) {
        return switch (type.toLowerCase()) {
            case "id" -> By.id(value);
            case "css", "cssselector" -> By.cssSelector(value);
            case "xpath" -> By.xpath(value);
            default -> throw new IllegalArgumentException("Invalid locator type: " + type);
        };
    }
}
