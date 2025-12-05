package hn.com.tigo.api.upsell.services;

import java.util.Hashtable;

import javax.naming.Context;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

import hn.com.tigo.api.upsell.v1.resources.LDAPConnectionException;

public class ConnectionServices {

	
	public static DirContext getLdapConnection() throws LDAPConnectionException {
		Hashtable<String, String> env = new Hashtable<String, String>();
		DirContext ctx = null;

		env.put(Context.INITIAL_CONTEXT_FACTORY, "ldap.context");
		env.put(Context.PROVIDER_URL, "ldap.url" + "ldap.domain");
		env.put(Context.SECURITY_AUTHENTICATION, "simple");
		env.put(Context.SECURITY_PRINCIPAL,"ldap.user");
		env.put(Context.SECURITY_CREDENTIALS,"ldap.password");
		try {
			ctx = new InitialDirContext(env);
		} catch (NamingException e) {
			throw new LDAPConnectionException("No se pudo obtener el contexto LDAP", e);
		}

		return ctx;
	}
}
