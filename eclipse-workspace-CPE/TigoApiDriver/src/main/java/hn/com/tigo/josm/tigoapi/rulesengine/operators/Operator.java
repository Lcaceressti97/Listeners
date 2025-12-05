/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.tigoapi.rulesengine.operators;

/**
 * The interface Operator contains the method execute that selects between an operator according to their implementation for TigoApiDriver project.
 *
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @param <T> the generic type
 * @since 27/04/2016
 */
public interface Operator<T> {
    
    /**
     * Execute.
     *
     * @param lhs the lhs
     * @param rhs the rhs
     * @return true, if successful
     */
    public boolean execute(T lhs, T rhs);
}
