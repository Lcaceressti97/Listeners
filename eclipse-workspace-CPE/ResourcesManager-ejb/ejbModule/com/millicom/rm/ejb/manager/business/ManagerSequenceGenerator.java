/*
 * Classname: ManagerSequenceGenerator.java
 * @version 2/05/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.manager.business;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.entity.enums.EnumSequence;
import com.millicom.rm.entity.util.SequenceGenerator;
import com.millicom.rm.interfaces.manager.business.IManagerSequenceGenerator;

/**
 * The Class ManagerSequenceGenerator.
 */
@Stateless(mappedName="managerSequenceGenerator")
public class ManagerSequenceGenerator implements IManagerSequenceGenerator {

	/**
	 * The em.
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;
	
	
	/**
	 * Next value.
	 *
	 * @param sequence
	 *            the sequence
	 * @return the long
	 */
	public Long nextValue(EnumSequence sequence){
		SequenceGenerator seq = findSequence(sequence);
		return seq.getCurrentVal() + NumberUtils.LONG_ONE;
	}
	
	/**
	 * Commit next value.
	 *
	 * @param sequence
	 *            the sequence
	 * @return the long
	 */
	public Long commitNextValue(EnumSequence sequence){
		
		SequenceGenerator seq = findSequence(sequence);
		seq.setCurrentVal(seq.getCurrentVal() + NumberUtils.LONG_ONE);
		seq =  em.merge(seq);
		
		return seq.getCurrentVal();
	}

	/**
	 * Find sequence.
	 *
	 * @param sequence
	 *            the sequence
	 * @return the sequence generator
	 */
	private SequenceGenerator findSequence(EnumSequence sequence) {
		SequenceGenerator seq = em.find(SequenceGenerator.class, sequence);
		
		if(seq == null){
			seq = new SequenceGenerator();
			seq.setName(sequence);
			seq.setCurrentVal(NumberUtils.LONG_ONE);
			
			em.persist(seq);
		}
		
		return seq;
	}

}
