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

import com.huawei.bme.cbsinterface.bcservices.DelGroupMemberRequest;
import com.huawei.bme.cbsinterface.bcservices.DelGroupMemberRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.DelGroupMemberOperation;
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
 * When an external system invokes this interface, the DelGroupMember operation
 * is executed in the CBSInterface_BC_Services.wsdl file. This interface is used
 * for delete a group member.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 3/05/2018 11:24:28 AM 2018
 */
@WebService
@Stateless(mappedName = "DelGroupMemberTask")
public class DelGroupMemberTask extends AbstractTask<DelGroupMemberOperation, CbsDriver>
		implements Task {

	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AddGroupMemberTask.class);

	/** The object factory cache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** Attribute that determine cbsAdapter. */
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
	protected DelGroupMemberOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final String json = CbsAdapter.getParameterValue(CbsAdapterConstants.JSON, taskType);
		printParameterValue(CbsAdapterConstants.JSON, json);
		validateParameter(CbsAdapterConstants.JSON, json, AdapterValidationType.ALL, true);

		final DelGroupMemberRequestMsg request = new DelGroupMemberRequestMsg();
		try {
			final Unmarshaller unmarshaller = cbsAdapter.getJAXBContext().createUnmarshaller();
			unmarshaller.setProperty(UnmarshallerProperties.MEDIA_TYPE, MediaType.APPLICATION_JSON);
			unmarshaller.setProperty(UnmarshallerProperties.JSON_INCLUDE_ROOT, false);
			final StreamSource source = new StreamSource(new StringReader(json));
			final DelGroupMemberRequest delGroupMemberRequest = unmarshaller
					.unmarshal(source, DelGroupMemberRequest.class).getValue();
			request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(),
					this.getHostAddress()));
			request.setDelGroupMemberRequest(delGroupMemberRequest);
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		return new DelGroupMemberOperation(request);
	}
}
