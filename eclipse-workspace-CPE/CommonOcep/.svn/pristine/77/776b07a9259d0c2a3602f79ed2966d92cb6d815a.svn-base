package hn.com.tigo.ne.as400.pool;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * BootStrapperAs400.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 23/03/2018 08:48:15 AM 2018
 */
public class BootStrapperAs400 {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(BootStrapperAs400.class);

	/** Attribute that determine bootStrapperAs400. */
	private static BootStrapperAs400 bootStrapperAs400 = new BootStrapperAs400();

	/** Attribute that determine masterAs400Thread. */
	private MasterAs400Thread masterAs400Thread;

	/**
	 * Instantiates a new boot strapper as 400.
	 */
	public BootStrapperAs400() {
	}

	/**
	 * Gets the single instance of BootStrapperAs400.
	 *
	 * @return single instance of BootStrapperAs400
	 */
	public static BootStrapperAs400 getInstance() {
		return BootStrapperAs400.bootStrapperAs400;
	}

	/**
	 * Turn on.
	 */
	public void turnOn() {
		if (this.masterAs400Thread == null || !this.masterAs400Thread.isAlive()) {
			this.masterAs400Thread = new MasterAs400Thread();
			this.masterAs400Thread.setName("AS400_Thread");
			this.masterAs400Thread.start();
			LOGGER.info("The AS400_Thread has been started");
		}
	}

	/**
	 * Turn off.
	 */
	public void turnOff() {
		if (this.masterAs400Thread != null) {
			this.masterAs400Thread.getExecutorService().shutdownNow();
			this.masterAs400Thread.interrupt();
			this.masterAs400Thread.setActive(false);
			this.masterAs400Thread = null;
			LOGGER.info("The AS400_Thread has been stopped");
		}
	}

}
