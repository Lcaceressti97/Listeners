package hn.com.tigo.josm.jdbc.entities;



import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * 
 * The persistent class for the BPM_VERSION_MANAGER database table.
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/03/2016 11:41:53
 *
 */
public class BpmVersionManager extends EntityBase<BpmVersionManager> {

	
	/**
	 * This attribute will store an instance of log4j for BpmVersionManager
	 * class.
	 */
	private static final Logger LOGGER = Logger.getLogger(BpmVersionManager.class);
	
	
	
	/** The Bpm version id of the parent bpm version. */
	private long bpmVersionParentId;
	
	/** The Bpm version id of the child bpm version. */
	private long bpmVersionChildId;
	

	/**
	 * Instantiates a new product.
	 */
	public BpmVersionManager() {
		super();
	}

	/**
	 * Instantiates a new product.
	 * 
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public BpmVersionManager(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<BpmVersionManager> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<BpmVersionManager> result = new ArrayList<BpmVersionManager>();

		try {
			while (resultSet.next()) {
				final BpmVersionManager bpmVersionManager = new BpmVersionManager();
				bpmVersionManager.setBpmVersionChildId(resultSet.getLong("BPM_VERSION_CHILD_ID"));
				bpmVersionManager.setBpmVersionParentId(resultSet.getLong("BPM_VERSION_PARENT_ID"));
				
				result.add(bpmVersionManager);
			}
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	

	/**
	 * Gets the bpm version parent id.
	 * @return the bpmVersionParentId
	 */
	public long getBpmVersionParentId() {
		return bpmVersionParentId;
	}

	/**
	 * Sets the bpm version parent id.
	 * @param bpmVersionParentId the bpmVersionParentId to set
	 */
	public void setBpmVersionParentId(final long bpmVersionParentId) {
		this.bpmVersionParentId = bpmVersionParentId;
	}

	/**
	 * Gets the bpm version child id.
	 * @return the bpmVersionChildId
	 */
	public long getBpmVersionChildId() {
		return bpmVersionChildId;
	}

	/**
	 * Sets the bpm version child id.
	 * @param bpmVersionChildId the bpmVersionChildId to set
	 */
	public void setBpmVersionChildId(final long bpmVersionChildId) {
		this.bpmVersionChildId = bpmVersionChildId;
	}	
	
	

}
