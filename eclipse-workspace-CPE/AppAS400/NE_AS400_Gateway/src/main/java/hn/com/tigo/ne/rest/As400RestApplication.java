package hn.com.tigo.ne.rest;

import java.util.HashSet;
import java.util.Set;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

/**
 * As400RestApplication.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 7/05/2018 12:04:08 PM 2018
 */
@ApplicationPath("/")
public class As400RestApplication extends Application {

	/**
	 * Instantiates a new as 400 rest application.
	 */
	public As400RestApplication() {
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.ws.rs.core.Application#getClasses()
	 */
	@Override
	public Set<Class<?>> getClasses() {
		final Set<Class<?>> classes = new HashSet<Class<?>>();
		classes.add(As400RestImpl.class);
		return classes;
	}

}
