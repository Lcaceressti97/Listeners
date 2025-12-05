package hn.com.tigo.josm.orchestrator.adapter.amsys;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.amsys.core.AmsysDriver;
import hn.com.tigo.amsys.operations.GetContractsOperation;
import hn.com.tigo.amsys.util.AmsysContractRequest;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;

/**
 * This class that receives the requests consults the client, 
 * which has by parameters, servicio, idProducto, cliente.
 * 
 * @author Edwin Zambrano edwin.zambrano@tigo.com.hn
 * @version 1.2
 * @since 02/10/2017 04:12:40 PM 2015
 */
@WebService
@Stateless(mappedName = "AmsysGetContractsTask")
public class AmsysGetContractsTask extends AbstractTask<GetContractsOperation, AmsysDriver> implements Task {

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
	protected GetContractsOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final AmsysContractRequest request = new AmsysContractRequest();

		final String servicio = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_SERVICIO,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_SERVICIO, servicio,
				AdapterValidationType.ALFANUMERIC, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_SERVICIO, servicio);
		request.setServicio(servicio);

		final String idProducto = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDPRODUCTO,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDPRODUCTO, idProducto,
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_IDPRODUCTO, idProducto);
		request.setIdProducto(idProducto);

		final String cliente = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE, cliente, AdapterValidationType.NUMERIC,
				true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE, cliente);
		request.setCliente(Long.parseLong(cliente));

		return new GetContractsOperation(request);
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
