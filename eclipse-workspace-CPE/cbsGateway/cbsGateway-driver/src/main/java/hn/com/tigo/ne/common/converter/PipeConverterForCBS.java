package hn.com.tigo.ne.common.converter;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ne.common.nevents.CBSEvent;
import hn.com.tigo.ne.common.utils.AdittionalParams;

/**
 * PipeConverterForCBS.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 9/07/2018 02:57:03 PM 2018
 */
public class PipeConverterForCBS {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(PipeConverterForCBS.class);

	/**
	 * Obtain CBS event.
	 *
	 * @param chain
	 *            the chain
	 * @return the CBS event
	 */
	public static CBSEvent obtainCBSEvent(String chain) {

		LOGGER.info("chain :: " + chain);
		if (chain == null || chain.length() < 1) {
			return null;
		}

		final CBSEvent cbsEvent = new CBSEvent();
	
		for (String param : chain.split("\\|")) {

			final String[] keyValue = param.split("=");

			if (keyValue.length > 1) {

				switch (keyValue[0].trim()) {
				case "SubscriberPrimaryID":
					cbsEvent.setSubscriberNumber(keyValue[1].trim());
					break;
				case "eventname":
					cbsEvent.setNotificationType(keyValue[1].trim());
					break;
				default:
					final AdittionalParams params = new AdittionalParams();
					params.setAttribute(keyValue[0].trim());
					params.setValue(keyValue[1].trim());
					cbsEvent.getAdittionalParams().add(params);
					break;
				}
				cbsEvent.setCoreBalance(0);
				cbsEvent.setPrimaryOfferingName("");
			}
		}
		
		return cbsEvent;
	}
}
