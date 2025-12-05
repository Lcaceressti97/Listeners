package hn.com.tigo.ne.common.exceptions;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.FaultHandler;

/**
 * NEFaultHandler.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 21/03/2018 03:25:24 PM 2018
 */
public class NEFaultHandler implements FaultHandler {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(NEFaultHandler.class);

	/**
	 * Instantiates a new NE fault handler.
	 */
	public NEFaultHandler() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.bea.wlevs.ede.api.FaultHandler#handleFault(java.lang.Throwable,
	 * java.lang.String[])
	 */
	@Override
	public void handleFault(Throwable throwable, String[] string) throws Throwable {
		LOGGER.error(
				new StringBuilder("FAULT HANDLER :: ").append(string.length).append(" - ")
						.append(throwable.getMessage()).append(" CAUSE :: ").append(throwable.getCause()).toString(),
				throwable);
	}

}
