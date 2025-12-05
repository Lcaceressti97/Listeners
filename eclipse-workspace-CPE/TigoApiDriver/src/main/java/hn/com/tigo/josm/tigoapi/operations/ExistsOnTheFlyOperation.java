package hn.com.tigo.josm.tigoapi.operations;

import hn.com.tigo.josm.abstractsdriver.ExistsOnTheFlyAbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.constans.ConstansOnTheFlyBalance;
import hn.com.tigo.josm.tigoapi.util.AbstractDriverUtil;

import java.nio.charset.StandardCharsets;

import com.tigo.xmlns.mfs.getontheflybalancerequest.v1.schema.GetOnTheFlyBalanceRequest;

/**
 * The class ExistsOnTheFlyOperation contains the method execute
 * GetOnTheFlyBalance service.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 12/10/2018
 */
public class ExistsOnTheFlyOperation extends ExistsOnTheFlyAbstractDriver<GetOnTheFlyBalanceRequest>{

	/** The request. */
	private final GetOnTheFlyBalanceRequest request;

	/**
	 * Instantiates a new tigo api exists on the fly operation.
	 *
	 * @param request the request
	 * @throws AdapterException the adapter exception
	 */
	public ExistsOnTheFlyOperation(final GetOnTheFlyBalanceRequest request ) throws AdapterException {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.tigoapi2.core.TTAbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		String finalrequest = AbstractDriverUtil.getRequest(request, GetOnTheFlyBalanceRequest.class,ConstansOnTheFlyBalance.METHOD);
		final String response = httpConnector.invoke(finalrequest, StandardCharsets.UTF_8);
		return generateResponse(response);
	}

}
