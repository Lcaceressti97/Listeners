package com.millicom.rm.entity.annotation;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RUNTIME)
public @interface FieldToExport {
	
	/**
	 * @return label field class
	 */
	String label();
	
	/**
	 * @return foreigner field name 
	 */
	String fields() default "";
	
	
	/**
	 * Complex relation.
	 *
	 * @return true, if successful
	 */
	boolean complexRelation() default false;
	
	/**
	 * Column order.
	 *
	 * @return the string
	 */
	String columnOrder() default "";

}
