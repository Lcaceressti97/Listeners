/**
 * CbsAdapter.java
 * CbsAdapter
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.siebel;

import static javax.ejb.ConcurrencyManagementType.BEAN;

import java.util.Map;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * SiebelAdapter, This class provides a method for creating the SiebelAdapter and obtain the adapter's configuration.
 *
 * @author David Diaz
 * @version 1.0
 * @since 11/05/2018 2:37 P.M.
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(BEAN)
public class SiebelAdapter extends AbstractAdapter<SiebelDriver> {

	/** Attribute that determine endPoint. */
	private String endPoint = "endpoint";
	
	/** Attribute that determine getScoring. */
	private String getScoring = "getScoring";
	/**
	 * Instantiates a new SiebelAdapter instance.
	 */
	public SiebelAdapter() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#createDriver()
	 */
	@Override
	public SiebelDriver createDriver() throws AdapterException {

		final Map<String, ConnectionConfig> connection = this.getConfigurationType().getDriverConfig().getConnections();
		final String endpoint = connection.get("activation").getParameters().get(endPoint);
		final String endpointUSN = connection.get("updateStatus").getParameters().get(endPoint);
		final String endpointGSCI = connection.get("getSimcardInfo").getParameters().get(endPoint);
		final String endpointGPI = connection.get("getPersonalInformation").getParameters().get(endPoint);
		final String endpointGS = connection.get(getScoring).getParameters().get(endPoint);
		final String userName = connection.get(getScoring).getParameters().get("userName");
		final String password = connection.get(getScoring).getParameters().get("password");
		final String endpointAMQ = connection.get("assetManagementQuery").getParameters().get(endPoint);
		final String endpointAMU = connection.get("assetManagementUpdate").getParameters().get(endPoint);
		final String endpointUSR = connection.get("upsertServiceRequest").getParameters().get(endPoint);
		return new SiebelDriver(endpoint, endpointUSN, endpointGSCI, endpointGPI, endpointGS, endpointAMQ, endpointAMU,
				endpointUSR, userName, password);
	}

}
