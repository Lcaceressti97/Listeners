package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants;

/**
 * Enum Attribute. This class provides an enum with the atributes type, action
 * and method; for each operation.
 *
 * @author Gary Gonzalez Zepeda
 * @version 2.0.0
 * @since 28/05/2018
 */
public enum Attribute {

	/** Attribute that determine CHECK_DEFAULT. */
	CHECK_DEFAULT("CheckDefault", "query", "normal"),

	/** Attribute that determine GET_ACTIVE_LOAN_BY_CLIENT. */
	GET_ACTIVE_LOAN_BY_CLIENT("GetActiveLoansbyClient", "query", "normal"),

	/** Attribute that determine GET_PAID_LOAN_BY_CLIENT. */
	GET_PAID_LOAN_BY_CLIENT("GetPaidLoansbyClient", "query", "normal"),

	/** Attribute that determine GET_PAID_LOAN_DETAILS_BY_CLIENT. */
	GET_PAID_LOAN_DETAILS_BY_CLIENT("GetPaidLoansDetailsbyClient", "query", "normal"),

	/** Attribute that determine GET_SCORING. */
	GET_SCORING("GetScoring", "query", "normal"),

	/** Attribute that determine GET_TOTAL_DEBT. */
	GET_TOTAL_DEBT("GetTotalDebt", "query", "normal"),

	/** Attribute that determine REGISTER_LOAN. */
	REGISTER_LOAN("RegisterLoan", "transaction", "param_string"),

	/** Attribute that determine REGISTER_LOAN_RECOVERY. */
	REGISTER_LOAN_RECOVERY("RegisterLoanRecovery", "transaction", "param_string"),

	/** Attribute that determine GET_FAMILIES. */
	GET_FAMILIES("GetFamilies", "query", "normal"),

	/** Attribute that determine RECYCLE_SUBSCRIBER. */
	RECYCLE_SUBSCRIBER("RecycleSubscriber", "transaction", "normal"),

	/** Attribute that determine CHANGE_NUMBER. */
	CHANGE_NUMBER("ChangeNumber", "transaction", "normal"),

	/** Attribute that determine CANCEL_LOAN. */
	CANCEL_LOAN("CancelLoan", "transaction", "normal"),

	/** Attribute that determine CANCEL_LOAN_RECOVERY. */
	CANCEL_LOAN_RECOVERY("CancelLoanRecovery", "transaction", "normal"),

	/** Attribute that determine GET_ACTIVE_LOAN_DETAILS_BY_CLIENT. */
	GET_ACTIVE_LOAN_DETAILS_BY_CLIENT("GetActiveLoansDetailsbyClient", "query", "normal"),

	/** Attribute that determine REGISTER_DEFAULT_SCORING. */
	REGISTER_DEFAULT_SCORING("RegisterDefaultScoring", "transaction", "normal"),

	/** Attribute that determine CHANGE_STATUS. */
	CHANGE_STATUS("changeStatus", "transaction", "normal");

	/** Attribute that determine type. */
	private final String type;

	/** Attribute that determine action. */
	private final String action;

	/** Attribute that determine method. */
	private final String method;

	/**
	 * Instantiates a new attribute.
	 *
	 * @param type
	 *            the type
	 * @param action
	 *            the action
	 * @param method
	 *            the method
	 */
	private Attribute(final String type, final String action, final String method) {
		this.type = type;
		this.action = action;
		this.method = method;
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * Gets the action.
	 *
	 * @return the action
	 */
	public String getAction() {
		return action;
	}

	/**
	 * Gets the method.
	 *
	 * @return the method
	 */
	public String getMethod() {
		return method;
	}

}
