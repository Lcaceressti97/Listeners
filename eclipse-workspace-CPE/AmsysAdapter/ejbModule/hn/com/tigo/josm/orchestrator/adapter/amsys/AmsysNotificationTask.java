package hn.com.tigo.josm.orchestrator.adapter.amsys;

import java.io.IOException;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.amsys.core.AmsysDriver;
import hn.com.tigo.amsys.operations.AmsysNotificationOperation;
import hn.com.tigo.amsys.util.AmsysNotificationRequest;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.amsys.constants.AmsysConstantsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.amsys.util.AmsysAdapterUtils;

/**
 * This class makes use of the AmsysNotificationOperation class 
 * to create response from the Amsys adapter.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 10/05/2018 04:47:24 PM 2018
 */
@WebService
@Stateless(mappedName = "AmsysNotificationTask")
public class AmsysNotificationTask extends AbstractTask<AmsysNotificationOperation, AmsysDriver> implements Task {

	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AmsysNotificationTask.class);

	/** The object factory cache. */
	protected static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	/** Attribute that determine adapter. */
	@EJB
	AmsysAdapter adapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<AmsysDriver> getSingletonAdapter() {
		return adapter;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(AmsysDriver driver) throws AdapterException {
		return driver.execute(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected AmsysNotificationOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final String json = AmsysAdapter.getParameterValue(AmsysConstantsAdapter.JSON, taskType);
		printParameterValue(AmsysConstantsAdapter.JSON, json);
		validateParameter(AmsysConstantsAdapter.JSON, json, AdapterValidationType.ALFANUMERIC_ALL, true);

		AmsysNotificationRequest amsysNotificationRequest = null;
		try {
			final ObjectMapper mapper = objectFactoryCache.getObjectMapper();
			amsysNotificationRequest = mapper.readValue(json, AmsysNotificationRequest.class);
			this.validateParameters(amsysNotificationRequest);
		} catch (IOException e) {
			LOGGER.error(e);			
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, e.getMessage(), e);
		}

		return new AmsysNotificationOperation(amsysNotificationRequest);
	}

	/**
	 * Validate parameters.
	 *
	 * @param amsysNotificationRequest
	 *            the amsys notification request
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void validateParameters(final AmsysNotificationRequest amsysNotificationRequest) throws AdapterException {
		super.validateParameter(AmsysConstantsAdapter.CODE, amsysNotificationRequest.getCode(), AdapterValidationType.NUMERIC,
				true);
		super.printParameterValue(AmsysConstantsAdapter.CODE, amsysNotificationRequest.getCode());
		AmsysAdapterUtils.validateInteger(AmsysConstantsAdapter.CODE, amsysNotificationRequest.getCode());

		super.validateParameter(AmsysConstantsAdapter.DESCRIPTION, amsysNotificationRequest.getDescription(),
				AdapterValidationType.ALFANUMERIC_ALL, true);
		super.printParameterValue(AmsysConstantsAdapter.DESCRIPTION, amsysNotificationRequest.getDescription());

		super.validateParameter(AmsysConstantsAdapter.EVENT, amsysNotificationRequest.getEvent(),
				AdapterValidationType.ALFANUMERIC, true);
		super.printParameterValue(AmsysConstantsAdapter.EVENT, amsysNotificationRequest.getEvent());

		super.validateParameter(AmsysConstantsAdapter.TRANSACTION, amsysNotificationRequest.getTransaction(),
				AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		super.printParameterValue(AmsysConstantsAdapter.TRANSACTION, amsysNotificationRequest.getTransaction());
	}

}
