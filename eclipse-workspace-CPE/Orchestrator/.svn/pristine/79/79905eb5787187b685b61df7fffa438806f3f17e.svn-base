package hn.com.tigo.josm.orchestrator.test;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;
import hn.com.tigo.josm.common.broker.compiler.task.ExecutionBlock;
import hn.com.tigo.josm.common.broker.compiler.task.ExecutionContext;
import hn.com.tigo.josm.common.broker.compiler.task.ScriptTask;
import hn.com.tigo.josm.common.broker.compiler.task.TaskType;
import hn.com.tigo.josm.orchestrator.Engine;
import hn.com.tigo.josm.orchestrator.debugger.MonitoringDebugger;
import hn.com.tigo.josm.orchestrator.debugger.Previous;
import hn.com.tigo.josm.orchestrator.utils.OrchestratorConstants;

/**
 * EngineTest.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 
 * @since 13/02/2015 03:08:59 PM 2015
 */
public class EngineTest {

	/** This attribute contains an instance of log4j logger for  EngineTest.  */
	private static final transient Logger LOGGER = Logger.getLogger(EngineTest.class);
	
	/** The Constant TASK. */
	private static final String TASK = "task";
	
	/** The Constant BLOCK. */
	private static final String BLOCK = "block";
	
	/**
	 * Instantiates a new engine test.
	 */
	public EngineTest(){
		
	}
	
	/**
	 * Test.
	 */
	//@Test
	public void test() {
		LOGGER.info("Init Engine Test");
		
		final ExecutionBlock orderBlock = (ExecutionBlock) createElement(BLOCK, "MainBlock1");
		final ExecutionBlock block1 = (ExecutionBlock) createElement(BLOCK, "InternalBlock1");
		block1.getExecutionList().add(createElement(TASK, "task1"));
		block1.getExecutionList().add(createElement(TASK, "task2"));
		block1.getExecutionList().add(createElement(TASK, "task3"));
		
		orderBlock.getExecutionList().add(block1);
		orderBlock.getExecutionList().add((ExecutionBlock) createElement(BLOCK, "InternalBlock2"));

		
		final ExecutionContext ctx = new ExecutionContext();
		ctx.setAttribute(OrchestratorConstants.TRANSACTION_ID, "123");
		final Engine engine = new Engine(ctx, orderBlock);
		engine.executeOrder();
		
		LOGGER.info("End Engine test");
	}
	
	
	/**
	 * Test whith debug and engine.
	 */
	//@Test
	public void testWhithDebugAndEngine() {
		LOGGER.info("Init Engine Test");
		
		final MonitoringDebugger monitoringDebugger  = MonitoringDebugger.getInstance();
		monitoringDebugger.setDebug(Boolean.TRUE);
		
		final ExecutionBlock orderBlock = (ExecutionBlock) createElement(BLOCK, "MainBlock1");
		final ExecutionBlock block1 = (ExecutionBlock) createElement(BLOCK, "InternalBlock1");
		block1.getExecutionList().add(createElement(TASK, "task1"));
		block1.getExecutionList().add(createElement(TASK, "task2"));
		block1.getExecutionList().add(createElement(TASK, "task3"));
		
		orderBlock.getExecutionList().add(block1);
		orderBlock.getExecutionList().add((ExecutionBlock) createElement(BLOCK, "InternalBlock2"));

		
		final ExecutionContext ctx = new ExecutionContext();
		ctx.setAttribute(OrchestratorConstants.TRANSACTION_ID, "123");
		
		final Previous previous = new Previous();
		final Engine engine = new Engine(ctx, orderBlock);
		engine.getStateContext().setState(previous);
		engine.executeOrder();
		
		LOGGER.info("End Engine test");
	}
	

	
	
	/**
	 * Creates the element.
	 *
	 * @param type the type
	 * @param name the name
	 * @return the abstract element
	 */
	public AbstractElement createElement(final String type, final String name) {
		AbstractElement element = null;

		switch (type) {
		case BLOCK:
			element = new ExecutionBlock(TaskType.MAIN_BLOCK);
			element.setId(name);
			element.setName("MainBlock");
			break;
		case TASK:
			element = new ScriptTask("println('Task')");
			element.setId(name);
			element.setName(name);
			element.setType(TaskType.SCRIPT);
			break;
		default:

		}

		return element;
	}

}
