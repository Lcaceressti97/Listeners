package hn.com.tigo.ne.rest;

import java.util.HashSet;
import java.util.Set;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;


@ApplicationPath("/")
public class SuperRecargaCPERestApplication extends Application {


	public SuperRecargaCPERestApplication() {
	}

	/* (non-Javadoc)
	 * @see javax.ws.rs.core.Application#getClasses()
	 */
	@Override
	public Set<Class<?>> getClasses() {
		final Set<Class<?>> classes = new HashSet<Class<?>>();
		classes.add(SuperRecargaCPERestImpl.class);
		return classes;
	}

}
