/**
 * PersistenceTestConstants.java
 * Persistence
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.persistence.test;

/**
 * PersistenceTestConstants.
 *
 * @author Harold Castillo
 * @version 1.0
 * @since 13/05/2015 16:35:16
 */
public final class PersistenceTestConstants {

	/** Attribute that determine the insert statement. */
	public static final String INSERT = "INSERT INTO PROFILE_TYPE (ID_PROFILE_TYPE, NAME_PROFILE_TYPE, DESCRIPTION_PROFILE_TYPE) VALUES (?, ?, ?)";
	
	/** Attribute that determine the select statement. */
	public static final String SELECT = "SELECT ID_PROFILE_TYPE, NAME_PROFILE_TYPE, DESCRIPTION_PROFILE_TYPE FROM PROFILE_TYPE WHERE ID_PROFILE_TYPE = ?";
	
	/** Attribute that determine the update statement. */
	public static final String UPDATE = "UPDATE PROFILE_TYPE SET NAME_PROFILE_TYPE = ? WHERE ID_PROFILE_TYPE = ?";
	
	/** Attribute that determine the delete statement. */
	public static final String DELETE = "DELETE FROM PROFILE_TYPE WHERE ID_PROFILE_TYPE = ?";
	
	/** Attribute that determine a constant of the id profile type */
	public static final long ID_PROFILE_TYPE = 999999999;

	/** Attribute that determine a constant of the name profile type. */
	public static final String NAME_PROFILE_TYPE = "TEST NAME JUNIT";

	/** Attribute that determine a constant of the description profile type. */
	public static final String DESCRIPTION_PROFILE_TYPE = "TEST DESCRIPTION_ JUNIT";

	/** Attribute that determine a constant of the name profile type new. */
	public static final String NAME_PROFILE_TYPE_NEW = "TEST NAME JUNIT NEW";
	
	/** Attribute that determine a Constant with the data source name. */
	public static final String DATA_SOURCE = "java:openejb/Resource/MS_DS";
	
	/** Attribute that determine a MAVEN unit test constant*/
	/*
	public static final String MVN1_0_0 = "";
	/*/
	public static final String MVN1_0_0 = "-1.0.0";
	//*/
	
	/** Attribute that determine a constant of COMMON CONFIGURATION REMOTE. */
	public static final String COMMON_CONFIGURATION_REMOTE = "java:global/Common-Configuration"+MVN1_0_0
			+ "/ConfigurationJosm!hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote";
	
	public static final String SERVICE_SESSION = 
			"java:global/Persistence/ServiceSession!hn.com.tigo.josm.persistence.core.ServiceSession";
	
	/** Attribute that determine a constant with the uri of configuration. */
	public static final String URI_CONFIGURATION = "hn.com.tigo.persistence.partitions.";
	
	/** Attribute that determine a constant with the partitioning file name. */
	public static final String PARTITION_FILE = "Test";
	
	/**
	 * Instantiates a new persistence test constants.
	 */
	private PersistenceTestConstants() {
		
	}

}
