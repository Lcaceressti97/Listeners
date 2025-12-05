package hn.com.tigo.josm.orchestrator.adapter.ckg.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;
import com.tigo.resource.ckg.v1.schema.CkgOrder;
import com.tigo.resource.ckg.v1.schema.EntityDetail;
import com.tigo.resource.ckg.v1.schema.EntityDetails;
import com.tigo.resource.ckg.v1.schema.EntityType;
import com.tigo.resource.ckg.v1.schema.EntityTypes;
import com.tigo.resource.ckg.v1.schema.GetCKGReqType;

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
import hn.com.tigo.josm.orchestrator.ckg.driver.operations.CkgGetOperation;

/**
 * CkgGetTask.
 * This class provides the necessary methods for creating a request and use it to execute the GetTask by the CkgDriver.
 *
 * @author María de Lourdes Chaparro Candiani
 * @version 1.0.0
 * @since 15/05/2018 05:02:24 PM
 */
@WebService
@Stateless(mappedName = "CkgGetTask")
public class CkgGetTask extends AbstractTask<CkgGetOperation, CkgDriver> implements Task {
	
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
	protected CkgGetOperation createRequest(final TaskRequestType taskType) throws AdapterException {		
		
		final  EntityType entityType = new EntityType();
		final String entityTypeName = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_ENTITY_TYPE_NAME, taskType);
		validateParameter(CkgConstantsAdapter.ATTRIBUTE_ENTITY_TYPE_NAME, entityTypeName, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(CkgConstantsAdapter.ATTRIBUTE_ENTITY_TYPE_NAME, entityTypeName);
		entityType.setName(entityTypeName);

		final String entityTypeValue = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_ENTITY_TYPE_VALUE, taskType);
		validateParameter(CkgConstantsAdapter.ATTRIBUTE_ENTITY_TYPE_VALUE, entityTypeValue, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(CkgConstantsAdapter.ATTRIBUTE_ENTITY_TYPE_VALUE, entityTypeValue);
		entityType.setValue(entityTypeValue);
		
		final EntityDetail entityDetail = new EntityDetail();
		final String entityDetailValue = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_ENTITY_DETAIL_VALUE, taskType);
		
		final ParameterType parameter = new ParameterType();
		if(entityDetailValue != null) {
			validateParameter(CkgConstantsAdapter.ATTRIBUTE_ENTITY_DETAIL_VALUE, entityDetailValue, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
			printParameterValue(CkgConstantsAdapter.ATTRIBUTE_ENTITY_DETAIL_VALUE, entityDetailValue);
			entityDetail.setValue(entityDetailValue);

			final String parameterName = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_PARAMETER_NAME, taskType);
			validateParameter(CkgConstantsAdapter.ATTRIBUTE_PARAMETER_NAME, parameterName, AdapterValidationType.ALFANUMERIC_EXTENDED, false);
			printParameterValue(CkgConstantsAdapter.ATTRIBUTE_PARAMETER_NAME, parameterName);
			parameter.setName(parameterName);

			final String parameterValue = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_PARAMETER_VALUE, taskType);
			validateParameter(CkgConstantsAdapter.ATTRIBUTE_PARAMETER_VALUE, parameterValue, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
			printParameterValue(CkgConstantsAdapter.ATTRIBUTE_PARAMETER_VALUE, parameterValue);
			parameter.setValue(parameterValue);
			
		} else {
			final String entityDetailSeq = CkgAdapter.getParameterValue(CkgConstantsAdapter.ATTRIBUTE_ENTITY_DETAIL_SEQUENCE, taskType);
			printParameterValue(CkgConstantsAdapter.ATTRIBUTE_ENTITY_DETAIL_SEQUENCE, entityDetailSeq);
			entityDetail.setSequence(entityDetailSeq);
		}
		
		final CkgOrder order = new CkgOrder();
		final EntityTypes entityTypes = new EntityTypes();
		entityTypes.getEntityType().add(entityType);
		order.setEntityTypes(entityTypes);
		
		final EntityDetails entityDetails = new EntityDetails();
		entityDetails.getEntityDetail().add(entityDetail);
		order.setEntityDetails(entityDetails);
		
		final ParameterArray parameters = new ParameterArray();
		parameters.getParameter().add(parameter);
		order.setParameters(parameters);
		
		final GetCKGReqType getCKGReqType = new GetCKGReqType();
		getCKGReqType.getCkgOrder().add(order);
		
		return new CkgGetOperation(getCKGReqType);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final CkgDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

}
