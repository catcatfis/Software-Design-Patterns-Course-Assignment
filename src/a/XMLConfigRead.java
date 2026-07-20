package a;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class XMLConfigRead {
    private static final String[] CONFIG_PATHS = {
            "a/config.xml",
            "config.xml"
    };

    public static String getChartType() {
        try (InputStream inputStream = openConfig()) {
            if (inputStream == null) {
                System.err.println("错误: 无法找到 config.xml 配置文件");
                return null;
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            disableExternalEntities(factory);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(inputStream);
            document.getDocumentElement().normalize();

            NodeList nodes = document.getElementsByTagName("chartType");
            if (nodes.getLength() == 0) {
                System.err.println("错误: config.xml 中没有找到 chartType 元素");
                return null;
            }

            Node chartTypeNode = nodes.item(0).getFirstChild();
            if (chartTypeNode == null) {
                System.err.println("错误: chartType 元素没有文本内容");
                return null;
            }

            return chartTypeNode.getNodeValue().trim();
        } catch (Exception e) {
            System.err.println("错误: 读取 config.xml 失败 - " + e.getMessage());
            return null;
        }
    }

    private static InputStream openConfig() throws IOException {
        ClassLoader classLoader = XMLConfigRead.class.getClassLoader();
        for (String path : CONFIG_PATHS) {
            InputStream inputStream = classLoader.getResourceAsStream(path);
            if (inputStream != null) {
                return inputStream;
            }
        }

        try {
            return new FileInputStream("src/a/config.xml");
        } catch (IOException ignored) {
            return null;
        }
    }

    private static void disableExternalEntities(DocumentBuilderFactory factory) {
        try {
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        } catch (Exception ignored) {
            // Some parsers do not support all hardening flags.
        }
        factory.setExpandEntityReferences(false);
    }
}
