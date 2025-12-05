package hn.tigo.money.tag.trigger.util;

import java.io.InputStream;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class DataBaseQuery {

    /**
     * Attribute that determine log.
     */
    private static Logger log = Logger.getLogger(DataBaseQuery.class);

    /**
     *
     * @param fileName File name who contains all necessary queries to complete
     * the task
     * @param obj The controller class
     * @return A hasmap with the queries in the file name.
     */
    public static HashMap<String, String> getSQL(final String fileName,
            final Object obj) {
        HashMap<String, String> queries = new HashMap<String, String>();

        try {
            InputStream is = obj.getClass().getResourceAsStream(
                    Constants.QUERY_PATH.concat(fileName));
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory
                    .newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory
                    .newDocumentBuilder();
            Document document = documentBuilder.parse(is);
            NodeList nodes = document
                    .getElementsByTagName(Constants.SQL_TAG_NAME);
            for (int index = 0; index < nodes.getLength(); index++) {
                Node node = nodes.item(index);
                Element element = (Element) node;
                queries.put(
                        element.getAttribute(Constants.SQL_ATTRIBUTE_TAG_ID),
                        element.getTextContent());
            }
        } catch (Exception e) {
            log.error(e);
        }

        return queries;

    }
}
