/*
 * Classname: RMPatternConverter
 * @version 3.5
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.logger;

import org.apache.log4j.helpers.PatternConverter;
import org.apache.log4j.spi.LoggingEvent;

/**
 * The Class CorePatternConverter.
 * 
 * @author gquinones
 */
public class RMPatternConverter extends PatternConverter {
	
	/**
	 * The Constant LABEL_THREAD.
	 */
	private static final String LABEL_THREAD = "Thread:";
 
    /* (non-Javadoc)
     * @see org.apache.log4j.helpers.PatternConverter#convert(org.apache.log4j.spi.LoggingEvent)
     */
    @Override
    protected String convert(LoggingEvent evt) {
        return LABEL_THREAD + String.valueOf((Thread.currentThread()).getId());
    }
}
