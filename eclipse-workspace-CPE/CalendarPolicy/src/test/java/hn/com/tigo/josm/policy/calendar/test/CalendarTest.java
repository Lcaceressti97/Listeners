package hn.com.tigo.josm.policy.calendar.test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.Date;

import org.junit.Test;

import hn.com.tigo.josm.common.exceptions.GatewayPolicyException;
import hn.com.tigo.josm.common.order.PluginRequest;
import hn.com.tigo.josm.plugin.configuration.dto.CalendarPolicy;
import hn.com.tigo.josm.plugin.configuration.dto.Schedule;
import hn.com.tigo.josm.policy.calendar.CalendarPolicyUtil;

/**
 * CalendarTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 13/08/2018 09:56:39 AM 2018
 */
public class CalendarTest extends AbstractTest {

	/**
	 * Instantiates a new calendar test.
	 *
	 * @throws Exception the exception
	 */
	public CalendarTest() throws Exception {
		super();
	}

	/**
	 * Validate calendar.
	 */
	@Test
	public void validateCalendar() {
		try {
			final PluginRequest pluginRequest = new PluginRequest();
			pluginRequest.setPolicyId(5L);
			pluginRequest.setPolicy("Policy_TEST");
			pluginRequest.setInstanceId(5L);
			pluginRequest.setInstance("TEST_CALENDAR");

			assertTrue(calendarPolicy.validate(pluginRequest).isResult());

		} catch (GatewayPolicyException ge) {
			ge.printStackTrace();
			fail(ge.getMessage());

		}
	}

	/**
	 * Validate calendar invalid.
	 */
	@Test
	public void validateCalendarInvalid() {
		try {
			PluginRequest pluginRequest = new PluginRequest();
			pluginRequest.setPolicyId(5L);
			pluginRequest.setPolicy("Policy_TEST");
			pluginRequest.setInstanceId(5L);
			pluginRequest.setInstance("TEST_CALENDAR_FAILED_1");

			assertTrue(calendarPolicy.validate(pluginRequest).isResult());

		} catch (GatewayPolicyException ge) {
			ge.printStackTrace();
			fail(ge.getMessage());

		}
	}

	/**
	 * Validate calendar invalid hour.
	 */
	@Test
	public void validateCalendarInvalidHour() {
		try {
			PluginRequest pluginRequest = new PluginRequest();
			pluginRequest.setPolicyId(5L);
			pluginRequest.setPolicy("Policy_TEST");
			pluginRequest.setInstanceId(5L);
			pluginRequest.setInstance("TEST_CALENDAR_FAILED_2");

			calendarPolicy.validate(pluginRequest).isResult();

		} catch (GatewayPolicyException ge) {
			ge.printStackTrace();
			fail(ge.getMessage());

		}
	}

	/**
	 * Null values.
	 */
	@Test
	public void nullValues() {
		CalendarPolicyUtil cal = new CalendarPolicyUtil();
		Schedule sch = new Schedule();

		CalendarPolicy calendarPolicy = new CalendarPolicy();
		calendarPolicy.setInstanceId("");
		calendarPolicy.setSchedule(sch);
		cal.compareDates(new Date(), 0, calendarPolicy, "");
	}

}
