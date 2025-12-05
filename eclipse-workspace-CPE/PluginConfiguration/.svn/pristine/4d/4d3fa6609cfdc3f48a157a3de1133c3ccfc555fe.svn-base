/**
 * ValidateMultipleSchema.java
 * PluginConfiguration
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.plugin.configuration.util;

import hn.com.tigo.josm.common.exceptions.GatewayPolicyException;
import hn.com.tigo.josm.common.exceptions.enumerators.GatewayPolicyErrorCode;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import javax.xml.XMLConstants;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;

import org.xml.sax.SAXException;

/**
 * ValidateMultipleSchema.
 * 
 * Class for validating multiple xsd.
 *
 * @author Alexis Berrio
 * @version 1.0
 * @since 30/01/2015 03:36:22 PM 2015
 */
public class ValidateMultipleSchema {

	/** Attribute that determine a Constant of SCHEMA_ROOT. */
	private static final String SCHEMA_ROOT = "/hn/com/tigo/josm/plugin/configuration/xsd/";
	
	/** Attribute that determine _validator. */
	private Validator _validator;
	
	/**
	 * Instantiates a new validate multiple schema.
	 *
	 * @param schemaNames the schema names
	 * @throws GatewayPolicyException the gateway policy exception
	 */
	public ValidateMultipleSchema(final List<String> schemaNames) throws GatewayPolicyException{
		
		final Source[] source = new Source[schemaNames.size()];

		final Class<? extends ValidateMultipleSchema> validateMultipleSchemaClass = getClass();
		for (int i = 0; i < schemaNames.size(); i++) {
			final InputStream resource = validateMultipleSchemaClass.getResourceAsStream(SCHEMA_ROOT
					.concat(schemaNames.get(i)));
			source[i] = new StreamSource(resource);
		}
		
		final SchemaFactory sf = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);

		try {
			final Schema schema = sf.newSchema(source);
			_validator = schema.newValidator();

		} catch (SAXException e) {
			throw new GatewayPolicyException(GatewayPolicyErrorCode.GATW_POL_VALIDATING_XML.getError(),
					GatewayPolicyErrorCode.GATW_POL_VALIDATING_XML.getMessage().concat(e.getMessage())
					, e);

		}

				
	}

	/**
	 * Method to validate the xsd of the plugins.
	 *
	 * @param xmlFile            the xml file
	 * @return the boolean
	 * @throws GatewayPolicyException             the gateway policy exception
	 */
	public Boolean validate(final File xmlFile) throws GatewayPolicyException {

		try {

			final StreamSource xmlSource = new StreamSource(xmlFile);
			_validator.validate(xmlSource);

		} catch (IOException | SAXException e) {
			throw new GatewayPolicyException(GatewayPolicyErrorCode.GATW_POL_VALIDATING_XML.getError(),
					GatewayPolicyErrorCode.GATW_POL_VALIDATING_XML.getMessage().concat(e.getMessage())
					, e);
		}

		return Boolean.TRUE;

	}

}
