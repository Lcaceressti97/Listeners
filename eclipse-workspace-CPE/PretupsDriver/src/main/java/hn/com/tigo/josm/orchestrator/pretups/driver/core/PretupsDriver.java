package hn.com.tigo.josm.orchestrator.pretups.driver.core;

import java.util.HashMap;
import java.util.Map;

import javax.ws.rs.core.HttpHeaders;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.pretups.driver.constants.PretupsConstantsDriver;
import hn.com.tigo.josm.persistence.core.ServiceSession;

/**
 * The Class PretupsDriver is a Driver Project which contains objects based on
 * Webservices consumption on methods CBS Service.
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Aug 22, 2016
 */
public class PretupsDriver {

	/** Attribute that determine a Constant of TYPE. */
	private static final String TYPE = "application/xml";

	/** Attribute that determine the _username field. */
	private final String user;

	/** Attribute that determine the _password field. */
	private final String password;

	/** Attribute that determine the _password field. */
	/** The data source. */
	private final String dataSource;

	/** Attribute that determine the service session. */
	private final ServiceSession serviceSession;

	/** Attribute that determine httpPretups. */
	private final HttpPretups httpPretups;

	/** Attribute that determine port. */
	private final String port;

	/** Attribute that determine ip. */
	private final String ip;

	/** Attribute that determine sourceType. */
	private final String sourceType;

	/** Attribute that determine requestGatewayCode. */
	private final String requestGatewayCode;

	/** Attribute that determine serverPort. */
	private final String serverPort;

	/** Attribute that determine requestGatewayType. */
	private final String requestGatewayType;

	/**
	 * Instantiates a new Pretups driver.
	 *
	 * @param ip the ip
	 * @param username            the username
	 * @param password            the password
	 * @param serviceSession            the service session
	 * @param dataSource            the data source
	 * @param port the port
	 * @param requestGatewayCode the request gateway code
	 * @param requestGatewayType the request gateway type
	 * @param sourceType the source type
	 * @param servicePort the service port
	 */
	public PretupsDriver(final String ip, final String username, final String password,
			final ServiceSession serviceSession, final String dataSource, final String port, final String requestGatewayCode,
			final String requestGatewayType, final String sourceType, final String servicePort) {
		
		this.user = username;
		this.password = password;
		this.ip = ip;
		this.serviceSession = serviceSession;
		this.dataSource = dataSource;
		this.port = port;
		this.requestGatewayCode = requestGatewayCode;
		this.requestGatewayType = requestGatewayType;
		this.sourceType = sourceType;
		this.serverPort = servicePort;

		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put(HttpHeaders.ACCEPT, TYPE);
		httpProperties.put(HttpHeaders.CONTENT_TYPE, TYPE);
		this.httpPretups = new HttpPretups(this.generateURL(), httpProperties);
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
	public TaskResponseType executeDriver(final AbstractDriver abstractDriver) throws AdapterException {
		abstractDriver.setHttpPretups(this.httpPretups);
		abstractDriver.setDataSource(this.dataSource);
		abstractDriver.setServiceSession(this.serviceSession);
		return abstractDriver.execute();
	}

	/**
	 * Generate URL.
	 *
	 * @return the string
	 */
	private String generateURL() {
		final String urlFinal = this.ip + ":" +this.port+ "/" + PretupsConstantsDriver.URL;
		final String urlPath = String.format(urlFinal, this.sourceType, this.user,
				this.serverPort, this.requestGatewayCode, this.password,
				this.requestGatewayType);
		return urlPath;
	}

}
