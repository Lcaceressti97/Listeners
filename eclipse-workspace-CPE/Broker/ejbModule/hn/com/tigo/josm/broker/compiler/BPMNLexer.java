package hn.com.tigo.josm.broker.compiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.bpmn.semantic.TArtifact;
import hn.com.tigo.josm.common.bpmn.semantic.TAssociation;
import hn.com.tigo.josm.common.bpmn.semantic.TBoundaryEvent;
import hn.com.tigo.josm.common.bpmn.semantic.TDataInput;
import hn.com.tigo.josm.common.bpmn.semantic.TDataObject;
import hn.com.tigo.josm.common.bpmn.semantic.TDataOutput;
import hn.com.tigo.josm.common.bpmn.semantic.TDefinitions;
import hn.com.tigo.josm.common.bpmn.semantic.TEndEvent;
import hn.com.tigo.josm.common.bpmn.semantic.TError;
import hn.com.tigo.josm.common.bpmn.semantic.TExclusiveGateway;
import hn.com.tigo.josm.common.bpmn.semantic.TFlowElement;
import hn.com.tigo.josm.common.bpmn.semantic.TFlowNode;
import hn.com.tigo.josm.common.bpmn.semantic.TItemDefinition;
import hn.com.tigo.josm.common.bpmn.semantic.TProcess;
import hn.com.tigo.josm.common.bpmn.semantic.TRootElement;
import hn.com.tigo.josm.common.bpmn.semantic.TScriptTask;
import hn.com.tigo.josm.common.bpmn.semantic.TSequenceFlow;
import hn.com.tigo.josm.common.bpmn.semantic.TServiceTask;
import hn.com.tigo.josm.common.bpmn.semantic.TStartEvent;
import hn.com.tigo.josm.common.bpmn.semantic.TTask;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;
import hn.com.tigo.josm.common.exceptions.enumerators.OrchestratorErrorCode;

/**
 * The class BPMNLexer contains the <Usage of this class> for Broker project.
 *
 * @author Igor Zelaya
 * @version 1.0.0
 * @since Jul 5, 2017
 */
public class BPMNLexer {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(BPMNLexer.class);

	/** Attribute that determine _temporaryVisit. */
	private Map<String, Boolean> _temporaryVisit;

	/** Attribute that determine _tokenMap. */
	private Map<String, JAXBElement<? extends TFlowElement>> _tokenMap;

	/** The id map. */
	private Map<String, JAXBElement<? extends TFlowElement>> _idTokenMap;

	/** The lexems. */
	private Map<Class<? extends TFlowElement>, Class<? extends TFlowElement>> _lexems;

	/** The start. */
	private JAXBElement<? extends TFlowElement> start;

	/** Attribute that determine _associationMap. */
	private Map<String, TAssociation> _associationMap;

	/** Attribute that determine _boundaryEventMap. */
	private Map<String, List<TBoundaryEvent>> _boundaryEventMap;

	/** Attribute that determine _dataItemMap. */
	private Map<String, String> _dataItemMap;

	/** Attribute that determine _dataItemMap. */
	private Map<String, String> _itemDefenitionMap;

	/** Attribute that determine _errorMap. */
	private Map<String, TError> _errorMap;

	/** The element map. */
	private Map<String, Element> _elementMap;

	/** The max. */
	private int max;

	/** The root element. */
	private Element _rootElement;

	/**
	 * Instantiates a new BPMN lexer.
	 *
	 * @param definitions
	 *            the definitions
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public BPMNLexer(TDefinitions definitions) throws BPMNCompilerException {
		_elementMap = new HashMap<String, Element>();
		_associationMap = new HashMap<String, TAssociation>();
		_boundaryEventMap = new HashMap<String, List<TBoundaryEvent>>();
		_dataItemMap = new HashMap<String, String>();
		_itemDefenitionMap = new HashMap<String, String>();
		_errorMap = new HashMap<String, TError>();
		_tokenMap = new HashMap<String, JAXBElement<? extends TFlowElement>>();
		_idTokenMap = new HashMap<String, JAXBElement<? extends TFlowElement>>();
		_temporaryVisit = new HashMap<String, Boolean>();
		_lexems = new HashMap<Class<? extends TFlowElement>, Class<? extends TFlowElement>>();
		_lexems.put(TStartEvent.class, TStartEvent.class);
		_lexems.put(TEndEvent.class, TEndEvent.class);
		_lexems.put(TSequenceFlow.class, TSequenceFlow.class);
		_lexems.put(TScriptTask.class, TScriptTask.class);
		_lexems.put(TExclusiveGateway.class, TExclusiveGateway.class);
		_lexems.put(TServiceTask.class, TServiceTask.class);
		_lexems.put(TBoundaryEvent.class, TBoundaryEvent.class);

		loadFlowElementsMap(definitions);

	}

	/**
	 * Gets the bpmn size.
	 *
	 * @return the bpmn size
	 */
	public int getBpmnSize() {
		return _tokenMap.size();
	}

	/**
	 * Gets the max nested gateways.
	 *
	 * @return the max nested gateways
	 */
	public int getMaxNestedGateways() {
		return max;
	}

	/**
	 * Analyze.
	 *
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public void analyze() throws BPMNCompilerException {
		_rootElement = new Element();
		final Element startElement = loadTokensList(start);
		_rootElement.addChild(startElement);
		max = startElement.getWeight();
	}

	/**
	 * Load tokens list.
	 *
	 * @param token
	 *            the token
	 * @return the element
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private Element loadTokensList(final JAXBElement<? extends TFlowElement> token) throws BPMNCompilerException {
		Element e = new Element();

		if (_temporaryVisit.containsKey(token.getValue().getId())) {
			return _elementMap.get(token.getValue().getId());
		}
		_elementMap.put(token.getValue().getId(), e);
		_temporaryVisit.put(token.getValue().getId(), Boolean.TRUE);
		if (_lexems.get(token.getDeclaredType()) == null) {
			throw new BPMNCompilerException(0, "Syntax Error");
		}
		if (token.getDeclaredType().equals(TStartEvent.class)) {
			final TFlowNode start = (TFlowNode) token.getValue();
			final List<QName> outgoing = start.getOutgoing();
			if (outgoing.isEmpty()) {
				final String message = String.format(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getMessage(),
						token.getValue().getId());
				LOGGER.error(message);
				throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getError(), message);
			}
			for (final QName name : outgoing) {
				final JAXBElement<? extends TFlowElement> t = _tokenMap.get(name.getLocalPart());
				final Element childElement = loadTokensList(t);
				e.addChild(childElement);
				e.setFlowElement(token);
			}
		} else if (token.getDeclaredType().equals(TSequenceFlow.class)) {
			final TSequenceFlow sequenceFlow = (TSequenceFlow) token.getValue();
			final TFlowElement target = (TFlowElement) sequenceFlow.getTargetRef();
			final JAXBElement<? extends TFlowElement> t = _tokenMap.get(target.getId());
			final Element childElement = loadTokensList(t);
			e.addChild(childElement);
			e.setFlowElement(token);

		} else if (token.getDeclaredType().equals(TServiceTask.class)) {
			final TServiceTask serviceTask = (TServiceTask) token.getValue();
			final List<QName> outgoing = serviceTask.getOutgoing();

			if (!serviceTask.isIsForCompensation() && outgoing.isEmpty()) {
				final String message = String.format(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getMessage(),
						token.getValue().getId());
				LOGGER.error(message);
				throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getError(), message);
			}

			for (final QName name : outgoing) {
				final JAXBElement<? extends TFlowElement> t = _tokenMap.get(name.getLocalPart());
				final Element childElement = loadTokensList(t);
				e.addChild(childElement);
				e.setFlowElement(token);
			}
		} else if (token.getDeclaredType().equals(TScriptTask.class)) {
			final TScriptTask scriptTask = (TScriptTask) token.getValue();
			final List<QName> outgoing = scriptTask.getOutgoing();

			if (outgoing.isEmpty()) {
				final String message = String.format(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getMessage(),
						token.getValue().getId());
				LOGGER.error(message);
				throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getError(), message);
			}

			for (final QName name : outgoing) {
				final JAXBElement<? extends TFlowElement> t = _tokenMap.get(name.getLocalPart());
				final Element childElement = loadTokensList(t);
				e.addChild(childElement);
				e.setFlowElement(token);
			}
		} else if (token.getDeclaredType().equals(TExclusiveGateway.class)) {
			final TExclusiveGateway gateway = (TExclusiveGateway) token.getValue();
			final List<QName> outgoing = gateway.getOutgoing();

			if (outgoing.isEmpty()) {
				final String message = String.format(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getMessage(),
						token.getValue().getId());
				LOGGER.error(message);
				throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getError(), message);
			}

			for (final QName name : outgoing) {
				final JAXBElement<? extends TFlowElement> t = _tokenMap.get(name.getLocalPart());
				final Element childElement = loadTokensList(t);
				e.addChild(childElement);
				e.setFlowElement(token);
			}
		} else if (token.getDeclaredType().equals(TEndEvent.class)) {
			e.setFlowElement(token);
		}
		_elementMap.put(token.getValue().getId(), e);
		return e;
	}

	/**
	 * Load flow elements map.
	 *
	 * @param defs
	 *            the defs
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private void loadFlowElementsMap(final TDefinitions defs) throws BPMNCompilerException {

		for (final JAXBElement<? extends TRootElement> rootElement : defs.getRootElement()) {

			if (rootElement.getDeclaredType().equals(TItemDefinition.class)) {
				final TItemDefinition itemDefinition = (TItemDefinition) rootElement.getValue();
				_itemDefenitionMap.put(itemDefinition.getId(), itemDefinition.getStructureRef().getLocalPart());
			} else if (rootElement.getDeclaredType().equals(TError.class)) {
				final TError error = (TError) rootElement.getValue();
				_errorMap.put(error.getId(), error);
			} else if (rootElement.getDeclaredType().equals(TProcess.class)) {
				final TProcess processElement = (TProcess) rootElement.getValue();
				for (final JAXBElement<? extends TArtifact> artifact : processElement.getArtifact()) {
					if (artifact.getDeclaredType().equals(TAssociation.class)) {
						final TAssociation association = (TAssociation) artifact.getValue();
						if (association.getSourceRef() != null) {
							_associationMap.put(association.getSourceRef().getLocalPart(), association);
						} else {
							final String message = "Bad compensation association in association: <%s>";
							LOGGER.error(String.format(message, association.getId()));
							throw new BPMNCompilerException(OrchestratorErrorCode.COMPENSATION_ERROR.getError(),
									String.format(message, association.getId()));
						}
					}
				}
				// Get process dataInput and dataOuput objects
				if (processElement.getIoSpecification() != null) {

					// Get process dataInput
					if (processElement.getIoSpecification().getDataInput() != null) {
						for (final TDataInput dataInput : processElement.getIoSpecification().getDataInput()) {
							if (dataInput.getItemSubjectRef() != null
									&& _itemDefenitionMap.containsKey(dataInput.getItemSubjectRef().getLocalPart())) {
								_dataItemMap.put(dataInput.getName(),
										_itemDefenitionMap.get(dataInput.getItemSubjectRef().getLocalPart()));
							}
						}

					}

					if (processElement.getIoSpecification().getDataOutput() != null) {
						for (final TDataOutput dataOutput : processElement.getIoSpecification().getDataOutput()) {
							if (dataOutput.getItemSubjectRef() != null
									&& _itemDefenitionMap.containsKey(dataOutput.getItemSubjectRef().getLocalPart())) {
								_dataItemMap.put(dataOutput.getName(),
										_itemDefenitionMap.get(dataOutput.getItemSubjectRef().getLocalPart()));
							}
						}
					}
				}

				for (final JAXBElement<? extends TFlowElement> flowElement : processElement.getFlowElement()) {

					if (!_idTokenMap.containsKey(flowElement.getValue().getId())) {
						_idTokenMap.put(flowElement.getValue().getId(), flowElement);
					} else {
						final String message = String.format(OrchestratorErrorCode.BPMN_DUPLICATE_ID.getMessage(),
								flowElement.getValue().getId());
						LOGGER.error(message);
						throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_DUPLICATE_ID.getError(), message);
					}

					if (flowElement.getDeclaredType().equals(TStartEvent.class)) {
						if (start != null) {
							throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_DUPLICATE_EVENTS.getError(),
									String.format(OrchestratorErrorCode.BPMN_DUPLICATE_EVENTS.getMessage()));

						}
						start = flowElement;
					} else if (flowElement.getDeclaredType().equals(TBoundaryEvent.class)) {
						final TBoundaryEvent boundaryEvent = (TBoundaryEvent) flowElement.getValue();
						List<TBoundaryEvent> events = _boundaryEventMap
								.get(boundaryEvent.getAttachedToRef().getLocalPart());
						if (events == null) {
							events = new ArrayList<TBoundaryEvent>();
							_boundaryEventMap.put(boundaryEvent.getAttachedToRef().getLocalPart(), events);

						}
						events.add(boundaryEvent);

					} else if (flowElement.getDeclaredType().equals(TDataObject.class)) {
						final TDataObject dataObject = (TDataObject) flowElement.getValue();

						if (dataObject.getItemSubjectRef() != null
								&& _itemDefenitionMap.containsKey(dataObject.getItemSubjectRef().getLocalPart())) {
							_dataItemMap.put(dataObject.getName(),
									_itemDefenitionMap.get(dataObject.getItemSubjectRef().getLocalPart()));
						}

					} else {
						this.analyzeIncoming(flowElement);
						_tokenMap.put(flowElement.getValue().getId(), flowElement);

					}
				}

			}
		}

	}

	/**
	 * Analyze incoming.
	 *
	 * @param token
	 *            the token
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private void analyzeIncoming(final JAXBElement<? extends TFlowElement> token) throws BPMNCompilerException {
		if (token.getDeclaredType().equals(TTask.class)) {
			final TTask tTask = (TTask) token.getValue();
			final List<QName> incoming = tTask.getIncoming();
			if (incoming == null || incoming.isEmpty()) {
				final String message = String.format(OrchestratorErrorCode.MALFORMED_ELEMENT.getMessage(),
						token.getValue().getId());
				LOGGER.error(message);
				throw new BPMNCompilerException(OrchestratorErrorCode.MALFORMED_ELEMENT.getError(), message);
			}
		} else if (token.getDeclaredType().equals(TScriptTask.class)) {
			final TScriptTask tScriptTask = (TScriptTask) token.getValue();
			boolean flag = true;
			boolean compensationFlag = false;
			for (Entry<String, TAssociation> element : _associationMap.entrySet()) {
				final TAssociation association = element.getValue();
				if (association.getTargetRef().getLocalPart().equals(tScriptTask.getId())) {
					flag = true;
					compensationFlag = true;
					break;
				} else {
					flag = false;
				}
			}

			if (!tScriptTask.isIsForCompensation()) {
				final List<QName> incoming = tScriptTask.getIncoming();
				if (compensationFlag) {
					final String message = String.format("Bad compensation association in task: <%s>",
							token.getValue().getId());
					LOGGER.error(message);
					throw new BPMNCompilerException(OrchestratorErrorCode.COMPENSATION_ERROR.getError(), message);
				}
				if (incoming == null || incoming.isEmpty()) {
					final String message = String.format(OrchestratorErrorCode.MALFORMED_ELEMENT.getMessage(),
							token.getValue().getId());
					LOGGER.error(message);
					throw new BPMNCompilerException(OrchestratorErrorCode.MALFORMED_ELEMENT.getError(), message);
				}
			} else {
				if (_associationMap.isEmpty() || !flag) {
					final String message = String.format("Bad compensation association in task: <%s>",
							token.getValue().getId());
					LOGGER.error(message);
					throw new BPMNCompilerException(OrchestratorErrorCode.COMPENSATION_ERROR.getError(), message);
				}
			}

		} else if (token.getDeclaredType().equals(TServiceTask.class)) {
			final TServiceTask tServiceTask = (TServiceTask) token.getValue();

			boolean flag = true;
			boolean compensationFlag = false;
			for (Entry<String, TAssociation> element : _associationMap.entrySet()) {
				final TAssociation association = element.getValue();
				if (association.getTargetRef().getLocalPart().equals(tServiceTask.getId())) {
					flag = true;
					compensationFlag = true;
					break;
				} else {
					flag = false;
				}
			}

			if (!tServiceTask.isIsForCompensation()) {
				final List<QName> incoming = tServiceTask.getIncoming();
				if (compensationFlag) {
					final String message = String.format("Bad compensation association in task: <%s>",
							token.getValue().getId());
					LOGGER.error(message);
					throw new BPMNCompilerException(OrchestratorErrorCode.COMPENSATION_ERROR.getError(), message);
				}
				if (incoming == null || incoming.isEmpty()) {
					final String message = String.format(OrchestratorErrorCode.MALFORMED_ELEMENT.getMessage(),
							token.getValue().getId());
					LOGGER.error(message);
					throw new BPMNCompilerException(OrchestratorErrorCode.MALFORMED_ELEMENT.getError(), message);
				}
			} else {
				if (_associationMap.isEmpty() || !flag) {
					final String message = String.format("Bad compensation association in task: <%s>",
							token.getValue().getId());
					LOGGER.error(message);
					throw new BPMNCompilerException(OrchestratorErrorCode.COMPENSATION_ERROR.getError(), message);
				}
			}

		} else if (token.getDeclaredType().equals(TExclusiveGateway.class)) {
			final TExclusiveGateway tExclusiveGateway = (TExclusiveGateway) token.getValue();
			final List<QName> incoming = tExclusiveGateway.getIncoming();
			if (incoming == null || incoming.isEmpty()) {
				final String message = String.format(OrchestratorErrorCode.MALFORMED_ELEMENT.getMessage(),
						token.getValue().getId());
				LOGGER.error(message);
				throw new BPMNCompilerException(OrchestratorErrorCode.MALFORMED_ELEMENT.getError(), message);
			}
		} else if (token.getDeclaredType().equals(TEndEvent.class)) {
			final TEndEvent tEndEvent = (TEndEvent) token.getValue();
			final List<QName> incoming = tEndEvent.getIncoming();
			if (incoming == null || incoming.isEmpty()) {
				final String message = String.format(OrchestratorErrorCode.MALFORMED_ELEMENT.getMessage(),
						token.getValue().getId());
				LOGGER.error(message);
				throw new BPMNCompilerException(OrchestratorErrorCode.MALFORMED_ELEMENT.getError(), message);
			}
		}
	}

	/**
	 * Reset.
	 */
	public void reset() {
		_elementMap = new HashMap<String, Element>();
		_temporaryVisit = new HashMap<String, Boolean>();
	}

	/**
	 * Next token.
	 *
	 * @param e
	 *            the e
	 * @return the element
	 */
	public Element nextToken(Element e) {
		return e.removeChild();
	}

	/**
	 * Gets the start.
	 *
	 * @return the start
	 */
	public JAXBElement<? extends TFlowElement> getStart() {
		return start;
	}

	/**
	 * Gets the root element.
	 *
	 * @return the root element
	 */
	public Element getRootElement() {
		return _rootElement;
	}

	/**
	 * Gets the token map.
	 *
	 * @return the token map
	 */
	public Map<String, JAXBElement<? extends TFlowElement>> getTokenMap() {
		return _tokenMap;
	}

	/**
	 * Gets the boundary event map.
	 *
	 * @return the boundary event map
	 */
	public Map<String, List<TBoundaryEvent>> getBoundaryEventMap() {
		return _boundaryEventMap;
	}

	/**
	 * Gets the association map.
	 *
	 * @return the association map
	 */
	public Map<String, TAssociation> getAssociationMap() {
		return _associationMap;
	}

	/**
	 * Gets the data item map.
	 *
	 * @return the data item map
	 */
	public Map<String, String> getDataItemMap() {
		return _dataItemMap;
	}

	/**
	 * Gets the error map.
	 *
	 * @return the error map
	 */
	public Map<String, TError> getErrorMap() {
		return _errorMap;
	}

	/**
	 * Gets the element map.
	 *
	 * @param flowElement
	 *            the flow element
	 * @return the element map
	 */
	public Element getElementMap(final JAXBElement<? extends TFlowElement> flowElement) {
		return _elementMap.get(flowElement.getValue().getId());
	}

}
