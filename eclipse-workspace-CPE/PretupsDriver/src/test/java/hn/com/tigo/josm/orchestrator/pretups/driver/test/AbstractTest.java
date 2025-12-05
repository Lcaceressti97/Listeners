package hn.com.tigo.josm.orchestrator.pretups.driver.test;

import javax.ejb.EJB;
import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.pretups.driver.core.PretupsDriver;
import hn.com.tigo.josm.persistence.core.ServiceSession;

/**
 * AbstractTest.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 08-09-2018 05:35:57 PM 2018
 */
public class AbstractTest {

	/** Attribute that determine container. */
	protected static EJBContainer container;

	/** Attribute that determine driver. */
	protected static PretupsDriver driver;

	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractTest.class);

	/** Attribute that determine serviceSession. */
	@EJB
	private ServiceSession serviceSession;

	/** Attribute that determine endpoint. */
	final String ip = "http://192.168.222.122";
	
	/** Attribute that determine user. */
	final String user = "SelfServ";
	
	/** Attribute that determine pass. */
	final String pass = "S5R2012";
	
	/** Attribute that determine ds. */
	final String ds = "JOSM_DS";

	private String port = ":9898/";

	private String requestGatewayCode = "SelfServGW";

	private String requestGatewayType = "EXTGW";

	private String sourceType = "EXTGW";

	private String servicePort = "190";

	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws AdapterException the adapter exception
	 */
	public AbstractTest() throws AdapterException {
		container = EjbContainerContext.INSTANCE.getContainer();
		driver = new PretupsDriver(ip, user, pass, serviceSession, ds, port, requestGatewayCode,
				requestGatewayType, sourceType, servicePort);
	}

}
