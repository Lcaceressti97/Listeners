/**
 * OrchestratorEJB.java
 * Orchestrator
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import javax.ejb.Asynchronous;
import javax.ejb.Stateless;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;
import hn.com.tigo.josm.common.broker.compiler.task.ExecutionContext;
import hn.com.tigo.josm.common.dto.OrderExecutionRequest;
import hn.com.tigo.josm.common.exceptions.BPMNExecutionException;
import hn.com.tigo.josm.common.exceptions.OrchestratorException;
import hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote;
import hn.com.tigo.josm.common.interfaces.OrderBootstrapperLocal;
import hn.com.tigo.josm.common.interfaces.OrderBootstrapperRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.jmx.event.PerformanceEvent;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.common.order.AdditionalParameters;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.common.order.OrderResponseDetail;
import hn.com.tigo.josm.common.order.Parameter;
import hn.com.tigo.josm.common.order.ParameterArray;
import hn.com.tigo.josm.common.order.ParameterType;
import hn.com.tigo.josm.common.util.EnumBpmnResponse;
import hn.com.tigo.josm.orchestrator.interfaces.OrchestratorInterceptorBinding;
import hn.com.tigo.josm.orchestrator.utils.OrchestratorConstants;

/**
 * OrderExecutor.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 
 * @since 8/12/2014 04:10:05 PM 2014
 */
@Stateless
public class OrderBootstrapper implements OrderBootstrapperLocal, OrderBootstrapperRemote {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(OrderBootstrapper.class);

	/** Attribute that determine the Constant MSG_END_ORCHESTRATOR. */
	private static final String MSG_END_ORCHESTRATOR = "End orchestrator service";

	/** The Constant OUTPUT_PARAMTER. */
	private static final String OUTPUT_PARAMTER = "OUTPUT_PARAMETER_";
	
	/** Attribute that determine monitoringManager. */	
	private MonitoringManagerRemote _monitoringManager;
	
	
	/**
	 * Method constructor that creates a instance OrchestratorEJB.
	 */
	public OrderBootstrapper(){
		try {
			final ServiceLocator locator = ServiceLocator.getInstance();
			_monitoringManager = locator.getService(InterfaceFactory.MONITORING_MANAGER_REMOTE);
		} catch (ServiceLocatorException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalArgumentException(e);
		}
	}
	
	/**
	 * Execute order.
	 *
	 * @param request the request
	 * @return the order execution response
	 * @throws OrchestratorException the orchestrator exception
	 */
	@OrchestratorInterceptorBinding
	@Override
	public OrderResponse executeOrder(final OrderExecutionRequest request) throws OrchestratorException{
		LOGGER.info("Init orchestrator service");
		
		final ComplexOrderRequest complexOrder = request.getMetaOrderRequest().getComplexOrderRequest();
		final Stack<Engine> successfulOrders = new Stack<Engine>();

		final String transactionId = request.getMetaOrderRequest().getTransactionID();
		final String externalTransactionId = complexOrder.getExternalTransacionId();
		final Integer channelId = complexOrder.getChannelId();
		final String comment = complexOrder.getComment();
		
		Engine engine;
		ExecutionContext ctx = null;
		OrderRequestDetail orderDetail;
		
		final OrderResponse  response  =  new OrderResponse();
		response.setTransactionID(transactionId);
		response.setCode(0);
		response.setMessage("Operation Successful");
		
		int execPosition = 0;
		final boolean allOrNothing = complexOrder.isAllOrNothing();
		
		final PerformanceEvent event = new PerformanceEvent();
		event.setComponent("bpmn.product");
		
		final List<ParameterType> outPutParameteres =  new ArrayList<ParameterType>();
		
			
		for(AbstractElement orderBlock : request.getOrderExecutionBlock()){

			orderDetail = complexOrder.getOrderRequestDetail().get(execPosition);
			
			for ( ParameterType parameterType : outPutParameteres){
				final Parameter parameter  = new Parameter();
				parameter.setKey(parameterType.getName());
				parameter.setValue(parameterType.getValue());
				orderDetail.getAdditionalParameters().getParameter().add(parameter);	
			}
			
			final long initTime = System.currentTimeMillis();
			event.setObjectName(createObjectName(orderDetail.getProductId(),orderDetail.getOrderType()));
		
			ctx = initContext(orderDetail, transactionId, externalTransactionId, channelId, comment);
			engine = new Engine(ctx, orderBlock);
			
			for (int quantity = 0; quantity < orderDetail.getQuantity(); quantity++) {
				
				final OrderResponseDetail result = engine.executeOrder();
				result.setProductId(String.valueOf(orderDetail.getProductId()));

				if (result.getResponseCode() != 0) {
					ctx.setAttribute(OrchestratorConstants.BPMN_RESPONSE_CODE, EnumBpmnResponse.FAILED.getCode());
					ctx.setAttribute(OrchestratorConstants.BPMN_RESPONSE_MESSAGE, EnumBpmnResponse.FAILED.getMessage());
					executeCompensation(engine);
					if (allOrNothing) {
						executeCompensation(successfulOrders);
						registerMonitoringEvent(ctx, event, initTime);
						throw new OrchestratorException(execPosition, result.getResponseCode(),
								result.getResponseDescription(), null);
					}
				} else {
					successfulOrders.push(engine);
				}

				LOGGER.info("buildOutputParameters");
				final ParameterArray bpmnParams = buildOutputParameters(ctx, orderDetail, outPutParameteres);

				result.setParameters(bpmnParams);
				response.getOrderResponseDetail().add(result);
				LOGGER.info("init registerMonitoringEvent");
				registerMonitoringEvent(ctx, event, initTime);
				LOGGER.info("end registerMonitoringEvent");

			}
			LOGGER.info("increment loop");
			
			execPosition++;
		}
		
		LOGGER.info(MSG_END_ORCHESTRATOR);
		
		
		return response;
	}
	
	/**
	 * Builds the output parameters.
	 *
	 * @param ctx the ctx
	 * @param orderDetail the order detail
	 * @param outPutParameteres the out put parameteres
	 * @return the parameter array
	 */
	private ParameterArray buildOutputParameters(final ExecutionContext ctx, final OrderRequestDetail orderDetail,
			final List<ParameterType> outPutParameteres) {
		
		final ParameterArray bpmnParams = new ParameterArray();
		bpmnParams.getParameter().add(
				createParameter(OrchestratorConstants.BPMN_RESPONSE_CODE,
						ctx.getAttribute(OrchestratorConstants.BPMN_RESPONSE_CODE).toString()));
		bpmnParams.getParameter().add(
				createParameter(OrchestratorConstants.BPMN_RESPONSE_MESSAGE,
						ctx.getAttribute(OrchestratorConstants.BPMN_RESPONSE_MESSAGE).toString()));

		for (Parameter po : orderDetail.getAdditionalParameters().getParameter()) {
			if (po.getKey().contains(OUTPUT_PARAMTER)) {
				final String outPutKey = po.getKey().replace(OUTPUT_PARAMTER, "");
				LOGGER.info("outPutKey: " + outPutKey);
				String outPutValue = "";
				
				if(ctx.getAttribute(outPutKey) != null ){
					if(ctx.getAttribute(outPutKey) instanceof  String){
						outPutValue = (String) ctx.getAttribute(outPutKey);
					}
				}
				outPutParameteres.add(createParameter(outPutKey, outPutValue));
				bpmnParams.getParameter().add(createParameter(outPutKey, outPutValue));
			}

		}
		return bpmnParams;
	}

	/**
	 * Execute compensation.
	 *
	 * @param successfulOrders the successful orders
	 * @throws OrchestratorException the orchestrator exception
	 */
	@Asynchronous
	private void executeCompensation(final Stack<Engine> successfulOrders) throws OrchestratorException {
		
		while(!successfulOrders.isEmpty()){
			final Engine engine = successfulOrders.pop();
			executeCompensation(engine);
		}
		
	}
	
	
	/**
	 * Execute compensation.
	 *
	 * @param engine the engine
	 * @throws OrchestratorException the orchestrator exception
	 */
	@Asynchronous
	private void executeCompensation(final Engine engine) throws OrchestratorException {
		LOGGER.info("Init execution compensation block");
		try {
			engine.executeCompensation();
		} catch (BPMNExecutionException e) {
			LOGGER.error("Execution compensation block is failed: " + e.getMessage());//MENSAJE
			throw new OrchestratorException(e.getErrorCode(), e.getMessage(), e);
		}
		LOGGER.info("End execute compensation");
		LOGGER.info(MSG_END_ORCHESTRATOR);
	}

	
	/**
	 * Inits the context.
	 *
	 * @param orderDetail the order detail
	 * @param transactionId the transaction id
	 * @param externalTransactionId the external transaction id
	 * @param channelId the channel id
	 * @param comment the comment
	 * @return the execution context
	 * @throws OrchestratorException the orchestrator exception
	 */
	private ExecutionContext initContext(final OrderRequestDetail orderDetail,
			final String transactionId, final String externalTransactionId,
			final Integer channelId, final String comment) throws OrchestratorException {
		
		final ExecutionContext ctx = new ExecutionContext();
		
		ctx.setAttribute(OrchestratorConstants.CHANNEL_ID, channelId);
		ctx.setAttribute(OrchestratorConstants.EXTERNAL_TRANSACTION_ID, externalTransactionId);
		ctx.setAttribute(OrchestratorConstants.TRANSACTION_ID, transactionId);
		ctx.setAttribute(OrchestratorConstants.P_SUBSCRIBER_ID, orderDetail.getSubscriberId());
		ctx.setAttribute(OrchestratorConstants.P_ORDER_TYPE, orderDetail.getOrderType());
		ctx.setAttribute(OrchestratorConstants.P_PRODUCT_ID, orderDetail.getProductId());
		ctx.setAttribute(OrchestratorConstants.P_QUANTITY, orderDetail.getQuantity());
		ctx.setAttribute(OrchestratorConstants.COMMENT, comment);
		ctx.setAttribute(OrchestratorConstants.BPMN_RESPONSE_CODE, EnumBpmnResponse.SUCCESSFUL.getCode());
		ctx.setAttribute(OrchestratorConstants.BPMN_RESPONSE_MESSAGE, EnumBpmnResponse.SUCCESSFUL.getMessage());
		ctx.setAttribute("LOGGER", LOGGER);
		
		final AdditionalParameters additionalParameters = orderDetail.getAdditionalParameters();
		for(Parameter parameter : additionalParameters.getParameter()){
			ctx.setAttribute(parameter.getKey(), parameter.getValue());
		}
	
		LOGGER.info("Init context for product" + orderDetail.getProductId() );
		return ctx;
	}
	
	/**
	 * Method responsible to create a parameter type object.
	 *
	 * @param name the name
	 * @param value the value
	 * @return the parameter type
	 */
	private ParameterType createParameter(final String name, final String value){
		final ParameterType param = new ParameterType();
		param.setName(name);
		param.setValue(value);
		return param;
	}
	
	/**
	 * Method responsible to register monitoring event.
	 *
	 * @param ctx the ctx
	 * @param event the event
	 * @param initTime the init time
	 */
	private void registerMonitoringEvent(final ExecutionContext ctx, final PerformanceEvent event, final long initTime) {
		boolean success = false;
		if("0".equals(ctx.getAttribute(OrchestratorConstants.BPMN_RESPONSE_CODE))){
			success = true;
		}
		event.setResult(success, System.currentTimeMillis() - initTime);
		_monitoringManager.receiveEvent(event);
	}
	
	/**
	 * Method responsible to creates the object name.
	 *
	 * @param productId the product id
	 * @param orderType the order type
	 * @return the string
	 */
	private String createObjectName(final long productId, final EnumOrderType orderType){
		final StringBuilder objectName = new StringBuilder();
		objectName.append("Product_");
		objectName.append(productId);
		objectName.append("_");
		objectName.append(orderType);
		
		return objectName.toString();
	}
	
}
