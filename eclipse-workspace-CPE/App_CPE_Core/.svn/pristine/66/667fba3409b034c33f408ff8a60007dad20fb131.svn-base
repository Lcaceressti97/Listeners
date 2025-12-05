package hn.com.tigo.ocep.common.controller.queue;

import hn.com.tigo.ocep.common.AttributeValuePair;
import hn.com.tigo.ocep.common.controller.EventQueueController;
import hn.com.tigo.ocep.common.converter.json.JSONConverter;
import hn.com.tigo.ocep.common.util.NEConstant;
import hn.com.tigo.ocep.event.AdditionalsParamsEvent;
import hn.com.tigo.ocep.exception.NotificationEngineException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.EventRejectedException;
import com.bea.wlevs.ede.api.EventRejectedException.Reason;
import com.bea.wlevs.ede.api.StreamSink;

public class CustomQueueOutbound extends EventQueueController<Object>  implements StreamSink {

	private static final Log LOGGER = LogFactory.getFactory().getInstance(CustomQueueOutbound.class);

	@Override
	public void onInsertEvent(Object object) throws EventRejectedException {

		if (!(object instanceof AdditionalsParamsEvent)) {
			LOGGER.error("Wrong event type: " + object.toString());
			throw new EventRejectedException(Reason.UNKNOWN, Arrays.asList(object),
					"Wrong event type: " + object.toString());
		}

		if (_jmsAdapter == null) {
			LOGGER.error("The variable <queue> is null or empty");
			throw new EventRejectedException(Reason.UNKNOWN, Arrays.asList(object),
					"The variable <queue> is null or empty.");
		}

		final AdditionalsParamsEvent additionalParamsEvent = (AdditionalsParamsEvent) object;

		final AttributeValuePair avp = additionalParamsEvent
				.getAttributeValuePair(NEConstant.ADITTIONALPARAM_NAME_SCHEDULE);
		if (avp != null) {
			if (avp.getValue().matches(NEConstant.NUMERIC_EXPRESSION)) {

				final SimpleDateFormat formatter = new SimpleDateFormat(NEConstant.DATE_FORMAT);

				try {
					final Date dateSchedule = formatter.parse(avp.getValue());
					long timeMillis = dateSchedule.getTime() - new Date().getTime();
					if (timeMillis < 1) {
						timeMillis = 1;
					}
					avp.setValue(String.valueOf(timeMillis));
				} catch (ParseException e) {
					LOGGER.error(e.getMessage());
				}
			}
			_schedule = avp.getValue();
		}

		final AttributeValuePair avpPriority = additionalParamsEvent
				.getAttributeValuePair(NEConstant.ADITTIONALPARAM_NAME_PRIORITY);
		if (avpPriority != null) {
			_priority = avpPriority.getValue();
		}

		final JSONConverter<AdditionalsParamsEvent> jsonConvert = new JSONConverter<AdditionalsParamsEvent>();
		try {
			super.invoke(jsonConvert.convertTo(object));
		} catch (NotificationEngineException e) {
			throw new EventRejectedException(Reason.UNKNOWN, Arrays.asList(object), e.getMessage());
		}

	}

}
