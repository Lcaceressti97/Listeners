package hn.com.tigo.josm.broker.compiler;

import javax.xml.bind.JAXBElement;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.bpmn.semantic.TEndEvent;
import hn.com.tigo.josm.common.bpmn.semantic.TExclusiveGateway;
import hn.com.tigo.josm.common.bpmn.semantic.TFlowElement;
import hn.com.tigo.josm.common.bpmn.semantic.TScriptTask;
import hn.com.tigo.josm.common.bpmn.semantic.TSequenceFlow;
import hn.com.tigo.josm.common.bpmn.semantic.TServiceTask;
import hn.com.tigo.josm.common.bpmn.semantic.TStartEvent;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;
import hn.com.tigo.josm.common.exceptions.enumerators.OrchestratorErrorCode;

/**
 * The class BPMNSyntax contains the <Usage of this class> for Broker project.
 *
 * @author Igor Zelaya
 * @version 1.0.0
 * @since Jul 5, 2017
 */
public class BPMNSyntax {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(BPMNSyntax.class);

	/** The lexer. */
	private BPMNLexer _lexer;

	/**
	 * Instantiates a new BPMN syntax.
	 *
	 * @param lexer
	 *            the lexer
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public BPMNSyntax(BPMNLexer lexer) throws BPMNCompilerException {
		_lexer = lexer;
		_lexer.reset();
		_lexer.analyze();
	}

	/**
	 * Analyze.
	 *
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public void analyze() throws BPMNCompilerException {
		final Element element = _lexer.nextToken(_lexer.getRootElement());
		process(element);
	}

	/**
	 * Process.
	 *
	 * @param element
	 *            the element
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private void process(final Element element) throws BPMNCompilerException {
		if (element == null) {
			LOGGER.error(OrchestratorErrorCode.BPMN_START_EVENT_EXPECTED.getMessage());
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_START_EVENT_EXPECTED.getError(),
					OrchestratorErrorCode.BPMN_START_EVENT_EXPECTED.getMessage());
		}
		final JAXBElement<? extends TFlowElement> lookAhead = element.getFlowElement();
		if (lookAhead.getDeclaredType().equals(TStartEvent.class)) {
			final Element e = _lexer.nextToken(element);
			subprocess(e);

			if (_lexer.nextToken(e) != null) {
				LOGGER.error(OrchestratorErrorCode.BPMN_STATEMENT_RECAHED_PAST.getMessage());
				throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_STATEMENT_RECAHED_PAST.getError(),
						OrchestratorErrorCode.BPMN_STATEMENT_RECAHED_PAST.getMessage());
			}
		} else {
			LOGGER.error(OrchestratorErrorCode.BPMN_START_EVENT_EXPECTED.getMessage());
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_START_EVENT_EXPECTED.getError(),
					OrchestratorErrorCode.BPMN_START_EVENT_EXPECTED.getMessage());
		}
	}

	/**
	 * Multiple flow element.
	 *
	 * @param element
	 *            the element
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private void subprocess(final Element element) throws BPMNCompilerException {

		if (element == null) {
			LOGGER.error(OrchestratorErrorCode.BPMN_SUBPROCESS_EXPECTED.getMessage());
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SUBPROCESS_EXPECTED.getError(),
					OrchestratorErrorCode.BPMN_SUBPROCESS_EXPECTED.getMessage());
		}

		flowElement(element);
		final Element e = _lexer.nextToken(element);
		if (e != null) {
			subprocess(e);
		}
	}

	/**
	 * Flow element.
	 *
	 * @param element
	 *            the element
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private void flowElement(final Element element) throws BPMNCompilerException {

		if (element == null) {
			LOGGER.error(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getMessage());
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getError(),
					OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getMessage());
		}
		final JAXBElement<? extends TFlowElement> lookAhead = element.getFlowElement();

		if (lookAhead.getDeclaredType().equals(TSequenceFlow.class)) {
			element.setVisited(true);
			final Element e = _lexer.nextToken(element);
			if (!e.isVisited()) {
				statementElement(e);
			}

		} else {
			LOGGER.error(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getMessage());
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getError(),
					OrchestratorErrorCode.BPMN_SEQUIENCE_FLOW_EXPECTED.getMessage());
		}

	}

	/**
	 * Statement element.
	 *
	 * @param element
	 *            the element
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private void statementElement(final Element element) throws BPMNCompilerException {
		if (element == null) {
			LOGGER.error(OrchestratorErrorCode.BPMN_EXPECTED_TASK.getMessage());
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_EXPECTED_TASK.getError(),
					OrchestratorErrorCode.BPMN_EXPECTED_TASK.getMessage());
		}
		final JAXBElement<? extends TFlowElement> lookAhead = element.getFlowElement();
		if (lookAhead.getDeclaredType().equals(TEndEvent.class)) {
			element.setVisited(true);
			final Element e = _lexer.nextToken(element);
			if (e != null) {
				subprocess(e);
			}
		} else if (lookAhead.getDeclaredType().equals(TScriptTask.class)) {
			final TScriptTask scriptTask = (TScriptTask) lookAhead.getValue();
			if (!scriptTask.isIsForCompensation()) {
				element.setVisited(true);
				//LOGGER.info("Script ::::::: " + scriptTask.getName());
				final Element e = _lexer.nextToken(element);
				if (e != null) {
					subprocess(e);
				}
			}
		} else if (lookAhead.getDeclaredType().equals(TServiceTask.class)) {
			final TServiceTask serviceTask = (TServiceTask) lookAhead.getValue();
			if (!serviceTask.isIsForCompensation()) {
				element.setVisited(true);
				final Element e = _lexer.nextToken(element);
				if (e != null) {
					subprocess(e);
				}
			}
		} else if (lookAhead.getDeclaredType().equals(TExclusiveGateway.class)) {
			element.setVisited(true);
			while (element.getTotalChilds() > 0) {
				final Element e = _lexer.nextToken(element);
				//LOGGER.info("Gateway ::::::: " + lookAhead.getValue().getName());
				subprocess(e);
			}
		} else {
			LOGGER.error(OrchestratorErrorCode.BPMN_EXPECTED_TASK.getMessage());
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_EXPECTED_TASK.getError(),
					OrchestratorErrorCode.BPMN_EXPECTED_TASK.getMessage());
		}

	}

}
