/**
 * CalendarPolicyImpl.java
 * CalendarPolicy
 * Copyright (C) Tigo Honduras
 */
package hn.com.tigo.josm.policy.calendar;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.annotation.PostConstruct;
import javax.ejb.Stateless;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.exceptions.GatewayPolicyException;
import hn.com.tigo.josm.common.interceptor.PluginInterceptorBinding;
import hn.com.tigo.josm.common.interfaces.GatewayPolicyRemote;
import hn.com.tigo.josm.common.interfaces.PluginConfigurationRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.common.order.PluginRequest;
import hn.com.tigo.josm.common.order.PluginResponse;
import hn.com.tigo.josm.plugin.configuration.dto.CalendarPolicy;

/**
 * Session Bean implementation class CalendarPolicyImpl.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 13/08/2018 08:34:03 AM 2018
 */
@Stateless(mappedName = "CalendarPolicyImpl")
public class CalendarPolicyImpl implements GatewayPolicyRemote {

	/** Attribute that determine log. */
	private static transient final Logger LOGGER = Logger.getLogger(CalendarPolicyImpl.class);

	/** Attribute that determine POLICY_FILE. */
	private static final String POLICY_FILE = "calendar.calendar_policy";

	/** Attribute that determine pluginConfiguration. */
	private PluginConfigurationRemote pluginConfiguration;

	/**
	 * Inits the configuration of the plugin.
	 */
	@PostConstruct
	public void init() {
		final ServiceLocator locator = ServiceLocator.getInstance();
		try {
			this.pluginConfiguration = locator.getService(InterfaceFactory.PLUGIN_CONFIGURATION_REMOTE);
		} catch (ServiceLocatorException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalArgumentException(e);
		}
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.interfaces.GatewayPolicyRemote#validate(hn.com.tigo.josm.common.order.PluginRequest)
	 */
	@PluginInterceptorBinding
	@Override
	public PluginResponse validate(final PluginRequest pluginRequest) throws GatewayPolicyException {

		final Date currentDateTime = Calendar.getInstance().getTime();
		final int currentHour = Integer.parseInt(new SimpleDateFormat("HHmm").format(currentDateTime));

		final CalendarPolicyUtil calPolicyUtil = new CalendarPolicyUtil();

		LOGGER.info("Execute Calendar Policy " + pluginRequest.getPolicy() + ";" + pluginRequest.getInstance());

		final String instance = pluginRequest.getInstance();
		final CalendarPolicy policy = (CalendarPolicy) pluginConfiguration.getConfiguration(POLICY_FILE, instance);

		return calPolicyUtil.compareDates(currentDateTime, currentHour, policy, instance);
	}

}
