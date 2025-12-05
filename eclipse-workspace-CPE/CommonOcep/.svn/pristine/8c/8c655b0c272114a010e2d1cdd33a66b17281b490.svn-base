package hn.com.tigo.ne.as400.writter;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.ibm.as400.access.AS400;
import com.ibm.as400.access.DataQueue;

import hn.com.tigo.ne.as400.configuration.As400QueueConfiguration;
import hn.com.tigo.ne.as400.exceptions.AS400ServiceException;
import hn.com.tigo.ne.common.utils.ConfigurationService;

/**
 * AbstractQueueWritter.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/10/2018 03:28:19 PM 2018
 */
public abstract class AbstractQueueWritter {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(AbstractQueueWritter.class);

	/** The Constant PATH of the queue. */
	private static final String PATH = "/QSYS.LIB/%1s.LIB/%2s.DTAQ";

	/** The {@link AS400 } instance. */
	private final AS400 as400;

	/** Attribute that determine config. */
	private final As400QueueConfiguration config;

	/**
	 * Instantiates a new abstract queue writter.
	 *
	 * @param config the config
	 */
	public AbstractQueueWritter() {
		this.config = ConfigurationService.getAs400QueueConfiguration();
		this.as400 = new AS400(this.config.getIp(), this.config.getUser(), this.config.getPass());
	}

	/**
	 * Open queue.
	 *
	 * @return the data queue
	 * @throws AS400ServiceException the AS 400 service exception
	 */
	private DataQueue openQueue() throws AS400ServiceException {
		if (!as400.isConnected()) {
			try {
				as400.connectService(AS400.DATAQUEUE);
			} catch (Exception e) {
				LOGGER.error(e.getMessage());
				throw new AS400ServiceException(e.getMessage());
			}
		}
		return new DataQueue(as400, String.format(PATH, this.config.getQueueLibName(), this.config.getQueueName()));
	}

	/**
	 * Write queue.
	 *
	 * @param data the data
	 * @throws AS400ServiceException the AS 400 service exception
	 */
	public void writeQueue(final String data) throws AS400ServiceException {
		final DataQueue queue = openQueue();
		try {
			queue.write(data);
		} catch (Exception e) {
			throw new AS400ServiceException(e.getMessage());
		} finally {
			as400.disconnectService(AS400.DATAQUEUE);
		}
	}

}
