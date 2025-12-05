/**
 * BpmVersion.java
 * JOSM-jpa
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.jdbc.entities;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * The persistent class for the BPM_VERSION database table.
 * 
 * @author Jhon Cortes <mailto:jcortesg@stefaninicolombia.com />
 * @version
 * @since 22-dic-2014 10:35:58 2014
 */
public class BpmVersion extends EntityBase<BpmVersion> implements Serializable {

	
	
	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	
	/** Attribute that determine bpmVersionId. */
	private Long bpmVersionId;

	/** Attribute that determine bpmVersion. */
	private String version;

	/** Attribute that determine the bpm name field. */
	private String bpmName;

	/** Attribute that determine bpmXml. */
	private String bpmXml;
	
	/** Attribute that determine the child bpm (upper version). Can be null. */
	private long childBpm;
	
	/** Attribute that determine productBpmVersions. */
	private List<ProductBpmVersion> productBpmVersions;
	
	/**
	 * Instantiates a new bpm version.
	 */
	public BpmVersion() {
	}

	/**
	 * Instantiates a new bpm version.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public BpmVersion(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}
	
	/**
	 * Gets the child bpm id.
	 * @return the childBpm
	 */
	public long getChildBpm() {
		return childBpm;
	}

	/**
	 * Sets the child bpm id.
	 * 
	 * @param childBpm the childBpm to set
	 */
	public void setChildBpm(final long childBpm) {
		this.childBpm = childBpm;
	}
	
	
	

	/**
	 * Gets the bpm version id.
	 * 
	 * @return the bpm version id
	 */
	public Long getBpmVersionId() {
		return this.bpmVersionId;
	}

	/**
	 * Sets the bpm version id.
	 * 
	 * @param bpmVersionId
	 *            the new bpm version id
	 */
	public void setBpmVersionId(final Long bpmVersionId) {
		this.bpmVersionId = bpmVersionId;
	}

	/**
	 * Gets the bpm version.
	 * 
	 * @return the bpm version
	 */
	public String getBpmVersion() {
		return this.version;
	}

	/**
	 * Sets the bpm version.
	 * 
	 * @param version
	 *            the new bpm version
	 */
	public void setBpmVersion(final String version) {
		this.version = version;
	}

	/**
	 * Gets the bpm name.
	 * 
	 * @return the bpm name
	 */
	public String getBpmName() {
		return bpmName;
	}

	/**
	 * Sets the bpm name.
	 * 
	 * @param bpmName
	 *            the new bpm name
	 */
	public void setBpmName(final String bpmName) {
		this.bpmName = bpmName;
	}

	/**
	 * Gets the bpm xml.
	 * 
	 * @return the bpm xml
	 */
	public String getBpmXml() {
		return this.bpmXml;
	}

	/**
	 * Sets the bpm xml.
	 * 
	 * @param bpmXml
	 *            the new bpm xml
	 */
	public void setBpmXml(final String bpmXml) {
		this.bpmXml = bpmXml;
	}

	/**
	 * Gets the product bpm versions.
	 * 
	 * @return the product bpm versions
	 */
	public List<ProductBpmVersion> getProductBpmVersions() {
		return this.productBpmVersions;
	}

	/**
	 * Sets the product bpm versions.
	 * 
	 * @param productBpmVersions
	 *            the new product bpm versions
	 */
	public void setProductBpmVersions(final List<ProductBpmVersion> productBpmVersions) {
		this.productBpmVersions = productBpmVersions;
	}

	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<BpmVersion> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<BpmVersion> result = new ArrayList<BpmVersion>();

		try {
			while (resultSet.next()) {
				final BpmVersion bpmVersion = new BpmVersion();
				bpmVersion.setBpmVersionId(resultSet.getLong("BPM_VERSION_ID"));
				bpmVersion.setBpmName(resultSet.getString("BPM_NAME"));
				bpmVersion.setBpmVersion(resultSet.getString("BPM_VERSION"));
				bpmVersion.setBpmXml(resultSet.getString("BPM_XML"));
				bpmVersion.setChildBpm(resultSet.getLong("BPM_VERSION_CHILD_ID"));
				
				result.add(bpmVersion);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}
	
}