package org.example;

import javax.xml.transform.*;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.File;

public class XslTransformer {
    public static void transform(String xmlPath, String xslPath, String outputPath) throws TransformerException {
        TransformerFactory factory = TransformerFactory.newInstance();
        Source xsl = new StreamSource(new File(xslPath));
        Transformer transformer = factory.newTransformer(xsl);
        Source xml = new StreamSource(new File(xmlPath));
        Result result = new StreamResult(new File(outputPath));
        transformer.transform(xml, result);
        System.out.println("XSL-преобразование выполнено. Результат: " + outputPath);
    }
}
