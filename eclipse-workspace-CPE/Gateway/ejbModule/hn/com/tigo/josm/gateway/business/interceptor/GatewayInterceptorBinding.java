/**
 * GatewayInterceptorBinding.java
 * Gateway
 * Copyright (C) Tigo Honduras
 */
package hn.com.tigo.josm.gateway.business.interceptor;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.interceptor.InterceptorBinding;

/**
 * GatewayInterceptorBinding.
 * 
 * Interface for gateway's interceptors
 *
 * @author Jose David Martinez Rico
 * @version 1.0
 * @see {@link InterceptorBinding}, {@link Retention}, {@link Target}
 * @since 27/10/2014 05:34:29 PM
 */
@InterceptorBinding
@Retention(RUNTIME)
@Target({ METHOD, TYPE })
public @interface GatewayInterceptorBinding {

}
