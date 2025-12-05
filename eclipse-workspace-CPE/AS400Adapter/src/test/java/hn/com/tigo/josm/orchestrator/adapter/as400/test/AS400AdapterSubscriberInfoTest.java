package hn.com.tigo.josm.orchestrator.adapter.as400.test;

import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.FETCH_TIME;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.MSISDN;

import javax.naming.NamingException;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * The Class AS400AdapterTest.
 * 
 * @author Jhon Cortes <mailto:jcortesg@stefaninicolombia.com />
 * @version
 * @since 13/03/2015 03:37:29 PM 2015
 */
public class AS400AdapterSubscriberInfoTest extends AbstractAdapterTest {

	public AS400AdapterSubscriberInfoTest() throws NamingException {
		super("java:global/AS400Adapter/AS400GetSubscriberBasicInfoTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void readQueue() throws AdapterException {
		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	private TaskRequestType generateRequest() {
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);

		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterType = getParameterType(MSISDN.name(), "95002471");
		parameterArray.getParameter().add(parameterType);

		parameterType = getParameterType(FETCH_TIME.name(), "TRUE");
		parameterArray.getParameter().add(parameterType);

		taskType.setParameters(parameterArray);

		return taskType;
	}

}
