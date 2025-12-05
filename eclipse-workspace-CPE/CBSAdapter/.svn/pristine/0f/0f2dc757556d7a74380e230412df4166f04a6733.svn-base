package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import java.io.StringReader;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.transform.stream.StreamSource;

import org.apache.log4j.Logger;
import org.eclipse.persistence.jaxb.UnmarshallerProperties;
import org.eclipse.persistence.oxm.MediaType;

import com.huawei.bme.cbsinterface.bcservices.QueryPaymentRelationRequest;
import com.huawei.bme.cbsinterface.bcservices.QueryPaymentRelationRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryPaymentRelationOperation;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CreateRequestHeader;

@WebService
@Stateless(mappedName = "QueryPaymentRelationTask")
public class QueryPaymentRelationTask  extends AbstractTask<QueryPaymentRelationOperation, CbsDriver> implements Task{

	protected static final transient Logger LOGGER = Logger.getLogger(QueryPaymentRelationTask.class);
	
	@EJB
	private CbsAdapter cbsAdapter;

	@Override
	protected QueryPaymentRelationOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final String json = CbsAdapter.getParameterValue(CbsAdapterConstants.JSON, taskType);
		printParameterValue(CbsAdapterConstants.JSON, json);
		validateParameter(CbsAdapterConstants.JSON, json, AdapterValidationType.ALL, true);

		final QueryPaymentRelationRequestMsg request = new QueryPaymentRelationRequestMsg();

		try {
			final Unmarshaller unmarshaller = cbsAdapter.getJAXBContext().createUnmarshaller();
			unmarshaller.setProperty(UnmarshallerProperties.MEDIA_TYPE, MediaType.APPLICATION_JSON);
			unmarshaller.setProperty(UnmarshallerProperties.JSON_INCLUDE_ROOT, false);
			final StreamSource source = new StreamSource(new StringReader(json));
			final QueryPaymentRelationRequest queryPaymentRelationRequest = unmarshaller
					.unmarshal(source, QueryPaymentRelationRequest.class).getValue();
			request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType,
					cbsAdapter.getConfigurationType(), this.getHostAddress()));
			request.setQueryPaymentRelationRequest(queryPaymentRelationRequest);
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, e.getMessage(), e);
		}

		return new QueryPaymentRelationOperation(request);
	}


	@Override
	protected TaskResponseType executeDriverTask(CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	@Override
	protected AbstractAdapter<CbsDriver> getSingletonAdapter() {
		return cbsAdapter;
	}

}
