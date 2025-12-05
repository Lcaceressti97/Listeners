package hn.com.tigo.ne.rest;

import hn.com.tigo.ne.inbound.restEpin;

import java.util.HashSet;
import java.util.Set;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

@ApplicationPath("/")
public class RestSysLogApplication extends Application {
    public RestSysLogApplication() {
        super();
    }

    @Override
    public Set<Class<?>> getClasses() {
        final Set<Class<?>> classes = new HashSet<Class<?>>();
        // register root resource
        classes.add(restEpin.class);
        //Add here the resource classes which need to exposed via Jersey
        return classes;
    }

}
