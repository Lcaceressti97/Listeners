/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.tigoapi.rulesengine.operators;

/**
 * The class INNumOperator contains the execute where it is used in two numbered operator for TigoApiDriver project.
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class INNumOperator implements Operator<Number> {
	
	/**
	 * Method responsible to compare two Numbers and return one response boolean 
	 * @param lhsp the lhs
	 * @param rhsp the rhs
	 * @see hn.com.tigo.josm.tigoapi.rulesengine.operators.Operator#execute(java.lang.Object, java.lang.Object)
	 */    
    @Override
    public boolean execute(Number lhsp, Number rhsp) {
        String lhs = String.valueOf(lhsp);
        String rhs = String.valueOf(rhsp);
        
        return (new INOperator()).execute(lhs, rhs);
    }
    
}
