package hn.com.tigo.josm.orchestrator.ms.driver.queries;

/**
 * This class has the necessary queries for the insertion, updating, get and delete of the data in the databases.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 5/06/2018 10:12:42 AM 2018
 */
public final class MasterStatusQueries {

	/** Attribute that determine a Constant of INSERT_SUBSCRIBER. */
	public static final String INSERT_SUBSCRIBER = "insert into ms.subscriber (id_client, created, state, subscriber_number, client_type) values (?,toTimestamp(now()), 1, ?, ?)";
	
	/** Attribute that determine a Constant of INSERT_SUBSCRIBER_HISTORY. */
	public static final String INSERT_SUBSCRIBER_HISTORY = "insert into ms.subscriber_history (id_client, created, state, subscriber_number, client_type) values (?,toTimestamp(now()), 1, ?, ?)";

	/** Attribute that determine a Constant of INSERT_SUBSCRIBER_PROFILE. */
	public static final String INSERT_SUBSCRIBER_PROFILE = "insert into ms.subscriber_profile (subscriber_number, register_date, profile_type, profile, attribute, value, comments, transaction_id) values (?, toTimestamp(now()), ?, ?, ?, ?, ?, ?)";

	/** Attribute that determine a Constant of INSERT_SUBSCRIBER_PROFILE_DETAIL. */
	public static final String INSERT_SUBSCRIBER_PROFILE_DETAIL = "insert into ms.subscriber_profile_detail (subscriber_number, register_date, profile_type, profile, attribute, value, comments, transaction_id) values (?, toTimestamp(now()), ?, ?, ?, ?, ?, ?)";
	
	/** Attribute that determine a Constant of INSERT_SUBSCRIBER_PROFILE_UNIQUE. */
	public static final String INSERT_SUBSCRIBER_PROFILE_UNIQUE = "insert into ms.subscriber_profile_unique (subscriber_number, register_date, profile_type, profile, attribute, value, comments, transaction_id) values (?, toTimestamp(now()), ?, ?, ?, ?, ?, ?)";
	
	/** Attribute that determine a Constant of INSERT_SUBSCRIBER_PROFILE_HISTORY. */
	public static final String INSERT_SUBSCRIBER_PROFILE_HISTORY = "insert into ms.subscriber_profile_history (subscriber_number, register_date, profile_type, profile, attribute, value, comments, transaction_id) values (?, toTimestamp(now()), ?, ?, ?, ?, ?, ?)";
	
	/** Attribute that determine a Constant of GET_SUBSCRIBER. */
	public static final String GET_SUBSCRIBER = "SELECT * FROM ms.active_subscriber WHERE state in (1,2,3,4,5,6,7,8,9,10) AND subscriber_number = ?";
	
	/** Attribute that determine a Constant of GET_SUBSCRIBER_PROFILES. */
	public static final String GET_SUBSCRIBER_PROFILES_DETAIL = "select * from ms.subscriber_profile_detail where subscriber_number = ? ";
	
	/** Attribute that determine a Constant of GET_SUBSCRIBER_PROFILES_UNIQUE. */
	public static final String GET_SUBSCRIBER_PROFILES_UNIQUE = "select * from ms.subscriber_profile_unique where subscriber_number = ? ";
	
	/** Attribute that determine a Constant of GET_SUBSCRIBER_PROFILES_DETAIL_BY_ATTRIBUTE. */
	public static final String GET_SUBSCRIBER_PROFILES_DETAIL_BY_ATTRIBUTE = "select * from ms.subscriber_profile_detail where subscriber_number = ? and profile = ?";
	
	/** Attribute that determine a Constant of GET_SUBSCRIBER_BY_PROFILES. */
	public static final String GET_SUBSCRIBER_BY_PROFILES = "select * from ms.subscriber_profile where subscriber_number=?";
	
	/** Attribute that determine a Constant of GET_ATTRIBUTES_VALUES. */
	public static final String GET_ATTRIBUTES_VALUES = "select * from ms.subscriber_profile where subscriber_number = ? and profile=? and attribute = ? order by profile DESC, attribute DESC, register_date DESC limit 1";
	
	/** Attribute that determine a Constant of UPDATE_SUBSCRIBER_STATE. */
	public static final String UPDATE_SUBSCRIBER_STATE = "update ms.subscriber set state = ? where subscriber_number = ?";
	
	/** Attribute that determine a Constant of DELETE_SUBSCRIBER. */
	public static final String DELETE_SUBSCRIBER = "delete from ms.subscriber where subscriber_number = ?";
	
	/** Attribute that determine a Constant of DELETE_SUBSCRIBER_PROFILE. */
	public static final String DELETE_SUBSCRIBER_PROFILE = "delete from ms.subscriber_profile where subscriber_number = ?";
	
	/** Attribute that determine a Constant of DELETE_SUBSCRIBER_PROFILE_DETAIL. */
	public static final String DELETE_SUBSCRIBER_PROFILE_DETAIL = "delete from ms.subscriber_profile_detail where subscriber_number = ?";
	
	/** Attribute that determine a Constant of DELETE_SUBSCRIBER_PROFILE_UNIQUE. */
	public static final String DELETE_SUBSCRIBER_PROFILE_UNIQUE = "delete from ms.subscriber_profile_unique where subscriber_number = ?";

	/**
	 * Instantiates a new master status queries.
	 */
	private MasterStatusQueries() {
	}

}
