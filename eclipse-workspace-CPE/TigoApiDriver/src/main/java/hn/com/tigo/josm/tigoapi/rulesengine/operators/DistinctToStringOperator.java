/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.tigoapi.rulesengine.operators;


/**
 * The class DistinctToStringOperator contains the method execute which valid to that two strings are different  for TigoApiDriver project.
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class DistinctToStringOperator implements Operator<String> {	
	
	/**
	 * Method responsible to compare two string and return one response boolean 
	 * @param lhs the lhs
	 * @param rhs the rhs
	 * @see hn.com.tigo.josm.tigoapi.rulesengine.operators.Operator#execute(java.lang.Object,java.lang.Object)
	 */	
    @Override
    public boolean execute(String lhs, String rhs) {
        return !(new EqualToStringOperator()).execute(lhs, rhs);
    }
}
