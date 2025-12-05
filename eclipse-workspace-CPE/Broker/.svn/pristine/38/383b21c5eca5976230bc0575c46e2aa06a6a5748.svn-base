package hn.com.tigo.josm.broker.test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.junit.Test;

import hn.com.tigo.josm.broker.common.AbstractTaskFactory;
import hn.com.tigo.josm.broker.common.MockTaskFactory;
import hn.com.tigo.josm.broker.compiler.BPMNLexer;
import hn.com.tigo.josm.broker.compiler.BPMNSyntax;
import hn.com.tigo.josm.broker.compiler.ExecutionBlockGenerator;
import hn.com.tigo.josm.broker.compiler.FileBPMNProvider;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;

/**
 * The class RecursiveBPMNParserTest contains the <Usage of this class> for
 * Broker project.
 *
 * @author Hector Sabillon
 * @version 1.0.0
 * @since Jul 5, 2017
 */
public class RecursiveBPMNParserTest {

	/** The Constant FILE. */
	private final static String FILE = "./src/test/resources/test.bpmn";

	/**
	 * Test compile.
	 * 
	 * @throws BPMNCompilerException
	 */
	@Test
	public void testCompile() {
		FileInputStream file = null;

		try {
			file = new FileInputStream(FILE);

			final FileBPMNProvider provider = new FileBPMNProvider();
			provider.setFile(file);

			final BPMNLexer lexer = new BPMNLexer(provider.loadBPMN());
			lexer.analyze();

			final BPMNSyntax syntax = new BPMNSyntax(lexer);
			syntax.analyze();

			final AbstractTaskFactory mock = new MockTaskFactory();
			final ExecutionBlockGenerator generator = new ExecutionBlockGenerator(provider, mock, lexer);
			generator.generate();

		} catch (FileNotFoundException | BPMNCompilerException e) {
			e.getStackTrace();
		}

	}
	
}
