package hn.com.tigo.josm.tigoapi.operations;

import java.nio.charset.StandardCharsets;

import hn.com.tigo.josm.abstractsdriver.TTAbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.constans.ConstansTagAndTrigger;
import hn.com.tigo.josm.tigoapi.util.AbstractDriverUtil;
import hn.tigo.money.tag.trigger.service.Execute;

/**
 * The class TagAndTriggerRequest contains the method execute
 * to tag and trigger service.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 02/10/2018
 */
public class TagAndTriggerOperation extends TTAbstractDriver<Execute>{
	private final Execute request;


	/**
	 * Instantiates a new tag and trigger request.
	 *
	 * @param request the request
	 * @throws AdapterException the adapter exception
	 */
	public TagAndTriggerOperation(final Execute request ) throws AdapterException {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.tigoapi2.core.TTAbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		String finalrequest =AbstractDriverUtil.getRequest(request, Execute.class,ConstansTagAndTrigger.METHOD);
		final String response = httpConnector.invoke(finalrequest, StandardCharsets.UTF_8);
		return generateResponse(response);
	}

}
