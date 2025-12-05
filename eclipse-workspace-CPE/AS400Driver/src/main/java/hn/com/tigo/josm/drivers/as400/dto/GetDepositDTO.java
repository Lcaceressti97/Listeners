package hn.com.tigo.josm.drivers.as400.dto;

import hn.com.tigo.josm.persistence.core.Entity;

/**
 * This class is a DTO for querying V4STCD.V1DEPGAP table from AS400 system.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 30/03/2017
 */
public class GetDepositDTO implements Entity {

	/** The codePlan . */
	private String codePlan;

	/** The deposit . */
	private double deposit;

	/**
	 * @return the codePlan
	 */
	public final String getCodePlan() {
		return codePlan;
	}

	/**
	 * @param codePlan the codePlan to set
	 */
	public final void setCodePlan(String codePlan) {
		this.codePlan = codePlan;
	}

	/**
	 * @return the deposit
	 */
	public final double getDeposit() {
		return deposit;
	}

	/**
	 * @param deposit the deposit to set
	 */
	public final void setDeposit(double deposit) {
		this.deposit = deposit;
	}
	

}
