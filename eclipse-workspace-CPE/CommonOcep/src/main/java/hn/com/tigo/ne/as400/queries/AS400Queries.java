package hn.com.tigo.ne.as400.queries;

/**
 * AS400Queries.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 19/03/2018 09:03:01 AM 2018
 */
public final class AS400Queries {

	/** Attribute that determine a Constant of INSERT. */
	public static final String INSERT = "insert into ocep.as400 (transaction_id, trans_datetime_in, trans_datetime_out, subscriber, event, subevent, subscribertype, type_plan, annex, additional_params, response_code, response_description, external_transaction, retries, ip_host) values (?, ?, null, ?, ?, ?, ?, ?, ?, ?, -1, null, null, ?, ?)";

	/** Attribute that determine a Constant of GET_BY_TRANSACTION. */
	public static final String GET_BY_TRANSACTION = "select * from ocep.as400 where transaction_id = ?";

	/** Attribute that determine a Constant of UPDATE. */
	public static final String UPDATE = "update ocep.as400 set trans_datetime_out = ?, response_code=?, response_description=?, external_transaction=? where transaction_id = ?";
	
	/** Attribute that determine a Constant of UPDATE_RETRIES. */
	public static final String UPDATE_RETRIES = "update ocep.as400 set retries=? where transaction_id = ?";

	/**
	 * Instantiates a new AS 400 queries.
	 */
	private AS400Queries() {
	}

}
