package org.example;

import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        final String XML_PATH = "data/powertools.xml";
        final String XSD_PATH = "data/powertools.xsd";
        final String XSL_PATH = "data/to_country.xsl";
        final String OUTPUT_XML = "data/output_by_country.xml";

        // 1. Валидация XML по XSD
        System.out.println("=== 1. Валидация XML по XSD ===");
        if (!XmlValidator.validate(XML_PATH, XSD_PATH)) {
            System.err.println("XML не прошёл валидацию. Завершение.");
            return;
        }

        // 2. Парсинг тремя способами (SAX, DOM, StAX)
        System.out.println("\n=== 2. Разбор XML и создание коллекции ===");
        List<PowerTool> saxTools = null;
        List<PowerTool> domTools = null;
        List<PowerTool> staxTools = null;
        try {
            saxTools = new SaxPowerToolParser().parse(XML_PATH);
            domTools = new DomPowerToolParser().parse(XML_PATH);
            staxTools = new StaxPowerToolParser().parse(XML_PATH);
        } catch (Exception e) {
            System.err.println("Ошибка парсинга: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        // Проверка, что все три результата одинаковы
        System.out.println("SAX  парсер: найдено " + saxTools.size() + " инструментов");
        System.out.println("DOM  парсер: найдено " + domTools.size() + " инструментов");
        System.out.println("StAX парсер: найдено " + staxTools.size() + " инструментов");

        // 3. Сортировка с помощью Comparator (по производительности)
        System.out.println("\n=== 3. Сортировка по производительности (убывание) ===");
        Collections.sort(saxTools, new PowerToolComparator());
        for (PowerTool tool : saxTools) {
            System.out.printf("%s (производительность: %d ед/час)\n",
                    tool.getModel(), tool.getPerformance());
        }

        // 4. XSL-преобразование (группировка по странам)
        System.out.println("\n=== 4. XSL-преобразование (группировка по странам) ===");
        try {
            XslTransformer.transform(XML_PATH, XSL_PATH, OUTPUT_XML);
        } catch (Exception e) {
            System.err.println("Ошибка XSL-преобразования: " + e.getMessage());
        }

        System.out.println("\nРазработчик: Парамонов С.В.");
        System.out.println("Дата получения: 09.05.2026");
        System.out.println("Дата сдачи: 16.05.2026");
    }
}