package hn.com.tigo.josm.orchestrator.adapter.amsys;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.tigo.enterprise.businessentity.client.basic.v1.schema.ClientType;
import com.tigo.enterprise.businessentity.client.collection.schema.Clients;
import com.tigo.platform.activationsservices.getinactivenumberbymsisdnrequest.v1.schema.GetInactiveNumberByMSISDNDetails;
import com.tigo.platform.activationsservices.getinactivenumberbymsisdnrequest.v1.schema.GetInactiveNumberByMSISDNType;

import hn.com.tigo.amsys.core.AmsysDriver;
import hn.com.tigo.amsys.operations.InactiveNumberOperation;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;

/**
 * AmsysGetInactiveNumberByMSISDNTask class that receives the requests consults the client, 
 * which has by parameters, id, idType, client.
 * 
 * @author Edwin Zambrano edwin.zambrano@tigo.com.hn
 * @version 1.2
 * @since 02/10/2017 04:12:40 PM 2015
 */
@WebService
@Stateless(mappedName = "AmsysGetInactiveNumberByMSISDNTask")
public class AmsysGetInactiveNumberByMSISDNTask extends AbstractTask<InactiveNumberOperation, AmsysDriver> implements Task {

	/** Attribute that determine adapter. */
	@EJB
	private AmsysAdapter adapter;

	/**
	 * Method responsible to create the request for AmsysLowProcessTask
	 * (AmsysDriver) the incoming parameter.
	 * 
	 * @param taskType
	 *            the task type is an object with a set of parameters with pair
	 *            values.
	 * @return the AmsysLowProcessTask.
	 * @throws AdapterException
	 *             exception controlled
	 */
	@Override
	protected InactiveNumberOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final GetInactiveNumberByMSISDNType request = new GetInactiveNumberByMSISDNType();
		final GetInactiveNumberByMSISDNDetails detail = new GetInactiveNumberByMSISDNDetails();
		final Clients client = new Clients();
		final ClientType clien = new ClientType();

		final String id = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ID, taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ID, id, AdapterValidationType.ALFANUMERIC, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_ID, id);
		clien.setID(id);

		final String idType = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDTYPE, taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDTYPE, idType,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDTYPE, idType);
		clien.setIdType(idType);

		client.getClient().add(clien);
		detail.setClients(client);
		request.setDetails(detail);

		return new InactiveNumberOperation(request);
	}

	/**
	 * Method main responsible to execute AmsysLowProcessTask. This method access
	 * method executeAmsysLowProcess ()
	 *
	 * @param driver
	 *            the driver
	 * @return taskResponse is a object response with Code , Description and
	 *         parameters(Name:returnName , Value: ResponseService Ckg) attributes.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AmsysDriver driver) throws AdapterException {
		return driver.execute(request);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<AmsysDriver> getSingletonAdapter() {
		return adapter;
	}

}
