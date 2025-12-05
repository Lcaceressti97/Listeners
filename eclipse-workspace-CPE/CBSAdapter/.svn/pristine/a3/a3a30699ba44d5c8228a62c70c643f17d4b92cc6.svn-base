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

import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.FeeDeductionJsonOperation;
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

/**
 *  This class FeeDeductionJsonTask allows a charge to the subscriber.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 10-22-2018 11:41:59 AM 2018
 */
@WebService
@Stateless(mappedName = "FeeDeductionJsonTask")
public class FeeDeductionJsonTask extends AbstractTask<FeeDeductionJsonOperation, CbsDriver> implements Task {

	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(FeeDeductionJsonTask.class);

	/** Attribute that determine cbsAdapter. */
	@EJB
	private CbsAdapter cbsAdapter;
	

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CbsDriver> getSingletonAdapter() {
		return cbsAdapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected FeeDeductionJsonOperation createRequest(TaskRequestType taskType) throws AdapterException {

		final String json = CbsAdapter.getParameterValue(CbsAdapterConstants.JSON, taskType);
		printParameterValue(CbsAdapterConstants.JSON, json);
		validateParameter(CbsAdapterConstants.JSON, json, AdapterValidationType.ALL, true);

		final FeeDeductionRequestMsg request = new FeeDeductionRequestMsg();

		try {
			final Unmarshaller unmarshaller = cbsAdapter.getJAXBContext().createUnmarshaller();
			unmarshaller.setProperty(UnmarshallerProperties.MEDIA_TYPE, MediaType.APPLICATION_JSON);
			unmarshaller.setProperty(UnmarshallerProperties.JSON_INCLUDE_ROOT, false);
			final StreamSource source = new StreamSource(new StringReader(json));
			final FeeDeductionRequest feeDeductionRequest = unmarshaller.unmarshal(source, FeeDeductionRequest.class)
					.getValue();
			request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType,
					cbsAdapter.getConfigurationType(), this.getHostAddress()));
			request.setFeeDeductionRequest(feeDeductionRequest);
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, e.getMessage(), e);
		}

		return new FeeDeductionJsonOperation(request);
	}


}
