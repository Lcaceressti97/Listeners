package hn.com.tigo.josm.orchestrator.adapter.tigomoney.test;

/**
 * The enumeration EnumTestTigoMoneyConfigurationAdapter contains the basic configuration for TigoMoneyConfigurationAdapter Testing.
 * @author Carlos Bejarano
 * @version 1.0.0
 * @since Jul 8, 2015
 */
public enum EnumTestTigoMoneyConfigurationAdapter {
	/** Constant that defines P_JOSM_JPA. */
	JOSM_JPA("TigoMoney", EnumTestTigoMoneyConfigurationAdapter.JPA),

	/** Constant that defines P_JOSM_JPA_JTA_MANAGED. */
	JOSM_JPA_JTA_MANAGED("TigoMoney.JtaManaged",
			EnumTestTigoMoneyConfigurationAdapter.JPA_JTA_MANAGED),

	/** Constant that defines P_JOSM_JPA_USER_NAME. */
	JOSM_JPA_USER_NAME("TigoMoney.UserName",
			EnumTestTigoMoneyConfigurationAdapter.JPA_USER_NAME),

	/** Constant that defines P_JOSM_JPA_PASSWORD. */
	JOSM_JPA_PASSWORD("TigoMoney.Password",
			EnumTestTigoMoneyConfigurationAdapter.JPA_PASSWORD),

	/** Constant that defines P_JOSM_JPA_JDBC_URL. */
	JOSM_JPA_JDBC_URL("TigoMoney.JdbcUrl",
			EnumTestTigoMoneyConfigurationAdapter.JPA_JDBC_URL),

	/** Constant that defines P_JOSM_JPA_JDBC_DRIVER. */
	JOSM_JPA_JDBC_DRIVER("TigoMoney.JdbcDriver",
			EnumTestTigoMoneyConfigurationAdapter.JPA_JDBC_DRIVER),

	/** Constant that defines JPA_JNDINAME. */
	P_JOSM_JPA_JNDINAME("TigoMoney.jndiName",
			EnumTestTigoMoneyConfigurationAdapter.JPA_JNDINAME);

	/** Attribute that determine _key. */
	private String _key;

	/* /** Attribute that determine action. */

	/** Attribute that determine _value. */
	private String _value;

	/** Constant that defines C_P_JOSM_JPA. */
	private static final String JPA = "new://Resource?type=DataSource";

	/** Constant that defines C_P_JOSM_JPA_JTA_MANAGED. */
	private static final String JPA_JTA_MANAGED = "true";

	/** Constant that defines C_P_JOSM_JPA_USER_NAME. */
	private static final String JPA_USER_NAME = "TIGO_MONEY";

	/** Constant that defines C_P_JOSM_JPA_PASSWORD. */
	private static final String JPA_PASSWORD = "T1g0Mon3y";

	/** Constant that defines C_P_JOSM_JPA_JDBC_URL. */
	private static final String JPA_JDBC_URL = "TIGO_MONEY@//192.168.159.52:1521/josmdb.celtel.net";

	/** Constant that defines C_P_JOSM_JPA_JDBC_DRIVER. */
	private static final String JPA_JDBC_DRIVER = "oracle.jdbc.OracleDriver";

	/** Constant that defines C_P_JOSM_JPA_JDBC_DRIVER. */
	private static final String JPA_JNDINAME = "java:comp/env/jdbc/tigomoney";

	/**
	 * Instantiates a new enumeration action.
	 * @param key the key
	 * @param value the value
	 */
	private EnumTestTigoMoneyConfigurationAdapter(final String key, final String value) {
		this._key = key;
		this._value = value;
	}

	/**
	 * Gets the action.
	 * @return the action
	 */
	public String getKey() {
		return this._key;
	}

	/**
	 * Gets the action.
	 * @return the action
	 */
	public String getValue() {
		return this._value;
	}
}