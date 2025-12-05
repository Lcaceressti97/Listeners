/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.cassandra.jmx;

import java.lang.management.ManagementFactory;

import javax.management.InstanceAlreadyExistsException;
import javax.management.InstanceNotFoundException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;

import org.apache.log4j.Logger;

/**
 * The Class AbstractMBean, it's responsible of create the managed bean in the
 * JMX tree.
 *
 * @author harold.castillo
 * @since 03-03-2017 04:28:33 PM
 */
public abstract class AbstractMBean {
	
	protected static final Logger LOGGER = Logger.getLogger(AbstractMBean.class);
	
	protected static final MBeanServer MBS = ManagementFactory.getPlatformMBeanServer();

	protected ObjectName objectName;
	
	protected String name;
	
	/**
	 * Instantiates a new abstract M bean.
	 *
	 * @param name the name
	 */
	protected AbstractMBean(final String name) {
		this.name = name;
		this.registerMBean();
	}
	
	/**
	 * Register a MBean.
	 */
	protected void registerMBean() {

		try {
			objectName = new ObjectName("hn.com.tigo.cpe.cassandra.entity:type=" + name);
			if(!MBS.isRegistered(objectName)){
				MBS.registerMBean(this, objectName);
			}
		} catch (MalformedObjectNameException | InstanceAlreadyExistsException | MBeanRegistrationException
				| NotCompliantMBeanException e) {
			LOGGER.error(e.getMessage());
		}

	}

	/**
	 * Unregister MBean.
	 */
	protected void unregisterMBean() {

		try {
			if(MBS.isRegistered(objectName)){
				MBS.unregisterMBean(objectName);
			}
		} catch (MBeanRegistrationException | InstanceNotFoundException e) {
			LOGGER.error(e.getMessage());
		}

	}
	
	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name the new name
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#finalize()
	 */
	@Override
	protected void finalize() throws Throwable {
		this.unregisterMBean();
		super.finalize();
	}
}
