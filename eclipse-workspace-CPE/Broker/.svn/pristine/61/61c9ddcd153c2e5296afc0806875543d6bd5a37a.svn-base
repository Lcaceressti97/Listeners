/**
 * FileBPMNProvider.java
 * Broker
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.compiler;

import java.io.IOException;
import java.io.InputStream;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.broker.common.ObjectFactoryBroker;
import hn.com.tigo.josm.common.bpmn.semantic.TDefinitions;
import hn.com.tigo.josm.common.exceptions.BPMNCompilerException;
import hn.com.tigo.josm.common.exceptions.enumerators.OrchestratorErrorCode;

/**
 * FileBPMNProvider. Implement a Provider of files BPM.
 *
 * @author izelaya
 */
public final class FileBPMNProvider implements BPMNProvider {

	/**
	 * This attribute will store an instance of log4j for FileBPMNProvider
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(FileBPMNProvider.class);

	/** The object factory broker. */
	private ObjectFactoryBroker objectFactoryBroker = ObjectFactoryBroker.getInstance();

	/** The context. */
	private final JAXBContext _context;

	/** The factory. */
	private final XMLInputFactory factory;

	/** Attribute that determine _file. */
	private InputStream _file;

	/**
	 * Instantiates a new file bpmn provider.
	 *
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	public FileBPMNProvider() throws BPMNCompilerException {
		_context = objectFactoryBroker.getContext();
		factory = objectFactoryBroker.getFactory();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.broker.compiler.BPMNProvider#loadBPMN()
	 */
	@Override
	public TDefinitions loadBPMN() throws BPMNCompilerException {

		if (_file == null) {
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_PARSER_FILE_TASK.getError(),
					"Syntax Error. Cannot load BPMN symbols because File property is null.");
		}

		JAXBElement<TDefinitions> tDefinitions;
		XMLStreamReader reader = null;
		try {
			reader = factory.createXMLStreamReader(_file);
			final Unmarshaller unmarshaller = _context.createUnmarshaller();
			tDefinitions = unmarshaller.unmarshal(reader, TDefinitions.class);
		} catch (XMLStreamException | JAXBException e1) {			
			LOGGER.error(e1);
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_PARSER_FILE_TASK.getError(), OrchestratorErrorCode.BPMN_PARSER_FILE_TASK.getMessage());
		} finally {
			if (reader != null) {
				try {
					reader.close();
				} catch (XMLStreamException e) {					
					LOGGER.error(e);
					throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_PARSER_FILE_TASK.getError(), OrchestratorErrorCode.BPMN_PARSER_FILE_TASK.getMessage());
				}

			}

			this.closeInputStream();
		}

		return tDefinitions.getValue();
	}

	/**
	 * Close input stream.
	 *
	 * @throws BPMNCompilerException
	 *             the BPMN compiler exception
	 */
	private void closeInputStream() throws BPMNCompilerException {
		try {
			if (_file != null) {
				_file.close();
			}
		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new BPMNCompilerException(OrchestratorErrorCode.BPMN_PARSER_FILE_TASK.getError(),
					OrchestratorErrorCode.BPMN_PARSER_FILE_TASK.getMessage());
		}
	}

	/**
	 * Sets the file.
	 *
	 * @param file
	 *            the new file
	 */
	public void setFile(final InputStream file) {
		_file = file;
	}

	/**
	 * Gets the file.
	 *
	 * @return the file
	 */
	public InputStream getFile() {
		return _file;
	}
}
