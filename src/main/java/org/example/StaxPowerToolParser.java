package org.example;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class StaxPowerToolParser {
    public List<PowerTool> parse(String fileName) throws Exception {
        XMLInputFactory factory = XMLInputFactory.newInstance();
        XMLStreamReader reader = factory.createXMLStreamReader(new FileInputStream(fileName));
        List<PowerTool> tools = new ArrayList<>();
        PowerTool current = null;
        String currentTag = null;
        StringBuilder content = new StringBuilder();

        while (reader.hasNext()) {
            int event = reader.next();
            switch (event) {
                case XMLStreamConstants.START_ELEMENT:
                    currentTag = reader.getLocalName();
                    if ("tool".equals(currentTag)) {
                        current = new PowerTool();
                    }
                    content.setLength(0);
                    break;
                case XMLStreamConstants.CHARACTERS:
                    content.append(reader.getText());
                    break;
                case XMLStreamConstants.END_ELEMENT:
                    String tag = reader.getLocalName();
                    if (current != null) {
                        switch (tag) {
                            case "model": current.setModel(content.toString().trim()); break;
                            case "handy": current.setHandy(content.toString().trim()); break;
                            case "origin": current.setOrigin(content.toString().trim()); break;
                            case "material": current.setMaterial(content.toString().trim()); break;
                            case "powerConsumption": current.setPowerConsumption(content.toString().trim()); break;
                            case "performance": current.setPerformance(Integer.parseInt(content.toString().trim())); break;
                            case "battery": current.setBattery(content.toString().trim()); break;
                            case "tool":
                                tools.add(current);
                                current = null;
                                break;
                        }
                    }
                    break;
            }
        }
        reader.close();
        return tools;
    }
}
