package hn.com.tigo.josm.orchestrator.pretups.driver.request;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * The class Xml contains the XML structure for PretupsDriver project.
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Aug 22, 2016
 */
public class Xml {

	/** The name. */
	private String name;

	/** The content. */
	private String content;

	/** The name attributes. */
	private Map<String, String> nameAttributes = new HashMap<String, String>();

	/** The name children. */
	private Map<String, ArrayList<Xml>> nameChildren = new HashMap<String, ArrayList<Xml>>();

	/**
	 * Instantiates a new xml.
	 *
	 * @param inputSource
	 *            the input source
	 * @param rootName
	 *            the root name
	 * @throws AdapterException
	 */
	public Xml(InputSource inputSource, String rootName) throws AdapterException {
		this(rootElement(inputSource, rootName));
	}

	/**
	 * Instantiates a new xml.
	 *
	 * @param inputStream
	 *            the input stream
	 * @param rootName
	 *            the root name
	 * @throws AdapterException
	 */
	public Xml(InputStream inputStream, String rootName) throws AdapterException {
		this(rootElement(inputStream, rootName));
	}

	/**
	 * Instantiates a new xml.
	 *
	 * @param filename
	 *            the filename
	 * @param rootName
	 *            the root name
	 * @throws AdapterException
	 */
	public Xml(String filename, String rootName) throws AdapterException {
		this(fileInputStream(filename), rootName);
	}

	/**
	 * Instantiates a new xml.
	 *
	 * @param rootName
	 *            the root name
	 */
	public Xml(String rootName) {
		this.name = rootName;
	}

	/**
	 * Instantiates a new xml.
	 *
	 * @param element
	 *            the element
	 */
	private Xml(Element element) {
		this.name = element.getNodeName();
		this.content = element.getTextContent();
		final NamedNodeMap namedNodeMap = element.getAttributes();
		int n = namedNodeMap.getLength();
		for (int i = 0; i < n; i++) {
			Node node = namedNodeMap.item(i);
			final String tmpName = node.getNodeName();
			addAttribute(tmpName, node.getNodeValue());
		}
		final NodeList nodes = element.getChildNodes();
		n = nodes.getLength();
		for (int i = 0; i < n; i++) {
			Node node = nodes.item(i);
			int type = node.getNodeType();
			if (type == Node.ELEMENT_NODE) {
				final Xml child = new Xml((Element) node);
				addChild(node.getNodeName(), child);
			}
		}
	}

	/**
	 * Adds the attribute.
	 *
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 */
	public void addAttribute(String name, String value) {
		nameAttributes.put(name, value);
	}

	/**
	 * Adds the child.
	 *
	 * @param name
	 *            the name
	 * @param child
	 *            the child
	 */
	private void addChild(String name, Xml child) {
		ArrayList<Xml> children = nameChildren.get(name);
		if (children == null) {
			children = new ArrayList<Xml>();
			nameChildren.put(name, children);
		}
		children.add(child);
	}

	/**
	 * Name.
	 *
	 * @return the string
	 */
	public String name() {
		return name;
	}

	/**
	 * Sets the content.
	 *
	 * @param content
	 *            the new content
	 */
	public void setContent(String content) {
		this.content = content;
	}

	/**
	 * Content.
	 *
	 * @return the string
	 */
	public String content() {
		return content;
	}

	/**
	 * Adds the child.
	 *
	 * @param xml
	 *            the xml
	 */
	public void addChild(Xml xml) {
		addChild(xml.name(), xml);
	}

	/**
	 * Adds the children.
	 *
	 * @param xmls
	 *            the xmls
	 */
	public void addChildren(Xml... xmls) {
		for (Xml xml : xmls) {
			addChild(xml.name(), xml);
		}
	}

	/**
	 * Child.
	 *
	 * @param name
	 *            the name
	 * @return the xml
	 * @throws AdapterException
	 */
	public Xml child(String name) throws AdapterException {
		final Xml child = optChild(name);
		if (child == null) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, "Could not find child node: " + name);
		}
		return child;
	}

	/**
	 * Opt child.
	 *
	 * @param name
	 *            the name
	 * @return the xml
	 * @throws AdapterException
	 */
	public Xml optChild(String name) throws AdapterException {
		ArrayList<Xml> children = children(name);
		int n = children.size();
		if (n > 1) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,
					"Could not find individual child node: " + name);
		}
		return n == 0 ? null : children.get(0);
	}

	/**
	 * Option.
	 *
	 * @param name
	 *            the name
	 * @return true, if successful
	 * @throws AdapterException
	 */
	public boolean option(String name) throws AdapterException {
		return optChild(name) != null;
	}

	/**
	 * Children.
	 *
	 * @param name
	 *            the name
	 * @return the array list
	 */
	public ArrayList<Xml> children(String name) {
		ArrayList<Xml> children = nameChildren.get(name);
		return children == null ? new ArrayList<Xml>() : children;
	}

	/**
	 * String.
	 *
	 * @param name
	 *            the name
	 * @return the string
	 * @throws AdapterException
	 */
	public String string(String name) throws AdapterException {
		String value = optString(name);
		if (value == null) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR,
					"Could not find attribute: " + name + ", in node: " + this.name);
		}
		return value;
	}

	/**
	 * Opt string.
	 *
	 * @param name
	 *            the name
	 * @return the string
	 */
	public String optString(String name) {
		return nameAttributes.get(name);
	}

	/**
	 * Integer.
	 *
	 * @param name
	 *            the name @return the int @throws AdapterException @throws
	 */
	public int integer(String name) throws AdapterException {
		return Integer.parseInt(string(name));
	}

	/**
	 * Opt integer.
	 *
	 * @param name
	 *            the name
	 * @return the integer
	 * @throws AdapterException
	 */
	public Integer optInteger(String name) throws AdapterException {
		final String string = optString(name);
		return string == null ? null : integer(name);
	}

	/**
	 * Double value.
	 *
	 * @param name
	 *            the name
	 * @return the double
	 */
	public double doubleValue(String name) {
		return Double.parseDouble(optString(name));
	}

	/**
	 * Opt double.
	 *
	 * @param name
	 *            the name
	 * @return the double
	 */
	public Double optDouble(String name) {
		final String string = optString(name);
		return string == null ? null : doubleValue(name);
	}

	/**
	 * Root element.
	 *
	 * @param inputStream
	 *            the input stream
	 * @param rootName
	 *            the root name
	 * @return the element
	 * @throws AdapterException
	 */
	private static Element rootElement(InputStream inputStream, String rootName) throws AdapterException {
		try {
			DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = builderFactory.newDocumentBuilder();
			Document document = builder.parse(inputStream);
			Element rootElement = document.getDocumentElement();
			if (!rootElement.getNodeName().equals(rootName)) {
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, "Could not find root node: " + rootName);
			}
			return rootElement;
		} catch (IOException | ParserConfigurationException | SAXException exception) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, exception.getMessage());
		} finally {
			if (inputStream != null) {
				try {
					inputStream.close();
				} catch (IOException exception) {
					throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, exception.getMessage());
				}
			}
		}
	}

	/**
	 * Root element.
	 *
	 * @param inputSource
	 *            the input source
	 * @param rootName
	 *            the root name
	 * @return the element
	 * @throws AdapterException
	 */
	private static Element rootElement(InputSource inputSource, String rootName) throws AdapterException {
		try {
			DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = builderFactory.newDocumentBuilder();
			Document document = builder.parse(inputSource);
			Element rootElement = document.getDocumentElement();
			if (!rootElement.getNodeName().equals(rootName)) {
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, "Could not find root node: " + rootName);
			}
			return rootElement;
		} catch (IOException | ParserConfigurationException | SAXException exception) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, exception.getMessage());
		}
	}

	/**
	 * File input stream.
	 *
	 * @param filename
	 *            the filename
	 * @return the file input stream
	 * @throws AdapterException
	 */
	private static FileInputStream fileInputStream(String filename) throws AdapterException {
		try {
			return new FileInputStream(filename);
		} catch (IOException exception) {
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, exception.getMessage());
		}
	}
}
