package hn.com.tigo.josm.orchestrator.adapter.kannel.driver;

/**
 * KannelResponse Contains data the response to KannelService.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 06/03/2017
 */
public class KannelResponse {
	
	/** The _status code. */
	private int _statusCode;
	
	/** The _result message. */
	private String _resultMessage;
	
	/**
	 * Instantiates a new kannel response.
	 */
	public KannelResponse() {
		
	}
	
	/**
	 * Instantiates a new kannel response.
	 *
	 * @param code the code
	 * @param message the message
	 */
	public KannelResponse(final int code, final String message){
		_statusCode = code;
		_resultMessage = message; 
	}

	/**
	 * @return the statusCode
	 */
	public int getStatusCode() {
		return _statusCode;
	}

	/**
	 * @param statusCode the statusCode to set
	 */
	public void setStatusCode(final int statusCode) {
		this._statusCode = statusCode;
	}

	/**
	 * @return the resultMessage
	 */
	public String getResultMessage() {
		return _resultMessage;
	}

	/**
	 * @param resultMessage the resultMessage to set
	 */
	public void setResultMessage(final String resultMessage) {
		this._resultMessage = resultMessage;
	}

}
