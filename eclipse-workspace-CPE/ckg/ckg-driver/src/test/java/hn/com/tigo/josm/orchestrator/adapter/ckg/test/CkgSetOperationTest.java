package hn.com.tigo.josm.orchestrator.adapter.ckg.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.tigo.resource.ckg.v1.schema.OrderField;
import com.tigo.resource.ckg.v1.schema.OrderFieldType;
import com.tigo.resource.ckg.v1.schema.SetCKGReqType;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ckg.driver.operations.CkgSetOperation;


public class CkgSetOperationTest extends AbstractTest{

	@Test
	public void nullRequestTest() {
		try {
			final CkgSetOperation setOp = new CkgSetOperation(null);
			driver.executeDriver(setOp);
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(211, e.getErrorCode());
		}	
	}
	
	@Test
	public void test() throws AdapterException {
		try {
			final CkgSetOperation setOp = createRequestSet("SERVICE_ACCOUNT", "8", "AS400", "44444");
			final TaskResponseType response = driver.executeDriver(setOp);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void noSequenceTest() throws AdapterException {
		try {
			final CkgSetOperation setOp = createRequestSet("SERVICE_ACCOUNT", null, "AS400", "44444");
			final TaskResponseType response = driver.executeDriver(setOp);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void noValueTest() throws AdapterException {
		try {
			final CkgSetOperation setOp = createRequestSet("SERVICE_ACCOUNT", "8", "AS400", null);
			final TaskResponseType response = driver.executeDriver(setOp);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	@Test
	public void noTypeTest() {
		try {
			final CkgSetOperation setOp = createRequestSet(null, "8", "AS400", "44444");
			driver.executeDriver(setOp);
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(211, e.getErrorCode());
		}
	}
	
	@Test
	public void noSystemTest() throws AdapterException {
		try {
			final CkgSetOperation setOp = createRequestSet("SERVICE_ACCOUNT", "8", null, "44444");
			driver.executeDriver(setOp);
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(211, e.getErrorCode());
		}
	}
	
	private CkgSetOperation createRequestSet(final String type, final String sequence, final String system, final String value) {
		final OrderFieldType orderfieldtype = new OrderFieldType();
		orderfieldtype.setType(type);
		orderfieldtype.setSequence(sequence);
		orderfieldtype.setSystem(system);
		orderfieldtype.setValue(value);
		
		final OrderField orderfield = new OrderField();
		orderfield.getOrderField().add(orderfieldtype);
		
		final SetCKGReqType request = new SetCKGReqType();
		request.setOrderFields(orderfield);
		
		return new CkgSetOperation(request);
	}

}
