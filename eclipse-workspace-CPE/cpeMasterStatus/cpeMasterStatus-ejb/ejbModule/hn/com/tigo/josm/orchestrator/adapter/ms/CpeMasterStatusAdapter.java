package hn.com.tigo.josm.orchestrator.adapter.ms;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.ConcurrencyManagementType;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;

/**
 * This class is responsible for providing the connection to the MasterStatus driver, 
 * creating and returning a driver type object.
 *
 * @author  Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 07-10-2018 05:58:02 PM 2018
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(ConcurrencyManagementType.BEAN)
public class CpeMasterStatusAdapter extends AbstractAdapter<Driver> {

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#createDriver()
	 */
	@Override
	protected Driver createDriver() throws AdapterException {
		return new Driver();
	}

}
