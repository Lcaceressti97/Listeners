package hn.com.tigomoney.configuration.utils;




import hn.com.tigomoney.configuration.constans.TigoMoneyConfigurationConstants;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * The class QueryFile contains the XML Query File functionality for TigoMoneyConfigurationDriver project.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 10/12/2018
 */
public final class QueryFile {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = LoggerFactory.getLogger(QueryFile.class);

	/**
	 * Instantiates a new query file.
	 */
	private QueryFile(){
	}

	/**
	 * Get the SQLs statements available from XML file (Queries.xml).
	 * @param fileName File name who contains all necessary queries to complete the task
	 * @param controlador The controller class to access XML file.
	 * @return A HashMap with the queries in the file name.
	 */
	public static Map<String, String> getSQL(final String fileName, final Object controlador) {
		Map<String, String> queries = new HashMap<String, String>();
		try {
			InputStream input = controlador.getClass().getClassLoader().getResourceAsStream(fileName);
			DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
			Document document = documentBuilder.parse(input);
			NodeList nodes = document.getElementsByTagName(TigoMoneyConfigurationConstants.SQL_TAG_NAME);
			Element element;
			for (int index = 0; index < nodes.getLength(); index++) {
				element = (Element) nodes.item(index);
				queries.put(element.getAttribute(TigoMoneyConfigurationConstants.SQL_ATTRIBUTE_TAG_ID), element.getTextContent());
			}
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}
		return queries;
	}
}