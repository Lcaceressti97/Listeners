package hn.com.tigo.amsys.common;

/**
 * Design class for attribute validation.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.1
 * @see
 * @since 9/05/2018 09:20:13 AM 2018
 */
public enum AmsysParameters {

	/** Attribute that determine NAMESPACE_URI. */
	NAMESPACE_URI_LOW_PROCESS("http://tigo.com/enterprise/amsysLowProcess/lowProcessService/v1/schema"),

	/** Attribute that determine BASIC_AMSYS_LOW_PROCESS_REQUEST. */
	BASIC_AMSYS_LOW_PROCESS_REQUEST("BasicAmsyslowProcessRequest"),

	/** Attribute that determine NAMESPACE_URI_INACTIVE_NUMBER. */
	NAMESPACE_URI_INACTIVE_NUMBER(
			"http://www.tigo.com/platform/activationsServices/getInactiveNumberByMSISDNRequest/v1/schema"),

	/** Attribute that determine GET_INACTIVE_NUMBER_BY_MSISDN_REQUEST. */
	GET_INACTIVE_NUMBER_BY_MSISDN_REQUEST("GetInactiveNumberByMSISDNRequest"),

	/** Attribute that determine BASIC_AMSYS_LOW_PROCESS_RESPONSE. */
	BASIC_AMSYS_LOW_PROCESS_RESPONSE("sch:BasicAmsyslowProcessResponse"),

	/** Attribute that determine GENERAL_RESPONSE. */
	GENERAL_RESPONSE_LOW_PROCESS("generalResponse"),

	/** Attribute that determine CODE. */
	CODE("code"),

	/** Attribute that determine UTI. */
	UTI("uti"),

	/** Attribute that determine STATUS. */
	STATUS("status"),

	/** Attribute that determine MESSAGE. */
	MESSAGE("message"),

	/** Attribute that determine GET_INACTIVE_NUMBER_BY_MSISDN_RESPONSE. */
	GET_INACTIVE_NUMBER_BY_MSISDN_RESPONSE("sch:GetInactiveNumberByMSISDNResponse"),

	/** Attribute that determine GENERAL_RESPONSE_INACTIVE_NUMBER. */
	GENERAL_RESPONSE_INACTIVE_NUMBER("gen:GeneralResponse"),

	/** Attribute that determine DETAILS_RESPONSE. */
	DETAILS_RESPONSE("sch:DetailsResponse"),

	/** Attribute that determine COUNTER. */
	COUNTER("sch:counter"),

	/** Attribute that determine CLIENTS. */
	CLIENTS("sch:clients"),

	/** Attribute that determine CLIENT. */
	CLIENT("sch1:client"),

	/** Attribute that determine ID. */
	ID("ID"),

	/** Attribute that determine ENDPOINT. */
	ENDPOINT("endpoint"),

	/** Attribute that determine USER. */
	USER("user"),

	/** Attribute that determine PASS. */
	PASS("pass"),

	/** Attribute that determine AMSYS_LOW_PROCESS. */
	AMSYS_LOW_PROCESS("AmsysLowProcess"),

	/** Attribute that determine ACTIVATIONS_SERVICES. */
	ACTIVATIONS_SERVICES("ActivationsServices"),

	/** Attribute that determine SCHEMA. */
	SCHEMA("Schema"),

	/** Attribute that determine WITH_SCHEMA. */
	WITH_SCHEMA("withSchema"),
	
	/** Attribute that determine BODY. */
	FAULT("env:Fault"),
	
	/** Attribute that determine FAULT_DETAIL. */
	FAULT_DETAIL("env:Detail");

	/** Attribute that determine value. */
	private final String value;

	/**
	 * Instantiates a new amsys parameters.
	 *
	 * @param value
	 *            the value
	 */
	private AmsysParameters(final String value) {
		this.value = value;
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
