/* (c) 2006-2014 Oracle.  All rights reserved. */
package hn.com.tigo.ne.adapter;

import com.bea.wlevs.ede.api.RunnableBean;

import hn.com.tigo.ne.as400.pool.BootStrapperAs400;

/**
 * As400Adapter.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 19/03/2018 09:43:03 AM 2018
 */
public class As400Adapter implements RunnableBean {

	/** Attribute that determine boot. */
	private final BootStrapperAs400 boot;

	/** Attribute that determine suspended. */
	private boolean suspended = false;

	/**
	 * Instantiates a new hello world adapter.
	 */
	public As400Adapter() {

		this.boot = BootStrapperAs400.getInstance();

	}
	
	/* (non-Javadoc)
	 * @see java.lang.Runnable#run()
	 */
	public void run() {

		if (!this.suspended) {
			this.boot.turnOn();
		}

	}
	
	/* (non-Javadoc)
	 * @see com.bea.wlevs.ede.api.SuspendableBean#suspend()
	 */
	public synchronized void suspend() {
		this.boot.turnOff();
		this.suspended = true;
	}

}
