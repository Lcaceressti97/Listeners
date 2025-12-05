package hn.com.tigo.util.jersey.filter;

import java.lang.reflect.Method;
import java.security.Principal;

import javax.annotation.Priority;
import javax.annotation.security.DenyAll;
import javax.annotation.security.PermitAll;
import javax.ws.rs.GET;
import javax.ws.rs.Priorities;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.client.Invocation;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ResourceInfo;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Form;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.ext.Provider;

import org.apache.commons.lang3.StringUtils;

import hn.com.tigo.util.jersey.security.User;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;

@Provider
@Priority(Priorities.AUTHENTICATION)
public class JwtTokenBasedFilter implements ContainerRequestFilter {

    private static final String APPLICATION_WADL = "application.wadl";

    @Context
    private ResourceInfo resourceInfo;

    private static final String REALM = "upsell";// TODO se debe permitir cambiar dependendiendo del modulo

    private static final String AUTHENTICATION_SCHEME = "Bearer";

    private static final String PRIVATE_KEY = "Authorization";

    public void filter(ContainerRequestContext requestContext) {

        Method method = resourceInfo.getResourceMethod();
        String path = requestContext.getUriInfo().getPath(true);

        if (StringUtils.equalsIgnoreCase(requestContext.getMethod(), "OPTIONS")) {
            return;
        }

        if (method.isAnnotationPresent(GET.class)
                && path.contains(APPLICATION_WADL)) {
            return;
        }

        // Access allowed for all
        if (!method.isAnnotationPresent(PermitAll.class)) {

            // Access denied for all
            if (method.isAnnotationPresent(DenyAll.class)) {
                abortWithUnauthorized(requestContext);
                return;
            }

            // 1. Obtiene el header con el privateKey
            String privateKeyHeaderValue = requestContext.getHeaderString(PRIVATE_KEY);

            // 2. Valida si está el privateKey
            if (privateKeyHeaderValue == null || privateKeyHeaderValue.isEmpty()) {
                abortWithUnauthorized(requestContext);
                return;
            }

            try {

                // Se valida el token
                User user = null;

                Client client = ClientBuilder.newClient();
                WebTarget webTarget = client.target("http://localhost:7001/upsell-authentication-api/resources/v1")
                        .path("jwttoken").path("validate");

                Form form = new Form();
                form.param("token", privateKeyHeaderValue);
                form.param("realm", REALM);

                Invocation.Builder invocationBuilder = webTarget.request(MediaType.APPLICATION_FORM_URLENCODED);
                Response response = invocationBuilder.accept(MediaType.APPLICATION_JSON)
                        .post(Entity.form(form));

                System.out.println(response.getStatus());

                if (Response.Status.ACCEPTED.getStatusCode() == response.getStatus()) {

                    user = response.readEntity(User.class);

                    System.out.println(user.toString());
                    injectUser(requestContext, user);
                }

                // TODO throw error for status diferente

            } catch (ExpiredJwtException e1) {
                // TODO El token expiró
                abortWithUnauthorized(requestContext);
            } catch (MalformedJwtException e1) {
                // TODO El token es inválido
                abortWithUnauthorized(requestContext);
            }
        }

    }

    private void injectUser(final ContainerRequestContext requestContext, final User user) {
        requestContext.setSecurityContext(new SecurityContext() {

            public boolean isUserInRole(String role) {
                System.out.println("role " + role);

                // TODO implementar la logica para manejar los roles

                return true;
            }

            public boolean isSecure() {
                return requestContext.getSecurityContext().isSecure();
            }

            public Principal getUserPrincipal() {
                return user;
            }

            public String getAuthenticationScheme() {
                return requestContext.getSecurityContext().getAuthenticationScheme();
            }
        });
    }

    /**
     * Abort the filter chain with a 401 status code response the WWW-Authenticate header is sent along with the
     * response
     * 
     * @param requestContext
     */
    private void abortWithUnauthorized(ContainerRequestContext requestContext) {
        requestContext.abortWith(
                Response.status(Response.Status.UNAUTHORIZED)
                        .header(HttpHeaders.WWW_AUTHENTICATE,
                                AUTHENTICATION_SCHEME + " realm=\"" + REALM + "\"")
                        .build());
    }
}