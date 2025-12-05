package hn.com.tigo.josm.orchestrator.adapter.as400.test;

import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.DATA;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.KEYORDER;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.QUEUEACTION;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.QUEUENAME;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.READ;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.WRITE;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import javax.naming.NamingException;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class AS400IndexedQueueTaskTest extends AbstractAdapterTest {

	private String mode;

	public AS400IndexedQueueTaskTest() throws NamingException {
		super("java:global/AS400Adapter/AS400IndexedQueueTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	//@Test
	public void test2ReadQueue() throws AdapterException {
		this.mode = READ.name();
		final TaskResponseType response = task.executeTask(this.generateRequest());
		assertEquals(0, response.getResponseCode());
	}

	//@Test
	public void test1WriteQueue() throws AdapterException {
		this.mode = WRITE.name();
		final TaskResponseType response = task.executeTask(this.generateRequest());
		assertEquals(0, response.getResponseCode());
	}
	
	/**
	 * Field data null or empty, it's doesn't validate
	 * http://jirahn.tigo.com.hn/browse/CC-8
	 */
	//@Test
	public void cc8() {
		final ParameterArray array = new ParameterArray();
		array.getParameter().add(getParameterType(QUEUEACTION.name(), WRITE.name()));
		array.getParameter().add(getParameterType(QUEUENAME.name(), "MGTEL003I"));
		array.getParameter().add(getParameterType(KEYORDER.name(), "0000000001"));
		array.getParameter().add(getParameterType(DATA.name(), ""));
		final TaskRequestType requestType = new TaskRequestType();
		requestType.setTransactionId(transactionId);
		requestType.setParameters(array);
		
		try {
			task.executeTask(requestType);
		} catch (AdapterException e) {
			assertEquals("Parameter <DATA> value is invalid", e.getMessage());
		}
	}
	
	/**
	 * Multiples characters test
	 * http://jirahn.tigo.com.hn/browse/CC-12
	 */
	//@Test
	public void cc12() {
		final ParameterArray array = new ParameterArray();
		array.getParameter().add(getParameterType(QUEUEACTION.name(), WRITE.name()));
		array.getParameter().add(getParameterType(QUEUENAME.name(), "MGTEL003I"));
		array.getParameter().add(getParameterType(KEYORDER.name(), "0000000001"));
		array.getParameter().add(getParameterType(DATA.name(),
				"96565633|CHANGE_NUMBER||PRE|NOR|8755623456|IDTRANSACTION=Richy07|TRANSTYPE=C|TRANSDATE=20180316|TRANSTIME=152356|SUBSNUMNEW=99999999|SUBSNUMOLD=97999999|PLANCODE=987|CYCLE=M|CUSTOMER=987456|USER=USERNAME|DEVICE=PANTALLA01|PROGRAM=PRM000000|PLANVAS=13255|ADDON=12547|ADDITVAS=[MSRENTL#HN_HIB_LIM_8GB;SYNIVERSE#400MB_B2B_Roaming_Nacion_Tigo;SYNIVERSE2#397;SYNONDEMAN#N]|IMSI=708020000000000|SIMCARD=8950402102008990489"));
		final TaskRequestType requestType = new TaskRequestType();
		requestType.setTransactionId(transactionId);
		requestType.setParameters(array);

		try {
			task.executeTask(requestType);
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
	
	//@Test
	public void cc28Test() {
		final ParameterArray array = new ParameterArray();
		array.getParameter().add(getParameterType(QUEUEACTION.name(), WRITE.name()));
		array.getParameter().add(getParameterType(QUEUENAME.name(), "MGTEL003I"));
		array.getParameter().add(getParameterType(KEYORDER.name(), "0000000002"));
		array.getParameter().add(getParameterType(DATA.name(),
				"96565633|CHANGE_NUMBER||PRE|NOR|8755623456|IDTRANSACTION=Richy07|TRANSTYPE=C|TRANSDATE=20180316|TRANSTIME=152356|SUBSNUMNEW=99999999|SUBSNUMOLD=97999999|PLANCODE=987|CYCLE=M|CUSTOMER=987456|USER=USERNAME|DEVICE=PANTALLA01|PROGRAM=PRM000000|PLANVAS=13255|ADDON=12547|ADDITVAS=[MSRENTL#HN_HIB_LIM_8GB;SYNIVERSE#400MB_B2B_Roaming_Nacion_Tigo;SYNIVERSE2#397;SYNONDEMAN#N]|IMSI=708020000000000|SIMCARD=8950402102008990489"));
		final TaskRequestType requestType = new TaskRequestType();
		requestType.setTransactionId(transactionId);
		requestType.setParameters(array);

		try {
			task.executeTask(requestType);
			fail("Test failed, shoul catch exception");
		} catch (AdapterException e) {
			assertEquals("Configuration parameter QueueLibraryName it is empty or null", e.getMessage());
		}
	}
	
	@Test
	public void cc19Test() {
		final ParameterArray array = new ParameterArray();
		array.getParameter().add(getParameterType(QUEUEACTION.name(), WRITE.name()));
		array.getParameter().add(getParameterType(QUEUENAME.name(), "MGTEL003I"));
		array.getParameter().add(getParameterType(KEYORDER.name(), "0000000001"));
		array.getParameter().add(getParameterType(DATA.name(),
				"96565633|CHANGE_NUMBER||PRE|NOR|8755623456|IDTRANSACTION=Richy07|TRANSTYPE=C|TRANSDATE=20180316|TRANSTIME=152356|SUBSNUMNEW=99999999|SUBSNUMOLD=97999999|PLANCODE=987|CYCLE=M|CUSTOMER=987456|USER=USERNAME|DEVICE=PANTALLA01|PROGRAM=PRM000000|PLANVAS=13255|ADDON=12547|ADDITVAS=[MSRENTL#HN_HIB_LIM_8GB;SYNIVERSE#400MB_B2B_Roaming_Nacion_Tigo;SYNIVERSE2#397;SYNONDEMAN#N]|IMSI=708020000000000|SIMCARD=8950402102008990489"));
		final TaskRequestType requestType = new TaskRequestType();
		requestType.setTransactionId(transactionId);
		requestType.setParameters(array);

		try {
			task.executeTask(requestType);
			fail("Test failed, should catch exception");
		} catch (AdapterException e) {
			assertEquals("Configuration parameter queueSplit it is empty or null", e.getMessage());
		}
	}

	private TaskRequestType generateRequest() {
		final TaskRequestType taskType = new TaskRequestType();
		taskType.setTransactionId(transactionId);

		final ParameterArray parameterArray = new ParameterArray();
		ParameterType parameterType = getParameterType(QUEUEACTION.name(), this.mode);
		parameterArray.getParameter().add(parameterType);

		parameterType = getParameterType(QUEUENAME.name(), "MGTEL003I");
		parameterArray.getParameter().add(parameterType);

		parameterType = getParameterType(KEYORDER.name(), "0000000001");
		parameterArray.getParameter().add(parameterType);

		if (this.mode.equals(WRITE.name())) {
			parameterType = getParameterType(DATA.name(),
					"96565633|CHANGE_NUMBER||PRE|NOR|8755623456|IDTRANSACTION=Richy07|TRANSTYPE=C|TRANSDATE=20180316|TRANSTIME=152356|SUBSNUMNEW=99999999|SUBSNUMOLD=97999999|PLANCODE=987|CYCLE=M|CUSTOMER=987456|USER=USERNAME|DEVICE=PANTALLA01|PROGRAM=PRM000000|PLANVAS=13255|ADDON=12547|ADDITVAS=[MSRENTL#HN_HIB_LIM_8GB;SYNIVERSE#400MB_B2B_Roaming_Nacion_Tigo;SYNIVERSE2#397;SYNONDEMAN#N]|IMSI=708020000000000|SIMCARD=8950402102008990489");
			parameterArray.getParameter().add(parameterType);
		}

		taskType.setParameters(parameterArray);

		return taskType;
	}

}
