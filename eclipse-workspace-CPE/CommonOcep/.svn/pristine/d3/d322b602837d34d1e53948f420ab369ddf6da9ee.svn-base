package hn.com.tigo.ne.as400;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.ibm.as400.access.AS400;
import com.ibm.as400.access.AS400SecurityException;
import com.ibm.as400.access.ErrorCompletingRequestException;
import com.ibm.as400.access.IllegalObjectTypeException;
import com.ibm.as400.access.KeyedDataQueue;
import com.ibm.as400.access.KeyedDataQueueEntry;
import com.ibm.as400.access.ObjectDoesNotExistException;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.cassandra.ConnectionFactory;
import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.constants.AS400Constants;
import hn.com.tigo.ne.as400.constants.SearchType;
import hn.com.tigo.ne.as400.entity.AS400DTO;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.as400.exceptions.AS400ServiceErrors;
import hn.com.tigo.ne.as400.exceptions.AS400ServiceException;
import hn.com.tigo.ne.common.cache.ObjectFactoryCache;
import hn.com.tigo.ne.common.utils.AdittionalParams;

/**
 * The AS400ServiceProvider class is responsible to execute AS400 programs,
 * white and read information from AS400 queues.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @since 20/04/2017 12:15:02 PM
 */
public class AS400ServiceProvider {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(AS400ServiceProvider.class);

	/** Attribute that determine a Constant of qsysLib. */
	private static final String Q_SYS_LIB = "QSYS.LIB";

	/** Attribute that determine a Constant of separador. */
	private static final String SPLIT = "/";

	/** Attribute that determine as400. */
	private AS400 as400;

	/** Attribute that determine aS400Config. */
	private AS400Config aS400Config;

	/** Attribute that determine queue. */
	private KeyedDataQueue queue = null;

	/**
	 * Construct method that instantiates a new a s400 service provider.
	 *
	 * @param aS400Config
	 *            the a S 400 config
	 * @throws AS400ServiceException
	 *             the AS 400 service exception
	 */
	public AS400ServiceProvider(final AS400Config aS400Config) throws AS400ServiceException {
		final Object[] params = { aS400Config.getAs400Configuration().getIp(),
				aS400Config.getAs400Configuration().getPass(), aS400Config.getAs400Configuration().getUser(),
				aS400Config.getAs400Configuration().getQueueName(),
				aS400Config.getAs400Configuration().getQueueLibName(),
				aS400Config.getAs400Configuration().getKeyOrder() };
		this.validateConfiguration(params);
		this.aS400Config = aS400Config;
		this.as400 = new AS400(this.aS400Config.getAs400Configuration().getIp(),
				this.aS400Config.getAs400Configuration().getUser(), this.aS400Config.getAs400Configuration().getPass());
	}

	/**
	 * Validate configuration.
	 *
	 * @param params
	 *            the params
	 * @throws AS400ServiceException
	 *             the AS 400 service exception
	 */
	private void validateConfiguration(final Object... params) throws AS400ServiceException {

		for (Object element : params) {
			if (element == null || element.toString().isEmpty()) {
				LOGGER.error(AS400ServiceErrors.ERROR_JSON.getMessage());
				throw new AS400ServiceException(AS400ServiceErrors.ERROR_JSON.getMessage());
			}
		}

	}

	/**
	 * Method responsible to gets the path queue.
	 *
	 * @return the path queue
	 */
	private String getPathQueue() {
		return SPLIT + Q_SYS_LIB + SPLIT + this.aS400Config.getAs400Configuration().getQueueLibName() + ".LIB" + SPLIT
				+ this.aS400Config.getAs400Configuration().getQueueName() + ".DTAQ";
	}

	/**
	 * Open queue.
	 *
	 * @throws AS400ServiceException
	 *             the a s400 service exception
	 */
	public void openQueue() throws AS400ServiceException {

		if (!as400.isConnected()) {
			try {
				as400.connectService(AS400.DATAQUEUE);
			} catch (AS400SecurityException e) {
				LOGGER.error(e.getLocalizedMessage());
				throw new AS400ServiceException(AS400ServiceErrors.AS400SECURITY, e);
			} catch (IOException e) {
				LOGGER.error(e.getLocalizedMessage());
				throw new AS400ServiceException(AS400ServiceErrors.NETIO, e);
			}
		}
		queue = new KeyedDataQueue(as400, this.getPathQueue());

	}

	/**
	 * Method responsible to reads data from any AS400 queue.
	 *
	 * @return the string
	 * @throws AS400ServiceException
	 *             the a s400 service exception
	 */
	public As400Event readQueue() throws AS400ServiceException {
		As400Event result = null;
		try {
			this.openQueue();
			final KeyedDataQueueEntry entity = queue.read(this.aS400Config.getAs400Configuration().getKeyOrder(), 0,
					SearchType.GE.name());
			if (entity != null) {
				final String queueTmp = entity.getString();
				result = this.fillAS400DTO(queueTmp);
			}
		} catch (UnsupportedEncodingException e) {
			LOGGER.error(e.getLocalizedMessage());
			throw new AS400ServiceException(AS400ServiceErrors.UNSUPPORTEDENCODING, e);
		} catch (AS400SecurityException e) {
			LOGGER.error(e.getLocalizedMessage());
			throw new AS400ServiceException(AS400ServiceErrors.AS400SECURITY, e);
		} catch (ErrorCompletingRequestException e) {
			LOGGER.error(e.getLocalizedMessage());
			throw new AS400ServiceException(AS400ServiceErrors.REQUESTERROR, e);
		} catch (IOException e) {
			LOGGER.error(e.getLocalizedMessage());
			throw new AS400ServiceException(AS400ServiceErrors.NETIO, e);
		} catch (IllegalObjectTypeException e) {
			LOGGER.error(e.getLocalizedMessage());
			throw new AS400ServiceException(AS400ServiceErrors.ILLEGALOBJECTTYPE, e);
		} catch (InterruptedException e) {
			LOGGER.error(e.getLocalizedMessage());
			throw new AS400ServiceException(AS400ServiceErrors.INTERRUPTED, e);
		} catch (ObjectDoesNotExistException e) {
			LOGGER.error(e.getLocalizedMessage());
			throw new AS400ServiceException(AS400ServiceErrors.NOOBJECT, e);
		} catch (AS400ServiceException e) {
			LOGGER.error(e.getLocalizedMessage());
			throw e;
		} finally {
			this.closeQueue();
		}

		return result;
	}

	/**
	 * Fill AS 400 DTO.
	 *
	 * @param result
	 *            the result
	 * @return the as400dto
	 * @throws AS400ServiceException
	 *             the AS 400 service exception
	 */
	private As400Event fillAS400DTO(final String result) throws AS400ServiceException {
		final String[] newResult = result.split("\\|");
		if (newResult.length < AS400Constants.HEADER_LENGTH) {
			LOGGER.error(result);
			LOGGER.error(AS400ServiceErrors.ERRORTRACE.getMessage());
			throw new AS400ServiceException(AS400ServiceErrors.ERRORTRACE.getMessage());
		}
		final String subscriber = newResult[0];
		final String event = newResult[1];
		final String subEvent = newResult[2];
		final String subscriberType = newResult[3];
		final String typePlann = newResult[4];
		final String annex = newResult[5];
		final As400Event json = new As400Event();
		json.setSubscriber(subscriber);
		json.setEventType(event);
		json.setSubevent(subEvent);
		json.setSubscriberType(subscriberType);
		json.setTypePlan(typePlann);
		json.setAnnex(annex);

		final List<String[]> additionalParams = new ArrayList<>();
		for (int i = AS400Constants.HEADER_LENGTH; i < newResult.length; i++) {
			final String[] param = newResult[i].split("\\=");
			if (i == AS400Constants.HEADER_LENGTH && param[0].isEmpty()) {
				break;
			}
			additionalParams.add(param);
		}

		if (additionalParams.isEmpty()) {
			LOGGER.error(AS400ServiceErrors.ERRORTRANSACTIONID.getMessage());
			throw new AS400ServiceException(AS400ServiceErrors.ERRORTRANSACTIONID.getMessage());
		}

		final String transaction = additionalParams.get(0)[1];
		json.setTransactionId(transaction);

		try {

			json.setAdditionalsParams(this.fillAditionalParams(additionalParams));
			this.executeCassandraTransaction(json);
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AS400ServiceException(AS400ServiceErrors.ERRORADITTIONALPARAMS, e);
		}

		return json;

	}

	/**
	 * Fill aditional params.
	 *
	 * @param additionalParams
	 *            the additional params
	 * @return the list
	 * @throws JsonProcessingException
	 *             the json processing exception
	 */
	private List<AdittionalParams> fillAditionalParams(final List<String[]> additionalParams)
			throws JsonProcessingException {
		final List<AdittionalParams> params = new ArrayList<>();

		for (String[] element : additionalParams) {
			if (element.length == 2) {
				final AdittionalParams param = new AdittionalParams();
				param.setAttribute(element[0]);
				param.setValue(element[1].trim());
				params.add(param);
			}
		}

		return params;

	}

	/**
	 * Execute cassandra transaction.
	 *
	 * @param json
	 *            the json
	 * @throws JsonProcessingException
	 *             the json processing exception
	 */
	private void executeCassandraTransaction(final As400Event json) throws JsonProcessingException {
		if (ConnectionFactory.getCon() != null) {
			final AS400DTO entity = new AS400DTO(ConnectionFactory.getCon());
			entity.setSubscirber(json.getSubscriber());
			entity.setEvent(json.getEventType());
			entity.setSubevent(json.getSubevent());
			entity.setSubscriberType(json.getSubscriberType());
			entity.setTypePlan(json.getTypePlan());
			entity.setAnnex(json.getAnnex());
			entity.setTransaction(json.getTransactionId());
			entity.setAdditionalsParams(ObjectFactoryCache.getInstance().getMapper().writeValueAsString(json));
			CassandraServices.createTransaction(entity);
		}
	}

	/**
	 * Close queue.
	 */
	private void closeQueue() {
		if (queue != null) {
			as400.disconnectService(AS400.DATAQUEUE);
			queue = null;
		}
	}

}
