package hn.com.tigo.josm.rule.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * The RuleFile is an entity that contains the file definition as DRL, CSV or KIE.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 14/07/2015 03:46:55 PM
 */
public class RuleFile extends EntityBase<RuleFile>{

	/** Attribute that determine a Constant of QUERY_SELECT. */
	public static final String QUERY_SELECT = "select * from RULE where K_SESSION = ? AND STATE =1";

	/**
	 * Attribute that determine a Constant of SELECT_RULE_QUERY.
	 */
	public static final String SELECT_RULE_QUERY = "SELECT FILE_ID, NAME, TYPE, DEFINITION, RULE_PACKAGE, K_SESSION FROM RULE WHERE (NAME = ? OR ? is NULL) AND (K_SESSION = ? OR ? is NULL) AND STATE =1 ";
	/**
	 * Attribute that determine a Constant of INSERT_RULE.
	 */
	public static final String INSERT_RULE = "INSERT INTO RULE(FILE_ID, NAME, TYPE, DEFINITION, RULE_PACKAGE, K_SESSION, STATE)VALUES('', ?, ?, ?, ?, ?, 1)";
	
	/**
	 * Attribute that determine a Constant of INSERT_RULE_WITH_ID.
	 */
	public static final String INSERT_RULE_WITH_ID = "INSERT INTO RULE(FILE_ID, NAME, TYPE, DEFINITION, RULE_PACKAGE, K_SESSION, STATE)VALUES(?, ?, ?, ?, ?, ?, 1)";

	/**
	 * Attribute that determine a Constant of DELETE_RULE_QUERY.
	 */
	public static final String DELETE_RULE_QUERY = " UPDATE RULE SET STATE = 0 WHERE K_SESSION = ? AND STATE =1";

	/**
	 * Attribute that determine a Constant of UPDATE_RULE_QUERY.
	 */
	public static final String UPDATE_RULE_QUERY = "UPDATE RULE SET TYPE = ?, DEFINITION = ?, RULE_PACKAGE = ?,  NAME = ? WHERE K_SESSION = ? AND STATE =1";

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(RuleFile.class);

	/** Attribute that determine identifier of entity. */
	private long id;

	/** Attribute that determine files name. */
	private String name;

	/** Attribute that determine files type. */
	private String type;

	/** Attribute that determine definition or content of file. */
	private String definition;

	/** Attribute that determine rulePackage. */
	private String rulePackage;

	/** Attribute that determine kieSession. */
	private String kieSession;

	/** Attribute that determine state (active/inactive). */
	private long state;

	/**
	 * Instantiates a new rule file.
	 */
	public RuleFile(){

	}

	/**
	 * Instantiates a new rule file.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException 
	 */
	public RuleFile(final SessionBase sessionBase) throws PersistenceException{
		super(sessionBase);
	}


	/**
	 * Method responsible to sets the kie session.
	 *
	 * @param kieSession the new kie session
	 */
	public void setKieSession(final String kieSession) {
		this.kieSession = kieSession;
	}

	/**
	 * Method responsible to execute select query with type as given parameter.
	 *
	 * @param kieSession the kie session
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public final List<RuleFile> executeSelect(final String kieSession) throws PersistenceException{
		return executeSelectStatement(QUERY_SELECT, kieSession);
	}

	/**
	 * Method responsible to execute select query with type as given parameter.
	 *
	 * @param kieSession the kie session
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public final List<RuleFile> executeSelectRules(final String kieSession, final String name) throws PersistenceException{
		final Object[] params = {name,name,kieSession,kieSession};
		return executeSelectStatement(SELECT_RULE_QUERY,params);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<RuleFile> fillList(final ResultSet resultSet) throws PersistenceException {
		final List<RuleFile> result = new ArrayList<RuleFile>();
		try{
			while(resultSet.next()){
				final RuleFile file = new RuleFile();
				file.setId(resultSet.getLong("FILE_ID"));
				file.setName(resultSet.getString("NAME"));
				file.setType(resultSet.getString("TYPE"));
				file.setDefinition(resultSet.getString("DEFINITION"));
				file.setRulePackage(resultSet.getString("RULE_PACKAGE"));
				file.setKieSession(resultSet.getString("K_SESSION"));
				result.add(file);
			}
		} catch (SQLException e){
			LOGGER.error(e.getMessage() +":::"+ e);
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		return result;
	}

	/**
	 *  Method responsible to execute insert rule in the table RULE
	 * 
	 * @param params
	 * @throws PersistenceException
	 */
	public List<Object>  executeInsert(Object[] params, final boolean withIds) throws PersistenceException{
		List<Object> keys = new LinkedList<Object>();
		
		if(!withIds){
			keys = executeInsertStatement(INSERT_RULE, params);
		}else{
			executeInsertStatement(INSERT_RULE_WITH_ID, params);
		}
		
		LOGGER.info("The rule been added to the table");
		
		return keys;
				
			
	}

	/**
	 * Method responsible to execute update rule in the table RULE
	 * 
	 * @param params
	 * @throws PersistenceException
	 */
	public void executeUpdate(Object[] params) throws PersistenceException{
			executeUpdateStatement(UPDATE_RULE_QUERY, params);
			LOGGER.info("The rule been update to the table");  
	}

	/**
	 *  Method responsible to execute delete rule in the table RULE
	 * 
	 * @param params
	 * @throws PersistenceException
	 */
	public void executeDelete(Object[] params) throws PersistenceException{
			executeUpdateStatement(DELETE_RULE_QUERY, params);
			LOGGER.info("The rule been update to the table");  

	}

	/**
	 * Method responsible to gets the file identifier.
	 *
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 *  Method responsible to sets the file identifier.
	 *
	 * @param id the new id
	 */
	public void setId(final long id) {
		this.id = id;
	}

	/**
	 * Method responsible to gets the file name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Method responsible to sets the file name.
	 *
	 * @param name the new name
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Method responsible to gets the file type.
	 *
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * Method responsible to sets the file type.
	 *
	 * @param type the new type
	 */
	public void setType(final String type) {
		this.type = type;
	}



	/**
	 * Method responsible to gets the file definition or content.
	 *
	 * @return the definition
	 */
	public String getDefinition() {
		return definition;
	}



	/**
	 * Method responsible to sets the file definition or content.
	 *
	 * @param definition the new definition
	 */
	public void setDefinition(final String definition) {
		this.definition = definition;
	}

	/**
	 * Method responsible to gets the rule package.
	 *
	 * @return the rule package
	 */
	public String getRulePackage() {
		return rulePackage;
	}

	/**
	 * Method responsible to sets the rule package.
	 *
	 * @param rulePackage the new rule package
	 */
	public void setRulePackage(final String rulePackage) {
		this.rulePackage = rulePackage;
	}


	/**
	 * Method responsible to gets the kie session.
	 *
	 * @return the kie session
	 */
	public String getKieSession() {
		return kieSession;
	}

	/**
	 * Method responsible to get the state 
	 * 
	 * @return the state
	 */
	public long getState() {
		return state;
	}

	/**
	 * Method responsible to set the state 
	 * 
	 * @param state the state to set
	 */
	public void setState(long state) {
		this.state = state;
	}



}
