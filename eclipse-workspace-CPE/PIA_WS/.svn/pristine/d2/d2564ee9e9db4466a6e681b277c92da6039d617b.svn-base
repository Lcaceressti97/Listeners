package hn.com.tigo.pia.dto;

import java.io.Serializable;
import java.util.Date;

/**
 * The Class GenericDTO.
 */
public class GenericDTO implements Serializable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 216901776982533032L;

	/** The id. */
	private Integer id;

	/** The name. */
	private String name;

	/** The status. */
	private String status;

	/** The created. */
	private Date created;

	/** The last changed. */
	private Date lastChanged;

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id the new id
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name the new name
	 */
	public void setName(String name) {
		this.name = name;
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
	 * Gets the created.
	 *
	 * @return the created
	 */
	public Date getCreated() {
		return created;
	}

	/**
	 * Sets the created.
	 *
	 * @param created the new created
	 */
	public void setCreated(Date created) {
		this.created = created;
	}

	/**
	 * Gets the last changed.
	 *
	 * @return the last changed
	 */
	public Date getLastChanged() {
		return lastChanged;
	}

	/**
	 * Sets the last changed.
	 *
	 * @param lastChanged the new last changed
	 */
	public void setLastChanged(Date lastChanged) {
		this.lastChanged = lastChanged;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		boolean equals=true;
		if (this == obj){
			equals= true;
		}else if (obj == null || getClass() != obj.getClass()){
			equals=false;
		}else{
			equals=validateId(obj);
		}
		return equals;
	}

	private boolean validateId(Object obj) {
		boolean value=true;
		GenericDTO other = (GenericDTO) obj;
		if (id == null) {
			if (other.id != null){
				value= false;
			}
		} else if (!id.equals(other.id)){
			value= false;
		}
		return value;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return getId() + "";
	}

}
