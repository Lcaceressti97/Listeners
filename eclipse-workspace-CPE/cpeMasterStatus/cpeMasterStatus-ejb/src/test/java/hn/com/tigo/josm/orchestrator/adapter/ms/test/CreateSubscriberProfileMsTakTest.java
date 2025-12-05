package hn.com.tigo.josm.orchestrator.adapter.ms.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.fasterxml.jackson.core.JsonProcessingException;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ms.driver.config.AttributeDetail;
import hn.com.tigo.josm.orchestrator.ms.driver.config.ProfileDetail;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;

public class CreateSubscriberProfileMsTakTest extends AbstractTest {

	public CreateSubscriberProfileMsTakTest() throws Exception {
		super("java:global/cpeMasterStatus-ejb/CreateSubscriberProfileMsTak!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void test() {
		try {
			final TaskResponseType response = task.executeTask(geTaskRequestType());
			assertEquals(response.getResponseCode(), 0);
		} catch (AdapterException e) {
			e.printStackTrace();
			fail();
		}
	}

	@Override
	public TaskRequestType geTaskRequestType() {
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(getParameterType(MasterStatusConstants.SUBSCRIBER, AdapterTest.SUBSCRIBER));
		parameters.getParameter().add(getParameterType(MasterStatusConstants.PROFILE_TYPE, AdapterTest.PROFILE_TYPE));
		parameters.getParameter().add(getParameterType(MasterStatusConstants.PROFILE, AdapterTest.PROFILE));
		parameters.getParameter().add(getParameterType(MasterStatusConstants.PROFILE_DETAIL, this.getJson()));
		parameters.getParameter().add(getParameterType(MasterStatusConstants.COMMENTS, AdapterTest.COMMENTS));

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType.setParameters(parameters);
		taskRequestType.setTransactionId(TRANSACTION);

		return taskRequestType;
	}

	private String getJson() {

		final ProfileDetail profileDetail = new ProfileDetail();
		AttributeDetail attributeDetail = new AttributeDetail();
		attributeDetail.setName("A");
		attributeDetail.setValue("A");
		profileDetail.getAtributeList().add(attributeDetail);

		attributeDetail = new AttributeDetail();
		attributeDetail.setName("B");
		attributeDetail.setValue("B");
		profileDetail.getAtributeList().add(attributeDetail);

		attributeDetail = new AttributeDetail();
		attributeDetail.setName("C");
		attributeDetail.setValue("C");
		profileDetail.getAtributeList().add(attributeDetail);

		String json = null;
		try {
			json = ObjectFactoryCache.getInstance().getObjectMapper().writeValueAsString(profileDetail);
		} catch (JsonProcessingException e) {			
			e.printStackTrace();
		}

		return json;
	}

}
