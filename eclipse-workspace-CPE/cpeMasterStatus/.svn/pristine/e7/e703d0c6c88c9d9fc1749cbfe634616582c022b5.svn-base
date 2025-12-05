package hn.com.tigo.josm.orchestrator.adapter.ms;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.ConcurrencyManagementType;
import javax.ejb.DependsOn;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;

@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(ConcurrencyManagementType.BEAN)
public class MasterStatusAdapter extends AbstractAdapter<Driver> {

	@Override
	protected Driver createDriver() throws AdapterException {
		return new Driver();
	}

}
