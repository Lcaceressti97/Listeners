package hn.com.tigo.josm.orchestrator;

import java.util.Stack;

import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;

import org.apache.log4j.Logger;

/**
 * ExecutionStack.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 
 * @since 19/01/2015 10:43:27 AM 2015
 */
public class ExecutionStack {

	/** This attribute contains an instance of log4j logger for  ExecutionStack.  */
	private static final transient Logger LOGGER = Logger.getLogger(ExecutionStack.class);
	
	/** The Constant _pushMessage. */
	private static final String ACTION_MESSAGE = "%s element: <%s - %s - %s> for transaction: %s";
	
	/** The _execution stack. */
	private Stack<AbstractElement> _executionStack;
	
	/** The _transaction id. */
	private String _transactionId;
	
	/**
	 * Instantiates a new execution stack.
	 *
	 * @param transactionId the transaction id
	 */
	public ExecutionStack(final String transactionId){
		_transactionId = transactionId;
		_executionStack = new Stack<AbstractElement>();
		LOGGER.info("Init ExecutionStack for transaction: ".concat(_transactionId));
	}
	
	/**
	 * Pushes an element to stack.
	 *
	 * @param element the element to be inserted into the stack.
	 */
	public void pushElement(final AbstractElement element){
		LOGGER.info(String.format(ACTION_MESSAGE, "Pushing", element.getId(),
				element.getName(), element.getType(), _transactionId));
		_executionStack.push(element);
	}
	
	/**
	 * Pop element.
	 *
	 * @return the abstract element
	 */
	public AbstractElement popElement(){
		AbstractElement element = null;
		if(!_executionStack.isEmpty()){
			element =_executionStack.pop();
			LOGGER.info(String.format(ACTION_MESSAGE, "Popping", element.getId(),
					element.getName(), element.getType().toString(), _transactionId));
		}
		return element;
	}
}
