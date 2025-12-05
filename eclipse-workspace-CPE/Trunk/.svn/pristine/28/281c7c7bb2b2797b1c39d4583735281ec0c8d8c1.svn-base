package hn.com.tigo.cpe.siebel.driver.operation.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import hn.com.tigo.cpe.siebel.driver.operation.GetScoring;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

public class GetScoringTest extends AbstractTest{


	public GetScoringTest() throws AdapterException {
		
	}

	@Test
	public void execute() {
		
		try {
			final GetScoring getScoring = new GetScoring("0801198716839","VI","2");
			TaskResponseType reponse = driver.executeDriver(getScoring);
			assertEquals(0, reponse.getResponseCode());
		} catch (AdapterException e) {
			fail(e.getMessage());
		}
	}
}
