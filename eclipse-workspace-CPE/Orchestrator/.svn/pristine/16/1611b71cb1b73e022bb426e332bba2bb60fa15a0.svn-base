/**
 * MonitoringDebuggerMXBean.java
 * BPMDebugger
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.debugger;

import java.util.List;

/**
 * MonitoringDebuggerMXBean.
 *
 * JMX interface that exposes operations for the debugger BPM.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 4/03/2015 05:27:20 PM
 */
public interface MonitoringDebuggerMXBean {
	
	/**
	 * Gets the debug.
	 *
	 * @return the debug
	 */
	boolean getDebug();

	/**
	 * Sets the debug.
	 *
	 * @param debug
	 *            the new debug
	 */
	void setDebug(boolean debug);

	/**
	 * Gets the current thread hash code.
	 *
	 * @return the current thread hash code
	 */
	String getCurrentThreadHashCode();

	/**
	 * Gets the execution context.
	 *
	 * @return the execution context
	 */
	List<String> getExecutionContext();

	/**
	 * Gets the break point list.
	 *
	 * @return the break point list
	 */
	List<String> getBreakPointList();

	/**
	 * Gets the current break point.
	 *
	 * @return the current break point
	 */
	String getCurrentBreakPoint();

	/**
	 * Gets the current debugger state.
	 *
	 * @return the current debugger state
	 */
	String getCurrentDebuggerState();

	/**
	 * Gets the process name.
	 *
	 * @return the process name
	 */
	String getProcessName();

	/**
	 * Method that allow continuity the execution of the current thread.
	 *
	 * @return the string
	 */
	String resume();

	/**
	 * Method that allow terminate the execution of the current thread.
	 *
	 * @return the string
	 */
	String terminate();

	/**
	 * Method that allow to advance to the next task.
	 *
	 * @return the string
	 */
	String nextTask();

	/**
	 * Method that allow to go back to the previous task.
	 *
	 * @return the string
	 */
	String previousTask();

	/**
	 * Method that allow to add a breakpoint.
	 *
	 * @param nameBreakPoint
	 *            the name break point
	 * @return the string
	 */
	String addBreakPoint(String nameBreakPoint);

	/**
	 * Method that allow to remove a breakpoint.
	 *
	 * @param nameBreakPoint
	 *            the name break point
	 * @return the string
	 */
	String removeBreakPoint(String nameBreakPoint);

	/**
	 * Method that allow to remove all the breakpoints.
	 *
	 * @return the string
	 */
	String removeAllBreakPoint();

	/**
	 * Method that allow add a context attribute.
	 *
	 * @param key
	 *            the key
	 * @param name
	 *            the name
	 * @return the string
	 */
	String addContextAttribute(String key, String name);

	/**
	 * Method that allow remove a context attribute.
	 *
	 * @param key
	 *            the key
	 * @return the string
	 */
	String removeContextAttribute(String key);

	/**
	 * Method that allow edit a context attribute.
	 *
	 * @param key
	 *            the key
	 * @param name
	 *            the name
	 * @return the string
	 */
	String editContextAttribute(String key, String name);

}
