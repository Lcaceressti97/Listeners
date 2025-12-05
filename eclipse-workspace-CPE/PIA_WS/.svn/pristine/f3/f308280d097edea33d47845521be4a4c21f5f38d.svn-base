package hn.com.tigo.pia.ws.dao;

import hn.com.tigo.pia.ws.util.ContextProperties;
import hn.com.tigo.pia.ws.util.Security;

import java.util.Hashtable;

import javax.naming.AuthenticationException;
import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;

import org.apache.log4j.Logger;

/**
 * Data Access Object encargado de consultar los datos de los usuarios que se encuentran
 * registrados en el LDAP de Tigo
 */
public class LdapDAO {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(LdapDAO.class);

	/**
	 * Realiza la autenticación de usuarios en el LDAP
	 * @param login Login del usuario a autenticar
	 * @param password Contraseña del usuario
	 * @param context Contexto de LDAP en el cual se realizará la búsqueda del usuario para autenticación.
	 * @return Namespace LDAP del usuario
	 * @throws NotFoundException Cuando no se encuentra el usuario o la contraseña es incorrecta
	 * @throws DAOException Cuando ocurre un error técnico en la consulta.
	 * @author Alejandro Cárcamo Castaño - Ingeneo S.A.S.
	 * @throws AuthenticationException 
	 * @created Feb 2, 2012
	 */
	public String authenticateUser(String login, String password, DirContext context) throws  DAOException {
		String dn = null;
		String result = null;
		try {
			dn = findUser(login, context);
			if (dn==null){
				throw new DAOException("Error de autenticacion en LDAP");
			}
			Hashtable<String, String> env = new Hashtable<String, String>();
			DirContext ctx;
			env.put(Context.INITIAL_CONTEXT_FACTORY, ContextProperties.getProperty("ldap.context"));
			env.put(Context.PROVIDER_URL, ContextProperties.getProperty("ldap.url"));
			env.put(Context.SECURITY_AUTHENTICATION, "simple");
			env.put(Context.SECURITY_PRINCIPAL, dn);
			env.put(Context.SECURITY_CREDENTIALS, password);
			ctx =  new InitialDirContext(env);
			result = ctx.getNameInNamespace();
		} catch (AuthenticationException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Autenticación fallida. Contraseña incorrecta");
		} catch (NamingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("No se pudo realizar la autenticación del usuario");
		}
		return result;
	}

	/**
	 * Realiza la búsqueda de la entrada ldap de un usuario mediante su login.
	 * @param login Login del usuario a buscar
	 * @param context Contexto de  LDAP en el cual se realizará la búsqueda
	 * @return String con ruta completa (domain name) del usuario. Ejemplo: dn=Pedro Pérez,dc=celtel,dc=net
	 * @throws NamingException Cuando ocurre un problema en la búsqueda
	 * @author Alejandro Cárcamo Castaño - Ingeneo S.A.S.
	 * @created Feb 1, 2012
	 */
	private String findUser(final String login,DirContext context) throws NamingException {
		String dn = null;
		String accountLdap=ContextProperties.getProperty("ldap.account");
		String[] attributeFilter = { "cn", accountLdap };
		SearchControls sc = new SearchControls();
		sc.setReturningAttributes(attributeFilter);
		sc.setSearchScope(SearchControls.SUBTREE_SCOPE);
		String loginSearch=Security.encodeForLDAP(login, true);
		String searchFilter = "(" +accountLdap+ "=" + loginSearch + ")";
		NamingEnumeration<SearchResult> results = context.search("", searchFilter, sc);
		if (results.hasMoreElements()) {
			SearchResult searchResult = results.next();
			dn = searchResult.getNameInNamespace();
		}
		return dn;
	}
}
