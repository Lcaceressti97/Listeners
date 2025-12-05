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

import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubPaymentModeRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.ChangeSubPaymentModeOperation;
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
 *  This class makes the change of subscriber payment method, 
 *  this task will consume the ChangeSubPaymentMode service (WS CBS).
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version
 * @see
 * @since 09-10-2018 05:42:20 PM 2018
 */
@WebService
@Stateless(mappedName = "ChangeSubPaymentModeTask")
public class ChangeSubPaymentModeTask extends AbstractTask<ChangeSubPaymentModeOperation, CbsDriver> implements Task {

	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(ChangeSubPaymentModeTask.class);

	/** Attribute that determine cbsAdapter. */
	@EJB
	private CbsAdapter cbsAdapter;

	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CbsDriver> getSingletonAdapter() {
		return cbsAdapter;
	}

	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected ChangeSubPaymentModeOperation createRequest(TaskRequestType taskType) throws AdapterException {

		final String json = CbsAdapter.getParameterValue(CbsAdapterConstants.JSON, taskType);
		printParameterValue(CbsAdapterConstants.JSON, json);
		validateParameter(CbsAdapterConstants.JSON, json, AdapterValidationType.ALL, true);

		final ChangeSubPaymentModeRequestMsg request = new ChangeSubPaymentModeRequestMsg();

		try {
			final Unmarshaller unmarshaller = cbsAdapter.getJAXBContext().createUnmarshaller();
			unmarshaller.setProperty(UnmarshallerProperties.MEDIA_TYPE, MediaType.APPLICATION_JSON);
			unmarshaller.setProperty(UnmarshallerProperties.JSON_INCLUDE_ROOT, false);
			final StreamSource source = new StreamSource(new StringReader(json));
			final ChangeSubPaymentModeRequest changeSubPaymentModeRequest = unmarshaller
					.unmarshal(source, ChangeSubPaymentModeRequest.class).getValue();
			request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType,
					cbsAdapter.getConfigurationType(), this.getHostAddress()));
			request.setChangeSubPaymentModeRequest(changeSubPaymentModeRequest);
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, e.getMessage(), e);
		}

		return new ChangeSubPaymentModeOperation(request);
	}

}
