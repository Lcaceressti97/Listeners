/**
 * BPMNProvider.java
 * Broker
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.compiler;

import hn.com.tigo.josm.common.bpmn.semantic.TDefinitions;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;

/**
 * BPMNProvider. This interface should be implemented by the providers of bpm
 * files.
 *
 * @author izelaya
 */
public interface BPMNProvider {

	/**
	 * Load bpmn.
	 * 
	 * Load the bpm file as a TDefinitions type object declared in the BPMN 2.0 specification.
	 * 
	 * @return the object TDefinitions
	 * @throws BPMNCompilerException the BPMN compiler exception
	 */
	TDefinitions loadBPMN() throws BPMNCompilerException;
}
