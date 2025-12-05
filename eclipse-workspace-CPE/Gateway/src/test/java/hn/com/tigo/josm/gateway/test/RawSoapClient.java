/**
 * RawSoapClient.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.log4j.Logger;
import org.apache.xml.serialize.OutputFormat;
import org.apache.xml.serialize.XMLSerializer;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/**
 * RawSoapClient.
 * 
 * Class that allow execute services in the unit test.
 * 
 * @author Jhon Cortes
 * @version
 * @since 24-11-2014 14:48:20 PM
 */
public final class RawSoapClient {

	/** This attribute will store an instance of log4j for BrokerTest class. */
	private static final Logger LOGGER = Logger.getLogger(RawSoapClient.class);

	/**
	 * Instantiates a new raw soap client.
	 */
	private RawSoapClient() {
		super();
	}

	/**
	 * Method that processes the soap request in a specific wsdl.
	 *
	 * @param urlString
	 *            the url string of the wsdl test.
	 * @param payload
	 *            the request in format xml.
	 */
	public static void processRequest(final String urlString, final String payload) {

		try {

			final byte[] bytes = payload.getBytes();
			final URL url = new URL(urlString);

			final URLConnection connection = url.openConnection();
			final HttpURLConnection httpConn = (HttpURLConnection) connection;

			httpConn.setRequestProperty("Content-Length", String.valueOf(bytes.length));
			httpConn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			httpConn.setRequestProperty("SOAPAction", "");
			httpConn.setRequestMethod("POST");
			httpConn.setDoOutput(true);
			httpConn.setDoInput(true);

			final OutputStream out = httpConn.getOutputStream();
			out.write(bytes);
			out.close();

			final BufferedReader in = new BufferedReader(new InputStreamReader(httpConn.getInputStream()));

			final StringBuilder stringBuilder = new StringBuilder();

			String inputLine;
			while ((inputLine = in.readLine()) != null) {
				stringBuilder.append(inputLine);
			}

			LOGGER.info(format(stringBuilder.toString()));

			in.close();

		} catch (IOException e) {
			LOGGER.error("Failed to process the request", e);
		}

	}

	/**
	 * Method that allow convert string to document xml.
	 *
	 * @param xml
	 *            the xml
	 * @return the document
	 */
	private static Document convertStringToDocument(final String xml) {

		Document doc = null;

		try {

			final DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			final DocumentBuilder builder = factory.newDocumentBuilder();
			doc = builder.parse(new InputSource(new StringReader(xml)));
		} catch (ParserConfigurationException | SAXException | IOException e) {
			LOGGER.error("Failed to convert xml to document object", e);
		}

		return doc;

	}

	/**
	 * Method that allow format a string xml.
	 *
	 * @param unformattedXml
	 *            the unformatted xml
	 * @return the xml formated
	 */
	public static String format(final String unformattedXml) {

		String xmlFormated = null;

		try {

			final Document document = convertStringToDocument(unformattedXml);
			final OutputFormat format = new OutputFormat(document);
			final Writer out = new StringWriter();
			final XMLSerializer serializer = new XMLSerializer(out, format);

			format.setLineWidth(65);
			format.setIndenting(true);
			format.setIndent(2);

			serializer.serialize(document);

			xmlFormated = out.toString();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return xmlFormated;

	}

}
