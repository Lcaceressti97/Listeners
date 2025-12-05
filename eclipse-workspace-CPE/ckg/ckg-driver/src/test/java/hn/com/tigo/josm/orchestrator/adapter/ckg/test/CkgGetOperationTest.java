package hn.com.tigo.josm.orchestrator.adapter.ckg.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;
import com.tigo.resource.ckg.v1.schema.CkgOrder;
import com.tigo.resource.ckg.v1.schema.EntityDetail;
import com.tigo.resource.ckg.v1.schema.EntityDetails;
import com.tigo.resource.ckg.v1.schema.EntityType;
import com.tigo.resource.ckg.v1.schema.EntityTypes;
import com.tigo.resource.ckg.v1.schema.GetCKGReqType;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.ckg.driver.operations.CkgGetOperation;

public class CkgGetOperationTest extends AbstractTest {

	@Test
	public void test() throws AdapterException {
		try {
			final CkgGetOperation getOp = createRequestGet("TYPE", "ASSET", "98000054", "PLATFORM", "AS400");
			final TaskResponseType response = driver.executeDriver(getOp);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	@Test
	public void noParamsTest() throws AdapterException {
		try {
			final CkgGetOperation getOp = createRequestGet("TYPE", "ASSET", "98000054", null, null);
			driver.executeDriver(getOp);
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(211, e.getErrorCode());
		}
	}

	@Test
	public void noDetailTest() throws AdapterException {
		try {
			final CkgGetOperation getOp = createRequestGet("TYPE", "ASSET", null, "PLATFORM", "AS400");
			driver.executeDriver(getOp);
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(211, e.getErrorCode());
		}
	}

	@Test
	public void noTypeTest() throws AdapterException {
		try {
			final CkgGetOperation getOp = createRequestGet(null, null, "98000054", "PLATFORM", "AS400");
			driver.executeDriver(getOp);
			fail("Test failed, it should catch exception.");
		} catch (AdapterException e) {
			assertEquals(211, e.getErrorCode());
		}
	}
	
	@Test
	public void sequence() {
		try {
			final CkgGetOperation getOp = getCkgGetOperationSequence("TYPE", "ASSET", "6000287142", "PLATFORM", "AS400");
			final TaskResponseType response = driver.executeDriver(getOp);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}

	private CkgGetOperation createRequestGet(final String typeName, final String typeValue, final String detailValue,
			final String parameterName, final String parameterValue) {
		EntityTypes etypes = new EntityTypes();
		if (typeName != null && typeValue != null) {
			final EntityType etype = new EntityType();
			etype.setName(typeName);
			etype.setValue(typeValue);
			etypes.getEntityType().add(etype);
		} else {
			etypes = null;
		}

		final EntityDetail edetail = new EntityDetail();
		edetail.setValue(detailValue);
		final EntityDetails edetails = new EntityDetails();
		edetails.getEntityDetail().add(edetail);

		final ParameterArray parameters = new ParameterArray();
		final ParameterType parameterType = new ParameterType();
		parameterType.setName(parameterName);
		parameterType.setValue(parameterValue);
		parameters.getParameter().add(parameterType);

		final CkgOrder order = new CkgOrder();
		order.setEntityDetails(edetails);
		order.setEntityTypes(etypes);
		order.setParameters(parameters);

		final GetCKGReqType request = new GetCKGReqType();
		request.getCkgOrder().add(order);

		return new CkgGetOperation(request);
	}
	
	private CkgGetOperation getCkgGetOperationSequence(final String typeName, final String typeValue, final String sequence,
			final String parameterName, final String parameterValue) {
		EntityTypes etypes = new EntityTypes();
		if (typeName != null && typeValue != null) {
			final EntityType etype = new EntityType();
			etype.setName(typeName);
			etype.setValue(typeValue);
			etypes.getEntityType().add(etype);
		} else {
			etypes = null;
		}

		final EntityDetail edetail = new EntityDetail();
		edetail.setSequence(sequence);
		final EntityDetails edetails = new EntityDetails();
		edetails.getEntityDetail().add(edetail);

		final ParameterArray parameters = new ParameterArray();
		final ParameterType parameterType = new ParameterType();
		parameterType.setName(parameterName);
		parameterType.setValue(parameterValue);
		parameters.getParameter().add(parameterType);

		final CkgOrder order = new CkgOrder();
		order.setEntityDetails(edetails);
		order.setEntityTypes(etypes);
		order.setParameters(parameters);

		final GetCKGReqType request = new GetCKGReqType();
		request.getCkgOrder().add(order);

		return new CkgGetOperation(request);
	}
	

}
