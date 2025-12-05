/*
 * Classname: DateUtil.java
 * @version 8/05/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.util;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * The Class DateUtil.
 */
public class DateUtil {
	
	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(DateUtil.class);
	
	
	
	
	/**
	 * Gets the date in time zone.
	 *
	 * @param date
	 *            the date
	 * @param localTimeZone
	 *            the local time zone
	 * @return the date in time zone
	 */
	public static Date getDateInTimeZone(TimeZone localTimeZone){
		TimeZone defaultTime = TimeZone.getDefault();
		LOGGER.debug("Default Time Zone "+defaultTime.getID());
		
		try {
			Long timeMillis = System.currentTimeMillis();
			
			TimeZone.setDefault(localTimeZone);
			
			Calendar call = Calendar.getInstance();
			call.setTime(new Date(timeMillis));
			
			Date localDate = call.getTime();
			
			LOGGER.debug("Local Time Zone "+localTimeZone.getID());
			LOGGER.debug("Date local "+localDate.toString());
			
			return localDate;
		} finally {
			TimeZone.setDefault(defaultTime);
		}
		
	}
	
	
    /**
	 * Convert to gmt.
	 *
	 * @param d
	 *            the d
	 * @param originTZ
	 *            the origin tz
	 * @return the date
	 */
    public static Date convertToGMT(Date d, TimeZone tz){
        Date ret = new Date( d.getTime() - tz.getRawOffset() );

        // if we are now in DST, back off by the delta.  Note that we are checking the GMT date, this is the KEY.
        if ( tz.inDaylightTime( ret )){
            Date dstDate = new Date( ret.getTime() - tz.getDSTSavings() );

            // check to make sure we have not crossed back into standard time
            // this happens when we are on the cusp of DST (7pm the day before the change for PDT)
            if ( tz.inDaylightTime( dstDate )){
                ret = dstDate;
            }
         }
        
         return ret;
    }
	
    /**
	 * Convert to gmt.
	 *
	 * @param d
	 *            the d
	 * @param originTZ
	 *            the origin tz
	 * @return the date
	 */
    public static Date convertToGMT(Date d, String originTZ){
        TimeZone tz = TimeZone.getTimeZone(originTZ);
        return convertToGMT(d, tz);
    }

}
