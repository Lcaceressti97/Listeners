package hn.com.tigo.josm.orchestrator.adapter.ckg.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.tigo.resource.ckg.v1.schema.OrderField;
import com.tigo.resource.ckg.v1.schema.OrderFieldType;
import com.tigo.resource.ckg.v1.schema.SetCKGReqType;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.ckg.CkgAdapter;
import hn.com.tigo.josm.orchestrator.adapter.constants.CkgConstantsAdapter;
import hn.com.tigo.josm.orchestrator.ckg.driver.core.CkgDriver;
import hn.com.tigo.josm.orchestrator.ckg.driver.operations.CkgSetOperation;

/**
 * CkgSetTask.
 * *This class provides the necessary methods for creating a request and use it to execute the SetTask by the CkgDriver.
 *
 * @author María de Lourdes Chaparro Candiani
 * @version 1.0.0
 * @since 15/05/2018 05:02:24 PM
 */
@WebService
@Stateless(mappedName = "CkgSetTask")
public class CkgSetTask extends AbstractTask<CkgSetOperation, CkgDriver> implements Task {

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
	protected CkgSetOperation createRequest(final TaskRequestType taskType) throws AdapterException {		
		final SetCKGReqType commiRequest = new SetCKGReqType();
		boolean procesar = true;
		long contador = 1;
		final OrderField orderFields = new OrderField();
		while (procesar) {
			final OrderFieldType order= new OrderFieldType();
			try{
				final String type = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_TYPE + "_" + contador, taskType);
				validateParameter(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_TYPE + "_" + contador, type, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
				printParameterValue(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_TYPE + "_" + contador, type);
				order.setType(type);

				final String sequence = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_SEQUENCE + "_" + contador, taskType);
				validateParameter(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_SEQUENCE + "_" + contador, sequence, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
				printParameterValue(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_SEQUENCE + "_" + contador, sequence);
				order.setSequence(sequence);

				final String system = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_SYSTEM + "_" + contador, taskType);
				validateParameter(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_SYSTEM + "_" + contador, system, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
				printParameterValue(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_SYSTEM + "_" + contador, system);
				order.setSystem(system);

				final String parameterValue = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_VALUE + "_" + contador, taskType);
				validateParameter(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_VALUE + "_" + contador, parameterValue, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
				printParameterValue(CkgConstantsAdapter.ATTRIBUTE_ORDER_FIELD_VALUE + "_" + contador, parameterValue);
				order.setValue(parameterValue);
				orderFields.getOrderField().add(order);
			}catch(AdapterException error){
				procesar = false;
				if(contador == 1){
					throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, AdapterErrorCode.PARAMETERS_ERROR.getMessage());
				}
			}
			contador ++;
		}
		commiRequest.setOrderFields(orderFields);
		return new CkgSetOperation(commiRequest);
	}


	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final CkgDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}
	
}
