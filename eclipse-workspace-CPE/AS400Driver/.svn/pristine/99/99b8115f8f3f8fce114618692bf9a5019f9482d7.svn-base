package hn.com.tigo.josm.drivers.as400.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * The L2SerHedEntity class is an entity that contains information of L2SERHED
 * table.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 6/06/2016 11:11:49 PM 2016
 */
public class L2SerHedEntity extends EntityBase<L2SerHedEntity> {

	/** Attribute that determine horaActivacion. */
	private String horaActivacion;
	
	/**
	 * Instantiates a new L2SerHed entity.
	 */
	public L2SerHedEntity(){
		super();
	}
	
	/**
	 * Instantiates a new L2SerHed entity with a session base.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public L2SerHedEntity(final SessionBase sessionBase) throws PersistenceException{
		super(sessionBase);
	}
	
	@Override
	protected List<L2SerHedEntity> fillList(ResultSet resultSet) throws PersistenceException {
		final List<L2SerHedEntity> result = new ArrayList<L2SerHedEntity>();
		
		try {
			while(resultSet.next()){
				final L2SerHedEntity l2SerHedEntity = new L2SerHedEntity();
				l2SerHedEntity.setHoraActivacion(resultSet.getString("LOTIME"));
				result.add(l2SerHedEntity);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		
		return result;
	}

	/**
	 * Method responsible to execute the query that search the activation hour.
	 *
	 * @param anexo the anexo
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public List<L2SerHedEntity> selectRows(final String anexo) throws PersistenceException {
		List<L2SerHedEntity> result = null;
		final String select = "SELECT A.LOTIME FROM V4STCD.L2SERHED A WHERE A.TCNFOL = ?";
		result = super.executeSelectStatement(select, anexo);
		
		return result;
	}
	
	
	/**
	 * Method responsible to gets the activation hour.
	 *
	 * @return the activation hour
	 */
	public String getHoraActivacion() {
		return horaActivacion;
	}

	/**
	 * Method responsible to sets the activation hour.
	 *
	 * @param horaActivacion the new hora activacion
	 */
	public void setHoraActivacion(String horaActivacion) {
		this.horaActivacion = horaActivacion;
	}
	
	

	
}
