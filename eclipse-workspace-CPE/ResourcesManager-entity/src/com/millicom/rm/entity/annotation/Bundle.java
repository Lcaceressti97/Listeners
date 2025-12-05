package com.millicom.rm.entity.annotation;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * @author gquinones
 *
 */
@Target(ElementType.FIELD)
@Retention(RUNTIME)
public @interface Bundle {
	/**
	 * @return label field class
	 */
	String label();
	
	/**
	 * @return foreigner field name 
	 */
	String field() default "";
	
	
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
