package hn.com.tigo.josm.drivers.as400.entity.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.core.IndexedQueueWritterOperation;

public class IndexedQueueWriteOperationTest extends AbstractDriverTest {

	public IndexedQueueWriteOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void writingSuccessfully() {

		final String endPoint = "192.168.0.7";
		final String user = "USRCPE";
		final String password = "SRCP2015";
		final String queueName = "MGTEL003I";
		final String queueLibName = "V4STCD";
		final String key = "0000000001";
		final String data = "400062|DO_FORMS|ACTIVATION|||4070580027|IDTRANSACTION=Edwin|TRANSTYPE=A|TRANSDATE=20180420|CUSTOMER=108251|SUBSNUMB=400062|PRODUCT=1|QUANTITY=14|COLLECTION_TYPE=M|PRICE=14.95|DESCRIPTION=DISPATCH MENSUAL|PRODUCT_STATE=|DOFORM_SUB=DOFORM400062|CYCLE=A";
		try {
			final IndexedQueueWritterOperation operation = new IndexedQueueWritterOperation(endPoint, user, password,
					queueName, queueLibName, key, data);
			final TaskResponseType response = driver.execute(operation);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			e.printStackTrace();
			fail();
		}
	}

	//@Test
	public void cc28Test() {
		final String endPoint = "192.168.0.7";
		final String user = "USRCPE";
		final String password = "SRCP2015";
		final String queueName = "MGTEL003I";
		final String queueLibName = "V4STCD";
		final String key = "0000000001";
		final String data = "96565633|PLAN_VAS|MODIFYSUBS|PRE|NOR|8755623456|IDTRANSACTION=Richy07|TRANSTYPE=C|TRANSDATE=20180316|TRANSTIME=152356|SUBSNUMNEW=99999999|SUBSNUMOLD=97999999|PLANCODE=987|CYCLE=M|CUSTOMER=987456|USER=USERNAME|DEVICE=PANTALLA01|PROGRAM=PRM000000|PLANVAS=13255|ADDON=12547|ADDITVAS=[MSRENTL#HN_HIB_LIM_8GB;SYNIVERSE#400MB_B2B_Roaming_Nacion_Tigo;SYNIVERSE2#397;SYNONDEMAN#N]|IMSI=708020000000000|SIMCARD=8950402102008990489";
		try {
			final IndexedQueueWritterOperation operation = new IndexedQueueWritterOperation(endPoint, user, password,
					queueName, queueLibName, key, data);
			final TaskResponseType response = driver.execute(operation);
			assertEquals(0, response.getResponseCode());
		} catch (AdapterException e) {
			e.printStackTrace();
		}

	}
	
	//@Test
	public void badQueueName() {
		final String endPoint = "192.168.0.231";
		final String user = "USROSB";
		final String password = "SRSB$$2011";
		final String queueName = "MGTEL003I";
		final String queueLibName = "BADQUEUE";
		final String key = "0000000001";
		final String data = "96565633|CHANGE_NUMBER||PRE|NOR|8755623456|IDTRANSACTION=Richy07|TRANSTYPE=C|TRANSDATE=20180316|TRANSTIME=152356|SUBSNUMNEW=99999999|SUBSNUMOLD=97999999|PLANCODE=987|CYCLE=M|CUSTOMER=987456|USER=USERNAME|DEVICE=PANTALLA01|PROGRAM=PRM000000|PLANVAS=13255|ADDON=12547|ADDITVAS=[MSRENTL#HN_HIB_LIM_8GB;SYNIVERSE#400MB_B2B_Roaming_Nacion_Tigo;SYNIVERSE2#397;SYNONDEMAN#N]|IMSI=708020000000000|SIMCARD=8950402102008990489";
		try {
			final IndexedQueueWritterOperation operation = new IndexedQueueWritterOperation(endPoint, user, password,
					queueName, queueLibName, key, data);
			driver.execute(operation);
			fail("Test failed, it should catch AdapterException");
		} catch (AdapterException e) {
			assertEquals(211, e.getErrorCode());
		}

	}

}
