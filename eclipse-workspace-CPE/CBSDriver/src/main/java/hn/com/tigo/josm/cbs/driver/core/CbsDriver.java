/**
 * CbsDriver.java
 * CBSDriver
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.cbs.driver.core;

import java.util.HashMap;
import java.util.Map;

import javax.xml.soap.SOAPException;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.cbs.driver.common.HttpCBS;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * <p>
 * CbsDriver is a Driver Project which contains objects based on Webservices
 * objects. This project gets methods from services to be used on CBSAdapter
 * project.
 * </p>
 * <p>
 * The wsdls used are http://192.168.164.142:8011/CBS/WS/AR?WSDL and
 * http://192.168.164.142:8011/CBS/WS/BC?wsdl.
 * </p>
 * The principal tasks implemented are: Adjustment, QueryCustomerInfo,
 * ChangeSubOffering, QueryBalance..
 *
 * @author Leonardo Vijil
 * @version 1.0
 * @since 11/05/2016
 */
public class CbsDriver {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(CbsDriver.class);

	/** The cbs bc. */
	private final HttpCBS cbsBc;

	/** The cbs bb. */
	private final HttpCBS cbsBb;

	/** The cbs ar. */
	private final HttpCBS cbsAr;

	/**
	 * Instantiates a new cbs driver.
	 *
	 * @param endpointBc
	 *            the endpoint bc
	 * @param endPointBb
	 *            the end point bb
	 * @param endpointAr
	 *            the endpoint ar
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public CbsDriver(String endpointBc, String endPointBb, String endpointAr) throws AdapterException {

		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put("Content-Type", "text/xml; charset=utf-8");
		httpProperties.put("Connection", "Keep-Alive");
		try {
			cbsBc = new HttpCBS(endpointBc, httpProperties);
			cbsBb = new HttpCBS(endPointBb, httpProperties);
			cbsAr = new HttpCBS(endpointAr, httpProperties);
		} catch (SOAPException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

	}

	/**
	 * Execute driver.
	 *
	 * @param abstractDriver
	 *            the abstract driver
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public TaskResponseType executeDriver(final AbstractDriver<?> abstractDriver) throws AdapterException {
		abstractDriver.setCbsBc(cbsBc);
		abstractDriver.setCbsBb(cbsBb);
		abstractDriver.setCbsAr(cbsAr);
		return abstractDriver.execute();
	}

}
