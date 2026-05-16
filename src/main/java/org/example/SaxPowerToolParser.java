package org.example;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.util.ArrayList;
import java.util.List;

public class SaxPowerToolParser {
    public List<PowerTool> parse(String fileName) throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser parser = factory.newSAXParser();
        PowerToolHandler handler = new PowerToolHandler();
        parser.parse(fileName, handler);
        return handler.getTools();
    }

    private static class PowerToolHandler extends DefaultHandler {
        private List<PowerTool> tools = new ArrayList<>();
        private PowerTool currentTool;
        private StringBuilder content = new StringBuilder();
        private boolean inTc = false;
        private String currentTcField = null;

        @Override
        public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
            content.setLength(0);
            switch (qName) {
                case "tool":
                    currentTool = new PowerTool();
                    break;
                case "tc":
                    inTc = true;
                    break;
                case "powerConsumption":
                    if (inTc) currentTcField = "powerConsumption";
                    break;
                case "performance":
                    if (inTc) currentTcField = "performance";
                    break;
                case "battery":
                    if (inTc) currentTcField = "battery";
                    break;
            }
        }

        @Override
        public void characters(char[] ch, int start, int length) throws SAXException {
            content.append(ch, start, length);
        }

        @Override
        public void endElement(String uri, String localName, String qName) throws SAXException {
            String text = content.toString().trim();
            switch (qName) {
                case "model":
                    currentTool.setModel(text);
                    break;
                case "handy":
                    currentTool.setHandy(text);
                    break;
                case "origin":
                    currentTool.setOrigin(text);
                    break;
                case "material":
                    currentTool.setMaterial(text);
                    break;
                case "powerConsumption":
                    if (inTc) currentTool.setPowerConsumption(text);
                    break;
                case "performance":
                    if (inTc) currentTool.setPerformance(Integer.parseInt(text));
                    break;
                case "battery":
                    if (inTc) currentTool.setBattery(text);
                    break;
                case "tc":
                    inTc = false;
                    currentTcField = null;
                    break;
                case "tool":
                    tools.add(currentTool);
                    break;
            }
        }

        public List<PowerTool> getTools() { return tools; }
    }
}
