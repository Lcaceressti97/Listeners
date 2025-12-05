package hn.com.tigo.amsys.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.tigo.enterprise.businessentity.client.basic.v1.schema.ClientType;
import com.tigo.enterprise.businessentity.client.collection.schema.Clients;
import com.tigo.platform.activationsservices.getinactivenumberbymsisdnrequest.v1.schema.GetInactiveNumberByMSISDNDetails;
import com.tigo.platform.activationsservices.getinactivenumberbymsisdnrequest.v1.schema.GetInactiveNumberByMSISDNType;

import hn.com.tigo.amsys.operations.InactiveNumberOperation;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class InactiveNumberOperationTest extends AbstractTest<GetInactiveNumberByMSISDNType> {

	public InactiveNumberOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws AdapterException {
		final InactiveNumberOperation operation = new InactiveNumberOperation(this.generateRequest());
		final TaskResponseType response = driver.execute(operation);
		assertEquals(response.getResponseCode(), 0);
		for (ParameterType element : response.getParameters().getParameter()) {
			System.out.println("Key :::" + element.getName() + " Value :::" + element.getValue());
		}
	}

	@Override
	public GetInactiveNumberByMSISDNType generateRequest() {

		final ClientType clientType = new ClientType();
		clientType.setID("99704252");
		clientType.setIdType("SN");

		final Clients client = new Clients();
		client.getClient().add(clientType);

		final GetInactiveNumberByMSISDNDetails detail = new GetInactiveNumberByMSISDNDetails();
		detail.setClients(client);

		final GetInactiveNumberByMSISDNType request = new GetInactiveNumberByMSISDNType();
		request.setDetails(detail);
		return request;
	}

}
