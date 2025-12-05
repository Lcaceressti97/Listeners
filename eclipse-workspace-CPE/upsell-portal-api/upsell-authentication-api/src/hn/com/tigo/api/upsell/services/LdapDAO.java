package hn.com.tigo.api.upsell.services;

import java.util.Hashtable;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class LdapDAO {
	  private static final Logger LOGGER = LogManager.getLogger(LdapDAO.class);
	
	public String authenticateUser(String login, String password, DirContext context){
		String dn = null;
		String result = null;
		try {
			dn = findUser(login, context);
			if (dn==null){
				LOGGER.error("Error de autenticacion en LDAP");
			}
			Hashtable<String, String> env = new Hashtable<String, String>();
			DirContext ctx;
			env.put(Context.INITIAL_CONTEXT_FACTORY,"ldap.context");
			env.put(Context.PROVIDER_URL,"ldap.url");
			env.put(Context.SECURITY_AUTHENTICATION, "simple");
			env.put(Context.SECURITY_PRINCIPAL, dn);
			env.put(Context.SECURITY_CREDENTIALS, password);
			ctx =  new InitialDirContext(env);
			result = ctx.getNameInNamespace();
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}
		return result;
	}


	private String findUser(final String login,DirContext context) throws NamingException {
		String dn = null;
		String accountLdap="ldap.account";
		String[] attributeFilter = { "cn", accountLdap };
		SearchControls sc = new SearchControls();
		sc.setReturningAttributes(attributeFilter);
		sc.setSearchScope(SearchControls.SUBTREE_SCOPE);
		String loginSearch=encodeForLDAP(login, true);
		String searchFilter = "(" +accountLdap+ "=" + loginSearch + ")";
		NamingEnumeration<SearchResult> results = context.search("", searchFilter, sc);
		if (results.hasMoreElements()) {
			SearchResult searchResult = results.next();
			dn = searchResult.getNameInNamespace();
		}
		return dn;
	}
	
	public static String encodeForLDAP(final String input, final boolean encodeWildcards) {
		if (input == null) {
			return null;
		}
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < input.length(); i++) {
			char c = input.charAt(i);
			if (charAppend(sb, c, encodeWildcards).equals(sb)){
				sb.append(c);
			}
		}
		return sb.toString();
	}
	
	private static StringBuilder charAppend(final StringBuilder sb2,final char c, final boolean encodeWildcards){
		StringBuilder sb=sb2;
		if (c == '\\') {
			sb.append("\\5c");
		} else if ((c == '*') && encodeWildcards) {
			sb.append("\\2a");
		} else if (c == '(') {
			sb.append("\\28");
		} else if (c == ')') {
			sb.append("\\29");
		} else if (c == '\0') {
			sb.append("\\00");
		}
		return sb;
	}

}
