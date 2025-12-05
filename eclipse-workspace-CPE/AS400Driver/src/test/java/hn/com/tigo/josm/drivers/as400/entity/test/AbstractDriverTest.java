package hn.com.tigo.josm.drivers.as400.entity.test;

import javax.ejb.embeddable.EJBContainer;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.AS400Driver;

public class AbstractDriverTest {
	
	private static final String PARTITION_FILE = "AS400";
	
	protected EJBContainer ejbContainer = EjbContainerContext.INSTANCE.getContainer();
	
	protected AS400Driver driver;
		
	public AbstractDriverTest() throws AdapterException {
		driver = new AS400Driver(PARTITION_FILE);
	}
	
	protected ParameterType getParameterType(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}

}
