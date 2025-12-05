package hn.com.tigo.josm.orchestrator.adapter.ckg;

import static org.junit.Assert.assertNotNull;

import org.apache.log4j.Logger;
import org.junit.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.josm.common.adapter.config.AdapterConfig;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.adapter.config.DriverConfig;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.orchestrator.adapter.ckg.mock.CkgGetKeyMockTask;
import hn.com.tigo.josm.orchestrator.adapter.ckg.mock.CkgGetMockTask;
import hn.com.tigo.josm.orchestrator.adapter.ckg.mock.CkgSetMockTask;
import hn.com.tigo.josm.orchestrator.adapter.constants.CkgConstantsAdapter;

public class ConfigurationTest {
	
	private static final Logger LOGGER = Logger.getLogger(ConnectionConfig.class);

	@Test
	public void test() throws JsonProcessingException {

		final ConnectionConfig configuration = new ConnectionConfig();
		configuration.getParameters().put(CkgConstantsAdapter.ENDPOINT,
				"http://localhost:8003/CKG/PS/CKGService?wsdl");

		final DriverConfig driverConfig = new DriverConfig();
		driverConfig.setTimeout(5000);
		driverConfig.getConnections().put(CkgConstantsAdapter.CKG_SERVICE, configuration);

		final AdapterConfig adapterConfig = new AdapterConfig();
		adapterConfig.setConfigExpiration(84000000);
		adapterConfig.setDriverPoolSize(30);
		adapterConfig.setMaxThroughput(30);
		adapterConfig.setDriverConfig(driverConfig);

		MockTaskConfig mockTaskConfig = new MockTaskConfig();
		mockTaskConfig.setTaskDelay(200);
		mockTaskConfig.setTaskName(CkgGetMockTask.class.getSimpleName());
		adapterConfig.getMockTaskDelay().add(mockTaskConfig);

		mockTaskConfig = new MockTaskConfig();
		mockTaskConfig.setTaskDelay(200);
		mockTaskConfig.setTaskName(CkgGetKeyMockTask.class.getSimpleName());
		adapterConfig.getMockTaskDelay().add(mockTaskConfig);

		mockTaskConfig = new MockTaskConfig();
		mockTaskConfig.setTaskDelay(200);
		mockTaskConfig.setTaskName(CkgSetMockTask.class.getSimpleName());
		adapterConfig.getMockTaskDelay().add(mockTaskConfig);

		final ObjectMapper mapper = ObjectFactoryCache.getInstance().getObjectMapper();
		final String json = mapper.writeValueAsString(adapterConfig);
		assertNotNull(json);
		LOGGER.info(json);
	}
	
}
