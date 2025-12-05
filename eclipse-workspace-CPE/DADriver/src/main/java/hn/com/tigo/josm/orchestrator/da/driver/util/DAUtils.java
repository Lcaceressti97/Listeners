package hn.com.tigo.josm.orchestrator.da.driver.util;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;

public class DAUtils {

	public static ParameterType getParameter(final String value, final String constants) {

		ParameterType parameterResponse = new ParameterType();
		parameterResponse.setName(constants);
		parameterResponse.setValue(value);
		return parameterResponse;
	}
}
