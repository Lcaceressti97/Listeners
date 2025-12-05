package hn.com.tigo.josm.cbs.test;

import static org.junit.Assert.assertEquals;

import java.net.UnknownHostException;

import org.junit.Test;

import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bccommon.SubBasicInfo;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubInfoRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubInfoRequestMsg;

import hn.com.tigo.josm.cbs.driver.operations.ChangeSubInfoOperation;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class ChangeSubInfoOperationTest extends AbstractTest {
	
	private String subscriber;

	public ChangeSubInfoOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws UnknownHostException, AdapterException {
		this.subscriber = DriverTest.subscriber;
		final ChangeSubInfoOperation operation = new ChangeSubInfoOperation(this.generateRequest());
		final TaskResponseType response = driver.executeDriver(operation);
		assertEquals(response.getResponseCode(), 0);
	}
	
	@Test(expected = AdapterException.class)
	public void testFail() throws UnknownHostException, AdapterException {
		this.subscriber = null;
		final ChangeSubInfoOperation operation = new ChangeSubInfoOperation(this.generateRequest());
		driver.executeDriver(operation);
	}

	private ChangeSubInfoRequestMsg generateRequest() throws UnknownHostException, AdapterException {
		
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(this.subscriber);
		
		final SimpleProperty simpleProperty = new SimpleProperty();
		simpleProperty.setCode("C_SUBSCRIBER_INFO_1");
		simpleProperty.setValue("SAB");
		
		final SubBasicInfo subBasicInfo = new SubBasicInfo();		
		subBasicInfo.getSubProperty().add(simpleProperty);
		
		final ChangeSubInfoRequest changeSubInfoRequest = new ChangeSubInfoRequest();		
		changeSubInfoRequest.setSubAccessCode(subAccessCode);		
		changeSubInfoRequest.setSubBasicInfo(subBasicInfo);
		
		final ChangeSubInfoRequestMsg request = new ChangeSubInfoRequestMsg();
		request.setRequestHeader(createRequestHeader());		
		request.setChangeSubInfoRequest(changeSubInfoRequest);
		return request;
	}

}
