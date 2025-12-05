/**
 * BrokerInterceptorBinding.java
 * Broker
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.broker.interceptor;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.interceptor.InterceptorBinding;

/**
 * BrokerInterceptorBinding. Interface for broker's interceptors
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version
 * @see
 * @since 27/10/2014 05:34:29 PM 2014
 */
@InterceptorBinding
@Retention(RUNTIME)
@Target({ METHOD, TYPE })
public @interface BrokerInterceptorBinding {

}
