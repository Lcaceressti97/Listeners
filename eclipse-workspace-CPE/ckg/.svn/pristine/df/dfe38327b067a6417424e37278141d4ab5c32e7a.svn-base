package hn.com.tigo.josm.orchestrator.adapter.ckg.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.tigo.resource.ckg.v1.schema.GetSeqCKGReqType;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.ckg.CkgAdapter;
import hn.com.tigo.josm.orchestrator.adapter.constants.CkgConstantsAdapter;
import hn.com.tigo.josm.orchestrator.ckg.driver.core.CkgDriver;
import hn.com.tigo.josm.orchestrator.ckg.driver.operations.CkgGetKeyOperation;

/**
 * CkgGetKeyTask.
 *This class provides the necessary methods for creating a request and use it to execute the GetKeyTask by the CkgDriver.
 *
 * @author María de Lourdes Chaparro Candiani
 * @version 1.0.0
 * @since 15/05/2018 05:02:24 PM
 */
@WebService
@Stateless(mappedName = "CkgGetKeyTask")
public class CkgGetKeyTask extends AbstractTask<CkgGetKeyOperation, CkgDriver> implements Task {

	/** Attribute that determine CkgAdapter. */
	@EJB
	private CkgAdapter adapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CkgDriver> getSingletonAdapter() {
		return adapter;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected CkgGetKeyOperation createRequest(final TaskRequestType taskType) throws AdapterException {				
		final String type = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_TYPE, taskType);
		validateParameter(CkgConstantsAdapter.ATTRIBUTE_TYPE, type, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(CkgConstantsAdapter.ATTRIBUTE_TYPE, type);
		
		final GetSeqCKGReqType commiRequest = new GetSeqCKGReqType();
		commiRequest.setType(type);
		
		return new CkgGetKeyOperation(commiRequest);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final CkgDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}
	
}
