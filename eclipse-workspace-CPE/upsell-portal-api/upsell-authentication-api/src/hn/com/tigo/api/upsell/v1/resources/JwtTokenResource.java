package hn.com.tigo.api.upsell.v1.resources;

import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.ws.rs.Consumes;
import javax.ws.rs.FormParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.api.upsell.services.ConnectionServices;
import hn.com.tigo.api.upsell.services.LdapDAO;
import hn.com.tigo.util.application.exception.AppException;
import hn.com.tigo.util.jersey.helper.JwtTokenHelper;
import hn.com.tigo.util.jersey.security.User;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;

@Path("jwttoken")
public class JwtTokenResource {
	  private static final Logger LOGGER = LogManager.getLogger(JwtTokenResource.class);
    @POST
    @Path("/authenticate")
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response authenticateUser(@FormParam("username") String username,
            @FormParam("password") String password) {

        try {

        	LdapDAO ldapDAO = new LdapDAO();
    		DirContext ctx = null;
    		try {
    			ctx = ConnectionServices.getLdapConnection();
    			String response = ldapDAO.authenticateUser(username, password, ctx);
    			LOGGER.info(response);
    		} catch (LDAPConnectionException e) {
    			LOGGER.error(e.getMessage(), e);
    			throw new LDAPConnectionException(e.getMessage(), e);
    		} catch (Exception e) {
    			LOGGER.error(e.getMessage(), e);
    			throw new LDAPConnectionException(e.getMessage(), e);
    		}finally {
    			if(ctx != null) {
    				try {
    					ctx.close();
    				} catch (NamingException e) {
    					LOGGER.error(e.getMessage(), e);
    				}
    			}
    		}
            // 1 Construir el servicio al active directory
            // 2. Consumir el servicio y controlar excepciones con 401/403/404
            boolean isValid = Boolean.TRUE;

            // 404 Not found
            // 401 una
            // 403 foribend
            // 500

            // 3. Construir otro servicio para consultar los realms (el servicio lee de archivo de propiedes en el
            // <base_domain>) user=realm1,realm2,realm3 nombre del archivo <base_domain>/auth-users-realms.properties o
            // json
            // 4. Enviarlo al token
            String[] realm = { "upsell" };// TODO obtener el realm de bd? o de cliente?
            String token = issueToken(realm, username, password);

            // Return the token on the response
            return Response.accepted(token).build();

        } catch (Exception e) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }
    }
    
  

    @POST
    @Path("/validate")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response validateToken(@FormParam("token") String token, @FormParam("realm") String realm) {
        // TODO mejorar

        try {

            // 1. validar token
            User user = JwtTokenHelper.getInstance().tokenToUser(token);

            // 2. buscar que el realm de parametro esté entre los realm del token.
            boolean isRealValid = true;

            // 3. consultar los realms (el servicio lee de archivo de propiedes en el
            // <base_domain>) user=realm1,realm2,realm3 nombre del archivo <base_domain>/auth-users-realms.properties
            isRealValid = true; // 401/403

            return Response.accepted(user).build();

        } catch (ExpiredJwtException e) {
            // TODO Auto-generated catch block
            return Response.status(Response.Status.UNAUTHORIZED).build();
        } catch (MalformedJwtException e) {
            // TODO Auto-generated catch block
            return Response.status(Response.Status.UNAUTHORIZED).build();
        } catch (AppException e) {
            // TODO Auto-generated catch block
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
    }

    @POST
    @Path("/invalidate")
    @Produces(MediaType.APPLICATION_JSON)
    public Response validateToken(@FormParam("token") String token) {
        // TODO. Agregar una forma de invalidar el token JWT
        
        return Response.ok().build();
    }

    private String issueToken(String[] realm, String username, String password) {
        // Issue a token (can be a random String persisted to a database or a JWT token)
        // The issued token must be associated to a user
        // Return the issued token

        // Agregar el expirationMinutesLimit en un archivo de propiedades expirationLimit=1400 o json
        // <base_domain>/auth-config.properties
        return JwtTokenHelper.getInstance().buildToken(realm, username, password, 1400L);
    }

}
