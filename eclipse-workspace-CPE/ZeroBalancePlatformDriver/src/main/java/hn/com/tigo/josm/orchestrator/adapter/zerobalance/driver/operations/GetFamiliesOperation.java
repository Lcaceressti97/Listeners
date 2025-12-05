package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.operations;

import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants.Attribute;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.response.ResponseFactory;

/**
 * GetFamiliesOperation This class implements the operation to be executed in the GetFamiliesTask.
 * 
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 31/05/2018
 */
public class GetFamiliesOperation extends AbstractDriver{
	
	/**
	 * Constructor for GetFamiliesOperation.
	 */
	public GetFamiliesOperation() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final List<String> parameters = new ArrayList<String>();
		final String endpoint = buildEnpoint(Attribute.GET_FAMILIES.getType(), Attribute.GET_FAMILIES.getAction(),
				Attribute.GET_FAMILIES.getMethod(), parameters);
		final String response = super.get(endpoint);
		
		return ResponseFactory.getTaskResponseType(Attribute.GET_FAMILIES, response);
	}

}
