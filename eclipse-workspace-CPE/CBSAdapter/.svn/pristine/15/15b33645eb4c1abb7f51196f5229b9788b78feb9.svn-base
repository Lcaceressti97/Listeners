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

import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingRequest;
import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.ChangeGroupOfferingOperation;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CreateRequestHeader;

/**
 * Changing a group's offering includes subscribing to, changing, and
 * unsubscribing from an offering for a group. When an external system invokes
 * this interface, the ChangeGroupOffering operation is executed in the
 * CBSInterface_BC_Services.wsdl file. This interface is used for change a
 * group’s offering subscription
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 25/04/2018 05:35:56 PM 2018
 */
@WebService
@Stateless(mappedName = "ChangeGroupOfferingTask")
public class ChangeGroupOfferingTask extends AbstractTask<ChangeGroupOfferingOperation, CbsDriver>
		implements Task {

	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(ChangeGroupOfferingTask.class);

	/** The object factory cache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/**
	 * EJB instance of the adapter {@link CbsAdapter}.
	 */
	@EJB
	private CbsAdapter cbsAdapter;

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CbsDriver> getSingletonAdapter() {
		return cbsAdapter;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang
	 * .Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.
	 * josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected ChangeGroupOfferingOperation createRequest(TaskRequestType taskType) throws AdapterException {

		final String json = CbsAdapter.getParameterValue(CbsAdapterConstants.JSON, taskType);
		printParameterValue(CbsAdapterConstants.JSON, json);
		validateParameter(CbsAdapterConstants.JSON, json, AdapterValidationType.ALL, true);

		final ChangeGroupOfferingRequestMsg request = new ChangeGroupOfferingRequestMsg();
		try {
			final Unmarshaller unmarshaller = cbsAdapter.getJAXBContext().createUnmarshaller();
			unmarshaller.setProperty(UnmarshallerProperties.MEDIA_TYPE, MediaType.APPLICATION_JSON);
			unmarshaller.setProperty(UnmarshallerProperties.JSON_INCLUDE_ROOT, false);
			final StreamSource source = new StreamSource(new StringReader(json));
			final ChangeGroupOfferingRequest changeGroupOfferingRequest = unmarshaller
					.unmarshal(source, ChangeGroupOfferingRequest.class).getValue();
			request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(),
					this.getHostAddress()));
			request.setChangeGroupOfferingRequest(changeGroupOfferingRequest);
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		return new ChangeGroupOfferingOperation(request);
	}

}
