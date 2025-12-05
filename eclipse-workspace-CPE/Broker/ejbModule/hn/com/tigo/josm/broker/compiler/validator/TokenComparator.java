/**
 * TokenComparator.java
 * Broker
 * Copyright (C) Tigo Honduras
*/
package hn.com.tigo.josm.broker.compiler.validator;

import java.io.Serializable;
import java.util.Comparator;

/**
 * TokenComparator.
 * 
 * Class that implements Comparator to define the order of a token.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version
 * @see
 * @since 27/03/2015 04:15:25 PM 2015
 */
class TokenComparator implements Comparator<Token>, Serializable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Compare.
	 *
	 * @param token1
	 *            the token 1
	 * @param token2
	 *            the token 2
	 * @return the int
	 */
	/*
	 * (non-Javadoc)
	 * 
	 * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
	 */
	@Override
	public int compare(final Token token1, final Token token2) {
		final int index1 = token1.getIndex();
		final int index2 = token2.getIndex();
		return index1 - index2;
	}

}
