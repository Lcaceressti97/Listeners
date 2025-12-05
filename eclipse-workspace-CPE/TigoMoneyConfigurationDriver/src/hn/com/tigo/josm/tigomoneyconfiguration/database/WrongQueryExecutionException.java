package hn.com.tigo.josm.tigomoneyconfiguration.database;

/**
 * The class WrongQueryExecutionException contains the Exception logic for TigoMoneyConfigurationDriver project.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since Apr 5, 2016
 */
public class WrongQueryExecutionException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new WrongQueryExecutionException error to handle Query's errors.
	 *
	 * @param error the error string.
	 */
	public WrongQueryExecutionException(final String error) {
		super(error);
	}

	/**
	 * Instantiates a new WrongQueryExecutionException error to handle Query's errors.
	 *
	 * @param error the error string.
	 * @param errorObj The Error object.
	 */
	public WrongQueryExecutionException(final String error, Throwable errorObj) {
		super(error, errorObj);
	}
}