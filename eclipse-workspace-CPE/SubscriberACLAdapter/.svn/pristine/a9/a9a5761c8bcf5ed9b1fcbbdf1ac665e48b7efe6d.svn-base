package hn.com.tigo.josm.orchestrator.adapter.subscriber.acl;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.subscriber.acl.component.SubscriberACLComponent;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLRequest;
import hn.com.tigo.josm.subscriber.acl.component.entities.SubscriberACLResponse;

/**
 * The SubscriberACLDriver class has as main function to add and remove
 * subscribers of access control lists using the SubscriberACLComponent.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />, Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.1
 * @since 21/07/2015 02:16:41 PM
 */
public class SubscriberACLDriver {

	/**
	 * Attribute that defines the EJB used for the database operations.
	 */
	private final SubscriberACLComponent subscriberACLComponent;

	/**
	 * Instantiates a new subscriber acl driver.
	 *
	 * @param subscriberACLComponent .
	 */
	public SubscriberACLDriver(final SubscriberACLComponent subscriberACLComponent) {
		this.subscriberACLComponent = subscriberACLComponent;
	}

	/**
	 * Method responsible to execute transaction that gets, adds or removes a
	 * subscriber to access control list.
	 *
	 * @param request the request
	 * @return the boolean
	 * @throws AdapterException the adapter exception
	 */
	public SubscriberACLResponse executeSQLSubscriberACL(final SubscriberACLRequest request) throws AdapterException {
		return subscriberACLComponent.executeSQLSubscriberACL(request);
	}
}
