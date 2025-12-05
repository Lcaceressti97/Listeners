/**
 * BPMNLexer.java
 * Broker
 * Copyright (C) Tigo Honduras
 */
package hn.com.tigo.josm.broker.compiler;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;

import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.broker.common.AbstractTaskFactory;
import hn.com.tigo.josm.broker.compiler.validator.ScriptValidator;
import hn.com.tigo.josm.common.bpmn.semantic.TAssignment;
import hn.com.tigo.josm.common.bpmn.semantic.TAssociation;
import hn.com.tigo.josm.common.bpmn.semantic.TBaseElement;
import hn.com.tigo.josm.common.bpmn.semantic.TBoundaryEvent;
import hn.com.tigo.josm.common.bpmn.semantic.TDataAssociation;
import hn.com.tigo.josm.common.bpmn.semantic.TDataInput;
import hn.com.tigo.josm.common.bpmn.semantic.TDataOutput;
import hn.com.tigo.josm.common.bpmn.semantic.TDocumentation;
import hn.com.tigo.josm.common.bpmn.semantic.TEndEvent;
import hn.com.tigo.josm.common.bpmn.semantic.TError;
import hn.com.tigo.josm.common.bpmn.semantic.TErrorEventDefinition;
import hn.com.tigo.josm.common.bpmn.semantic.TEventDefinition;
import hn.com.tigo.josm.common.bpmn.semantic.TExclusiveGateway;
import hn.com.tigo.josm.common.bpmn.semantic.TExpression;
import hn.com.tigo.josm.common.bpmn.semantic.TFlowElement;
import hn.com.tigo.josm.common.bpmn.semantic.TInputOutputSpecification;
import hn.com.tigo.josm.common.bpmn.semantic.TLoopCharacteristics;
import hn.com.tigo.josm.common.bpmn.semantic.TScript;
import hn.com.tigo.josm.common.bpmn.semantic.TScriptTask;
import hn.com.tigo.josm.common.bpmn.semantic.TSequenceFlow;
import hn.com.tigo.josm.common.bpmn.semantic.TServiceTask;
import hn.com.tigo.josm.common.bpmn.semantic.TStandardLoopCharacteristics;
import hn.com.tigo.josm.common.bpmn.semantic.TStartEvent;
import hn.com.tigo.josm.common.broker.compiler.data.DataParameter;
import hn.com.tigo.josm.common.broker.compiler.data.ExpressionType;
import hn.com.tigo.josm.common.broker.compiler.task.AbstractElement;
import hn.com.tigo.josm.common.broker.compiler.task.EndEventError;
import hn.com.tigo.josm.common.broker.compiler.task.ExecutionBlock;
import hn.com.tigo.josm.common.broker.compiler.task.ScriptTask;
import hn.com.tigo.josm.common.broker.compiler.task.ServiceTask;
import hn.com.tigo.josm.common.broker.compiler.task.StandardLoopCharacteristics;
import hn.com.tigo.josm.common.broker.compiler.task.TaskType;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;
import hn.com.tigo.josm.common.exceptions.enumerators.OrchestratorErrorCode;

/**
 * ExecutionBlockGenerator.
 * 
 * @author izelaya
 */
public class ExecutionBlockGenerator implements Serializable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ExecutionBlockGenerator.class);

	/** Attribute that determine _tokenList. */
	private LinkedList<JAXBElement<? extends TFlowElement>> _tokenList;

	/** Attribute that determine _temporaryVisit. */
	private Map<String, Boolean> _temporaryVisit;

	/** Attribute that determine _code. */
	private StringBuilder _code;

	/** Attribute that determine _indent. */
	private StringBuilder _indent;

	/** Attribute that determine _rootBlock. */
	private ExecutionBlock _rootBlock;

	/** Attribute that determine _preconditions. */
	private Stack<String> _preconditions;

	/** Attribute that determine _associationMap. */
	private Map<String, TAssociation> _associationMap;

	/** Attribute that determine _boundaryEventMap. */
	private Map<String, List<TBoundaryEvent>> _boundaryEventMap;

	/** Attribute that determine _dataItemMap. */
	private Map<String, String> _dataItemMap;

	/** Attribute that determine _errorMap. */
	private Map<String, TError> _errorMap;

	/** Attribute that determine the validador of script's. */
	private ScriptValidator _scriptValidator;

	/** Attribute that determine _taskFactory. */
	private AbstractTaskFactory _taskFactory;

	/** The lexer. */
	private BPMNLexer _lexer;

	/** The blocks. */
	private Map<String, ExecutionBlock> _blocks;

	/**
	 * Instantiates a new BPMN lexer.
	 *
	 * @param lexer
	 *            the lexer
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private ExecutionBlockGenerator(BPMNLexer lexer) throws BPMNCompilerException {
		final int elementSize = lexer.getBpmnSize();

		_blocks = new HashMap<String, ExecutionBlock>();
		_tokenList = new LinkedList<JAXBElement<? extends TFlowElement>>();
		_temporaryVisit = new HashMap<String, Boolean>(elementSize);
		_code = new StringBuilder();
		_indent = new StringBuilder();
		_rootBlock = new ExecutionBlock(TaskType.MAIN_BLOCK);
		_preconditions = new Stack<String>();
		_associationMap = lexer.getAssociationMap();
		_boundaryEventMap = lexer.getBoundaryEventMap();
		_dataItemMap = lexer.getDataItemMap();
		_scriptValidator = new ScriptValidator();
		_errorMap = lexer.getErrorMap();
		_lexer = lexer;
		_lexer.reset();
		_lexer.analyze();

	}

	/**
	 * Instantiates a new BPMN lexer.
	 *
	 * @param provider
	 *            the provider
	 * @param taskFactory
	 *            the task factory
	 * @param lex
	 *            the lex
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public ExecutionBlockGenerator(final BPMNProvider provider, final AbstractTaskFactory taskFactory,
			final BPMNLexer lex) throws BPMNCompilerException {
		this(lex);
		_taskFactory = taskFactory;
	}

	/**
	 * Generate.
	 *
	 * @return the execution block
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public ExecutionBlock generate() throws BPMNCompilerException {
		final Element rootElement = _lexer.getRootElement();
		if (rootElement != null) {
			final Element e = _lexer.nextToken(rootElement);
			loadTokensList(e, _rootBlock);
			LOGGER.info(_code.toString());
		}
		return _rootBlock;
	}

	/**
	 * Next token.
	 * 
	 * @return the JAXB element<? extends t flow element>
	 */
	public JAXBElement<? extends TFlowElement> nextToken() {
		JAXBElement<? extends TFlowElement> next = null;
		if (!_tokenList.isEmpty()) {
			next = _tokenList.remove();
		}
		return next;
	}

	/**
	 * Load tokens list.
	 *
	 * @param element
	 *            the element
	 * @param parentBlock
	 *            the parent block
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private void loadTokensList(final Element element, ExecutionBlock parentBlock) throws BPMNCompilerException {

		final JAXBElement<? extends TFlowElement> token = element.getFlowElement();

		if (_temporaryVisit.containsKey(token.getValue().getId())) {
			if (_blocks.get(token.getValue().getId()) != null) {
				parentBlock.getExecutionList().add(_blocks.get(token.getValue().getId()));
			}

			return;
		}
		_temporaryVisit.put(token.getValue().getId(), Boolean.TRUE);

		if (token.getDeclaredType().equals(TStartEvent.class)) {

			_code.append("Process Start  \n");
			_indent.append('\t');

			loadTokensList(_lexer.nextToken(element), parentBlock);

			_indent.delete(_indent.length() - 1, _indent.length());
			_code.append("Process End \n");

		}
		if (token.getDeclaredType().equals(TEndEvent.class)) {
			final TEndEvent endEvent = (TEndEvent) token.getValue();

			List<JAXBElement<? extends TEventDefinition>> eventDefinition = endEvent.getEventDefinition();
			if (!eventDefinition.isEmpty()) {

				for (JAXBElement<? extends TEventDefinition> jaxbEvent : eventDefinition) {

					if (jaxbEvent.getDeclaredType().equals(TErrorEventDefinition.class)) {
						final TErrorEventDefinition event = (TErrorEventDefinition) jaxbEvent.getValue();
						final String errorRef = event.getErrorRef().getLocalPart();
						final TError error = _errorMap.get(errorRef);

						final int errorCode = Integer.parseInt(error.getErrorCode());
						final TDocumentation documentation = error.getDocumentation().get(0);
						final StringBuilder content = new StringBuilder();
						for (Object objectContent : documentation.getContent()) {
							content.append(objectContent.toString() + " ");
						}

						_code.append(
								_indent.toString() + "EndEvent Error " + errorCode + " - " + content.toString() + "\n");
						_indent.append('\t');
						final EndEventError endEventError = new EndEventError(errorCode, content.toString());
						parentBlock.getExecutionList().add(endEventError);
						break;
					}
				}
			}
		} else if (token.getDeclaredType().equals(TSequenceFlow.class)) {
			final TSequenceFlow sequenceFlow = (TSequenceFlow) token.getValue();
			if (sequenceFlow.getConditionExpression() != null) {
				final List<Serializable> conditions = sequenceFlow.getConditionExpression().getContent();

				final String condition = extractExpression(sequenceFlow.getConditionExpression());

				parentBlock.setPreConditions(condition);

				_code.append(_indent.toString() + "Case " + conditions.toString() + "\n");
				_indent.append('\t');

				_preconditions.push(condition.toString());
			}

			loadTokensList(_lexer.nextToken(element), parentBlock);

			if (sequenceFlow.getConditionExpression() != null) {
				_indent.delete(_indent.length() - 1, _indent.length());
				_code.append(_indent.toString() + "End Case \n");
			}

		} else if (token.getDeclaredType().equals(TServiceTask.class)) {
			final TServiceTask serviceTask = (TServiceTask) token.getValue();
			final List<QName> outgoing = serviceTask.getOutgoing();

			if (serviceTask.getIncoming().size() > 1) {
				final ExecutionBlock processBlock = new ExecutionBlock(TaskType.SUBPROCESS);
				processBlock.setId(token.getValue().getId());
				processBlock.setName(token.getValue().getName());
				parentBlock.getExecutionList().add(processBlock);
				parentBlock = processBlock;
			}

			addServiceTaskToExecutionList(serviceTask, parentBlock);
			_code.append(_indent.toString() + "Service Task: " + serviceTask.getName() + "\n");

			_blocks.put(token.getValue().getId(), parentBlock);
			for (final QName name : outgoing) {
				loadTokensList(_lexer.nextToken(element), parentBlock);
			}

		} else if (token.getDeclaredType().equals(TScriptTask.class)) {
			final TScriptTask scriptTask = (TScriptTask) token.getValue();
			final List<QName> outgoing = scriptTask.getOutgoing();

			if (scriptTask.getIncoming().size() > 1) {
				final ExecutionBlock processBlock = new ExecutionBlock(TaskType.SUBPROCESS);
				processBlock.setId(token.getValue().getId());
				processBlock.setName(token.getValue().getName());
				parentBlock.getExecutionList().add(processBlock);
				parentBlock = processBlock;
			}

			addScriptTaskToExecutionList(scriptTask, parentBlock);
			_code.append(_indent.toString() + "Script Task: " + scriptTask.getName() + "\n");

			_blocks.put(token.getValue().getId(), parentBlock);
			for (final QName name : outgoing) {
				loadTokensList(_lexer.nextToken(element), parentBlock);
			}

		} else if (token.getDeclaredType().equals(TExclusiveGateway.class)) {
			final TExclusiveGateway gateway = (TExclusiveGateway) token.getValue();

			_code.append(_indent.toString() + "Switch \n");
			_indent.append('\t');

			final List<QName> outgoing = gateway.getOutgoing();

			ExecutionBlock defaultBlock = null;
			final StringBuilder defaultPrecondition = new StringBuilder();
			defaultPrecondition.append('(');

			final ExecutionBlock exclusiveBlock = new ExecutionBlock(TaskType.SUBPROCESS);
			exclusiveBlock.setId(gateway.getId());
			exclusiveBlock.setName(gateway.getName());
			parentBlock.getExecutionList().add(exclusiveBlock);

			parentBlock = exclusiveBlock;

			final TSequenceFlow defaultFlow = (TSequenceFlow) gateway.getDefault();
			Element child = null;
			int totalChilds = outgoing.size();
			int i = 1;
			while ((child = _lexer.nextToken(element)) != null) {

				if (defaultFlow != null && defaultFlow.getId().equals(child.getFlowElement().getValue().getId())) {
					defaultBlock = new ExecutionBlock(TaskType.EXCLUSIVE_GATEWAY);
					defaultBlock.setId(gateway.getId());
					defaultBlock.setName("Default");
					parentBlock.getExecutionList().add(defaultBlock);
					_indent.append('\t');
					loadTokensList(child, defaultBlock);
					_indent.delete(_indent.length() - 1, _indent.length());
					_code.append(_indent.toString() + "End Case \n");

				} else {
					final ExecutionBlock caseBlock = new ExecutionBlock(TaskType.EXCLUSIVE_GATEWAY);
					caseBlock.setId(gateway.getId());
					caseBlock.setName(gateway.getName());
					parentBlock.getExecutionList().add(caseBlock);

					loadTokensList(child, caseBlock);

					defaultPrecondition.append("!(").append(caseBlock.getPreConditions()).append(')');
					caseBlock.setPreConditions(caseBlock.getPreConditions() + ";");

					final int totalCondition = defaultFlow == null ? 0 : 1;
					if (i++ < totalChilds - totalCondition) {
						defaultPrecondition.append(" && ");
					}

				}
				_blocks.put(token.getValue().getId(), parentBlock);
			}

			defaultPrecondition.append(')');

			if (defaultBlock != null) {
				defaultBlock.setPreConditions(defaultPrecondition.toString());
			}

			_indent.delete(_indent.length() - 1, _indent.length());
			_code.append(_indent.toString() + "End Switch \n");

		}

	}

	/**
	 * Adds the service task to execution list.
	 * 
	 * @param tServiceTask
	 *            the t service task
	 * @param parentBlock
	 *            the parent block
	 * @return the service task
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private ServiceTask addServiceTaskToExecutionList(final TServiceTask tServiceTask, final ExecutionBlock parentBlock)
			throws BPMNCompilerException {

		final String jndi = _taskFactory.getServiceTaskJNDI(tServiceTask.getName());
		final TInputOutputSpecification ioSpecification = tServiceTask.getIoSpecification();

		if (ioSpecification == null) {
			final String message = String.format(OrchestratorErrorCode.BPMN_IO_SPECIFICATION.getMessage(),
					tServiceTask.getId());
			LOGGER.error(message);
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_IO_SPECIFICATION.getError(), message);
		}

		final ServiceTask serviceTask = new ServiceTask(jndi);
		serviceTask.setId(tServiceTask.getId());
		serviceTask.setName(tServiceTask.getName());

		final List<? extends TDataAssociation> inputDataAssociation = tServiceTask.getDataInputAssociation();
		final List<? extends TDataAssociation> outputDataAssociation = tServiceTask.getDataOutputAssociation();

		final Map<String, DataParameter> inputParameters = processDataAssociation(inputDataAssociation, true);
		final Map<String, DataParameter> ouputParameters = processDataAssociation(outputDataAssociation, false);

		serviceTask.getInputData().putAll(inputParameters);
		serviceTask.getOutputData().putAll(ouputParameters);

		setLoopCharacteristics(tServiceTask.getLoopCharacteristics(), serviceTask);

		if (!tServiceTask.isIsForCompensation()) {
			setCompensateEvents(serviceTask);
		}

		parentBlock.getExecutionList().add(serviceTask);

		return serviceTask;
	}

	/**
	 * Sets the loop characteristics.
	 *
	 * @param loopCharacteristics
	 *            the loop characteristics
	 * @param element
	 *            the element
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private void setLoopCharacteristics(final JAXBElement<? extends TLoopCharacteristics> loopCharacteristics,
			final AbstractElement element) throws BPMNCompilerException {

		if (loopCharacteristics == null) {
			return;

		}

		if (loopCharacteristics.getDeclaredType().equals(TStandardLoopCharacteristics.class)) {
			final TStandardLoopCharacteristics standarLoopChar = (TStandardLoopCharacteristics) loopCharacteristics
					.getValue();

			final StandardLoopCharacteristics elementLoop = new StandardLoopCharacteristics();
			final String expression = extractExpression(standarLoopChar.getLoopCondition());
			elementLoop.setLoopCondition(expression);
			elementLoop.setLoopMaximum(standarLoopChar.getLoopMaximum().longValue());
			elementLoop.setTestBefore(standarLoopChar.isTestBefore());
			element.setLoopCharacteristics(elementLoop);

		}

	}

	/**
	 * This method process the DataAssociation (input/output) and returns a
	 * Map<String, DataParameter>. Depending of the association type returns a
	 * Map where if isInput = true then Map is a par (key,value) ->
	 * (taskParameter,contextExpression) else Map is a par (key,value) ->
	 * (contextExpression, taskParameter).
	 * 
	 * @param dataAssociation
	 *            the data association
	 * @param isInput
	 *            indicate if the association is DataInputAssociation (true
	 *            case) or DataOutputAssociation (false case)
	 * @return Map of parameters.
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private Map<String, DataParameter> processDataAssociation(final List<? extends TDataAssociation> dataAssociation,
			final boolean isInput) throws BPMNCompilerException {

		if (dataAssociation == null) {
			return Collections.emptyMap();
		}

		final Map<String, DataParameter> parameters = new HashMap<String, DataParameter>();

		List<TAssignment> assignments = null;
		TBaseElement taskParameter = null;
		TExpression contextParameter;
		String key;
		DataParameter value;
		for (TDataAssociation association : dataAssociation) {
			if (isInput) {
				taskParameter = (TBaseElement) association.getTargetRef();
			} else {
				taskParameter = (TBaseElement) association.getSourceRef().get(0).getValue();
			}
			assignments = association.getAssignment();

			for (TAssignment assign : assignments) {

				if (isInput) {
					contextParameter = assign.getFrom();

					final String expression = extractExpression(contextParameter);
					ExpressionType expressionType = null;

					if (_scriptValidator.validateExpression(expression, ExpressionType.INLINE_EXPRESSION)) {
						expressionType = ExpressionType.INLINE_EXPRESSION;
					} else if (_scriptValidator.validateExpression(expression, ExpressionType.VARIABLE_NAME)) {
						expressionType = ExpressionType.VARIABLE_NAME;
					} else {
						throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SCRIPT_INVALID.getError(),
								String.format(OrchestratorErrorCode.BPMN_SCRIPT_INVALID.getMessage(), expression));

					}

					value = new DataParameter(expressionType, expression);
					key = ((TDataInput) taskParameter).getName();

				} else {
					contextParameter = assign.getTo();
					key = extractExpression(contextParameter);
					value = new DataParameter(ExpressionType.VARIABLE_NAME, ((TDataOutput) taskParameter).getName());

				}
				parameters.put(key, value);

			}
		}

		return parameters;
	}

	/**
	 * Extract expression from TExpression.
	 * 
	 * @param expression
	 *            the expression
	 * @return the string
	 */
	private String extractExpression(final TExpression expression) {

		final StringBuilder fullExpression = new StringBuilder();
		final List<Serializable> serializableList = expression.getContent();

		for (final Serializable exp : serializableList) {
			fullExpression.append(exp.toString());
		}

		return fullExpression.toString();

	}

	/**
	 * Adds the script task to execution list.
	 * 
	 * @param tScriptTask
	 *            the t script task
	 * @param parentBlock
	 *            the parent block
	 * @return the script task
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private ScriptTask addScriptTaskToExecutionList(final TScriptTask tScriptTask, final ExecutionBlock parentBlock)
			throws BPMNCompilerException {

		final TScript tScript = tScriptTask.getScript();

		if (tScript == null || tScript.getContent().isEmpty()) {
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SCRIPT_REQUIRED.getError(),
					String.format(OrchestratorErrorCode.BPMN_SCRIPT_REQUIRED.getMessage(), tScriptTask.getName()));
		}

		final StringBuilder script = new StringBuilder();

		for (final Object sobj : tScript.getContent()) {
			script.append(sobj.toString());
		}

		final ScriptTask scriptTask = new ScriptTask(script.toString());
		scriptTask.setId(tScriptTask.getId());
		scriptTask.setName(tScriptTask.getName());

		if (!tScriptTask.isIsForCompensation()) {
			setCompensateEvents(scriptTask);
		}

		setLoopCharacteristics(tScriptTask.getLoopCharacteristics(), scriptTask);

		parentBlock.getExecutionList().add(scriptTask);

		return scriptTask;
	}

	/**
	 * Sets the compensate events.
	 * 
	 * @param task
	 *            the new compensate events
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private void setCompensateEvents(final AbstractElement task) throws BPMNCompilerException {

		final List<TBoundaryEvent> events = _boundaryEventMap.get(task.getId());

		if (events != null) {
			final ExecutionBlock compensateBlock = new ExecutionBlock(TaskType.COMPENSATION_BLOCK);
			compensateBlock.setName("Compensation");
			task.setCompensationBlock(compensateBlock);

			final TBoundaryEvent boundaryEvent = events.get(0);
			final TAssociation association = _associationMap.get(boundaryEvent.getId());

			if (association == null) {
				LOGGER.error(String.format(OrchestratorErrorCode.COMPENSATION_ERROR.getMessage(), task.getName(),
						boundaryEvent.getId()));
				throw new BPMNCompilerException(OrchestratorErrorCode.COMPENSATION_ERROR.getError(), String.format(
						OrchestratorErrorCode.COMPENSATION_ERROR.getMessage(), task.getName(), boundaryEvent.getId()));
			}
			final JAXBElement<? extends TFlowElement> token = _lexer.getTokenMap()
					.get(association.getTargetRef().getLocalPart());

			if (token.getDeclaredType().equals(TServiceTask.class)) {
				addServiceTaskToExecutionList((TServiceTask) token.getValue(), compensateBlock);
			} else if (token.getDeclaredType().equals(TScriptTask.class)) {
				addScriptTaskToExecutionList((TScriptTask) token.getValue(), compensateBlock);
			}

		}

	}

	/**
	 * Gets the root execution block.
	 * 
	 * @return the root execution block
	 */
	public ExecutionBlock getRootExecutionBlock() {
		return _rootBlock;
	}

	/**
	 * Gets the data item map.
	 * 
	 * @return the data item map
	 */
	public Map<String, String> getDataItemMap() {
		return _dataItemMap;
	}
}
