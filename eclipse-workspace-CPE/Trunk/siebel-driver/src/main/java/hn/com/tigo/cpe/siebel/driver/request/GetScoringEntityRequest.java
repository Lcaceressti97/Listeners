package hn.com.tigo.cpe.siebel.driver.request;

import java.io.Serializable;

/**
 * GetScoringEntityRequest this class is entity for GetScoring.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-10-2019 12:53:38 PM 2019
 */
public class GetScoringEntityRequest implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine getScoringRequest. */
	private GetScoringRequest getScoringRequest;

	/**
	 * Instantiates a new gets the scoring entity request.
	 */
	public GetScoringEntityRequest() {
	}

	/**
	 * Gets the gets the scoring request.
	 *
	 * @return the gets the scoring request
	 */
	public GetScoringRequest getGetScoringRequest() {
		return getScoringRequest;
	}

	/**
	 * Sets the gets the scoring request.
	 *
	 * @param getScoringRequest the new gets the scoring request
	 */
	public void setGetScoringRequest(GetScoringRequest getScoringRequest) {
		this.getScoringRequest = getScoringRequest;
	}

}
