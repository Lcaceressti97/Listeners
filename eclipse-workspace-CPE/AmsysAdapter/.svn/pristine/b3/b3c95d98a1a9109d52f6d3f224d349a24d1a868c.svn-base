package hn.com.tigo.josm.orchestrator.adapter.amsys;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.amsys.core.AmsysDriver;
import hn.com.tigo.amsys.operations.GetTagOperation;
import hn.com.tigo.amsys.util.AmsysTagRequest;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;

/**
 * AmsysGetTagTask This class that receives the requests consults the client, 
 * which has by parameters pais, cliente.
 * 
 * @author Edwin Zambrano edwin.zambrano@tigo.com.hn
 * @version 1.2
 * @since 02/10/2017 04:12:40 PM 2015
 */
@WebService
@Stateless(mappedName = "AmsysGetTagTask")
public class AmsysGetTagTask extends AbstractTask<GetTagOperation, AmsysDriver> implements Task {

	/** Attribute that determine adapter. */
	@EJB
	private AmsysAdapter adapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetTagOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final AmsysTagRequest request = new AmsysTagRequest();

		final String cliente = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE,
				taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE, cliente, AdapterValidationType.NUMERIC,
				true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_CLIENTE, cliente);
		request.setCliente(cliente);

		final String pais = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_PAIS, taskType);
		validateParameter(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_PAIS, pais, AdapterValidationType.ALFANUMERIC, true);
		printParameterValue(AmsysConstantsAdapter.ATTRIBUTE_EXTERNAL_PAIS, pais);
		request.setPais(pais);

		return new GetTagOperation(request);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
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
