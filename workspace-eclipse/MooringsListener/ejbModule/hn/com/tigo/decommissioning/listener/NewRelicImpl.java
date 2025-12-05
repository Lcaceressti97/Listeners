package hn.com.tigo.decommissioning.listener;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import com.newrelic.api.agent.NewRelic;

import hn.com.tigo.decommissioning.dto.MooringBillingDTO;

public class NewRelicImpl {

	public static void addNewRelic(String appId, MooringBillingDTO request, String dateInit) {
		try {
			NewRelic.recordMetric(appId, 0);
			NewRelic.addCustomParameter("appId", appId);
			SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
			NewRelic.addCustomParameter("dateTimeStart", dateInit);
			NewRelic.addCustomParameter("dateTimeEnd", df.format(Calendar.getInstance().getTime()));
			if (request != null) {
				NewRelic.addCustomParameter("id", request.getId());
				NewRelic.addCustomParameter("status", request.getCmdStatus());
			}
		} catch (Exception ex) {

		}
	}

	public static void addNewRelicMetric(String appId, float time) {
		try {
			NewRelic.recordMetric(appId, time);

		} catch (Exception ex) {

		}
	}

	public static void addNewRelicError(String message) {
		try {
			NewRelic.noticeError(message);

		} catch (Exception ex) {

		}
	}
}
