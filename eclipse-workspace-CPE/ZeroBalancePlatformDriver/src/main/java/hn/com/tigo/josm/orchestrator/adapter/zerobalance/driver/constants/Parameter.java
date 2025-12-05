package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants;

/**
 * This class has the process parameters of the Zero Balance Driver asks.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 17/07/2018 08:16:04 AM 2018
 */
public enum Parameter {
	
	/** Attribute that determine LOANS_UPDATED. */
	LOANS_UPDATED("loansUpdated"),
	
	/** Attribute that determine NUMBER_OF_LOANS_UPDATED. */
	NUMBER_OF_LOANS_UPDATED("numberOfLoansUpdated"),
	
	/** Attribute that determine LOAN_CANCELLED. */
	LOAN_CANCELLED("loanCancelled"),
	
	/** Attribute that determine LOANS_CANCELLED. */
	LOANS_CANCELLED("loansCancelled"),
	
	/** Attribute that determine LOAN_RECOVERY_CANCELLED. */
	LOAN_RECOVERY_CANCELLED("loanRecoveryCancelled"),
	
	/** Attribute that determine NUMBER_OF_LOANS_CANCELLED. */
	NUMBER_OF_LOANS_CANCELLED("numberOfLoansCancelled"),
	
	/** Attribute that determine IS_DEFAULT. */
	IS_DEFAULT("isDefault"),
	
	/** Attribute that determine DEBT_AGE. */
	DEBT_AGE("DEBT_AGE","debtAge"),
	
	/** Attribute that determine DEBT_DATE. */
	DEBT_DATE("DEBT_DATE","debtDate"),
	
	/** Attribute that determine DEBT_AMOUNT. */
	DEBT_AMOUNT("DEBT_AMOUNT","debtAmount"),
	
	/** Attribute that determine LOANS. */
	LOANS("loans"),
	
	/** Attribute that determine ID_LOAN. */
	ID_LOAN("ID_LOAN","ID_PRESTAMO","idLoan"),
	
	/** Attribute that determine LOAN_ID. */
	LOAN_ID("loanId"),
	
	/** Attribute that determine DUE_AMOUNT. */
	DUE_AMOUNT("DUE_AMOUNT","SALDO","dueAmount"),
	
	/** Attribute that determine LOAN_DATE. */
	LOAN_DATE("LOAN_DATE","FECHA","loanDate"),
	
	/** Attribute that determine PRODUCT_ID. */
	PRODUCT_ID("PRODUCT_ID", "PRODUCTO","productId"),
	
	/** Attribute that determine LOAN_AMOUNT. */
	LOAN_AMOUNT("LOAN_AMOUNT","MONTO","loanAmount"),
	
	/** Attribute that determine LOAN_COMISSION. */
	LOAN_COMISSION("LOAN_COMISSION","COMISION","loanComission"),
	
	/** Attribute that determine ID_OLD_LOAN. */
	ID_OLD_LOAN("ID_OLD_LOAN","ID_PRESTAMO_OLD","idOldLoan"),
	
	/** Attribute that determine FAMILY. */
	FAMILY("FAMILY","FAMILIA_","family"),
	
	/** Attribute that determine FAMILIES. */
	FAMILIES("families"),
	
	/** Attribute that determine FAMILY_ID. */
	FAMILY_ID("FAMILY_ID","FAMILIA","familyId"),
	
	/** Attribute that determine FAMILY_NAME. */
	FAMILY_NAME("FAMILY_NAME","familyName"),
	
	/** Attribute that determine FAMILY_DESCRIPTION. */
	FAMILY_DESCRIPTION("FAMILY_DESCRIPTION","familyDescription"),
	
	/** Attribute that determine FAMILY_TYPE. */
	FAMILY_TYPE("FAMILY_TYPE","familyType"),
	
	/** Attribute that determine FAMILY_CATEGORY. */
	FAMILY_CATEGORY("FAMILY_CATEGORY","familyCategory"),
	
	/** Attribute that determine FAMILY_DEBT. */
	FAMILY_DEBT("familyDebt"),
	
	/** Attribute that determine FAMILY_SCORING. */
	FAMILY_SCORING("familyScoring"),
	
	/** Attribute that determine SCORING. */
	SCORING("scoring"),
	
	/** Attribute that determine INTERNAL_CODE. */
	INTERNAL_CODE("INTERNAL_CODE","internalCode"),
	
	/** Attribute that determine RECOVERIES. */
	RECOVERIES("recoveries"),
	
	/** Attribute that determine RECOVERY_ID. */
	RECOVERY_ID("ID_RECOVERY","recoveryId"),
	
	/** Attribute that determine RECOVERY_DATE. */
	RECOVERY_DATE("DATE_RECOVERY","recoveryDate"),
	
	/** Attribute that determine RECOVERY_TYPE. */
	RECOVERY_TYPE("TYPE_RECOVERY","recoveryType"),
	
	/** Attribute that determine RECOVERY_AMOUNT. */
	RECOVERY_AMOUNT("AMOUNT_RECOVERY","recoveryAmount"),
	
	/** Attribute that determine ACC_DEBT. */
	ACC_DEBT("accDebt"),
	
	/** Attribute that determine GLOBAL_DEBT. */
	GLOBAL_DEBT("globalDebt"),
	
	/** Attribute that determine GLOBAL. */
	GLOBAL("GLOBAL"),
	
	/** Attribute that determine REQUEST_MSISDN. */
	REQUEST_MSISDN("msisdn="),
	
	/** Attribute that determine REQUEST_AMOUNT. */
	REQUEST_AMOUNT("amount="),
	
	/** Attribute that determine REQUEST_COMISSION. */
	REQUEST_COMISSION("comission="),
	
	/** Attribute that determine REQUEST_TOTALDEBT. */
	REQUEST_TOTALDEBT("totalDebt="),
	
	/** Attribute that determine REQUEST_STATUS. */
	REQUEST_STATUS("status=0"),
	
	/** Attribute that determine REQUEST_TOTALDUE. */
	REQUEST_TOTALDUE("totalDue="),
	
	/** Attribute that determine REQUEST_PRODUCTID. */
	REQUEST_PRODUCTID("productId="),
	
	/** Attribute that determine REQUEST_FAMILYID. */
	REQUEST_FAMILYID("familyId="),
	
	/** Attribute that determine REQUEST_TRANSACTIONID. */
	REQUEST_TRANSACTIONID("transactionId="),
	
	/** Attribute that determine REQUEST_LOANID. */
	REQUEST_LOANID("loanId="),
	
	/** Attribute that determine REQUEST_CHARGETYPE. */
	REQUEST_CHARGETYPE("chargeType="),
	
	/** Attribute that determine REQUEST_CHARGEAMOUNT. */
	REQUEST_CHARGEAMOUNT("chargeAmount="),
	
	/** Attribute that determine GLOBAL_SCORING. */
	GLOBAL_SCORING("globalScoring"),
	
	/** Attribute that determine CANCELED. */
	CANCELED("CANCELADOS"),
	
	/** Attribute that determine VALUE. */
	VALUE("VALUE"),
	
	/** Attribute that determine UPDATED. */
	UPDATED("ACTUALIZADOS"),
	
	/** Attribute that determine TRUE. */
	TRUE("TRUE"),
	
	/** Attribute that determine FALSE. */
	FALSE("FALSE"),
	
	/** Attribute that determine SUCCESS. */
	SUCCESS("SUCCESS"),
	
	/** Attribute that determine FAILURE. */
	FAILURE("FAILURE"),
	
	/** Attribute that determine RESPONSE. */
	RESPONSE("response"),
	
	/** Attribute that determine RESPONSE_CODE. */
	RESPONSE_CODE("responseCode"),
	
	/** Attribute that determine RESPONSE_MESSAGE. */
	RESPONSE_MESSAGE("responseMessage"),
	
	/** Attribute that determine RESPONSE_STATUS. */
	RESPONSE_STATUS("status"),
	
	/** Attribute that determine RESPONSE_ERROR. */
	RESPONSE_ERROR("responseError"),
	
	/** Attribute that determine DESCRIPTION. */
	DESCRIPTION("description"),
	
	/** Attribute that determine RESPONSE_OK. */
	RESPONSE_OK("OK"),
	
	/** Attribute that determine CONFIG_JSON. */
	CONFIG_JSON("ZeroBalanceAdapter"),
	
	/** Attribute that determine URL. */
	URL("url"),
	
	/** Attribute that determine ENDPOINT. */
	ENDPOINT("endPoint");
	
	/** Attribute that determine name. */
	private String name;
	
	/** Attribute that determine spanishName. */
	private String spanishName;
	
	/** Attribute that determine value. */
	private String value;
	

	/**
	 * Instantiates a new parameter.
	 *
	 * @param value the value
	 */
	private Parameter(final String value) {
		this.value = value;
	}
	
	/**
	 * Instantiates a new parameter.
	 *
	 * @param name the name
	 * @param value the value
	 */
	private Parameter(final String name, final String value) {
		this.name = name;
		this.value=value;
	}
	
	/**
	 * Instantiates a new parameter.
	 *
	 * @param name the name
	 * @param spanishName the spanish name
	 * @param value the value
	 */
	private Parameter(final String name, final String spanishName, final String value) {
		this.name = name;
		this.spanishName = spanishName;
		this.value = value;
	}
	
	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * Gets the spanish name.
	 *
	 * @return the spanish name
	 */
	public String getSpanishName() {
		return spanishName;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

}
