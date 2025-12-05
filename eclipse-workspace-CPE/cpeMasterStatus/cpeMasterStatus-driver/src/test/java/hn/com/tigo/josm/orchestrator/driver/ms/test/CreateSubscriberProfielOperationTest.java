package hn.com.tigo.josm.orchestrator.driver.ms.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.config.AttributeDetail;
import hn.com.tigo.josm.orchestrator.ms.driver.config.ProfileDetail;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.CreateSubscriberProfileOperation;

public class CreateSubscriberProfielOperationTest extends AbstractTest {

	public CreateSubscriberProfielOperationTest() throws Exception {
		super();
	}

	@Test
	public void test() {

		final SubscriberProfileEntity entity = new SubscriberProfileEntity(ConnectionFactory.getConnectionManager());		
		entity.setComments(DriverTest.COMMENTS);
		entity.setProfile(DriverTest.PROFILE);
		entity.setProfileType(DriverTest.PROFILE_TYPE);
		entity.setSubscriberNumber(DriverTest.SUBSCRIBER);
		entity.setTransactionId(DriverTest.TRANSACTION_ID);
		
		final AttributeDetail attributeDetail = new AttributeDetail();
		attributeDetail.setName(DriverTest.ATTRIBUTE);
		attributeDetail.setValue(DriverTest.VALUE);
		
		final ProfileDetail profileDetail = new ProfileDetail();		
		profileDetail.getAtributeList().add(attributeDetail);
		
		try {
			final Driver driver = new Driver();
			final TaskResponseType response = driver.execute(new CreateSubscriberProfileOperation(entity, profileDetail));
			assertEquals(response.getResponseCode(), 0);
		} catch (AdapterException e) {
			e.printStackTrace();
			fail();
		}
	}

}
