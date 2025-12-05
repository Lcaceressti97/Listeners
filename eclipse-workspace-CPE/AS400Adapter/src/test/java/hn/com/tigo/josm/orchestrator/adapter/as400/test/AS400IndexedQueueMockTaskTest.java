package hn.com.tigo.josm.orchestrator.adapter.as400.test;

import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.DATA;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.KEYORDER;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.QUEUEACTION;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.QUEUENAME;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.READ;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.WRITE;

import javax.naming.NamingException;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class AS400IndexedQueueMockTaskTest extends AbstractAdapterTest {

	private String mode;

	public AS400IndexedQueueMockTaskTest() throws NamingException {
		super("java:global/AS400Adapter/AS400IndexedQueueMockTask!hn.com.tigo.josm.common.adapter.task.Task");
	}

	@Test
	public void readQueue() throws AdapterException {
		this.mode = READ.name();
		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
	}

	@Test
	public void writeQueue() throws AdapterException {
		this.mode = WRITE.name();
		final TaskResponseType response = task.executeTask(this.generateRequest());
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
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
