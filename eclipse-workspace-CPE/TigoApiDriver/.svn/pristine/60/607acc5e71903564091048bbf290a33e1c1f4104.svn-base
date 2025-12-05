package hn.com.tigo.josm.tigoapi.operations;

import hn.com.tigo.josm.abstractsdriver.GotoMarketExecuterAbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.constans.ConstantsGotoMarket;
import hn.com.tigo.josm.tigoapi.util.AbstractDriverUtil;

import java.nio.charset.StandardCharsets;

import _17._159._168._192.Consultar;

/**
 * The class GotoMarketOperation contains the method execute
 * ConsultaTigoMoneyWS service
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 14/10/2018
 */
public class GotoMarketOperation  extends GotoMarketExecuterAbstractDriver<Consultar>{

	/** The request. */
	private Consultar request;

	/**
	 * Instantiates a new goto market operation.
	 *
	 * @param request the request
	 * @throws AdapterException the adapter exception
	 */
	public GotoMarketOperation(final Consultar request ) throws AdapterException {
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
		String finalrequest = AbstractDriverUtil.getRequest(request, Consultar.class,ConstantsGotoMarket.METHOD);
		final String response = httpConnector.invoke(finalrequest, StandardCharsets.UTF_8);
		return generateResponse(response);
	}

}
