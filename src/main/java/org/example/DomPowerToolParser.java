package org.example;

import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.ArrayList;
import java.util.List;

public class DomPowerToolParser {
    public List<PowerTool> parse(String fileName) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(fileName);
        doc.getDocumentElement().normalize();

        NodeList toolNodes = doc.getElementsByTagName("tool");
        List<PowerTool> tools = new ArrayList<>();
        for (int i = 0; i < toolNodes.getLength(); i++) {
            Element toolElem = (Element) toolNodes.item(i);
            PowerTool tool = new PowerTool();
            tool.setModel(getText(toolElem, "model"));
            tool.setHandy(getText(toolElem, "handy"));
            tool.setOrigin(getText(toolElem, "origin"));
            tool.setMaterial(getText(toolElem, "material"));

            Element tcElem = (Element) toolElem.getElementsByTagName("tc").item(0);
            tool.setPowerConsumption(getText(tcElem, "powerConsumption"));
            tool.setPerformance(Integer.parseInt(getText(tcElem, "performance")));
            tool.setBattery(getText(tcElem, "battery"));
            tools.add(tool);
        }
        return tools;
    }

    private String getText(Element parent, String tagName) {
        NodeList list = parent.getElementsByTagName(tagName);
        if (list.getLength() == 0) return "";
        return list.item(0).getTextContent().trim();
    }
}
