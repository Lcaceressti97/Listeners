package hn.com.tigo.josm.policy.calendar;

import hn.com.tigo.josm.common.order.PluginResponse;
import hn.com.tigo.josm.plugin.configuration.dto.CalendarPolicy;
import hn.com.tigo.josm.plugin.configuration.dto.Interval;
import hn.com.tigo.josm.plugin.configuration.dto.Schedule;

import java.util.Date;

/**
 * CalendarPolicyUtil.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 13/08/2018 08:34:03 AM 2018
 */
public final class CalendarPolicyUtil {

	/** Attribute that determine HOUR_FACTOR. */
	private static final int HOUR_FACTOR = 100;

	/** Attribute that determine MESSAGE_RESPONSE. */
	private static final String MESSAGE_RESPONSE = "Calendar Policy. The product is unavailable for the current date";

	/**
	 * Instantiates a new calendar policy util.
	 */
	public CalendarPolicyUtil() {

	}

	/**
	 * Compare dates.
	 * 
	 * @param currentDateTime
	 *            the current date time
	 * @param currentHour
	 *            the current hour
	 * @param policy
	 *            the policy
	 * @param instance
	 *            the instance
	 * @return the plugin response
	 */
	public PluginResponse compareDates(final Date currentDateTime, final int currentHour, final CalendarPolicy policy,
			final String instance) {

		PluginResponse response = new PluginResponse();
		response.setResult(true);
		response.setMessage("");

		final Schedule schedule = policy.getSchedule();
		if (schedule.getStartDate() == null || schedule.getEndDate() == null) {
			return response;
		}
		final Date startDate = schedule.getStartDate().toGregorianCalendar().getTime();
		final Date endDate = schedule.getEndDate().toGregorianCalendar().getTime();

		final boolean caseStartDate = currentDateTime.compareTo(startDate) >= 0;
		final boolean caseEndDate = currentDateTime.compareTo(endDate) <= 0;

		if (caseStartDate && caseEndDate) {
			response = compareIntervals(response, currentHour, policy, instance);
		}

		return response;
	}

	/**
	 * Compare intervals.
	 * 
	 * @param currentHour
	 *            the current hour
	 * @param policy
	 *            the policy
	 * @param instance
	 *            the instance
	 * @return the plugin response
	 */
	private PluginResponse compareIntervals(final PluginResponse response, final int currentHour,
			final CalendarPolicy policy, final String instance) {

		for (final Interval interval : policy.getInterval()) {
			final int initHour = (interval.getInitHour().getHour() * HOUR_FACTOR) + interval.getInitHour().getMinute();
			final int endHour = (interval.getEndHour().getHour() * HOUR_FACTOR) + interval.getEndHour().getMinute();

			final boolean caseInitHour = currentHour >= initHour;
			final boolean caseEndHour = currentHour <= endHour;

			if (caseInitHour && caseEndHour) {
				response.setResult(false);
				response.setMessage(MESSAGE_RESPONSE);
				break;
			}

		}

		return response;
	}

}
