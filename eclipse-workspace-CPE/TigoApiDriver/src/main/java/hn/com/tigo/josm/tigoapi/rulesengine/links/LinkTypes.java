/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.tigoapi.rulesengine.links;

/**
 * The enum LinkTypes contains the operator logical to make the comparison for TigoApiDriver project.
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public enum LinkTypes {
	
	/** The and. */
	AND("AND"),
	
	/** The or. */
	OR("OR");
	
	/** The value. */
	private final String value;
	
	/**
	 * Instantiates a new link types.
	 *
	 * @param value the value
	 */
	private LinkTypes(String value){
		this.value = value;
	}
	
        /* (non-Javadoc)
         * @see java.lang.Enum#toString()
         */
        @Override
	public String toString(){
		return value;
	}
	
	/**
	 * Get operator logical parsing a String.
	 *
	 * @param s the s
	 * @return the link types
	 */
	public static LinkTypes parse(String s) {
		s = s.trim().toUpperCase();
		if (s.equals(AND.toString()))
			return AND;
		else if (s.equals(OR.toString()))
			return OR;
		else
			return AND;
	}
}