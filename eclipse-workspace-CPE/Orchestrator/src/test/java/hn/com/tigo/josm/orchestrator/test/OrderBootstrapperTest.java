package hn.com.tigo.josm.orchestrator.test;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import hn.com.tigo.josm.common.broker.compiler.data.DataParameter;
import hn.com.tigo.josm.common.broker.compiler.data.ExpressionType;
import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;
import hn.com.tigo.josm.common.broker.compiler.task.ExecutionBlock;
import hn.com.tigo.josm.common.broker.compiler.task.ScriptTask;
import hn.com.tigo.josm.common.broker.compiler.task.ServiceTask;
import hn.com.tigo.josm.common.broker.compiler.task.TaskType;
import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.dto.OrderExecutionRequest;
import hn.com.tigo.josm.common.exceptions.OrchestratorException;
import hn.com.tigo.josm.common.interfaces.OrderBootstrapperLocal;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.order.AdditionalParameters;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.common.order.Parameter;
import hn.com.tigo.josm.common.util.TestDatabasePropertiesFactory;
import hn.com.tigo.josm.orchestrator.debugger.MonitoringDebugger;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javax.ejb.embeddable.EJBContainer;
import javax.naming.Context;
import javax.naming.NamingException;

import org.apache.log4j.Logger;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * OrderBootstrapperTest.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 25/05/2015 05:02:13 PM 2015
 */
public class OrderBootstrapperTest {

	/** Attribute that determine a Constant of PRODUCT_ID. */
	private static final int PRODUCT_ID = 6;

	/** Attribute that determine the Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(OrderBootstrapperTest.class);

	/** The Constant SERVICE_TASK. */
	private static final String SERVICE_TASK = "serviceTask";

	/** The Constant TASK. */
	private static final String TASK = "task";

	/** The Constant BAD_TASK. */
	private static final String BAD_TASK = "badTask";

	/** The Constant BLOCK. */
	private static final String BLOCK = "block";

	/** Attribute that determine a Constant of MONITORING_MANAGER_JNDI_URL. */
	private static final String MONITORING_MANAGER_JNDI_URL = 
			"java:global/MonitoringManager-1.0.0/MonitoringManagerExternal!hn.com.tigo.josm.common.interfaces.MonitoringManagerRemote";

	/** The Constant KANNEL_TASK. */
	private static final String KANNEL_TASK = "java:global/KannelAdapter-1.0.0/KannelSendSMSMockTask!hn.com.tigo.josm.common.adapter.task.Task";

	/** Attribute that determine _ejbContainer. */
	private static EJBContainer _ejbContainer;

	/** Attribute that determine _orderBootstrapper. */
	private static OrderBootstrapperLocal _orderBootstrapper;
	
	/** The Constant ERROR_CODE_414. */
	private static final int ERROR_CODE_414 = 414;

	/** The Constant SUCCESS_CODE. */
	private static final int SUCCESS_CODE = 0;
	
	/** The Constant INIT_BOOTS. */
	private static final String INIT_BOOTS = "Init Bootstrapper test";
	
	/** The Constant ERROR_BOOTS. */
	private static final String ERROR_BOOTS = "Error in Bootstrapper test ::: ";
	

	/**
	 * Instantiates a new order bootstrapper test.
	 */
	public OrderBootstrapperTest() {

	}

	/**
	 * Start the container.
	 * 
	 * @throws NamingException
	 *             the naming exception
	 */
	@BeforeClass
	public static void startTheContainer() throws NamingException {

		InterfaceFactory.MONITORING_MANAGER_REMOTE = MONITORING_MANAGER_JNDI_URL;

		final Properties prop = TestDatabasePropertiesFactory.newDatabaseProperties();
		_ejbContainer = EJBContainer.createEJBContainer(prop);

		final Context context = _ejbContainer.getContext();

		_orderBootstrapper = (OrderBootstrapperLocal) context
				.lookup("java:global/Orchestrator/OrderBootstrapper!hn.com.tigo.josm.common.interfaces.OrderBootstrapperLocal");
	}

	/**
	 * Test.
	 */
	@Test
	public void executeOrderTest() {
		LOGGER.info(INIT_BOOTS);
		OrderResponse response = null;
		final AbstractElement abstractElement = createMainBlock(TASK, TASK, TASK,Boolean.FALSE);
		final OrderExecutionRequest request = createOrderRequest(abstractElement, Boolean.TRUE);
		try {
			response = _orderBootstrapper.executeOrder(request);
		} catch (OrchestratorException e) {
			LOGGER.info(ERROR_BOOTS + e.getMessage());
			fail();
		}
		assertTrue(response.getCode() == SUCCESS_CODE);
	}

	/**
	 * Execute order test service task.
	 */
	@Test
	public void executeOrderTestServiceTask() {
		final AbstractElement abstractElement = createMainBlock(TASK, SERVICE_TASK, SERVICE_TASK,Boolean.FALSE);
		final OrderExecutionRequest request = createOrderRequest(abstractElement, Boolean.TRUE);
		try {
			_orderBootstrapper.executeOrder(request);
		} catch (OrchestratorException e) {
			LOGGER.info(ERROR_BOOTS + e.getMessage());
			//assertTrue(e.getErrorCode() == ERROR_CODE_414);
		}

	}
	
	/**
	 * Execute order test service task with fail over policy.
	 */
	@Test
	public void executeOrderTestServiceTaskWithFailOverPolicy() {
		LOGGER.info(INIT_BOOTS);
		final AbstractElement abstractElement = createMainBlock(TASK, SERVICE_TASK, SERVICE_TASK,Boolean.TRUE);
		final OrderExecutionRequest request = createOrderRequest(abstractElement, Boolean.TRUE);
		try {
			_orderBootstrapper.executeOrder(request);
		} catch (OrchestratorException e) {
			LOGGER.info(ERROR_BOOTS + e.getMessage());
			assertTrue(e.getErrorCode() == ERROR_CODE_414);
		}

	}

	/**
	 * Execute order test bad script.
	 */
	@Test
	public void executeOrderTestBadScriptAllOrNothingTrueCompensation() {
		LOGGER.info(INIT_BOOTS);
		final AbstractElement abstractElement = createMainBlock(TASK, BAD_TASK, TASK,Boolean.FALSE);
		final OrderExecutionRequest request = createOrderRequest(abstractElement, Boolean.TRUE);
		try {
			_orderBootstrapper.executeOrder(request);
		} catch (OrchestratorException e) {
			LOGGER.info(ERROR_BOOTS + e.getMessage());
			//assertTrue(e.getErrorCode() == ERROR_CODE_414);
		}
	}

	/**
	 * Execute order test bad script all or nothing false compensation.
	 */
	@Test
	public void executeOrderTestBadScriptAllOrNothingFalseCompensation() {
		LOGGER.info(INIT_BOOTS);
		OrderResponse response = null;
		final AbstractElement abstractElement = createMainBlock(TASK, BAD_TASK, TASK,Boolean.FALSE);
		final OrderExecutionRequest request = createOrderRequest(abstractElement, Boolean.FALSE);
		try {
			response = _orderBootstrapper.executeOrder(request);
		} catch (OrchestratorException e) {
			LOGGER.info(ERROR_BOOTS+ e.getMessage());
			fail();
		}
		assertTrue(response.getCode() == SUCCESS_CODE);
	}

	/**
	 * Execute order test with monitoring debugging.
	 */
	@Test
	public void executeOrderTestWithMonitoringDebugging() {
		LOGGER.info(INIT_BOOTS);
		OrderResponse response = null;
		final AbstractElement abstractElement = createMainBlock(TASK, TASK, TASK,Boolean.FALSE);

		final MonitoringDebugger monitoringDebugger = MonitoringDebugger.getInstance();
		monitoringDebugger.setDebug(Boolean.TRUE);

		final OrderExecutionRequest request = createOrderRequest(abstractElement, Boolean.TRUE);
		try {
			response = _orderBootstrapper.executeOrder(request);
		} catch (OrchestratorException e) {
			LOGGER.info(ERROR_BOOTS + e.getMessage());
			fail();
		}
		assertTrue(response.getCode() == SUCCESS_CODE);
	}

	/**
	 * Execute public engine methods.
	 */
	@Test
	public void executePublicEngineMethods() {

//		final Engine engine = new Engine();
//		engine.getExecutionContext();
//		engine.getStateContext();
//		engine.getStack();
//		engine.getElement();
//		try {
//			engine.clone();
//		} catch (CloneNotSupportedException e) {
//			LOGGER.info(ERROR_BOOTS + e.getMessage());
//
//		}
//
//		final ScriptTask scriptTask = new ScriptTask("");
//		engine.setElement(scriptTask);
//
//		final StateContext stateContext = new StateContext();
//		engine.setStateContext(stateContext);

	}

	/**
	 * Creates the order request.
	 * 
	 * @param abstractElement
	 *            the abstract element
	 * @param allOrNothing
	 *            the allor nothing
	 * @return the order execution request
	 */
	private OrderExecutionRequest createOrderRequest(final AbstractElement abstractElement, final Boolean allOrNothing) {
		final OrderExecutionRequest request = new OrderExecutionRequest();
		final MetaOrderRequest metaRequest = new MetaOrderRequest();
		metaRequest.setIpAddress("0.0.0.0");
		metaRequest.setTransactionID("123");
		metaRequest.setUserPrincipal("User test");
		final ComplexOrderRequest complexRequest = new ComplexOrderRequest();
		complexRequest.setAllOrNothing(allOrNothing);
		complexRequest.setChannelId(1);
		complexRequest.setComment("JUnit test");
		complexRequest.setExternalTransacionId("External123");

		final OrderRequestDetail orderDetail = new OrderRequestDetail();
		orderDetail.setSubscriberId("98816312");
		orderDetail.setProductId(PRODUCT_ID);
		orderDetail.setQuantity(1);
		orderDetail.setOrderType(EnumOrderType.PURCHASE);

		final AdditionalParameters parameters = new AdditionalParameters();
		parameters.getParameter().add(createParameter("DESTINATARY", "98419147"));
		parameters.getParameter().add(createParameter("AMOUNT", "10.0"));

		orderDetail.setAdditionalParameters(parameters);
		complexRequest.getOrderRequestDetail().add(orderDetail);

		metaRequest.setComplexOrderRequest(complexRequest);
		request.setMetaOrderRequest(metaRequest);
		final List<AbstractElement> mainBlock = new ArrayList<AbstractElement>();
		mainBlock.add(abstractElement);
		request.setOrderExecutionBlock(mainBlock);
		return request;

	}

	/**
	 * Creates the parameter.
	 * 
	 * @param key
	 *            the key
	 * @param value
	 *            the value
	 * @return the parameter
	 */
	private Parameter createParameter(final String key, final String value) {
		final Parameter param = new Parameter();
		param.setKey(key);
		param.setValue(value);
		return param;
	}

	/**
	 * Creates the main block.
	 *
	 * @param task1            the task1
	 * @param task2            the task2
	 * @param task3            the task3
	 * @param containsInputData the contains input data
	 * @return the abstract element
	 */
	private AbstractElement createMainBlock(final String task1, final String task2, final String task3,final Boolean containsInputData) {
		final ExecutionBlock mainBlock = (ExecutionBlock) createElement(BLOCK, "MainBlock1",containsInputData);
		final ExecutionBlock block1 = (ExecutionBlock) createElement(BLOCK, "InternalBlock1",containsInputData);
		block1.getExecutionList().add(createElement(task1, "task1",containsInputData));
		block1.getExecutionList().add(createElement(task2, "task2",containsInputData));
		block1.getExecutionList().add(createElement(task3, "task3",containsInputData));

		mainBlock.getExecutionList().add(block1);
		mainBlock.getExecutionList().add((ExecutionBlock) createElement(BLOCK, "InternalBlock2",containsInputData));

		return mainBlock;
	}

	/**
	 * Creates the element.
	 *
	 * @param type            the type
	 * @param name            the name
	 * @param containsInputData the contains input data
	 * @return the abstract element
	 */
	private AbstractElement createElement(final String type, final String name,final Boolean containsInputData) {
		AbstractElement element = null;

		final ExecutionBlock mainBlock = new ExecutionBlock(TaskType.MAIN_BLOCK);
		mainBlock.setId("MainBlock1Comp");
		mainBlock.setName("MainBlock1Comp");

		final ExecutionBlock block1 = new ExecutionBlock(TaskType.MAIN_BLOCK);
		block1.setId("InternalBlock1Comp");
		block1.setName("InternalBlock1Comp");

		final AbstractElement task = new ScriptTask("println('Task')");
		task.setId("ScriptComp");
		task.setName("ScriptComp");
		task.setType(TaskType.SCRIPT);

		block1.getExecutionList().add(task);

		mainBlock.getExecutionList().add(block1);

		switch (type) {
		case BLOCK:
			element = new ExecutionBlock(TaskType.MAIN_BLOCK);
			element.setId(name);
			element.setName("MainBlock");
			element.setCompensationBlock(mainBlock);
			break;
		case TASK:
			element = new ScriptTask("println('Task')");
			element.setId(name);
			element.setName(name);
			element.setType(TaskType.SCRIPT);
			element.setCompensationBlock(mainBlock);
			break;
		case BAD_TASK:
			element = new ScriptTask("printlnNotFunction('Task')");
			element.setId(name);
			element.setName(name);
			element.setType(TaskType.SCRIPT);
			element.setCompensationBlock(mainBlock);
			break;
		case SERVICE_TASK:
			final ServiceTask elementService = new ServiceTask(KANNEL_TASK);
			if(containsInputData){
				final DataParameter dataParameterFail = new DataParameter(ExpressionType.STRING_EXPRESSION, "task2__retryPolicyNumber");
				final DataParameter dataParameterRetryNum = new DataParameter(ExpressionType.STRING_EXPRESSION, "1");
				final DataParameter dataParameterRetryDelay = new DataParameter(ExpressionType.STRING_EXPRESSION, "1");

				elementService.getInputData().put("task2__failOverPolicy", dataParameterFail);
				elementService.getInputData().put("task2__retryPolicyNumber", dataParameterRetryNum);
				elementService.getInputData().put("task2__retryPolicyDelay", dataParameterRetryDelay);
			}
			
			element = elementService;
			element.setId(name);
			element.setName(name);
			element.setType(TaskType.SCRIPT);
			element.setCompensationBlock(mainBlock);
			break;
		default:

		}

		return element;
	}

}
