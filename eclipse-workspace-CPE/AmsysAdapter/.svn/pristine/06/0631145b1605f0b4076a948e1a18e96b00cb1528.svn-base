package hn.com.tigo.josm.orchestrator.adapter.amsys;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.EJB;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

import hn.com.tigo.amsys.core.AmsysDriver;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.persistence.core.ServiceSession;

/**
 * The Class AmsysAdapter class singleton, used to manage the configuration for
 * attributes Throughput and TimeOut for tasks in AmsysDriver .This attributes
 * come from ConfigurationJosm service from AmsysAdapter.xml. Also create a
 * Driver's Pool to manage the maintenance threads execution and monitoring.
 * 
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 05/12/2015
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class AmsysAdapter extends AbstractAdapter<AmsysDriver> {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(AmsysAdapter.class);

	@EJB
	private ServiceSession serviceSession;

	/**
	 * Instantiates a new AmsysAdapter and create a AmsysAdapterMonitor instance.
	 * Also Load the configuration and create the drivers.
	 */
	public AmsysAdapter() {
		LOGGER.info("Init AmsysAdapter Singleton");
	}

	/**
	 * Creates the session.
	 *
	 * @return the AmsysAdapter session
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Override
	public AmsysDriver createDriver() throws AdapterException {

		return new AmsysDriver(this.getConfigurationType(), this.serviceSession);

	}

}
