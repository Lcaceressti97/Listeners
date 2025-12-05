package hn.com.tigo.josm.drivers.as400.entity.test;

import static org.junit.Assert.assertEquals;

import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.junit.Test;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.core.AS400DTO;
import hn.com.tigo.josm.drivers.as400.core.ExchangeAS400Request;
import hn.com.tigo.josm.drivers.as400.core.ExecuteProgramOperation;

public class ExecuteProgramOperationTest extends AbstractDriverTest {

	private String programName;

	public ExecuteProgramOperationTest() throws AdapterException {
		super();
	}

	@Test
	public void test() throws AdapterException {
		this.programName = "C1SALACT";

		final List<AS400DTO> listProgramParameters = new LinkedList<>();
		listProgramParameters.add(createAS400Parameter("856311911", "decimal", false, 10, false, 0));
		listProgramParameters.add(createAS400Parameter("0", "decimal", true, 13, false, 0));
		final AS400DTO[] array = listProgramParameters.toArray(new AS400DTO[listProgramParameters.size()]);

		final List<ParameterType> outputParameters = new LinkedList<>();
		outputParameters.add(getParameterType("SALDO", "0"));

		final ExecuteProgramOperation operation = new ExecuteProgramOperation(
				this.generateExchangeAS400RequestRequest(), array, outputParameters);
		final TaskResponseType response = driver.execute(operation);
		assertEquals(0, response.getResponseCode());

		if (!response.getParameters().getParameter().isEmpty()) {
			for (ParameterType element : response.getParameters().getParameter()) {
				System.out.println(element.getName() + " :::" + element.getValue());
			}
		}
	}

	@Test
	public void test2() throws AdapterException {
		this.programName = "C1ACD150";

		final List<AS400DTO> listProgramParameters = new LinkedList<>();
		listProgramParameters.add(createAS400Parameter("1425533", "decimal", false, 10, false, 0));
		listProgramParameters.add(createAS400Parameter("10.9", "decimal", false, 13, false, 2));
		listProgramParameters.add(createAS400Parameter("APL", "string", false, 3, false, 0));
		listProgramParameters.add(createAS400Parameter("62", "string", false, 3, false, 0));
		listProgramParameters.add(createAS400Parameter("0", "decimal", false, 8, false, 0));
		listProgramParameters.add(createAS400Parameter("0", "decimal", false, 8, false, 0));
		listProgramParameters.add(createAS400Parameter("1", "decimal", false, 8, false, 0));
		listProgramParameters.add(createAS400Parameter("0", "decimal", false, 7, false, 0));
		listProgramParameters.add(createAS400Parameter("", "string", false, 1, false, 0));
		listProgramParameters.add(createAS400Parameter("erick.turcios", "string", false, 25, false, 0));
		final AS400DTO[] array = listProgramParameters.toArray(new AS400DTO[listProgramParameters.size()]);

		final ExecuteProgramOperation operation = new ExecuteProgramOperation(
				this.generateExchangeAS400RequestRequest(), array, null);
		final TaskResponseType response = driver.execute(operation);
		assertEquals(0, response.getResponseCode());

	}

	private ExchangeAS400Request generateExchangeAS400RequestRequest() throws AdapterException {
		final ExchangeAS400Request request = new ExchangeAS400Request();
		request.setProgramName(this.programName);
		request.setQueueIPAddress("192.168.0.7");
		request.setQueueUser("USRCPE");
		request.setQueuePassword("SRCP2015");
		request.setQueuelibName("V4STCP");
		return request;
	}

	private AS400DTO createAS400Parameter(final String value, final String type, final boolean isOutput,
			final Integer size, final boolean complement, final Integer decimals) throws AdapterException {
		final AS400DTO as400Dto = new AS400DTO();
		as400Dto.setType(type);
		as400Dto.setIsOut(isOutput);
		as400Dto.setSize(size);
		as400Dto.setDecimals(decimals);
		String finalValue = value;
		if (complement && type.equals("decimal")) {
			finalValue = StringUtils.leftPad(value, size, "0");
		} else if (complement) {
			finalValue = StringUtils.rightPad(value, size, " ");
		}
		as400Dto.setValue(finalValue);
		return as400Dto;
	}

}
