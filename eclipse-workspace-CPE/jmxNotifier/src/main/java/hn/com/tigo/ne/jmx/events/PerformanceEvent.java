package hn.com.tigo.ne.jmx.events;

/**
 * PerformanceEvent.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 16/05/2018 02:03:56 PM 2018
 */
public class PerformanceEvent extends NotificationEvent {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that stores the flag sucess event. */
	private boolean sucess;

	/** Attribute that stores the _transactionInMillis. */
	private long transactionInMillis;

	/**
	 * Instantiates a new performance event.
	 */
	public PerformanceEvent() {
		super(NotificationEventType.PERFORMANCE);
	}
	
	/**
	 * Sets the result of the event.
	 *
	 * @param sucess
	 *            the sucess
	 * @param transactionInMillis
	 *            the transaction in millis
	 */
	public void setResult(final boolean sucess, final long transactionInMillis) {
		this.setSucess(sucess);
		this.setTransactionInMillis(transactionInMillis);
	}

	/**
	 * Checks if is sucess.
	 *
	 * @return true, if is sucess
	 */
	public boolean isSucess() {
		return sucess;
	}

	/**
	 * Sets the sucess.
	 *
	 * @param sucess
	 *            the new sucess
	 */
	public void setSucess(boolean sucess) {
		this.sucess = sucess;
	}

	/**
	 * Gets the transaction in millis.
	 *
	 * @return the transaction in millis
	 */
	public long getTransactionInMillis() {
		return transactionInMillis;
	}

	/**
	 * Sets the transaction in millis.
	 *
	 * @param transactionInMillis
	 *            the new transaction in millis
	 */
	public void setTransactionInMillis(long transactionInMillis) {
		this.transactionInMillis = transactionInMillis;
	}

}
