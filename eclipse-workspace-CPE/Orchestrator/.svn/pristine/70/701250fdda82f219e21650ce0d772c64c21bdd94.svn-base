/**
 * Engine.java
 * Orchestrator
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import javax.script.ScriptException;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.broker.compiler.data.DataParameter;
import hn.com.tigo.josm.common.broker.compiler.data.ExpressionType;
import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;
import hn.com.tigo.josm.common.broker.compiler.task.ExecutionContext;
import hn.com.tigo.josm.common.broker.compiler.task.ServiceTask;
import hn.com.tigo.josm.common.exceptions.BPMNExecutionException;
import hn.com.tigo.josm.common.exceptions.OrchestratorException;
import hn.com.tigo.josm.common.exceptions.enumerators.EnumValidateResponse;
import hn.com.tigo.josm.common.exceptions.enumerators.OrchestratorErrorCode;
import hn.com.tigo.josm.common.order.OrderResponseDetail;
import hn.com.tigo.josm.orchestrator.debugger.MonitoringDebugger;
import hn.com.tigo.josm.orchestrator.debugger.Running;
import hn.com.tigo.josm.orchestrator.debugger.StateContext;
import hn.com.tigo.josm.orchestrator.utils.EngineConstants;
import hn.com.tigo.josm.orchestrator.utils.OrchestratorConstants;

/**
 * Engine.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 2.0
 * @since 11/12/2014 09:52:59 AM 2014
 */
public class Engine implements Cloneable, EngineConstants {

	/** This attribute contains an instance of log4j logger for Engine. */
	private static final transient Logger LOGGER = Logger.getLogger(Engine.class);

	/** The Constant PARAMETER_EXPRESSION_SERVICE_TASK. */
	private static final String PARAMETER_EXPRESSION_SERVICE_TASK = "Transaction: %s  Service Task ( %s ) failed: %s  platformError: %s";

	/**
	 * Attribute that determine a instance of the class {@link ExecutionStack} for
	 * stack and unstack the elements executed.
	 */
	private ExecutionStack _stack;

	/**
	 * Attribute that determine the scripting context javascript will be executed.
	 */
	private final ExecutionContext _context;

	/** Attribute that determine the count of attempts of a task executed. */
	private long _retryCount;

	/** Attribute that determine a instance of DebuggerData. */
	private final MonitoringDebugger _debugger = MonitoringDebugger.getInstance();

	/** Attribute that determine the process name of the BPM. */
	private final String _processName;

	/** Attribute that determine the {@link StateContext} object. */
	private StateContext _stateContext;

	/** Attribute that determine elementList. */
	private LinkedList<AbstractElement> _elementList;

	/** Attribute that determine element. */
	private AbstractElement _element;

	/**
	 * Attribute that determine the main element, that is to say, the initial node.
	 */
	private final AbstractElement _mainBlock;

	/** Attribute to determine whether policies should be implemented. */
	private boolean _executedPolicy;

	/** Attribute that determine boolean the retry state. */
	private boolean _retryState;

	/**
	 * Instantiates a new engine.
	 *
	 * @param context
	 *            the execution context
	 * @param mainBlock
	 *            the main block
	 */
	public Engine(final ExecutionContext context, final AbstractElement mainBlock) {
		this._stateContext = new StateContext();
		this._context = context;
		this._mainBlock = mainBlock;
		this._processName = _mainBlock.getName();
	}

	/**
	 * Main method responsible to execute the order.
	 *
	 * @return the order response detail
	 */
	public OrderResponseDetail executeOrder() {

		OrderResponseDetail response = this.createResponseDetail(0, "Operation successful");

		final String transactionId = _context.getAttribute(OrchestratorConstants.TRANSACTION_ID).toString();
		_stack = new ExecutionStack(transactionId);

		try {
			executeList(_mainBlock.execute(_context), false);
			if (_debugger.getDebug()) {
				_debugger.clear();
			}
		} catch (final OrchestratorException e) {
			LOGGER.error("Execution error on service: " + e.getMessage(), e);
			response = createResponseDetail(e.getErrorCode(), e.getMessage());
		} catch (final BPMNExecutionException e) {
			LOGGER.error("Execution error on BPM: " + e.getMessage(), e);
			response = createResponseDetail(e.getErrorCode(), e.getMessage());
		} catch (javax.ejb.EJBTransactionRolledbackException e) {
			LOGGER.error(transactionId + " " + e.getMessage(), e);
			final String message = e.getCausedByException().getMessage();
			response = createResponseDetail(EnumValidateResponse.TRANSACTION_ROLLBACK_EXCEPTION.getCode(), message);
		}

		return response;
	}

	/**
	 * Method responsible to execute the compensation tasks.
	 * 
	 * @throws BPMNExecutionException
	 *             the bpmn exception
	 * @throws OrchestratorException
	 *             the orchestrator exception
	 */
	public void executeCompensation() throws BPMNExecutionException, OrchestratorException {
		AbstractElement elementCompensation;
		while ((elementCompensation = _stack.popElement()) != null) {
			executeCompensationCurrentElement(elementCompensation);
		}
	}

	/**
	 * Method responsible to execute compensation current element.
	 *
	 * @param element
	 *            the element
	 * @throws BPMNExecutionException
	 *             the bpmn exception
	 * @throws OrchestratorException
	 *             the orchestrator exception
	 */
	public void executeCompensationCurrentElement(final AbstractElement element)
			throws BPMNExecutionException, OrchestratorException {
		if (element.getCompensationBlock() != null) {
			final LinkedList<AbstractElement> executionCompList = element.getCompensationBlock().execute(_context);
			executeList(executionCompList, true);
			LOGGER.info("Execute compensation for " + element.getName());
		}
	}

	/**
	 * Method responsible to execute abstract elements list.
	 *
	 * @param executionList
	 *            the execution list
	 * @param isCompensation
	 *            the is compensation
	 * @throws OrchestratorException
	 *             the orchestrator exception
	 */
	private void executeList(final LinkedList<AbstractElement> executionList, final boolean isCompensation)
			throws OrchestratorException {

		_elementList = executionList;
		_element = _elementList.peek();

		if (_debugger.getDebug()) {
			_stateContext.setState(new Running());
			_debugger.initThread(_processName, this);
		}

		while (_element != null) {
			if (_debugger.getDebug() && String.valueOf(this.hashCode()).equals(_debugger.getCurrentThreadHashCode())) {
				if (_stateContext.getState().doAction()) {
					continue;
				}
			} else {
				internalExecute(isCompensation);
			}
		}

	}

	/**
	 * Internal execute.
	 *
	 * @param isCompensation
	 *            the is compensation
	 * @return true, if necessary continue without executing the task.
	 * @throws OrchestratorException
	 *             the orchestrator exception
	 */
	public boolean internalExecute(final boolean isCompensation) throws OrchestratorException {

		LOGGER.info("Init internalExecute");

		boolean executeTask = false;
		BPMNExecutionException bpmnException = null;
		LinkedList<AbstractElement> mylist = null;

		try {
			mylist = _element.execute(_context);
		} catch (final BPMNExecutionException bpmnExecutionException) {
			final String platformError = bpmnExecutionException.getPlatformError() != null
					? bpmnExecutionException.getPlatformError()
					: "";
			final String transactionId = _context.getAttribute(OrchestratorConstants.TRANSACTION_ID).toString();
			LOGGER.error(bpmnExecutionException.getMessage(), bpmnExecutionException);
			final String message = String.format(PARAMETER_EXPRESSION_SERVICE_TASK, transactionId, _element.getName(),
					bpmnExecutionException.getMessage(), platformError);
			LOGGER.error(message);

			bpmnException = bpmnExecutionException;
		}

		if (bpmnException != null && !_executedPolicy) {
			this.executePolicy(bpmnException);
		}

		if (bpmnException == null) {

			if (mylist == null || mylist.isEmpty()) {
				if (!isCompensation) {
					_stack.pushElement(_element);
				}
			} else {
				_elementList = mylist;
			}

			executeTask = true;
			this.getNextTask();
		}

		return executeTask;
	}

	/**
	 * Method responsible to check retry policy.
	 *
	 * @param taskName
	 *            the task name
	 * @return true, if successful
	 * @throws OrchestratorException
	 *             the orchestrator exception
	 */
	private boolean checkRetryPolicy(final String taskName) throws OrchestratorException {

		boolean state = Boolean.FALSE;
		final ServiceTask serviceTask = (ServiceTask) _element;

		String policyName = String.format(RETRY_POLICY_NAME, taskName);
		DataParameter dataParameter = serviceTask.getInputData().get(policyName);
		Object expressionValue = this.evalExpression(dataParameter, DEFAULT_RETRY);
		long numberRetries = DEFAULT_RETRY;

		if (expressionValue instanceof Double) {
			numberRetries = (long) Double.parseDouble(expressionValue.toString());
		}
		numberRetries = this.validateNegative(numberRetries);
		policyName = String.format(RETRY_POLICY_DELAY, taskName);
		dataParameter = serviceTask.getInputData().get(policyName);
		expressionValue = this.evalExpression(dataParameter, 0);
		long numberDelayValue = DEFAULT_RETRY_DELAY;

		if (expressionValue instanceof Double) {
			numberDelayValue = (long) Double.parseDouble(expressionValue.toString());
		}
		numberDelayValue = this.validateNegative(numberDelayValue);

		final boolean retryFlag = _retryCount++ < numberRetries;

		if (retryFlag) {
			try {
				state = internalExecute(false);
				LOGGER.info("Applying " + numberRetries + " retry policy with delay of " + numberDelayValue
						+ " milliseconds, please wait...");
				Thread.sleep(numberDelayValue);
				if (state) {
					_retryCount = ++numberRetries;
				}
				_retryState = state;
			} catch (InterruptedException | OrchestratorException e) {
				final String errorMessage = "Error on retry policy checking: %s";
				LOGGER.error(String.format(errorMessage, e.getMessage()), e);
			}
		} else {
			state = Boolean.TRUE;
		}

		return state;
	}

	/**
	 * Validate negative.
	 *
	 * @param param
	 *            the param
	 * @return the long
	 */
	private long validateNegative(long param) {
		if (param < 0) {
			param = 0;
		}
		return param;

	}

	/**
	 * Method responsible to check fail over policy.
	 *
	 * @param taskName
	 *            the task name
	 * @param bpmnException
	 *            the bpmn exception
	 * @throws OrchestratorException
	 *             the orchestrator exception
	 */
	private void checkFailOverPolicy(final String taskName, final BPMNExecutionException bpmnException)
			throws OrchestratorException {

		final String failoverPolicyName = String.format(FAIL_OVER_POLICY_NAME, taskName);
		final ServiceTask serviceTask = (ServiceTask) _element;
		final DataParameter dataParameter = serviceTask.getInputData().get(failoverPolicyName);
		final Object failoverPolicyValue = this.evalExpression(dataParameter, null);

		final List<String> errorCodes = this.getExceptionsAllowed(taskName);
		final String bpmnErrorCode = String.valueOf(bpmnException.getErrorCode());
		final String platformErrorCode = bpmnException.getPlatformError();

		Boolean isExceptionCodeList;

		if (platformErrorCode == null) {
			isExceptionCodeList = errorCodes.contains(bpmnErrorCode);
		} else {
			isExceptionCodeList = errorCodes.contains(bpmnErrorCode) || errorCodes.contains(platformErrorCode);
		}

		final boolean failOverPolicyBoolean = failoverPolicyValue == null ? true
				: Boolean.valueOf(failoverPolicyValue.toString());

		if (failOverPolicyBoolean && !isExceptionCodeList) {
			this.resetFlagExecutionPolicy();
			throw new OrchestratorException(bpmnException.getErrorCode(), bpmnException.getMessage(), bpmnException);
		}

		final String message = "Failover policy has been executed for %s";
		LOGGER.info(String.format(message, taskName));
	}

	/**
	 * Method that allows to obtain the exceptions allowed.
	 *
	 * @param taskName
	 *            the current task name
	 * @return the exceptions allowed
	 * @throws OrchestratorException
	 *             the orchestrator exception
	 */
	public List<String> getExceptionsAllowed(final String taskName) throws OrchestratorException {

		final List<String> exceptionsAllowedList = new ArrayList<String>();
		final String exceptionsAllowed = String.format(EXCEPTIONS_ALLOWED, taskName);
		final DataParameter dataParameter = ((ServiceTask) _element).getInputData().get(exceptionsAllowed);
		final Object exceptionsAllowedValue = this.evalExpression(dataParameter, null);
		if (exceptionsAllowedValue != null) {
			final String[] arrayException = exceptionsAllowedValue.toString().split(";");
			for (int i = 0; i < arrayException.length; i++) {
				exceptionsAllowedList.add(arrayException[i]);
			}
		}

		return exceptionsAllowedList;
	}

	/**
	 * Method that allows evaluate any expression of the context.
	 *
	 * @param dataParameter
	 *            the expression to evaluates
	 * @param defaultValue
	 *            the default value
	 * @return the object
	 * @throws OrchestratorException
	 *             the orchestrator exception
	 */
	public Object evalExpression(final DataParameter dataParameter, final Object defaultValue)
			throws OrchestratorException {

		Object value = defaultValue;

		if (dataParameter != null && dataParameter.getExpression() != null) {

			if (dataParameter.getType().equals(ExpressionType.VARIABLE_NAME)) {
				value = _context.getAttribute(dataParameter.getExpression()).toString();
			} else {
				try {
					value = _context.getScriptEngine().eval(dataParameter.getExpression(), _context.getScriptContext());
				} catch (ScriptException e) {
					final String message = "Failed to evaluate the expression %s";
					LOGGER.error(String.format(message, dataParameter.getExpression()));
					throw new OrchestratorException(OrchestratorErrorCode.SCRIPT_TASK_ERROR.getError(), e.getMessage());
				}
			}

		}

		return value;
	}

	/**
	 * Method responsible for implementing the policies of the engine.
	 *
	 * @param bpmnException
	 *            the bpmn exception
	 * @throws OrchestratorException
	 *             the orchestrator exception
	 */
	public void executePolicy(final BPMNExecutionException bpmnException) throws OrchestratorException {

		if (_element instanceof ServiceTask) {
			_executedPolicy = Boolean.TRUE;
			while (!checkRetryPolicy(_element.getName())) {
				LOGGER.info("The retry number " + _retryCount
						+ " has be executed for : ".concat(_element.getName().toString()));
			}
		} else {
			throw new OrchestratorException(bpmnException.getErrorCode(), bpmnException.getMessage(), bpmnException);
		}

		if (!_retryState && _element instanceof ServiceTask) {
			this.checkFailOverPolicy(_element.getName(), bpmnException);
			this.getNextTask();
		}

	}

	/**
	 * Method responsible to gets the next task of the stack.
	 *
	 * @return the next task
	 */
	public void getNextTask() {

		if (!_elementList.isEmpty()) {

			int currentPosition = _elementList.lastIndexOf(_element);
			currentPosition++;
			_element = null;
			if (currentPosition < _elementList.size()) {
				_element = _elementList.get(currentPosition);
			}

			this.resetFlagExecutionPolicy();

		}

	}

	/**
	 * Reset execution policy flags.
	 */
	private void resetFlagExecutionPolicy() {
		_retryCount = 0;
		_executedPolicy = Boolean.FALSE;
	}

	/**
	 * Gets the execution context.
	 *
	 * @return the execution context
	 */
	public ExecutionContext getExecutionContext() {
		return _context;
	}

	/**
	 * Gets the state context.
	 *
	 * @return the state context
	 */
	public StateContext getStateContext() {
		return _stateContext;
	}

	/**
	 * Sets the state context.
	 *
	 * @param stateContext
	 *            the new state context
	 */
	public void setStateContext(final StateContext stateContext) {
		this._stateContext = stateContext;
	}

	/**
	 * Gets the stack.
	 *
	 * @return the stack
	 */
	public ExecutionStack getStack() {
		return _stack;
	}

	/**
	 * Gets the element.
	 *
	 * @return the element
	 */
	public AbstractElement getElement() {
		return _element;
	}

	/**
	 * Sets the element.
	 *
	 * @param element
	 *            the new element
	 */
	public void setElement(final AbstractElement element) {
		this._element = element;
	}

	/**
	 * Creates the response detail.
	 *
	 * @param code
	 *            the code
	 * @param message
	 *            the message
	 * @return the order response detail
	 */
	private OrderResponseDetail createResponseDetail(final int code, final String message) {
		final OrderResponseDetail responseDetail = new OrderResponseDetail();
		responseDetail.setResponseCode(code);
		responseDetail.setResponseDescription(message);
		return responseDetail;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#clone()
	 */
	@Override
	public Engine clone() throws CloneNotSupportedException {
		return (Engine) super.clone();
	}

}
