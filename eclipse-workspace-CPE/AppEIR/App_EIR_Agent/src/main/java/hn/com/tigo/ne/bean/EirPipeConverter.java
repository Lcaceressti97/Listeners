package hn.com.tigo.ne.bean;

import java.text.SimpleDateFormat;
import java.util.Date;

import hn.com.tigo.ne.common.nevents.EirEvent;
import hn.com.tigo.ne.eir.constants.EirConstants;

/**
 * EirPipeConverter.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/10/2018 03:20:19 PM 2018
 */
public class EirPipeConverter {

	/**
	 * Instantiates a new eir pipe converter.
	 */
	public EirPipeConverter() {
	}

	/**
	 * Gets the eir pipe.
	 *
	 * @param event
	 *            the event
	 * @return the eir pipe
	 */
	public String getEirPipe(final EirEvent event) {
		this.validateLength(event);
		final StringBuilder result = new StringBuilder();
		result.append(event.getMsisdn());
		result.append(" ");
		result.append(event.getImei());
		result.append(" ");
		result.append(this.getDateEir());
		result.append(" ");
		result.append(this.getHourEir());
		return result.toString();
	}

	/**
	 * Validate length.
	 *
	 * @param event
	 *            the event
	 */
	private void validateLength(final EirEvent event) {
		if (event.getMsisdn().length() < EirConstants.MSISDN_LENGHT) {
			final int size = EirConstants.MSISDN_LENGHT - event.getMsisdn().length();
			final StringBuilder msisdn = new StringBuilder();
			msisdn.append(event.getMsisdn());
			for (int i = 0; i < size; i++) {
				msisdn.append(" ");
			}
			event.setMsisdn(msisdn.toString());
		}

		if (event.getImei().length() < EirConstants.IMEI_LENGHT) {
			final int size = EirConstants.IMEI_LENGHT - event.getImei().length();
			final StringBuilder imei = new StringBuilder();
			imei.append(event.getImei());
			for (int i = 0; i < size; i++) {
				imei.append(" ");
			}
			event.setImei(imei.toString());
		}
	}

	/**
	 * Gets the date eir.
	 *
	 * @return the date eir
	 */
	private String getDateEir() {
		final SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		return sdf.format(new Date());
	}

	/**
	 * Gets the hour eir.
	 *
	 * @return the hour eir
	 */
	private String getHourEir() {
		final SimpleDateFormat sdf = new SimpleDateFormat("HHmmss");
		return sdf.format(new Date());
	}

}
