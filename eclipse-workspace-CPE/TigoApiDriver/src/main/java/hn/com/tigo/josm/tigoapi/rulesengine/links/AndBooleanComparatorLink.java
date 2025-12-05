/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.tigoapi.rulesengine.links;

/**
 * The class AndBooleanComparatorLink contains the comparation of Link for TigoApiDriver project.
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class AndBooleanComparatorLink implements Link<Boolean> {

    /**
     * Method responsible to compare two booleans and return one response boolean
     * @param lhs the lhs
     * @param rhs the rhs
     * @see hn.com.tigo.josm.tigoapi.rulesengine.links.Link#compare(java.lang.Object, java.lang.Object)
     */
    @Override
    public boolean compare(Boolean lhs, Boolean rhs) {
        return (lhs && rhs);
    }    
}
