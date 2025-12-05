/*
 * 
 * 
 * @Tigo Honduras (R) 2019
 */
package hn.com.tigo.util.jersey.filter;

import java.io.IOException;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.ext.Provider;

/**
 * Filtro para los servicios REST para agregar el soporte CORS y permitir el acceso a los servicios en un ambiente de
 * desarrollo
 */
@Provider
public class CORSFilter implements ContainerResponseFilter {

    /**
     * Filter.
     *
     * @param request  the request
     * @param response the response
     * @throws IOException Signals that an I/O exception has occurred.
     */
    public void filter(ContainerRequestContext request,
            ContainerResponseContext response) throws IOException {

        response.getHeaders().add("Access-Control-Allow-Credentials", "true");

        response.getHeaders().add("Access-Control-Allow-Headers",
                "authorization,content-type");

        response.getHeaders().add("Access-Control-Allow-Methods",
                "GET,HEAD,PUT,PATCH,POST,DELETE");

        response.getHeaders().add("Access-Control-Allow-Origin", "*");
        // response.getHeaders().add("Access-Control-Max-Age", "3600");

    }

}
