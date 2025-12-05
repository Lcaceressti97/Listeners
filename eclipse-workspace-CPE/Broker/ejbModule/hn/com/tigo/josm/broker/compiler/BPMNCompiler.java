/**
 * BPMNCompiler.java
 * Broker
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.compiler;

import hn.com.tigo.josm.broker.business.TaskFactory;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;

/**
 * BPMN2.0 Compliant Compiler. Syntax (BNF): <br>
 * <br>
 * 
 * {@code <<PROCESS> ::= 'Start'<SUB_PROCESS> } <br>
 * <br>
 * {@code <SUB_PROCESS> ::= 'Flow'<ELEMENT> }
 * <br>
 * {@code <ELEMENT> ::= 'End' | 'End'<SUB_PROCESS> } <br>
 * <br>
 * {@code <ELEMENT> ::= 'Task' | 'Task'<SUB_PROCESS> }
 * <br>
 * {@code <ELEMENT> ::= 'Gateway'<SUB_PROCESS> }
 * 
 * @author izelaya
 *
 */
public class BPMNCompiler {

	/**
	 * Compile.
	 * 
	 * This method execute the compilation of BPM
	 *
	 * @param provider
	 *            the provider
	 * @param taskFactory
	 *            the task factory
	 * @return the BPMN lexer
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public ExecutionBlockGenerator compile(final BPMNProvider provider, final TaskFactory taskFactory) throws BPMNCompilerException {

		final BPMNLexer lexer = new BPMNLexer(provider.loadBPMN());
		lexer.analyze();
		
		final BPMNSyntax syntax = new BPMNSyntax(lexer);
		syntax.analyze();

		final ExecutionBlockGenerator generator = new ExecutionBlockGenerator(provider, taskFactory, lexer);

		return generator;

	}

}
