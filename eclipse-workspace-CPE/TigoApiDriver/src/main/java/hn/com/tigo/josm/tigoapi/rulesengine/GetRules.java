package hn.com.tigo.josm.tigoapi.rulesengine;

import hn.com.tigo.josm.constans.ConstansRuleEngine;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.tigoapi.rulesengine.dto.Rule;
import hn.com.tigo.josm.tigoapi.rulesengine.entities.RuleEntity;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * The Class GetRules returns the list of rules configured by the component id
 * 
 * @author ana.sorto
 * @version 1.0.0
 * @since 12/10/2018
 */
public class GetRules {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GetRules.class.getName());

	/**
	 * Instantiates a new gets the rules.
	 */
	private GetRules(){
	}



	/**
	 *  Method responsible to gets the list rules to execute.
	 *
	 * @param request the request
	 * @param sessionBase the session base
	 * @return the list rules
	 * @throws PersistenceException the persistence exception
	 */
	public static List<Rule> getListRules(RuleExecuterRequest request, SessionBase sessionBase) throws PersistenceException {
		List<Rule> listRules = null;
		try {
			ArrayList<String> obtenerQuery = obtenerQuery(request);
			String query = obtenerQuery.get(0);
			List<String> listParameter = obtenerQuery.subList(1,obtenerQuery.size());
			RuleEntity ruleEntity;
			ruleEntity = new RuleEntity(sessionBase);
			listRules = ruleEntity.executeSelectStatement(query,listParameter.toArray());
		} catch (PersistenceException e) {
			throw e;
		} finally {
			if (sessionBase != null) {
				try {
					sessionBase.close();
				} catch (Exception ex) {
					LOGGER.error(ex);
				}
			}
		}
		return listRules;
	}


	/**
	 * Method responsible to get queries to run this workflow rules.
	 *
	 * @param request the request
	 * @return the array list
	 */
	public static ArrayList<String> obtenerQuery(RuleExecuterRequest request) {
		ArrayList<String> parametros = new ArrayList<>();
		if (!(request.getRuleId() == null)) {
			parametros.add(ConstansRuleEngine.FIND_A_RULE);
			parametros.add(request.getRuleId());
			return parametros;
		}
		if ((parametros.isEmpty()) && !(request.getType() == null)) {
			parametros.add(ConstansRuleEngine.FIND_RULES_BY_TYPE);
			parametros.add(request.getProjectId());
			parametros.add(request.getComponentId());
			parametros.add(request.getType());

		} else {
			parametros.add(ConstansRuleEngine.FIND_RULES_BY_PROYECTID_COMPONENTID);
			parametros.add(request.getProjectId());
			parametros.add(request.getComponentId());
		}
		return parametros;
	}
}
