/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.tigoapi.rulesengine.operators;

/**
 * The class INOperator contains the execute for TigoApiDriver project.
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class INOperator implements Operator<String> {

	/**
	 * Method responsible to compare two String and return one response boolean 
	 * @param lhs the lhs
	 * @param rhs the rhs
	 * @see hn.com.tigo.josm.tigoapi.rulesengine.operators.Operator#execute(java.lang.Object, java.lang.Object)
	 */     
    @Override
    public boolean execute(String lhs, String rhs) {
        if (rhs != null){
            boolean result = false;
            String[] values = rhs.split("\\#");
            lhs = (lhs == null ?  "" : lhs.toLowerCase());
            
            for (String v : values){
                if (v.toLowerCase().equalsIgnoreCase(lhs)){
                    result = true;
                    break;
                }
            }
            
            return result;
        } else {
            return (lhs == null ? rhs == null : lhs.equals(rhs));
        }
    }
    
}
