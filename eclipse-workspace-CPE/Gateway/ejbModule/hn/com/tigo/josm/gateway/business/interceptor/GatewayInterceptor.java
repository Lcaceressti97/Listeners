/**
 * GatewayInterceptor.java
 * Gateway
 * Copyright (C) Tigo Honduras
 */
package hn.com.tigo.josm.gateway.business.interceptor;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.ejb.EJB;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

import org.apache.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.cache.CacheData;
import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.GatewayException;
import hn.com.tigo.josm.common.exceptions.enumerators.EnumValidateResponse;
import hn.com.tigo.josm.common.interfaces.CrudServiceAsyncLocal;
import hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.jmx.event.PerformanceEvent;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.common.order.OrderResponseDetail;
import hn.com.tigo.josm.common.order.Parameter;
import hn.com.tigo.josm.common.order.ParameterType;
import hn.com.tigo.josm.gateway.business.Gateway;
import hn.com.tigo.josm.gateway.services.gateway.KannelAdapterManager;
import hn.com.tigo.josm.gateway.services.gateway.cache.MessageCache;
import hn.com.tigo.josm.jdbc.entities.GatewayLog;
import hn.com.tigo.josm.jdbc.entities.GatewayLogDetail;
import hn.com.tigo.josm.jdbc.entities.GatewayParamLog;
import hn.com.tigo.josm.jdbc.entities.MessageBundle;
import hn.com.tigo.josm.persistence.core.ServiceSession;

/**
 * GatewayInterceptor.
 * 
 * Class that inherits the functions of the Interceptor annotation and is used
 * for monitoring transactions through the Gateway.
 * 
 * @author Jose David Martinez Rico
 * @version 1.0
 * @see {@link Interceptor}
 * @since 27/10/2014 05:34:19 PM
 */
@GatewayInterceptorBinding
@Interceptor
public class GatewayInterceptor {

	/**
	 * This attribute will store an instance of log4j for GatewayInterceptor
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(GatewayInterceptor.class);

	/** Attribute that determine the _order response field. */
	private OrderResponse _orderResponse;

	/** Attribute that determine ifactory. */
	private final InterfaceFactory ifactory;
	
	/** The service session. */
	@EJB
	private ServiceSession serviceSession;
	
	/** The _message cache. */
	@EJB
	private MessageCache _messageCache;
	
	private MonitoringManagerRemote _monitoringManager;


	/**
	 * Default constructor.
	 */
	public GatewayInterceptor() {
		ifactory = new InterfaceFactory();
		try {
			final ServiceLocator locator = ServiceLocator.getInstance();
			_monitoringManager = locator.getService(InterfaceFactory.MONITORING_MANAGER_REMOTE);
		} catch (ServiceLocatorException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Business method that is it intercepted and used for to manage the state
	 * of Gateway transactions.
	 * 
	 * @param ctx
	 *            the ctx
	 * @return Returns the value from the intercepted method	 * 
	 * @throws Exception
	 *             the exception Generic exception
	 */
	@AroundInvoke
	public Object executeOrder(final InvocationContext ctx) throws Exception    {

		final Date requestDate = new Date();
		final long timeInit = System.currentTimeMillis();
		final MetaOrderRequest orderRequest = (MetaOrderRequest) ctx.getParameters()[0];

		final List<OrderRequestDetail> ordeList = orderRequest.getComplexOrderRequest().getOrderRequestDetail();
		final String productId = String.valueOf(ordeList.get(0).getProductId());
		final String orderType = ordeList.get(0).getOrderType().value();
		final String subscriberId = ordeList.get(0).getSubscriberId();
				
		final String initialResponse = String.format(EnumValidateResponse.GATEWAY_FAILED_EXECUTION.getMessage(), productId,orderType,subscriberId);
		boolean result = false;
		Date responseDate = null;

		try {
			final String transactionID = UUID.randomUUID().toString();
			orderRequest.setTransactionID(transactionID);
			
			setRequestLogHeader(orderRequest,requestDate,initialResponse);
			_orderResponse = (OrderResponse) ctx.proceed();
			
			LOGGER.info("RESPONSE_MESSAGE ::::::: " + _orderResponse.getMessage());
			
			responseDate = new Date();
			setRequestLog(orderRequest, requestDate, _orderResponse.getCode(), _orderResponse.getMessage(), responseDate);
			
			if(_orderResponse.getCode() != 0){
				final String userMessage = getUserResponse(orderRequest, 0, _orderResponse.getCode(), _orderResponse.getMessage(), false);
				_orderResponse.setMessage(userMessage);
			} else {
				result = true;
			}
			
		} catch (GatewayException e) {
			LOGGER.error(e.getMessage(),e);
			_orderResponse = null;
			responseDate = new Date();
			setRequestLog(orderRequest, requestDate, e.getErrorCode(), e.getMessage(), responseDate);
			final String userMessage = getUserResponse(orderRequest, e.getIndex(), e.getErrorCode(), e.getMessage(), true);
			LOGGER.warn("Exception message size: " + userMessage.length());
			e.setMessage(userMessage);
			throw e;
		} catch (javax.ejb.EJBTransactionRolledbackException e) {
			LOGGER.error(e.getMessage(),e);
			responseDate = new Date();
			setRequestLog(orderRequest, requestDate, EnumValidateResponse.TRANSACTION_ROLLBACK_EXCEPTION.getCode(), EnumValidateResponse.TRANSACTION_ROLLBACK_EXCEPTION.getMessage(), responseDate);
			throw new GatewayException(EnumValidateResponse.TRANSACTION_ROLLBACK_EXCEPTION.getCode(), EnumValidateResponse.TRANSACTION_ROLLBACK_EXCEPTION.getMessage());
		} catch(Exception e){
			LOGGER.error(e.getMessage(),e);
			final int errorCode = EnumValidateResponse.UNHANDLED_EXCEPTION.getCode();
			final String message = getUserResponse(orderRequest, 0, errorCode, e.getMessage(), false);
			responseDate = new Date();
			setRequestLog(orderRequest, requestDate, errorCode, message, responseDate);
			throw new GatewayException(errorCode, message);
    	}finally{
    		final PerformanceEvent event = new PerformanceEvent();
        	event.setComponent("gateway");
        	event.setObjectName(Gateway.class.getSimpleName());
        	if(responseDate == null){
        		responseDate = new Date();
        	}
    		event.setResult(result, responseDate.getTime() - timeInit);
    		if(_monitoringManager != null){
        		_monitoringManager.receiveEvent(event);
    			LOGGER.info("Monitoring Success.");
    		}
    	}

		
		return _orderResponse;
	}
	
	/**
	 * Sets the request log header.
	 *
	 * @param gatewayRequest the gateway request
	 * @param requestDate the request date
	 */
	private void setRequestLogHeader(final MetaOrderRequest gatewayRequest, final Date requestDate,final String initialResponse) {

		final CrudServiceAsyncLocal serviceLog = ifactory.getCrudServiceAsyncLocal();
		LOGGER.info("Initialize setRequestLog");
		final GatewayLog gatewayLog = buildGatewayLog(gatewayRequest, requestDate, EnumValidateResponse.GATEWAY_FAILED_EXECUTION.getCode(), initialResponse ,false, null);
		serviceLog.createAsyncHeader(gatewayLog);
		LOGGER.info("End setRequestLog");

	}

	/**
	 * Method that allow store the requests on the database from a
	 * {@link MetaOrderRequest} object.
	 * 
	 * @param gatewayRequest
	 *            the gateway request
	 * @param requestDate
	 *            the request date
	 * @param responseCode
	 *            the response code
	 * @param responseMessage
	 *            the response message
	 */
	private void setRequestLog(final MetaOrderRequest gatewayRequest, final Date requestDate, final int responseCode, final String responseMessage, final Date responseDate) {

		if(responseCode > 0 ){
			LOGGER.error("TransactionId: ".concat(gatewayRequest.getTransactionID()).concat("  ErrorCode: ").concat(String.valueOf(responseCode)).concat("  Message: ").concat(responseMessage));
		}
		final CrudServiceAsyncLocal serviceLog = ifactory.getCrudServiceAsyncLocal();
		LOGGER.info("Initialize setRequestLog");
		final GatewayLog gatewayLog = buildGatewayLog(gatewayRequest, requestDate, responseCode, responseMessage,true, responseDate);
		
		serviceLog.createAsync(gatewayLog);
		LOGGER.info("End setRequestLog");

	}

	/**
	 * Builds the gateway log.
	 *
	 * @param gatewayRequest the gateway request
	 * @param requestDate the request date
	 * @param responseCode the response code
	 * @param responseMessage the response message
	 * @param buildResponse the build response
	 * @return the gateway log
	 */
	private GatewayLog buildGatewayLog(final MetaOrderRequest gatewayRequest, final Date requestDate,
			final int responseCode, final String responseMessage,final Boolean buildResponse, final Date responseDate) {
		final GatewayLog gatewayLog = new GatewayLog();

		gatewayLog.setRequestIp(gatewayRequest.getIpAddress());
		gatewayLog.setRequestUser(gatewayRequest.getUserPrincipal());

		final ComplexOrderRequest complexProductRequestOrder = gatewayRequest.getComplexOrderRequest();
		final String logDate = new SimpleDateFormat("yyyyMMdd").format(new Date());

		gatewayLog.setChannel(complexProductRequestOrder.getChannelId());
		gatewayLog.setExtTransactionId(complexProductRequestOrder.getExternalTransacionId());
		gatewayLog.setComments(complexProductRequestOrder.getComment());

		gatewayLog.setLogDate(Long.parseLong(logDate));

		final List<GatewayLogDetail> gatewayLogDetails = new ArrayList<GatewayLogDetail>();
		GatewayLogDetail detail = null;
		
		final Map<String, OrderResponseDetail> responseMap = createResponseDetailMap();
		int position = 0;

		for (final OrderRequestDetail productRequestOrder : complexProductRequestOrder.getOrderRequestDetail()) {
			detail = new GatewayLogDetail();
			detail.setGatewayLog(gatewayLog);
			detail.setProductId(productRequestOrder.getProductId());
			detail.setOrderType(productRequestOrder.getOrderType().value());
			detail.setQuantity(productRequestOrder.getQuantity());
			detail.setSubscriberId(productRequestOrder.getSubscriberId());
			detail.setLogDate(Long.valueOf(logDate));
			
			if(buildResponse){
				getDetailResponse(detail, productRequestOrder.getProductId(), responseMap,position);
				List<GatewayParamLog> listGatewayParamLog = storeAdditionalParameters(productRequestOrder, responseMap, detail, responseCode,position);
				final Gson gson = new GsonBuilder().create();
				final String responseGatewayParamLog = gson.toJson(listGatewayParamLog);
				detail.setAdditionalInfo(responseGatewayParamLog);
				position++;
			}
			gatewayLogDetails.add(detail);
		}

		gatewayLog.setGatewayLogDetails(gatewayLogDetails);

		gatewayLog.setRequestDateTime(requestDate);
		gatewayLog.setResponseCode(String.valueOf(responseCode));
		gatewayLog.setResponseMessage(responseMessage);
		gatewayLog.setResponseDateTime(responseDate);
		gatewayLog.setTransactionId(gatewayRequest.getTransactionID());
		return gatewayLog;
	}
	
	
	

	/**
	 * Gets the detail response.
	 *
	 * @param detail            the detail
	 * @param productId the product id
	 * @param responseMap the response map
	 * @param position the position
	 * @return the detail response
	 */
	private void getDetailResponse(GatewayLogDetail detail, final long productId, final Map<String, OrderResponseDetail> responseMap,final int position) {
		if (_orderResponse != null) {
			final String keyOderResponse =  String.valueOf(productId).concat(String.valueOf(position));
			final OrderResponseDetail result = responseMap.get(keyOderResponse);
			if (result != null) {
				detail.setDetailResponseCode(result.getResponseCode());
				detail.setDetailResponseDesc(result.getResponseDescription());
			}
		}
	}

	
	/**
	 * Gets the user response.
	 *
	 * @param orderRequest            the order request
	 * @param index            the index
	 * @param errorCode            the error code
	 * @param technicalMessage            the technical message
	 * @return the user response
	 * @throws GatewayException the gateway exception
	 */
	public String getUserResponse(final MetaOrderRequest orderRequest, final int index, final int errorCode,
			final String technicalMessage, final boolean sendMessage) throws GatewayException {

		final ComplexOrderRequest complexOrder = orderRequest.getComplexOrderRequest();
		String message = "";
		
		if(!complexOrder.getOrderRequestDetail().isEmpty()){
			final OrderRequestDetail detail = complexOrder.getOrderRequestDetail().get(index);
			final CacheData<MessageBundle> messageBundleCache = _messageCache.getCacheMessage(detail.getProductId(), errorCode); 
			final MessageBundle messageBundle = messageBundleCache.getData();

			if (messageBundle == null) {
				return technicalMessage;
			}

			message = messageBundle.getMessageText();

			message = message.replaceAll("#channelId", String.valueOf(complexOrder.getChannelId()));
			message = message.replaceAll("#subscriberId", detail.getSubscriberId());
			message = message.replaceAll("#productId", String.valueOf(detail.getProductId()));
			message = message.replaceAll("#quantity", String.valueOf(detail.getQuantity()));
			message = message.replaceAll("#orderType", detail.getOrderType().toString());
			
			if(sendMessage){
				sendMessage(messageBundle.getFromMessage(), detail.getSubscriberId(), message);
			}
			
			
		}

		return message;
	}
	
	/**
	 * Execute and populate request gateway parameter list with the values from
	 * attributes in the xml request and search the equivalent value for
	 * productId platform..
	 * 
	 * @param from the from
	 * @param tot he to
	 * @param message the message
	 * @return the response
	 */
	public void sendMessage(final String from,  String to, final String message) {

		KannelAdapterManager kannelTask = new KannelAdapterManager();

		if (to.length() == KannelAdapterManager.NUMBER_LENGHT) {
			to = KannelAdapterManager.PREFIX_NUMBER + to;
		}
		final TaskRequestType taskRequestType = kannelTask.buildTaskRequestType(from,to,message);
		LOGGER.info("Init  sendSms");
		try {
			final Task kannelAdapterTask = ifactory.getKannelAdapter();
			kannelAdapterTask.executeTask(taskRequestType);
		} catch (AdapterException ex) {
			LOGGER.error(ex.getMessage().toString(), ex);
		}
		LOGGER.info("End  sendSms");

	}
	
	/**
	 * Store additional parameters.
	 *
	 * @param productRequestOrder the product request order
	 * @param responseMap the response map
	 * @param detailLog the detail log
	 * @param responseCode the response code
	 * @param position the position
	 * @return the list
	 */
	private List<GatewayParamLog> storeAdditionalParameters(final OrderRequestDetail productRequestOrder,
			final Map<String, OrderResponseDetail> responseMap, final GatewayLogDetail detailLog, final int responseCode, final int position) {
		
		List<GatewayParamLog> listParamLog = new ArrayList<GatewayParamLog>();
		
		if(productRequestOrder.getAdditionalParameters() != null){
			for(Parameter param : productRequestOrder.getAdditionalParameters().getParameter()){
				final GatewayParamLog paramLog = createGatewayParamLog(param.getKey(), param.getValue(), "IN", detailLog);
				listParamLog.add(paramLog);
			}
		}
		
		LOGGER.info("ResponseCode: " + String.valueOf(responseCode));
		if(responseCode == 0){
			final String keyResponseOrder =  String.valueOf(productRequestOrder.getProductId()).concat(String.valueOf(position));
			if(responseMap != null && responseMap.containsKey(keyResponseOrder)){
				LOGGER.info("ResponseMap is not null: " + keyResponseOrder);
				List<ParameterType> parameList = responseMap.get(keyResponseOrder).getParameters().getParameter();
				if(parameList != null){
					LOGGER.info("ParameList is not null: " + keyResponseOrder);
					for(ParameterType param : parameList){
						LOGGER.info(param.getName() + " " + param.getValue());
						final GatewayParamLog paramLog = createGatewayParamLog(param.getName(), param.getValue(), "OUT", detailLog);
						listParamLog.add(paramLog);
					}
				}
			}
		}
		
		return listParamLog;
	}
	
	/**
	 * Method responsible to creates the Gateway ParamLog entity with the parameters received.
	 *
	 * @param name the additional parameter name
	 * @param value the additional parameter value
	 * @param type the additional parameter type
	 * @param detailLog the entity GatewayLogDetail parent
	 * @return the GatewayParamLog entity created
	 */
	private GatewayParamLog createGatewayParamLog(final String name,final String value, 
			final String type, final GatewayLogDetail detailLog) {
		final GatewayParamLog paramLog = new GatewayParamLog();
		paramLog.setParameterName(name);
		paramLog.setParameterValue(value);
		paramLog.setParameterType(type);
		paramLog.setLogDate(detailLog.getLogDate());
		return paramLog;
	}
	
	/**
	 * Method responsible to create the response detailed map that allow an easy searching.
	 *
	 * @return the map instanciated
	 */
	private Map<String, OrderResponseDetail> createResponseDetailMap(){
		final Map<String, OrderResponseDetail> responseDetailMap = new HashMap<String, OrderResponseDetail>();
		if(_orderResponse != null){
			int position = 0;
			LOGGER.info("Init createResponseDetailMap");
			for(OrderResponseDetail response : _orderResponse.getOrderResponseDetail()){
				final String keyResponseOrder = response.getProductId().concat(String.valueOf(position));
				responseDetailMap.put(keyResponseOrder, response);
				LOGGER.info("Put  keyResponseOrder: " + keyResponseOrder);
				position++;
			}
			LOGGER.info("End createResponseDetailMap");
		}
		return responseDetailMap;
	}

	public void setMessageCache(MessageCache _messageCache) {
		this._messageCache = _messageCache;
	}
	
	
	
}
