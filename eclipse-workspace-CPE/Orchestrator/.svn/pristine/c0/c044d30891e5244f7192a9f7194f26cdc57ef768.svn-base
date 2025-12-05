package hn.com.tigo.josm.orchestrator.test;

import javax.script.ScriptContext;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

import org.apache.log4j.Logger;
import org.junit.Test;

/**
 * ScriptManagerTest.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 
 * @since 20/01/2015 09:05:02 AM 2015
 */
public class ScriptManagerTest {

	/** Attribute that determine a Constant of TEST1. */
	private static final String TEST1 = "test1";
	
	/** Attribute that determine a Constant of TEST2. */
	private static final String TEST2 = "test2";
	
	/** Attribute that determine a Constant of TEST3. */
	private static final String TEST3 = "test3";
	
	/** This attribute contains an instance of log4j logger for  GlobalContext.  */
	private static final transient Logger LOGGER = Logger.getLogger(ScriptManagerTest.class);
	
	/**
	 * Instantiates a new script manager test.
	 */
	public ScriptManagerTest(){
		
	}

	/**
	 * Test.
	 */
	public void test() {
		final ScriptEngineManager scriptManager = new ScriptEngineManager();
		final ScriptEngine scriptEngine = scriptManager.getEngineByName("JavaScript");
		final ScriptContext context = scriptEngine.getContext();
		context.setAttribute(TEST1, "111111", ScriptContext.ENGINE_SCOPE);
		context.setAttribute(TEST2, "222222", ScriptContext.ENGINE_SCOPE);
		context.setAttribute(TEST3, "333333", ScriptContext.ENGINE_SCOPE);
		
		LOGGER.info("run scriptEngine");
		
		System.out.println(context.getAttribute(TEST1));
		System.out.println(context.getAttribute(TEST2));
		System.out.println(context.getAttribute(TEST3));
		
		System.out.println("stop scriptEngine");
	}
	
	@Test
	public void testExpression() throws ScriptException {
		ScriptEngineManager manager = new ScriptEngineManager();
	    ScriptEngine scriptEngine = manager.getEngineByName("js");  
	    final ScriptContext context = scriptEngine.getContext();
		context.setAttribute(TEST1, "5.0", ScriptContext.ENGINE_SCOPE);
		final String variable = "(3.0+".concat(TEST1)+")";
		System.out.println("variable : " + variable);
	    Object result = scriptEngine.eval(variable);
	    System.out.println("result : " + result.toString());
	}

}
