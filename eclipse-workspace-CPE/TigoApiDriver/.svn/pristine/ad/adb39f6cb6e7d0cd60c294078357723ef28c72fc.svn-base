package hn.com.tigo.josm.tigoapi.rulesengine.entities;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.constans.ConstansRuleEngine;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.tigoapi.rulesengine.dto.Rule;

/**
 * The class RuleEntity contains the values mapped from a record in the table RuleEntity for TigoApiDriver project.
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class RuleEntity extends EntityBase<Rule> {
	
	/** The _core select. */
	private String _coreSelect = "";
	
	/**
	 * Method responsible to instantiates a new object rule entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public RuleEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = ConstansRuleEngine.FIND_RULES_BY_PROYECTID_COMPONENTID;
   }
	
	/** Method responsible to Fills a list of entities from Rule.
	 *  @param resultSet the ResultSet
	 * 	@see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override	
	protected List<Rule> fillList(ResultSet resultSet)throws PersistenceException {
		List<Rule> lista = new ArrayList<>();
		Rule rule;
		try {
			while (resultSet.next()) {
                rule = new Rule();
                rule.setActive(resultSet.getInt("ACTIVE"));
                rule.setConstraintValue(resultSet.getString("QUERY_RESULT"));
                rule.setQueryRule(resultSet.getString("VALIDATION_QUERY"));
                rule.setIdRule(resultSet.getLong("RULE_ID"));
                rule.setOperator(resultSet.getString("OPERATOR"));
                rule.setType(resultSet.getString("TYPE"));
                rule.setDatasource(resultSet.getString("DATASOURCE"));
                rule.setDescription(resultSet.getString("DESCRIPTION"));
                rule.setQueryParameter(resultSet.getString("QUERY_PARAMETER"));
                rule.setTimeout(resultSet.getInt("TIMEOUT"));
                rule.setOkMessage(resultSet.getString("OK_MESSAGE"));
                rule.setErrorMessage(resultSet.getString("ERROR_MESSAGE"));
                rule.setLink("AND");                
                lista.add(rule);
            }
		} catch (Exception e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		return lista;
	}

}
