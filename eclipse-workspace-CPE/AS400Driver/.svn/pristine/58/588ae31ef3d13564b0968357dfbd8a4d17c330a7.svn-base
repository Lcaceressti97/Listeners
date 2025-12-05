package hn.com.tigo.josm.drivers.as400.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * V1SerAdiEntity.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 12/08/2015 03:45:04 PM 2015
 */
public class V1SerAdiEntity extends EntityBase<V1SerAdiEntity> {
	
	/** Attribute that determine a Constant of QUERY. */
	public static final String QUERY = "SELECT FLDDAT FROM V4STCD.V1SERADI WHERE FLDNAM = ? AND TCNFOL=?";

	/** Attribute that determine fldNam. */
	private String fldNam;
	
	/** Attribute that determine fldDat. */
	private String fldDat;
	
	/**
	 * Instantiates a new v1 ser adi entity.
	 */
	public V1SerAdiEntity(){
		super();
	}
	
	/**
	 * Instantiates a new v1 ser adi entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public V1SerAdiEntity(final SessionBase sessionBase) throws PersistenceException{
		super(sessionBase);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<V1SerAdiEntity> fillList(ResultSet resultSet)
			throws PersistenceException {
		final List<V1SerAdiEntity> result = new ArrayList<V1SerAdiEntity>();
		try {
			while(resultSet.next()){
				final V1SerAdiEntity entity = new V1SerAdiEntity();
				entity.setFldDat(resultSet.getString("FLDDAT"));
				result.add(entity);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		
		return result;
	}

	/**
	 * Select rows.
	 *
	 * @param fldNam the fld nam
	 * @param tcnfol the tcnfol
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public List<V1SerAdiEntity> selectRows(final String fldNam, final String tcnfol) throws PersistenceException{
		final List<V1SerAdiEntity> result = super.executeSelectStatement(QUERY, fldNam, tcnfol);
		return result;
	}
	
	/**
	 * Gets the fld nam.
	 *
	 * @return the fld nam
	 */
	public String getFldNam() {
		return fldNam;
	}

	/**
	 * Sets the fld nam.
	 *
	 * @param fldNam the new fld nam
	 */
	public void setFldNam(String fldNam) {
		this.fldNam = fldNam;
	}

	/**
	 * Gets the fld dat.
	 *
	 * @return the fld dat
	 */
	public String getFldDat() {
		return fldDat;
	}

	/**
	 * Sets the fld dat.
	 *
	 * @param fldDat the new fld dat
	 */
	public void setFldDat(String fldDat) {
		this.fldDat = fldDat;
	}

	
}
