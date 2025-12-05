/*
 * Classname: RMPatternLayout
 * @version 3.5
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.logger;

import org.apache.log4j.PatternLayout;
import org.apache.log4j.helpers.PatternParser;

/**
 * The Class CorePatternLayout.
 * 
 * @author gquinones
 */
public class RMPatternLayout extends PatternLayout{
	
	/**
	 * The Constant NAME_THREAD.
	 */
	private static final char NAME_THREAD = 'z';
	
	/**
	 * Instantiates a new pattern layout.
	 */
	public RMPatternLayout(){
		super();
	}
    
    /**
     * Instantiates a new pattern layout.
     *
     * @param pattern the pattern
     */
    public RMPatternLayout(String pattern) {
        super(pattern);
    }    

    /* (non-Javadoc)
     * @see org.apache.log4j.PatternLayout#createPatternParser(java.lang.String)
     */
    @Override
    protected PatternParser createPatternParser(String pattern){
      return new PatternParser(pattern) {

        @Override
        protected void finalizeConverter(char c) {

        switch (c) {
          case NAME_THREAD:
        	  currentLiteral.setLength(0);
              addConverter(new RMPatternConverter());
              break;

          default:
              super.finalizeConverter(c);
              break;
          }
        }
      };  
    }
}
