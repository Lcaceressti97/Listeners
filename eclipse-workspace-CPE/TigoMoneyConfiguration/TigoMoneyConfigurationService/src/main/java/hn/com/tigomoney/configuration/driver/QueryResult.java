package hn.com.tigomoney.configuration.driver;

/**
 * The class QueryData contains the Query Result Structure for TigoMoneyConfigurationDriver project.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 12/10/2018
 */
public class QueryResult{

	/** The name. */
	private String name;

	/** The value. */
	private String value;

	/**
	 * Gets the Name of the query result column.
	 * @return the name
	 */
	public final String getName() {
		return name;
	}

	/**
	 * Sets the Name of the query result column.
	 * @param name the name to set
	 */
	public final void setName(final String name) {
		this.name = name;
	}

	/**
	 * Gets the Value of the query result column.
	 * @return the value
	 */
	public final String getValue() {
		return value;
	}

	/**
	 * Sets the Value of the query result column.
	 * @param value the value to set
	 */
	public final void setValue(final String value) {
		this.value = value;
	}
}