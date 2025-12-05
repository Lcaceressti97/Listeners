/**
 * 
 */
package com.millicom.rm.api.util;

import java.io.StringReader;
import java.io.StringWriter;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

/**
 * @author aportiz@stefanini.com
 *
 */
public class SerializationUtil {

	public static <T> String marshallXMLObject(Class<T> clasz, Object object) throws Exception {
		JAXBContext ctx = JAXBContext.newInstance(clasz);
		Marshaller marshaller = ctx.createMarshaller();
		StringWriter sw = new StringWriter();
		marshaller.marshal(object, sw);
		return sw.toString();

	}

	public static <T> Object unMarshallXMLString(Class<T> clasz, String xml) throws Exception {
		JAXBContext ctx = JAXBContext.newInstance(clasz);
		Unmarshaller unMarshaller = ctx.createUnmarshaller();
		StringReader sr = new StringReader(xml);
		Object object = unMarshaller.unmarshal(sr);
		return object;
	}
}
