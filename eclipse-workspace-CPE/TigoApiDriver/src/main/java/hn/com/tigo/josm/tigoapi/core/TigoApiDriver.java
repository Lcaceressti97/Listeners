package hn.com.tigo.josm.tigoapi.core;

import hn.com.tigo.josm.abstractsdriver.DataBaseAbstractDriver;
import hn.com.tigo.josm.abstractsdriver.ExistsOnTheFlyAbstractDriver;
import hn.com.tigo.josm.abstractsdriver.GetUserDetailsAbstractDriver;
import hn.com.tigo.josm.abstractsdriver.GotoMarketExecuterAbstractDriver;
import hn.com.tigo.josm.abstractsdriver.TTAbstractDriver;
import hn.com.tigo.josm.common.adapter.config.AdapterConfig;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.constans.ConstansGetUserDetails;
import hn.com.tigo.josm.constans.ConstansOnTheFlyBalance;
import hn.com.tigo.josm.constans.ConstansRuleEngine;
import hn.com.tigo.josm.constans.ConstansTagAndTrigger;
import hn.com.tigo.josm.constans.ConstantsGotoMarket;
import hn.com.tigo.josm.constans.TigoApiDriverConstants;
import hn.com.tigo.josm.http.HttpConnector;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;


/**
 * The class TigoApiDriver class contains the methods to call different services and perform database queries
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 13/10/2018
 */
public class TigoApiDriver {

	/** Attribute that determine the LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(TigoApiDriver.class.getName());

	/** The endpoint consulta. */
	private String endpointConsulta;

	/** The endpoint TagAndTrigger */
	private String endpointTagAndTrigger;

	/** The endpoint get user detail. */
	private String endpointGetUserDetail;

	/** The endpoint has on fly. */
	private String endpointHasOnFly;

	/** The http connector. */
	private HttpConnector httpConnector;

	/** The properties. */
	private Map<String, String> properties;

	/** The service session. */
	private ServiceSession serviceSession;


	/**
	 * Instantiates a new GotoMarket driver and generate the id.
	 * @param serviceSession 
	 */
	public TigoApiDriver(final AdapterConfig config, final ServiceSession serviceSession) {
		String url=TigoApiDriverConstants.URL;
		endpointTagAndTrigger = ((String) ((ConnectionConfig) config.getDriverConfig().getConnections().get(ConstansTagAndTrigger.TAG_TRIGGER_CONF)).getParameters().get(url));
		endpointHasOnFly=((String) ((ConnectionConfig) config.getDriverConfig().getConnections().get(ConstansOnTheFlyBalance.ON_FLY_BALANCE_CONF)).getParameters().get(url));
		endpointConsulta=((String) ((ConnectionConfig) config.getDriverConfig().getConnections().get(ConstantsGotoMarket.GOTO_MARKET_CONF)).getParameters().get(url));
		endpointGetUserDetail=((String) ((ConnectionConfig) config.getDriverConfig().getConnections().get(ConstansGetUserDetails.GET_USER_DETAIL_CONF)).getParameters().get(url));
		properties = new HashMap<String, String>();
		properties.put("Content-Type", "text/xml");
		this.serviceSession=serviceSession;
	}

	/**
	 * Execute driver to call TagAndTrigger Service.
	 *
	 * @param abstractDriver the abstract driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType executeDriver(TTAbstractDriver<?> abstractDriver)throws AdapterException {
		validateUrl(endpointTagAndTrigger);
		httpConnector = new HttpConnector(ConstansTagAndTrigger.STATIC_URL ,endpointTagAndTrigger, properties);
		abstractDriver.setHttpConnector(httpConnector);
		return abstractDriver.execute();
	}

	/**
	 * Execute driver to connect to the database and make queries.
	 *
	 * @param abstractDriver the abstract driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType executeDriver(final DataBaseAbstractDriver abstractDriver)throws AdapterException {
		SessionBase sessionBase;
		try {
			sessionBase = serviceSession.getSessionBase(ConstansRuleEngine.PARTITION_FILE);
			abstractDriver.setSessionBase(sessionBase);
			abstractDriver.setServiceSssesion(serviceSession);
		} catch (PersistenceException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.SESSION_ERROR);
		}
		final TaskResponseType response = abstractDriver.execute();
		if (response.getResponseCode() != 0) {
			LOGGER.error(response.getResponseDescription());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, response.getResponseDescription(),
					String.valueOf(response.getResponseCode()), null);
		}
		return response ;
	}

	/**
	 * Execute driver to call GetOnTheFlyBalance Service.
	 *
	 * @param abstractDriver the abstract driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType executeDriver(ExistsOnTheFlyAbstractDriver<?> abstractDriver)throws AdapterException {
		validateUrl(endpointHasOnFly);
		httpConnector = new HttpConnector(ConstansOnTheFlyBalance.STATIC_URL, endpointHasOnFly, properties);
		abstractDriver.setHttpConnector(httpConnector);
		return abstractDriver.execute();
	}

	/**
	 * Execute driver to call GotoMarketExecuter Service.
	 *
	 * @param abstractDriver the abstract driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType executeDriver(GotoMarketExecuterAbstractDriver<?> abstractDriver)throws AdapterException {
		validateUrl(endpointConsulta);
		httpConnector = new HttpConnector(ConstansOnTheFlyBalance.STATIC_URL, endpointConsulta, properties);
		abstractDriver.setHttpConnector(httpConnector);
		return abstractDriver.execute();
	}

	/**
	 * Execute driver  to call GetUserDetails Service.
	 *
	 * @param abstractDriver the abstract driver
	 * @return the task response type
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType executeDriver(GetUserDetailsAbstractDriver<?> abstractDriver)throws AdapterException {
		validateUrl(endpointGetUserDetail);
		httpConnector = new HttpConnector(ConstansOnTheFlyBalance.STATIC_URL, endpointGetUserDetail, properties);
		abstractDriver.setHttpConnector(httpConnector);
		return abstractDriver.execute();
	}

	/**
	 * Validate url.
	 *
	 * @param url the url
	 * @throws AdapterException the adapter exception
	 */
	private void validateUrl(final String url) throws AdapterException{
		if (url == null || url.isEmpty()) {
			LOGGER.error(TigoApiDriverConstants.ENDPOINT_NULL);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, TigoApiDriverConstants.ENDPOINT_NULL);
		}
	}
}
