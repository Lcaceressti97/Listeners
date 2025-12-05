package hn.com.tigo.josm.drivers.as400.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * V1PlanVASEntity.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 2/02/2016 12:01:58 PM 2016
 */
public class V1PlanVASEntity extends EntityBase<V1PlanVASEntity>{

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(V1PlanVASEntity.class);
	
	/** Attribute that determine planVasCode. */
	private String planVasCode;
	
	/** Attribute that determine planVasEntitlement. */
	private String planVasEntitlement;
	
	/**
	 * Instantiates a new v1 plan vas entity.
	 */
	public V1PlanVASEntity(){
		super();
	}
	
	/**
	 * Instantiates a new v1 plan vas entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public V1PlanVASEntity(final SessionBase sessionBase) throws PersistenceException{
		super(sessionBase);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<V1PlanVASEntity> fillList(ResultSet resultSet) throws PersistenceException {
		
		final List<V1PlanVASEntity> result = new ArrayList<V1PlanVASEntity>();
		
		try {
			while(resultSet.next()){
				final V1PlanVASEntity planVasEntity = new V1PlanVASEntity();
				planVasEntity.setPlanVasCode(resultSet.getString("epplan"));
				planVasEntity.setPlanVasEntitlement(resultSet.getString("pvddat"));
				result.add(planVasEntity);
			}
		} catch (SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		
		return result;
	}
	
	/**
	 * Select rows.
	 *
	 * @param anexx the anexx
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public List<V1PlanVASEntity> selectRows(final String annex) throws PersistenceException{
		List<V1PlanVASEntity> result = null;
		result = super.executeSelectStatement(createQuery(), annex);
		return result;
	}
	
	/**
	 * Method responsible to creates the query.
	 *
	 * @return the query as string object
	 */
	private String createQuery(){
		final StringBuilder query = new StringBuilder();
		query.append("SELECT * FROM (SELECT G.EPPLAN, L.PVDDAT,");
		query.append(" (EPAZIN*10000)+(EPMEIN*100)+EPDIIN AS FECHA_INICIO, ");
		query.append(" (EPAZVE*10000)+(EPMEVE*100)+EPDIVE AS FECHA_FIN,");
		query.append(" (YEAR(current date)*10000) + (MONTH(current date)*100)+DAY(current date) AS FECHA_ACTUAL");
		query.append(" FROM v4stcd.g3epav G, v4stcd.v1serhed V, V4STCD.G3ADIC l");
		query.append(" WHERE G.EPCOID = V.TCNFOL AND V.TCCOPL != 53 AND L.PVDNAM  = 'MSRENTL'");
		query.append(" AND G.EPPLAN = L.PVCODI AND G.EPCOID = ?) AS RESULTADO");
		query.append(" WHERE FECHA_INICIO <= FECHA_ACTUAL AND (FECHA_FIN >= FECHA_ACTUAL OR FECHA_FIN = 0)");
		
		return query.toString();
	}

	/**
	 * Gets the plan vas code.
	 *
	 * @return the plan vas code
	 */
	public String getPlanVasCode() {
		return planVasCode;
	}

	/**
	 * Sets the plan vas code.
	 *
	 * @param planVasCode the new plan vas code
	 */
	public void setPlanVasCode(final String planVasCode) {
		this.planVasCode = planVasCode;
	}

	/**
	 * Gets the plan vas entitlement.
	 *
	 * @return the plan vas entitlement
	 */
	public String getPlanVasEntitlement() {
		return planVasEntitlement;
	}

	/**
	 * Sets the plan vas entitlement.
	 *
	 * @param planVasEntitlement the new plan vas entitlement
	 */
	public void setPlanVasEntitlement(final String planVasEntitlement) {
		this.planVasEntitlement = planVasEntitlement;
	}
	
}
