package hn.com.tigo.pia.ws.facade;

import hn.com.tigo.pia.ws.dao.DAOException;
import hn.com.tigo.pia.ws.dao.LdapDAO;
import hn.com.tigo.pia.ws.db.ConnectionManager;
import hn.com.tigo.pia.ws.db.LDAPConnectionException;

import javax.naming.NamingException;
import javax.naming.directory.DirContext;

import org.apache.log4j.Logger;

/**
 * Clase encargada de gestionar la lógica de autenticación de usuarios en LDAP
 * 
 */
public class LdapFacade {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(LdapFacade.class);

	/**
	 * Maneja la autenticación y la conexión para realizarla
	 * @param login Login del usuario
	 * @param password contraseña del usuariko
	 * @return Namespace LDAP del usuario
	 * @throws BusinessException Cuando el usuario no se encuentra o su contraseña es incorrecta
	 * @author Alejandro Cárcamo Castaño - Ingeneo S.A.S.
	 * @throws LDAPConnectionException 
	 * @throws  
	 * @throws Exception 
	 * @created Feb 1, 2012
	 */
	public String authenticateUser(String login, String password) throws LDAPConnectionException  {
		LdapDAO ldapDAO = new LdapDAO();
		DirContext ctx = null;
		try {
			ctx = ConnectionManager.getLdapConnection();
			return ldapDAO.authenticateUser(login, password, ctx);
		} catch (LDAPConnectionException e) {
			LOGGER.error(e.getMessage(), e);
			throw new LDAPConnectionException(e.getMessage(), e);
		} catch (DAOException e) {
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
	}

}
