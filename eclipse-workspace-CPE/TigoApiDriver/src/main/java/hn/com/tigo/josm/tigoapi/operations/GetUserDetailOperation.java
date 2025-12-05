package hn.com.tigo.josm.tigoapi.operations;

import hn.com.tigo.josm.abstractsdriver.GetUserDetailsAbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.constans.ConstansGetUserDetails;
import hn.com.tigo.josm.tigoapi.util.AbstractDriverUtil;
import hn.com.tigo.josm.tigoapi.xmlns.mfs.getuserdetailsrequest.v1.schema.GetUserDetailsRequest;
import java.nio.charset.StandardCharsets;

/**
 * The class GetUserDetailOperation contains the method execute
 * GetUserDetails service
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 15/10/2018
 */
public class GetUserDetailOperation  extends GetUserDetailsAbstractDriver<GetUserDetailsRequest>{

	/** The request. */
	private GetUserDetailsRequest request;

	/**
	 * Instantiates a new goto market operation.
	 *
	 * @param request the request
	 * @throws AdapterException the adapter exception
	 */
	public GetUserDetailOperation(final GetUserDetailsRequest request ) throws AdapterException {
		this.request = request;
	}

	/**
	 * Method that allows to execute a specific driver.
	 *
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		String finalrequest = AbstractDriverUtil.getRequest(request, GetUserDetailsRequest.class,ConstansGetUserDetails.METHOD);
		final String response = httpConnector.invoke(finalrequest, StandardCharsets.UTF_8);
		return generateResponse(response);
	}

}
