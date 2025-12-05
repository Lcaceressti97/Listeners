/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.tigoapi.rulesengine.operators;

/**
 * The class DistinctToNumOperator contains the method execute which valid to that two numbers are different for TigoApiDriver project.
 *
 * @author Peter Galdamez,Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class DistinctToNumOperator implements Operator<Number> {
	
	/**
    * Method responsible to compare two numbers and return one response boolean .
    * @param lhs the lhs
    * @param rhs the rhs
    * @see hn.com.tigo.josm.tigoapi.rulesengine.operators.Operator#execute(java.lang.Object, java.lang.Object)
    */
    @Override
    public boolean execute(Number lhs, Number rhs) {
        return lhs.doubleValue() != rhs.doubleValue();
    }
}
