/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.tigoapi.rulesengine.operators;


/**
 * The enum OperationTypes contains the operationTypes for TigoApiDriver project.
 *
 * @author Peter Galdamez,Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public enum OperationTypes {
	
	/** The equal. */
	EQUAL("=="),
	
	/** The distinct. */
	DISTINCT("!="),
	
	/** The greater. */
	GREATER(">"),
        
        /** The less. */
        LESS("<"),
        
        /** The greaterequal. */
        GREATEREQUAL (">="),
        
        /** The lessequal. */
        LESSEQUAL("<="),
        
        /** The in. */
        IN("IN"),
        
        /** The notin. */
        NOTIN("!IN");
        
	/** The value. */
	private final String value;
        
        /** The Constant PREFIXNOT. */
        private final static String PREFIXNOT = "NOT";
        
        /** The Constant IGUAL. */
        private final static String IGUAL = "EQUAL";
	
	/** The Constant DISTINTO. */
	private final static String DISTINTO = "DISTINCT";
        
        /** The Constant MAYORQUE. */
        private final static String MAYORQUE = "GREATER";
        
        /** The Constant MAYORIGUALQUE. */
        private final static String MAYORIGUALQUE = "GREATEREQUAL";
        
        /** The Constant MENORQUE. */
        private final static String MENORQUE = "LESS";
        
        /** The Constant MENORIGUALQUE. */
        private final static String MENORIGUALQUE = "LESSEQUAL";
        
	/**
	 * Instantiates a new operation types.
	 *
	 * @param value the value
	 */
	private OperationTypes(String value){
		this.value = value;
	}
	
        /**	Method responsible to the resulting value overwrite the toString
         * @see java.lang.Enum#toString()
         */
        @Override
	public String toString(){
		return value;
	}
	
	/**
	 * Method responsible to Parses the string received.
	 *
	 * @param s the s
	 * @return the operation types
	 */
	public static OperationTypes parse(String s) {
		s = s.trim().toUpperCase();
		if (s.equals(EQUAL.toString()) || s.equals(IGUAL) || 
                    s.equals(PREFIXNOT + DISTINCT.toString()) || s.equals(PREFIXNOT + DISTINTO))
			return EQUAL;
		else if (s.equals(GREATER.toString()) || s.equals(MAYORQUE) || 
                         s.equals(PREFIXNOT + LESSEQUAL.toString()) || s.equals(PREFIXNOT + MENORIGUALQUE))
			return GREATER;
                else if (s.equals(LESS.toString()) || s.equals(MENORQUE) || 
                         s.equals(PREFIXNOT + GREATEREQUAL.toString()) || s.equals(PREFIXNOT + MAYORIGUALQUE))
			return LESS;
                else if (s.equals(GREATEREQUAL.toString()) || s.equals(MAYORIGUALQUE) || 
                         s.equals(PREFIXNOT + LESS.toString()) || s.equals(PREFIXNOT + MENORQUE))
			return GREATEREQUAL;
                else if (s.equals(LESSEQUAL.toString()) || s.equals(MENORIGUALQUE) || 
                         s.equals(PREFIXNOT + GREATER.toString()) || s.equals(PREFIXNOT + GREATER.toString()))
			return LESSEQUAL;
                else if (s.equals(DISTINCT.toString()) || s.equals(DISTINTO) || 
                         s.equals(PREFIXNOT + EQUAL.toString()) || s.equals(PREFIXNOT + IGUAL))
			return DISTINCT;
                else if (s.equals(IN.toString()))
                        return IN;
                else if (s.equals(NOTIN.toString()) || 
                         s.equals(PREFIXNOT + IN.toString()))
			return NOTIN;
		else
			return EQUAL;
	}
}