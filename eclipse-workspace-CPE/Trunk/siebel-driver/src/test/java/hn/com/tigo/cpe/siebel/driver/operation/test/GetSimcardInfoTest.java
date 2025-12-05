package hn.com.tigo.cpe.siebel.driver.operation.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;
import hn.com.tigo.cpe.siebel.driver.operation.GetSimcardInfo;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class GetSimcardInfoTest extends AbstractTest {

	
	public GetSimcardInfoTest() throws AdapterException {
		
	}

	@Test
	public void execute() {
		
		try {
			final GetSimcardInfo getSimcardInfo = new GetSimcardInfo("1","2","8950402502607499438");
			TaskResponseType reponse = driver.executeDriver(getSimcardInfo);
			assertEquals(0, reponse.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
}
