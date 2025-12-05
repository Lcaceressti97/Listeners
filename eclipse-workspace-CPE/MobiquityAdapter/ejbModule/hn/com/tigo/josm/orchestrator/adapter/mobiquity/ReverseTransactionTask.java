package hn.com.tigo.josm.orchestrator.adapter.mobiquity;

import java.io.StringWriter;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.mobiquity.driver.MobiquityDriver;
import hn.com.tigo.josm.mobiquity.executor.ReverseExecutor;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils.MobiquityDriverConfig;
import hn.com.tigo.josm.tigomoneyreversetransactionutil.CommandRequestType;
import hn.com.tigo.josm.tigomoneyreversetransactionutil.RequestCommandType;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import org.apache.log4j.Logger;

import com.comviva.mfs.eig.sample.webservices.ReverseTransaction;

/**
 * <p>ReverseTransactionTask is the class used to execute reverse transaction
 * method through method from TigoMoneyReverseTransactionDriver and manage the Transactions parameters for
 * JMX Service and trace the LOG files.
 * 
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since 15-jan-2016
 */
@WebService
@Stateless(mappedName = "ReverseTransactionTask")
public class ReverseTransactionTask extends AbstractTask<ReverseExecutor, MobiquityDriver, MobiquityDriverConfig> implements Task {

	/** The _cbs adapter. */
	@EJB
	private MobiquityAdapter adapter;

	/**
	 * This attribute will store an instance of log4j for ReverseTransactionTask class.
	 */
	private static final Logger LOGGER = Logger.getLogger(ReverseTransactionTask.class);

	/**
	 * Instantiates a new cbs add suplementary offering task.
	 */
	public ReverseTransactionTask() {
		super();
	}

	/**
	 * Method responsible to Creates the request.
	 * 
	 * @param taskType is a request parameter represented by a set of parameters.
	 * @return ReverseTransaction request message is an object that include a XML Body request for ReverseTransaction method.
	 * @throws AdapterException the adapter exception
	 */
	protected ReverseExecutor createRequest(final TaskRequestType taskType)throws AdapterException {
		final ReverseTransaction request = new ReverseTransaction();
		request.setArg0(generateXmlRequest(taskType));
		return new ReverseExecutor(request);
	}

	/**
	 * Method responsible to Creates the request body xml.
	 * 
	 * @param taskConfigType is the task configuration type is a request parameter represented by a set of parameters.
	 * @return String request is an XML object to build the requestBody element.
	 * @throws AdapterException the adapter exception.
	 */
	private String generateXmlRequest(final TaskRequestType taskConfigType)throws AdapterException {
		String xmlRequest = null;
		CommandRequestType request = new CommandRequestType();
		RequestCommandType commandRequest = new RequestCommandType();

		final String type = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.TYPE_PARAM, taskConfigType);
		printParameterValue(MobiquityAdapterConstants.TYPE_PARAM, type);
		validateParameter(MobiquityAdapterConstants.TYPE_PARAM, type, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String celular = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.MSISDN_PARAM, taskConfigType);
		printParameterValue(MobiquityAdapterConstants.MSISDN_PARAM, celular);
		validateParameter(MobiquityAdapterConstants.MSISDN_PARAM, celular, AdapterValidationType.NUMERIC, Boolean.TRUE);

		final String txnId = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.TXNID_PARAM, taskConfigType);
		printParameterValue(MobiquityAdapterConstants.TXNID_PARAM, txnId);
		validateParameter(MobiquityAdapterConstants.TXNID_PARAM, txnId, AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String requestId = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.REQUESTID_PARAM, taskConfigType);
		printParameterValue(MobiquityAdapterConstants.REQUESTID_PARAM, requestId);
		validateParameter(MobiquityAdapterConstants.REQUESTID_PARAM, requestId, AdapterValidationType.NUMERIC, Boolean.TRUE);

		final String pin = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.PIN_PARAM, taskConfigType);
		printParameterValue(MobiquityAdapterConstants.PIN_PARAM, pin);
		validateParameter(MobiquityAdapterConstants.PIN_PARAM, pin, AdapterValidationType.NUMERIC, Boolean.TRUE);

		final String language = MobiquityAdapter.getParameterValue(MobiquityAdapterConstants.LANGUAGE_PARAM, taskConfigType);
		printParameterValue(MobiquityAdapterConstants.LANGUAGE_PARAM, language);
		validateParameter(MobiquityAdapterConstants.LANGUAGE_PARAM, language, AdapterValidationType.NUMERIC, Boolean.FALSE);

		if (language == null) {
			request.setLANGUAGE1(adapter.getConfig().getLanguage1());
		}else{
			request.setLANGUAGE1(language);
		}

		request.setMSISDN(celular);
		request.setPIN(pin);
		request.setREQUESTID(requestId);
		request.setTXNID(txnId);
		request.setTYPE(type);

		commandRequest.setCOMMAND(request);

		JAXBContext jaxbContext;
		try {
			jaxbContext = JAXBContext.newInstance(RequestCommandType.class);
			Marshaller marsh = jaxbContext.createMarshaller();
			StringWriter writerStr = new StringWriter();
			marsh.marshal(commandRequest, writerStr);
			xmlRequest = writerStr.toString();
		} catch (JAXBException e) {
			LOGGER.error(e);
		}

		return xmlRequest;
	}

	/**
	 * Method main responsible to execute reverse transaction task. This method
	 * could reverse an transaction of tigo money for an specific subscriber.
	 *
	 * @param driver the driver
	 * @return taskResponse is a object response with Code and Description attributes and the response expected in the parameters of the adapter.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(MobiquityDriver driver) throws AdapterException {
		return driver.executeDriver(_request);
	}

	/**
	 * Method used to get Singleton for MobiquityDriver.
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<MobiquityDriver, MobiquityDriverConfig> getSingletonAdapter() {
		return adapter;
	}
}
