package hn.com.tigo.ne.cpe.worker;

import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Callable;

import com.tigo.josm.gateway.services.order.additionalparameterdto.v1.AdditionalParameters;
import com.tigo.josm.gateway.services.order.additionalparameterdto.v1.Parameter;
import com.tigo.josm.gateway.services.order.complexorderrequest.v1.ComplexOrderRequest;
import com.tigo.josm.gateway.services.order.complexorderrequest.v1.EnumOrderType;
import com.tigo.josm.gateway.services.order.complexorderrequest.v1.OrderRequestDetail;
import com.tigo.josm.gateway.services.order.orderresponse.v1.OrderResponse;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.configuration.As400AgentConfiguration;
import hn.com.tigo.ne.as400.configuration.EventAgent;
import hn.com.tigo.ne.as400.configuration.SubeventsAgent;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.exceptions.HttpClientException;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.jms.CustomQueue;
import hn.com.tigo.ne.common.utils.AdittionalParams;
import hn.com.tigo.ne.common.utils.EnumPlatform;
import hn.com.tigo.ne.cpe.controller.CpeEvents;
import hn.com.tigo.ne.cpe.controller.HttpConnector;

/**
 * CpeWorker.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 23/03/2018 02:38:42 PM 2018
 */
public class CpeWorker extends AbstractWorker implements Callable<OrderResponse> {

	/** Attribute that determine order. */
	private EnumOrderType order;

	/** Attribute that determine product. */
	private String product;

	/** Attribute that determine externalTransaction. */
	private String externalTransaction;

	/**
	 * Instantiates a new cpe worker.
	 *
	 * @param conf
	 *            the conf
	 * @param event
	 *            the event
	 * @param httpConnector
	 *            the http connector
	 * @param aS400Config
	 *            the a S 400 config
	 */
	public CpeWorker(final As400AgentConfiguration conf, final As400Event event, final HttpConnector httpConnector,
			final AS400Config aS400Config) {
		super(conf, event, httpConnector, aS400Config);
		this.buildProductOrder();
	}
	
	/* (non-Javadoc)
	 * @see java.util.concurrent.Callable#call()
	 */
	@Override
	public OrderResponse call() throws Exception {

		OrderResponse orderResponse = null;

		try {
			if (this.product == null ||  this.product.isEmpty()) {
				CassandraServices.updateTransaction(CpeEvents.NO_EVENT_CONFIGURED.getCode(),
						CpeEvents.NO_EVENT_CONFIGURED.getMessage(), null, this.event.getTransactionId());
				return null;
			}
			final ComplexOrderRequest complexOrderRequest = this.generateComplexOrderRequest();
			final String request = generateRequest(complexOrderRequest);
			final String response = httpConnector.invoke(request, StandardCharsets.UTF_8);
			orderResponse = getResult(response);
			if (orderResponse != null) {
				CassandraServices.updateTransaction(orderResponse.getCode(), orderResponse.getMessage(),
						this.externalTransaction, this.event.getTransactionId());
			}
		} catch (Exception e) {
			
			LOGGER.error(this.event);
			LOGGER.error(this.event.getTransactionId());
			LOGGER.error(this.event.getEventType());
			LOGGER.error(this.event.getSubevent());
			LOGGER.error(this.event.getSubscriber());
			LOGGER.error(e.getMessage(), e);

			if (e instanceof SocketException || e instanceof HttpClientException) {				
				this.writeQueueByRetry();
			} 
			
			CassandraServices.updateTransaction(CpeEvents.PLATFORM_ERROR.getCode(), e.getMessage(),
					this.externalTransaction, this.event.getTransactionId());
		}

		return orderResponse;

	}

	/**
	 * Write queue by retry.
	 *
	 * @throws NotificationEngineException
	 *             the notification engine exception
	 */
	private void writeQueueByRetry() throws NotificationEngineException {
		final int retry = this.getRetries();
		if (retry < this.conf.getRetries()) {
			CassandraServices.updateRetries(retry + 1, this.event.getTransactionId());
			final CustomQueue queue = new CustomQueue(this.aS400Config, EnumPlatform.CPE.getName());
			queue.onInsertEvent(this.event);
		}
	}

	/**
	 * Generate request.
	 *
	 * @return the string
	 */
	private ComplexOrderRequest generateComplexOrderRequest() {

		final StringBuilder externalTransactionTmp = new StringBuilder();
		externalTransactionTmp.append("NE-");
		externalTransactionTmp.append(this.event.getTransactionId());

		this.externalTransaction = externalTransactionTmp.toString();

		final ComplexOrderRequest complexOrderRequest = new ComplexOrderRequest();
		complexOrderRequest.setAllOrNothing(false);
		complexOrderRequest.setChannelId(CHANNEL);
		complexOrderRequest.setExternalTransacionId(this.externalTransaction);

		if (this.event.getSubevent() != null && !this.event.getSubevent().isEmpty()) {
			final StringBuilder comment = new StringBuilder();
			comment.append(this.event.getEventType());
			comment.append("-");
			comment.append(this.event.getSubevent());
			complexOrderRequest.setComment(comment.toString());
		} else {
			complexOrderRequest.setComment(this.event.getEventType());
		}

		final OrderRequestDetail orderRequestDetail = new OrderRequestDetail();
		orderRequestDetail.setOrderType(this.order);
		orderRequestDetail.setProductId(Long.parseLong(this.product));
		orderRequestDetail.setSubscriberId(this.event.getSubscriber());
		orderRequestDetail.setQuantity(1);

		final AdditionalParameters additionalParameters = new AdditionalParameters();

		Parameter parameter = null;
		if (this.event.getTransactionId() != null && !this.event.getTransactionId().isEmpty()) {
			parameter = this.buildNewParameter("idTransaction", this.event.getTransactionId());
			additionalParameters.getParameter().add(parameter);
		}

		if (this.event.getSubscriber() != null && !this.event.getSubscriber().isEmpty()) {
			parameter = this.buildNewParameter("subscriber", this.event.getSubscriber());
			additionalParameters.getParameter().add(parameter);
		}

		if (this.event.getEventType() != null && !this.event.getEventType().isEmpty()) {
			parameter = this.buildNewParameter("eventType", this.event.getEventType());
			additionalParameters.getParameter().add(parameter);
		}

		if (this.event.getSubevent() != null && !this.event.getSubevent().isEmpty()) {
			parameter = this.buildNewParameter("subevent", this.event.getSubevent());
			additionalParameters.getParameter().add(parameter);
		}

		if (this.event.getSubscriberType() != null && !this.event.getSubscriberType().isEmpty()) {
			parameter = this.buildNewParameter("subscriberType", this.event.getSubscriberType());
			additionalParameters.getParameter().add(parameter);
		}

		if (this.event.getTypePlan() != null && !this.event.getTypePlan().isEmpty()) {
			parameter = this.buildNewParameter("typePlan", this.event.getTypePlan());
			additionalParameters.getParameter().add(parameter);
		}

		if (this.event.getAnnex() != null && !this.event.getAnnex().isEmpty()) {
			parameter = this.buildNewParameter("annex", this.event.getAnnex());
			additionalParameters.getParameter().add(parameter);
		}

		for (AdittionalParams param : this.event.getAdditionalsParams()) {
			if (param.getValue() != null && !param.getValue().isEmpty()) {

				parameter = this.buildNewParameter(param.getAttribute(), param.getValue());
				additionalParameters.getParameter().add(parameter);
			}
		}

		orderRequestDetail.setAdditionalParameters(additionalParameters);

		complexOrderRequest.getOrderRequestDetail().add(orderRequestDetail);

		return complexOrderRequest;
	}

	/**
	 * Builds the maps.
	 */
	private void buildProductOrder() {
		for (EventAgent event : this.conf.getEvents()) {
			if (event.getName().equals(this.event.getEventType())) {

				if (!event.getSubevents().isEmpty()) {
					for (SubeventsAgent subevent : event.getSubevents()) {
						if (subevent.getName().equals(this.event.getSubevent())) {
							this.product = subevent.getProduct();
							this.buildOrder(subevent.getOrder());
							return;
						}
					}
				}

				this.product = event.getDefaultProduct();
				this.buildOrder(event.getDefaultOrder());
				return;
			}

		}

	}

	/**
	 * Builds the order map.
	 *
	 * @param order
	 *            the order
	 */
	private void buildOrder(final String order) {
		for (EnumOrderType element : EnumOrderType.values()) {
			if (element.name().equals(order)) {
				this.order = element;
				return;
			}
		}
	}

}
