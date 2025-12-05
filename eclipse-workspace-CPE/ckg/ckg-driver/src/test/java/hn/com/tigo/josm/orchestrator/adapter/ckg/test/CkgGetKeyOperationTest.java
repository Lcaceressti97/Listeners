package hn.com.tigo.josm.orchestrator.adapter.ckg.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;
import com.tigo.resource.ckg.v1.schema.GetSeqCKGReqType;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ckg.driver.operations.CkgGetKeyOperation;


public class CkgGetKeyOperationTest extends AbstractTest{
	
	@Test
	public void nullRequestTest() {
		try {
			final CkgGetKeyOperation getKeyOp = new CkgGetKeyOperation(null);
			driver.executeDriver(getKeyOp);
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertNotNull(e.getMessage());
		}	
	}
	
	@Test
	public void test() throws AdapterException {
		try {	
			final CkgGetKeyOperation getKeyOp = createRequestGetKey("ASSET", "PLATFORM", "AS400");
			final TaskResponseType response = driver.executeDriver(getKeyOp);
			assertEquals(0, response.getResponseCode());
		}
		catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void noParamsTest() {
		try {		
			final CkgGetKeyOperation getKeyOp = createRequestGetKey("ASSET", null, null);
			final TaskResponseType response = driver.executeDriver(getKeyOp);
			assertEquals(0, response.getResponseCode());
		}
		catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void noTypeTest() {
		try {		
			final CkgGetKeyOperation getKeyOp = createRequestGetKey(null, "PLATFORM", "AS400");
			driver.executeDriver(getKeyOp);
			fail("Test failed, it should catch exception.");
		}
		catch (AdapterException e) {
			assertEquals(211, e.getErrorCode());
		}
	}
	
	private CkgGetKeyOperation createRequestGetKey(final String type, final String paramName, final String paramValue) {
		final GetSeqCKGReqType request = new GetSeqCKGReqType();
		request.setType(type);
		final ParameterType param = new ParameterType();
		param.setName(paramName);
		param.setValue(paramValue);
		final ParameterArray params = new ParameterArray();
		params.getParameter().add(param);
		request.setParameters(params);
		return new CkgGetKeyOperation(request);
	}

}
