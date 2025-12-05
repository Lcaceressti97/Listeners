/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.tigoapi.rulesengine.operators;

import java.util.HashMap;
import java.util.Map;


/**
 * A factory for creating Operator objects.
 * 
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class OperatorFactory {
    
    /** The Constant OPERATORS. */
    private static final Map<String, Operator<?>> OPERATORS = new HashMap<>();
    static {
        OPERATORS.put("<Number", new LessThanNumOperator());
        OPERATORS.put("<=Number", new LessOrEqualThanNumOperator());
        OPERATORS.put(">Number", new GreaterThanNumOperator());
        OPERATORS.put(">=Number", new GreaterOrEqualThanNumOperator());
        OPERATORS.put("==Number", new EqualToNumOperator());
        OPERATORS.put("==String", new EqualToStringOperator());
        OPERATORS.put("!=String", new DistinctToStringOperator());
        OPERATORS.put("!=Number", new DistinctToNumOperator());
        OPERATORS.put("INString", new INOperator());
        OPERATORS.put("INNumber", new INNumOperator());
        OPERATORS.put("!INString", new NotINOperator());
        OPERATORS.put("!INNumber", new NotINNumOperator());
    }

    /**
     * Method responsible to get the key for the generic object Operator.
     *
     * @param SpecifiedOp the specified op
     * @param paramType the param type
     * @return the operator
     */
    public static Operator<?> getOperator(OperationTypes SpecifiedOp, Class<?>paramType) {
            String key = SpecifiedOp.toString();
            if (Number.class.isAssignableFrom(paramType)) {
                key += "Number";
            } else if (String.class.isAssignableFrom(paramType)) {
                key += "String";
            }
            return OPERATORS.get(key);
    }
}



