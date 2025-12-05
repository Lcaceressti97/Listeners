/**
 * MonitoringDebugger.java
 * BPMDebugger
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.debugger;

import hn.com.tigo.josm.common.broker.compiler.task.ExecutionContext;
import hn.com.tigo.josm.orchestrator.Engine;
import hn.com.tigo.josm.orchestrator.dto.EnumStateDebug;

import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

import javax.management.InstanceAlreadyExistsException;
import javax.management.InstanceNotFoundException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;
import javax.script.ScriptContext;

import org.apache.log4j.Logger;

/**
 * MonitoringDebugger.
 * 
 * Class that to monitoring of the debugger.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 4/03/2015 05:53:38 PM
 */
public final class MonitoringDebugger implements MonitoringDebuggerMXBean {

	/**
	 * This attribute will store an instance of log4j for MonitoringDebugger
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(MonitoringDebugger.class);

	/** Attribute that determine the MonitoringDebugger. */
	private static MonitoringDebugger monitoringDebugger;

	/** Attribute that determine platformMBeanServer. */
	private MBeanServer _platformMBeanServer;

	/** Contains the objectName for jmx. */
	private ObjectName _objectName;

	/** Attribute that determine the state of the debug. */
	private AtomicBoolean debug;

	/** Attribute that determine the current thread in the debugger. */
	private String currentThreadHashCode;

	/** Attribute that determine the execution context of current process. */
	private List<String> executionContext;

	/**
	 * Attribute that determine the BreakPoints list, contains the name of the
	 * elements reference.
	 */
	private final List<String> breakPointList;

	/** Attribute that determine the current BreakPoin. */
	private String currentBreakPoint;

	/** Attribute that determine the current debugger state. */
	private String currentDebuggerState;

	/** Attribute that determine the process name. */
	private String processName;

	/** Attribute that determine the current process. */
	private Engine debuggingThread;

	/** Attribute that determine the engines map. */
	private Map<Integer, Engine> engineMap;
	
	/** Attribute that determine thw execution context stack. */
	private Stack<Map<String, Object>> executionContextStack;
	
	/**
	 * Instantiates a new monitoring debugger.
	 */
	private MonitoringDebugger() {
		debug = new AtomicBoolean(false);
		currentThreadHashCode = EnumStateDebug.UNSPECIFIED.value();
		executionContext = new ArrayList<String>();
		breakPointList = new ArrayList<String>();
		currentBreakPoint = EnumStateDebug.UNSPECIFIED.value();
		currentDebuggerState = EnumStateDebug.UNSPECIFIED.value();
		processName = EnumStateDebug.UNSPECIFIED.value();
		engineMap = new ConcurrentHashMap<Integer, Engine>();
		executionContextStack = new Stack<Map<String,Object>>();
	}
	
	/**
	 * Gets the single instance of MonitoringDebugger.
	 *
	 * @return single instance of MonitoringDebugger
	 */
	public static synchronized MonitoringDebugger getInstance() {

		if (monitoringDebugger == null) {
			monitoringDebugger = new MonitoringDebugger();
		}

		return monitoringDebugger;
	}

	/**
	 * This postconstruct method initializes the plaform Mbean server.
	 */
	public void registerInJMX() {

		try {
			_objectName = new ObjectName("hn.com.tigo.josm.debugger:type=" + this.getClass().getName());
			_platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
			_platformMBeanServer.registerMBean(this, _objectName);
		} catch (MalformedObjectNameException | InstanceAlreadyExistsException | MBeanRegistrationException
				| NotCompliantMBeanException e) {
			LOGGER.error("Failed to register the debugger bean in the JMX", e);
		}

	}

	/**
	 * Unregister of MBean Server when monitoring ends.
	 */
	public void unregisterFromJMX() {

		try {
			_platformMBeanServer.unregisterMBean(this._objectName);
			_platformMBeanServer = null;
		} catch (MBeanRegistrationException | InstanceNotFoundException e) {
			throw new IllegalStateException("Problem during unregistration of monitoring into JMX ", e);
		}

	}
	
	/**
	 * Gets the current variables context.
	 *
	 * @return the variable context
	 */
	public Map<String, Object> getVariableContext() {
	
		final ExecutionContext executionContextObject = debuggingThread.getExecutionContext();
		final ScriptContext scriptContext = executionContextObject.getScriptContext();
		final Map<String, Object> currentBinding = new HashMap<String, Object>();
		currentBinding.putAll(scriptContext.getBindings(ScriptContext.ENGINE_SCOPE));
	
		return currentBinding;
	}

	/**
	 * Sets the current break point, no it is exposed in the jmx.
	 *
	 * @param currentBreakPoint the new current break point
	 */
	public void setCurrentBreakPoint(final String currentBreakPoint) {
		this.currentBreakPoint = currentBreakPoint;
	}

	/**
	 * Sets the process name, no it is exposed in the jmx.
	 *
	 * @param processName
	 *            the new process name
	 */
	public void setProcessName(final String processName) {
		this.processName = processName;
	}

	/**
	 * Gets the debugging thread.
	 *
	 * @return the debugging thread
	 */
	public Engine getDebuggingThread() {
		return debuggingThread;
	}

	/**
	 * Gets the engine map.
	 *
	 * @return the engine map
	 */
	public Map<Integer, Engine> getEngineMap() {
		return engineMap;
	}

	/**
	 * Gets the execution context stack.
	 *
	 * @return the execution context stack
	 */
	public Stack<Map<String, Object>> getExecutionContextStack() {
	
		synchronized (executionContextStack) {
			return executionContextStack;
		}
	
	}

	/**
	 * Method that allow to store a thread in the queue.
	 *
	 * @param processName the process name
	 * @param engine the engine
	 */
	public void initThread(final String processName, final Engine engine) {

		if (debuggingThread == null) {
			this.debuggingThread = engine;
			this.processName = processName;
			this.currentThreadHashCode = String.valueOf(engine.hashCode());
		} else {
			LOGGER.error("Process " + processName + ", the debugger is busy with the process "
					+ this.processName);
		}
		
	}

	/**
	 * Suspend.
	 */
	public void suspend() {
	
		if (debuggingThread != null) {
			synchronized (debuggingThread) {
				try {
					currentDebuggerState = EnumStateDebug.PAUSED.value();
					debuggingThread.wait();
				} catch (InterruptedException e) {
					LOGGER.error("Failed to suspend the debug in the current thread", e);
				}
			}
		}
	
	}

	/**
	 * Method that allow to clear the current data.
	 */
	public void clear() {
		currentBreakPoint = EnumStateDebug.UNSPECIFIED.value();
		currentDebuggerState = EnumStateDebug.STOPED.value();
		engineMap.remove(Long.valueOf(currentThreadHashCode));
		currentThreadHashCode = EnumStateDebug.UNSPECIFIED.value();
		processName = EnumStateDebug.UNSPECIFIED.value();
		executionContextStack.clear();
		debuggingThread = null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#resume()
	 */
	@Override
	public String resume() {

		String message = EnumStateDebug.UNSPECIFIED_THREAD.value();
		
		if (debuggingThread != null) {
			final StateContext stateContext = new StateContext();
			synchronized (debuggingThread) {
				currentDebuggerState = EnumStateDebug.RUNNING.value();
				stateContext.setState(new Resume());
				debuggingThread.setStateContext(stateContext);
				debuggingThread.notify();
				message = EnumStateDebug.SUCCESSFUL_ACTION.value();
			}
		}

		return message;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#terminate
	 * ()
	 */
	@Override
	public String terminate() {

		String message = EnumStateDebug.UNSPECIFIED_THREAD.value();

		if (debuggingThread != null) {
			synchronized (debuggingThread) {
				this.clear();
				message = EnumStateDebug.SUCCESSFUL_ACTION.value();
			}
		}

		return message;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#nextTask
	 * ()
	 */
	@Override
	public String nextTask() {

		String message = EnumStateDebug.UNSPECIFIED_THREAD.value();

		if (debuggingThread != null) {
			final StateContext stateContext = new StateContext();
			synchronized (debuggingThread) {
				currentDebuggerState = EnumStateDebug.RUNNING.value();
				stateContext.setState(new Next());
				debuggingThread.setStateContext(stateContext);
				debuggingThread.notify();
				message = EnumStateDebug.SUCCESSFUL_ACTION.value();
			}
		}

		return message;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#previousTask
	 * ()
	 */
	@Override
	public String previousTask() {

		String message = EnumStateDebug.UNSPECIFIED_THREAD.value();

		if (debuggingThread != null) {
			final StateContext stateContext = new StateContext();
			synchronized (debuggingThread) {
				currentDebuggerState = EnumStateDebug.RUNNING.value();
				debuggingThread.setStateContext(stateContext);
				stateContext.setState(new Previous());
				debuggingThread.notify();
				message = EnumStateDebug.SUCCESSFUL_ACTION.value();
			}
		}

		return message;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#addBreakPoint
	 * (java.lang.String)
	 */
	@Override
	public String addBreakPoint(final String nameBreakPoint) {
		breakPointList.add(nameBreakPoint);
		return EnumStateDebug.SUCCESSFUL_ACTION.value();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * removeBreakPoint(java.lang.String)
	 */
	@Override
	public String removeBreakPoint(final String nameBreakPoint) {
		breakPointList.remove(nameBreakPoint);
		return EnumStateDebug.SUCCESSFUL_ACTION.value();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * removeAllBreakPoint()
	 */
	@Override
	public String removeAllBreakPoint() {
		breakPointList.clear();
		return EnumStateDebug.SUCCESSFUL_ACTION.value();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * addContextAttribute(java.lang.String, java.lang.String)
	 */
	@Override
	public String addContextAttribute(final String key, final String name) {

		String message = EnumStateDebug.ERROR_ACTION.value();

		if (debuggingThread != null) {
			final ExecutionContext executionContextObject = debuggingThread.getExecutionContext();
			final ScriptContext scriptContext = executionContextObject.getScriptContext();
			
			if (!scriptContext.getBindings(ScriptContext.ENGINE_SCOPE).containsKey(key)) {
				scriptContext.getBindings(ScriptContext.ENGINE_SCOPE).put(key, name);
				message = EnumStateDebug.SUCCESSFUL_ACTION.value();
			}
			
		}

		return message;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * removeContextAttribute(java.lang.String)
	 */
	@Override
	public String removeContextAttribute(final String key) {

		String message = EnumStateDebug.ERROR_ACTION.value();

		if (debuggingThread != null) {
			final ExecutionContext executionContextObject = debuggingThread.getExecutionContext();
			final ScriptContext scriptContext = executionContextObject.getScriptContext();
			
			if (scriptContext.getBindings(ScriptContext.ENGINE_SCOPE).containsKey(key)) {
				scriptContext.getBindings(ScriptContext.ENGINE_SCOPE).remove(key);
				message = EnumStateDebug.SUCCESSFUL_ACTION.value();
			}
			
		}

		return message;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * editContextAttribute(java.lang.String, java.lang.String)
	 */
	@Override
	public String editContextAttribute(final String key, final String name) {

		String message = EnumStateDebug.ERROR_ACTION.value();

		if (debuggingThread != null) {
			final ExecutionContext executionContextObject = debuggingThread.getExecutionContext();
			final ScriptContext scriptContext = executionContextObject.getScriptContext();
			
			if(scriptContext.getBindings(ScriptContext.ENGINE_SCOPE).containsKey(key)) {
				this.removeContextAttribute(key);
				this.addContextAttribute(key, name);
				message = EnumStateDebug.SUCCESSFUL_ACTION.value();
			}
			
		}

		return message;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#getDebug
	 * ()
	 */
	@Override
	public boolean getDebug() {
		return this.debug.get();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#setDebug
	 * (boolean)
	 */
	@Override
	public void setDebug(final boolean debug) {
		this.debug.set(debug);

		LOGGER.info("The state of debugger has been changed to ".concat(String.valueOf(debug)));
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * getCurrentThreadHashCode()
	 */
	@Override
	public String getCurrentThreadHashCode() {
		return currentThreadHashCode;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * getExecutionContext()
	 */
	@Override
	public List<String> getExecutionContext() {
		
		this.executionContext.clear();

		if (debuggingThread != null) {
			
			final Map<String, Object> variableContext = this.getExecutionContextStack().peek();
			
			for (Entry<String, Object> attributeContext : variableContext.entrySet()) {

				final StringBuilder context = new StringBuilder();
				context.append(attributeContext.getKey());
				context.append(" = ");
				context.append(attributeContext.getValue());

				if (!executionContext.contains(context.toString())) {
					executionContext.add(context.toString());
				}

			}
		}

		return executionContext;
	}
	
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * getBreakPointList()
	 */
	@Override
	public List<String> getBreakPointList() {
		return breakPointList;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * getCurrentBreakPoint()
	 */
	@Override
	public String getCurrentBreakPoint() {

		if (debuggingThread != null && debuggingThread.getElement() != null) {
			currentBreakPoint = debuggingThread.getElement().getName();
		} else if (debuggingThread != null && debuggingThread.getElement() == null) {
			currentBreakPoint = EnumStateDebug.END.value();
		} else {
			currentBreakPoint = EnumStateDebug.UNSPECIFIED.value();
		}

		return currentBreakPoint;
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * getCurrentDebuggerState()
	 */
	@Override
	public String getCurrentDebuggerState() {
		return currentDebuggerState;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.josm.tigo.orchestrator.debugger.MonitoringDebuggerMXBean#
	 * getProcessName()
	 */
	@Override
	public String getProcessName() {
		return processName;
	}
	
	/**
	 * Checks if is registered in the JMX server.
	 *
	 * @return true, if is registered
	 */
	public boolean isRegistered() {

		boolean state = Boolean.FALSE;

		if (_platformMBeanServer != null && _platformMBeanServer.isRegistered(_objectName)) {
			state = Boolean.TRUE;
		}

		return state;
	}

}