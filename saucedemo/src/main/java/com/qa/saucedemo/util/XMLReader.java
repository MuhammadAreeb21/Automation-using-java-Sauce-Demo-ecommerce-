package com.qa.saucedemo.util;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;
import java.util.ArrayList;
import java.util.List;

public class XMLReader {

    public static Object[][] getXMLData(String filePath, String tagName) {
        try {
            File xmlFile = new File(filePath);
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName(tagName);
            int rowCount = nodeList.getLength();
            
            if (rowCount == 0) {
                System.out.println("DEBUG: Tag '" + tagName + "' not found!");
                return new Object[0][0];
            }

            // Pehli row se columns count karein (Sirf Element nodes)
            Node firstNode = nodeList.item(0);
            NodeList children = firstNode.getChildNodes();
            List<String> columnNames = new ArrayList<>();
            for (int j = 0; j < children.getLength(); j++) {
                if (children.item(j).getNodeType() == Node.ELEMENT_NODE) {
                    columnNames.add(children.item(j).getNodeName());
                }
            }

            int colCount = columnNames.size();
            System.out.println("DEBUG: Found " + rowCount + " rows and " + colCount + " columns for tag: " + tagName);

            Object[][] data = new Object[rowCount][colCount];

            for (int i = 0; i < rowCount; i++) {
                Element element = (Element) nodeList.item(i);
                for (int j = 0; j < colCount; j++) {
                    data[i][j] = element.getElementsByTagName(columnNames.get(j)).item(0).getTextContent();
                }
            }
            return data;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}