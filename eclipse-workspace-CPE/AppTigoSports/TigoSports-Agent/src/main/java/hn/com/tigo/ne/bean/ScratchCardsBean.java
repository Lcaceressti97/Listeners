package hn.com.tigo.ne.bean;

import java.net.InetAddress;
import java.net.UnknownHostException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.StreamSink;
import com.google.gson.Gson;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.cassandra.ConnectionFactory;
import hn.com.tigo.ne.as400.entity.AS400DTO;
import hn.com.tigo.ne.common.nevents.ScratchCardsEvent;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;

public class ScratchCardsBean implements StreamSink {

	private static final Log LOGGER = LogFactory.getFactory().getInstance(ScratchCardsBean.class);

	private static final String COMPONENT = "TigoSportsAgent";

	private final PerformanceEvent performanceEvent;

	private NotificationManager notificationManager;

	public ScratchCardsBean() {
		this.performanceEvent = new PerformanceEvent();
		this.performanceEvent.setComponent(COMPONENT);
		this.performanceEvent.setObjectName(COMPONENT);
	}

	public void onInsertEvent(Object event) {
		if (event instanceof ScratchCardsEvent) {
			final ScratchCardsEvent tigoSportsEvent = (ScratchCardsEvent) event;
			final long timeInit = System.currentTimeMillis();
			try {

				Gson gson = new Gson();
				String json = gson.toJson(event);
				this.updateCassandraTransaction(json, tigoSportsEvent);
				LOGGER.info("Read message in queue");
				CassandraServices.updateTransaction(0, "Operation Successful", "", tigoSportsEvent.getTransactionId());
				LOGGER.info("Update on cassandra Successful");
				this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
			} catch (Exception e) {
				LOGGER.error(e.getMessage(), e);
				CassandraServices.updateTransaction(-2, e.getMessage(), "", tigoSportsEvent.getTransactionId());
			} finally {
				this.notificationManager.receiveEvent(performanceEvent);
				LOGGER.info("TPS " + COMPONENT + " :: " + notificationManager.getTPS(performanceEvent.getComponent(),
						performanceEvent.getObjectName()));
			}
		}
	}
	
	private void updateCassandraTransaction(final String json, final ScratchCardsEvent event)
			throws UnknownHostException {
		final AS400DTO entity = new AS400DTO(ConnectionFactory.getCon());
		entity.setAdditionalsParams(json);
		entity.setAnnex("");
		entity.setEvent("TIGOSPORTEVENT");
		entity.setExternalTransaction("");
		entity.setHostIp(InetAddress.getLocalHost().getHostAddress());
		entity.setResponseCode(-1);
		entity.setResponseDescription("");
		entity.setRetries(0);
		entity.setSubevent("");
		entity.setSubscirber(event.getSubscriberId());
		entity.setSubscriberType("");
		entity.setTransaction(event.getTransactionId());
		entity.setTypePlan("");
		CassandraServices.createTransaction(entity);
	}


	public NotificationManager getNotificationManager() {
		return notificationManager;
	}

	
	public void setNotificationManager(NotificationManager notificationManager) {
		this.notificationManager = notificationManager;
	}

}
