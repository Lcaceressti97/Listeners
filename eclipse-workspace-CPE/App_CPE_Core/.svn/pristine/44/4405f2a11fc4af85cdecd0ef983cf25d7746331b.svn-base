package hn.com.tigo.ocep.event;

/**
 * The Class MutacionBajaEvent.
 *
 * @author Oscar Sevilla
 * @version 1.0.0
 * @since Jul 5, 2016
 */
public class MutacionBajaOcepEvent extends AdditionalsParamsEvent {

    /** The subscriber. */
    private String subscriber;
    
    /** The status. */
    private String status;
    
    /** The annex. */
    private String annex;
    
    /* (non-Javadoc)
     * @see hn.com.tigo.ne.event.AdditionalsParamsEvent#toString()
     */
    @Override
    public String toString() {
        return
            String.format("{\"subscriber\":\"%s\",\"status\":\"%s\",\"annex\":\"%s\",\"addtionalParams\":\"%s\",[%s]}",
                          this.getSubscriber(),this.getStatus(),this.getAnnex(), 
                          additionalsToString(this.getAdditionalsParams()), super.toString());
    }
    
	/**
	 * Gets the subscriber.
	 *
	 * @return the subscriber
	 */
	public String getSubscriber() {
		return subscriber;
	}

	/**
	 * Sets the subscriber.
	 *
	 * @param subscriber the new subscriber
	 */
	public void setSubscriber(String subscriber) {
		this.subscriber = subscriber;
	}

	/**
	 * Gets the status.
	 *
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * Sets the status.
	 *
	 * @param status the new status
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * Gets the annex.
	 *
	 * @return the annex
	 */
	public String getAnnex() {
		return annex;
	}

	/**
	 * Sets the annex.
	 *
	 * @param annex the new annex
	 */
	public void setAnnex(String annex) {
		this.annex = annex;
	}
}