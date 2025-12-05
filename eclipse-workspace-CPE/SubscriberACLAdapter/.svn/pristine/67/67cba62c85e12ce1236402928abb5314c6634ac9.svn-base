package hn.com.tigo.josm.orchestrator.adapter.subscriber.acl;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.configuration.dto.AdapterConfigType;
import hn.com.tigo.josm.common.configuration.dto.BasicAdapterConfigType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

import hn.com.tigo.josm.subscriber.acl.component.SubscriberACLComponent;

import javax.ejb.ConcurrencyManagement;
import javax.ejb.ConcurrencyManagementType;
import javax.ejb.DependsOn;
import javax.ejb.EJB;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;

/**
 * SubscriberACLAdapter singleton is a class used to manage the configuration
 * for attributes Throughput and TimeOut for tasks in SubscriberACLAdapter .This
 * attributes come from ConfigurationJosm service from SubscriberACLAdapter.xml.
 * Also create a Driver's Pool to manage the maintenance threads execution and
 * monitoring.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 21/07/2015 04:49:29 PM
 */
@Singleton
@Startup
@DependsOn("MonitoringManager")
@ConcurrencyManagement(ConcurrencyManagementType.BEAN)
public class SubscriberACLAdapter extends AbstractAdapter<SubscriberACLDriver> {

    /**
     * Attribute that determine a Constant of LOGGER.
     */
    private static final Logger LOGGER = Logger.getLogger(SubscriberACLAdapter.class);

    /**
     * Attribute that determine subscriberACLConfig.
     */
    private BasicAdapterConfigType subscriberACLConfig;
    /**
     * Attribute that defines the SubscriberACLComponent used for the database
     * operations.
     */
    @EJB
    private SubscriberACLComponent subscriberACLComponent;

    /**
     * Instantiates a new subscriber acl adapter.
     */
    public SubscriberACLAdapter() {
        super();
        LOGGER.info("Init SubscriberACLAdapter Singleton");
    }

    /* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#setAdapterProperties(hn.com.tigo.josm.common.configuration.dto.AdapterConfigType)
     */
    @Override
    public void setAdapterProperties(final AdapterConfigType adapterConfig) {
    	if(adapterConfig instanceof BasicAdapterConfigType){
    		subscriberACLConfig = (BasicAdapterConfigType) adapterConfig;
        }
    }

    /* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.AbstractAdapter#createDriver()
     */
    @Override
    public SubscriberACLDriver createDriver() throws AdapterException {
        LOGGER.info("Instance new SubscriberACLDriver");
        return new SubscriberACLDriver(subscriberACLComponent);
    }

    /**
     * Method responsible to gets the subscriber access control list
     * configuration.
     *
     * @return the subscriber acl config
     */
    public BasicAdapterConfigType getSubscriberACLConfig() {
        return subscriberACLConfig;
    }

    /**
     * Method responsible to sets the subscriber access control list
     * configuration.
     *
     * @param subscriberACLConfig the new subscriber acl config
     */
    public void setSubscriberACLConfig(final BasicAdapterConfigType subscriberACLConfig) {
        this.subscriberACLConfig = subscriberACLConfig;
    }
}
