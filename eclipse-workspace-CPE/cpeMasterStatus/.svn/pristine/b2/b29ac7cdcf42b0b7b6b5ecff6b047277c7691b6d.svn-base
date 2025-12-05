package hn.com.tigo.josm.orchestrator.driver.ms.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.CreateSubscriberOperation;

/**
 * CreateSubscriberOperationTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 5/06/2018 10:52:03 AM 2018
 */
public class CreateSubscriberOperationTest extends AbstractTest {

	/**
	 * Instantiates a new creates the subscriber operation test.
	 *
	 * @throws Exception the exception
	 */
	public CreateSubscriberOperationTest() throws Exception {
		super();
	}

	/**
	 * Test.
	 */
	@Test
	public void test() {
		final SubscriberEntity entity = new SubscriberEntity(ConnectionFactory.getConnectionManager());
		entity.setState(DriverTest.STATE);
		entity.setSubscriberNumber(DriverTest.SUBSCRIBER);
		entity.setType(DriverTest.SUBSCRIBER_TYPE);

		try {
			final Driver driver = new Driver();
			final TaskResponseType response = driver.execute(new CreateSubscriberOperation(entity));
			assertEquals(response.getResponseCode(), 0);
		} catch (AdapterException e) {
			e.printStackTrace();
			fail();
		}
	}

}
