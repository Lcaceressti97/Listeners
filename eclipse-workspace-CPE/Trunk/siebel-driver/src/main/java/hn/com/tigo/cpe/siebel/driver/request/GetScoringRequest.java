package hn.com.tigo.cpe.siebel.driver.request;

import java.io.Serializable;

/**
 * GetScoringRequest this class has the entity to generate the json object for SiebelGetScoringTask.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-10-2019 12:08:35 PM 2019
 */
public class GetScoringRequest implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	private String id;

	/** Attribute that determine idType. */
	private String idType;

	/** Attribute that determine reason. */
	private String reason;

	/**
	 * Instantiates a new gets the scoring request.
	 */
	public GetScoringRequest() {
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id the new id
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * Gets the id type.
	 *
	 * @return the id type
	 */
	public String getIdType() {
		return idType;
	}

	/**
	 * Sets the id type.
	 *
	 * @param idType the new id type
	 */
	public void setIdType(String idType) {
		this.idType = idType;
	}

	/**
	 * Gets the reason.
	 *
	 * @return the reason
	 */
	public String getReason() {
		return reason;
	}

	/**
	 * Sets the reason.
	 *
	 * @param reason the new reason
	 */
	public void setReason(String reason) {
		this.reason = reason;
	}

}
