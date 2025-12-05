/*
 * Classname: IManagerSequence.java
 * @version 2/05/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.entity.enums.EnumSequence;

/**
 * The Interface IManagerSequence.
 */
@Remote
public interface IManagerSequenceGenerator {
	
	/**
	 * Next value.
	 *
	 * @param sequence
	 *            the sequence
	 * @return the long
	 */
	Long nextValue(EnumSequence sequence);
	
	/**
	 * Commit next value.
	 *
	 * @param sequence
	 *            the sequence
	 * @return the long
	 */
	Long commitNextValue(EnumSequence sequence);

}
