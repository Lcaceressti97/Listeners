package hn.com.tigo.josm.tigoapi.rulesengine;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.constans.ConstansRuleEngine;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.tigoapi.dto.DataRow;
import hn.com.tigo.josm.tigoapi.entities.GenericEntity;
import hn.com.tigo.josm.tigoapi.entities.NamedParameterStatement;
import hn.com.tigo.josm.tigoapi.rulesengine.dto.Rule;
import hn.com.tigo.josm.tigoapi.rulesengine.links.Link;
import hn.com.tigo.josm.tigoapi.rulesengine.links.LinkFactory;
import hn.com.tigo.josm.tigoapi.rulesengine.operators.Operator;
import hn.com.tigo.josm.tigoapi.rulesengine.operators.OperatorFactory;

import org.apache.log4j.Logger;

/**
 * The class RulesEngineExecuter contains the executes a series of consultations
 * and compares each result with a specific value, returning one true / false
 * result in an array of parametersfor TigoApiDriver project.
 *
 * @author Peter Galdamez,  Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class RulesEngineExecuter {
	/** Attribute that determine the service session. */
	private static final transient Logger LOGGER = Logger.getLogger(RulesEngineExecuter.class.getName());

	/** The session base. */
	private SessionBase sessionBase ;

	/** The _service session. */
	private ServiceSession serviceSession;

	/**
	 * Instantiates a new rules engine executer.
	 *
	 * @param serviceSession the service session
	 */
	public RulesEngineExecuter (final ServiceSession serviceSession){
		this.serviceSession = serviceSession;
	} 

	/**
	 * Method responsible to trying to parse a value 
	 * to double and return a Boolean response.
	 *
	 * @param value the value
	 * @return true, if successful
	 */
	public static boolean tryParseDouble(String value){
		try{
			Double.parseDouble(value);
			return true;
		}catch(NumberFormatException ex){
			return false;
		}
	}


	/**
	 * Execute a series of queries and compares its result 
	 * with a value stored in the database the result of 
	 * operations will return in a parameterArray.
	 *
	 * @param rules the rules
	 * @param values the values
	 * @return the parameter array
	 */
	public  ParameterArray execute(List<Rule> rules, Map<String, String> values){
		ParameterArray array = new ParameterArray();
		
		boolean actualResult = false;
        boolean resultvalue = true;
        int index = 0;
   
        if(rules == null){
        	rules = new ArrayList<>();
        }
        
        if(values == null){
        	values = new HashMap<>();
        }
        
        if(!rules.isEmpty()){
        	ParameterType resultado = new ParameterType();
        	resultado.setName(ConstansRuleEngine.PARAM_TYPE_RESULT);
        	ParameterType message = new ParameterType();
        	message.setName(ConstansRuleEngine.PARAM_TYPE_MESSAGE);
        	
        	for(Rule rule: rules){
        		Link link = LinkFactory.getComparator(rule.getLink(), Boolean.class);
        		Object parameterValue;
        		Object ruleValue = rule.getConstraintValue();
        		boolean isDouble = false;
        		
        		if(tryParseDouble(rule.getConstraintValue())){
        			ruleValue = Double.parseDouble(rule.getConstraintValue());
        			isDouble = true;
        		}
        		
        		Operator op = OperatorFactory.getOperator(rule.getOperator(), ruleValue.getClass()); 
        		parameterValue = "";
        		try {
        			HashMap<String, String> result = null;
        			
        			result	 = (new RulesEngineExecuter(serviceSession)).executeRuleConstraint(rule, values);
        		
	        		switch (result.get(ConstansRuleEngine.MAP_RESULT_KEY_RESULT).trim().toUpperCase()) {
						case ConstansRuleEngine.MAP_RESULT_VALUE_OK:
							parameterValue = result.get(ConstansRuleEngine.MAP_RESULT_KEY_VALOR);
							break;
						case ConstansRuleEngine.MAP_RESULT_VALUE_ERROR:					
							resultado.setValue(result.get(ConstansRuleEngine.MAP_RESULT_KEY_RESULT));
							message.setValue(ConstansRuleEngine.MESSAGE_MISSING_PARAM+result.get(ConstansRuleEngine.MAP_RESULT_KEY_VALOR).toUpperCase());
		        			array.getParameter().add(resultado);
		            		array.getParameter().add(message);            		
		            		return array;
						default:
							parameterValue = null;
							break;
					}	
            		        			
				} catch (Exception e) {
					LOGGER.error(e);
				}
        		
        		
        		if(parameterValue != null){
        			if(tryParseDouble(parameterValue.toString()) && isDouble){
        				 parameterValue = parameterValue.toString().isEmpty() ? 0 : parameterValue;
                         parameterValue = Double.parseDouble(parameterValue.toString());
        			}else{
        				ruleValue = String.valueOf(ruleValue);
        			}
        			actualResult = op.execute(parameterValue, ruleValue);
        		}
        		 resultvalue = index > 0 ? link.compare(resultvalue, actualResult) : actualResult;
                 index++;
                 if(rules.size() >1){
                	 if(resultvalue == false){                		 
                			resultado.setValue(String.valueOf(resultvalue).toUpperCase());
                			message.setValue(rule.getErrorMessage());
                			array.getParameter().add(resultado);
                    		array.getParameter().add(message);
                		 return array;
                	 }
                 }
        	}
            resultado.setValue(String.valueOf(resultvalue).toUpperCase());
 			message.setValue("OK");
        	array.getParameter().add(resultado);
    		array.getParameter().add(message);
        }
		return array;
        
	}	

	/**
	 * Gets the session base.
	 *
	 * @param rDatasource the r datasource
	 */
	public void getSessionBase(String rDatasource) {
		try {
			sessionBase = this.serviceSession.getSessionBase(ConstansRuleEngine.PARTITION_FILE);
		} catch (PersistenceException e) {
			LOGGER.error(e);
		}

	}

	/**
	 * Method responsible for executing each rule with the proper restriction	
	 * @param rule the rule
	 * @param values the values
	 * @return the hash map
	 */
	public HashMap<String, String> executeRuleConstraint(Rule rule, Map<String, String> values){
		String resultado = "";		
		HashMap<String, String> result = new HashMap<>();
		
		try {
			NamedParameterStatement query = new NamedParameterStatement(rule.getQueryRule(), values);		
			Map<String, Object> mapa = query.getIndexMap();
				for(Object key : mapa.keySet()){		
					if(values.get(key.toString().toUpperCase()) == null){					
						result.put(ConstansRuleEngine.MAP_RESULT_KEY_RESULT, ConstansRuleEngine.MAP_RESULT_VALUE_ERROR);
						result.put(ConstansRuleEngine.MAP_RESULT_KEY_VALOR, key.toString().toUpperCase());
						return result ;
					}				
				}
		
			if (query.isValid()) {
				String pattern = "^(?i)(select|with).*";
				String queryPattern = query.getQuery().trim().toUpperCase();
				boolean matches = queryPattern.matches(pattern);

					if (matches) {
						LOGGER.info("Getting Rules Records...");
						getSessionBase(rule.getDatasource());
						GenericEntity genericEntity = new GenericEntity(sessionBase);					
						List<DataRow> resulSet = genericEntity.executeSelectStatement(query.getQuery(), query.getSortedList().toArray());						
							if(!resulSet.isEmpty()){								
								resultado =  String.valueOf(resulSet.get(0).getValues().get(rule.getQueryParameter()));
								LOGGER.info("Result Records: " +resultado);								
							}
							result.put(ConstansRuleEngine.MAP_RESULT_KEY_RESULT, ConstansRuleEngine.MAP_RESULT_VALUE_OK);
							result.put(ConstansRuleEngine.MAP_RESULT_KEY_VALOR, resultado);						
					}
			}
		} catch (Exception e) {
			LOGGER.error(e);
		}finally{
			if (sessionBase != null){
                try{                	
                	sessionBase.close();               	
                }catch(Exception ex){
                	LOGGER.error(ex);
                }
            }            
		}		
		return result;		
	}
}

	
	

