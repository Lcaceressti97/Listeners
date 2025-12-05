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

import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequest;
import com.huawei.bme.cbsinterface.bcservices.CreateSubscriberRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.CreateSubscriberOperation;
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
 * When an external system invokes this interface, the CreateSubscriber
 * operation is executed in the CBSInterface_BC_Services.wsdl file. A primary
 * offering must be selected during subscriber creation. The OwnershipInfo node
 * specifying the home BE in the message body is mandatory for creating a
 * registrant. The new subscriber can be in the Idle or Active state. The
 * subscriber and primary offering take effect immediately. The supplementary
 * offering takes effect immediately or at a scheduled time. This interface will
 * be used for create a new subscriber.
 * 
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 23/01/2017
 */
@WebService
@Stateless(mappedName = "CBSCreateSubscriberTask")
public class CBSCreateSubscriberTask extends AbstractTask<CreateSubscriberOperation, CbsDriver>
		implements Task {

	protected static final transient Logger LOGGER = Logger.getLogger(CBSCreateSubscriberTask.class);

	/**
	 * EJB instance of the adapter {@link CbsAdapter}.
	 */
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
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	protected CreateSubscriberOperation createRequest(final TaskRequestType taskType) throws AdapterException {

		final String json = CbsAdapter.getParameterValue(CbsAdapterConstants.JSON, taskType);
		printParameterValue(CbsAdapterConstants.JSON, json);
		validateParameter(CbsAdapterConstants.JSON, json, AdapterValidationType.ALL, true);

		final CreateSubscriberRequestMsg request = new CreateSubscriberRequestMsg();
		try {
			final Unmarshaller unmarshaller = cbsAdapter.getJAXBContext().createUnmarshaller();
			unmarshaller.setProperty(UnmarshallerProperties.MEDIA_TYPE, MediaType.APPLICATION_JSON);
			unmarshaller.setProperty(UnmarshallerProperties.JSON_INCLUDE_ROOT, false);
			final StreamSource source = new StreamSource(new StringReader(json));
			final CreateSubscriberRequest createSubscriberRequest = unmarshaller
					.unmarshal(source, CreateSubscriberRequest.class).getValue();
			request.setRequestHeader(
					CreateRequestHeader.createRequestHeader(cbsAdapter.getConfigurationType(), this.getHostAddress()));
			request.setCreateSubscriberRequest(createSubscriberRequest);
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		return new CreateSubscriberOperation(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

}
