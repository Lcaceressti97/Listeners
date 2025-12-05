package com.millicom.rm.web.auth;

import java.util.Hashtable;

import javax.naming.Context;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.security.auth.login.LoginException;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.LDAPException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote;

/**
 * 
 * @author gquinones
 */
public final class LDAPAuthentication {
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(LDAPAuthentication.class);

	/**
	 * Context LDAP
	 */
	public static final String LDAPCTXFACTORY = "com.sun.jndi.ldap.LdapCtxFactory";

	/**
	 * Ldap authentication mode
	 */
	public static final String AUTHENTICATION_SIMPLE = "simple";

	/**
	 * LDAP DirContext
	 */
	private DirContext dirContext = null;

	/**
	 * Connection url
	 */
	private String url = null;

	/**
	 * LDAP Domain
	 */
	private String domain = null;

	/**
	 * Distinguished Names
	 */
	private String dn = null;

	/**
	 * Server LDAP
	 */
	private String host = null;

	/**
	 * Port server LDAP
	 */
	private String port = null;

	
	/**
	 * @throws Exception
	 */
	public LDAPAuthentication() throws LDAPException {
		
		final IManagerSystemParameterRemote systemParameterManager = HandlerLookupEjb.getSystemParameterManager();

		try {
			this.host = systemParameterManager.getSystemParameterStringValue(EnumSystemParameterName.LDAP_HOST);
		} catch (BasePersistenceException e) {
			logger.error("Error get system parameter", e);
			throw new LDAPException("ERROR-LDAP: There is no system parameter called "+ EnumSystemParameterName.LDAP_HOST, e);
		}
		
		try {
			this.port = systemParameterManager.getSystemParameterStringValue(EnumSystemParameterName.LDAP_PORT);
		} catch (BasePersistenceException e) {
			logger.error("Error get system parameter", e);
			throw new LDAPException("ERROR-LDAP: There is no system parameter called "+ EnumSystemParameterName.LDAP_PORT, e);
		}
		
		try {
			this.domain = systemParameterManager.getSystemParameterStringValue(EnumSystemParameterName.LDAP_DOMAIN);
		} catch (BasePersistenceException e) {
			logger.error("Error get system parameter", e);
			throw new LDAPException("ERROR-LDAP: There is no system parameter called "+ EnumSystemParameterName.LDAP_DOMAIN, e);
		}
	}


	/**
	 * @param username
	 * @param password
	 * @return
	 * @throws Exception
	 */
	public boolean connect(String username, String password) throws LDAPException {
		try {
			url = "ldap://" + host + ":" + port + "/";
			Hashtable<Object, Object> env = new Hashtable<Object, Object>();
			env.put(Context.INITIAL_CONTEXT_FACTORY, LDAPCTXFACTORY);
			env.put(Context.PROVIDER_URL, url);
			env.put(Context.SECURITY_AUTHENTICATION, AUTHENTICATION_SIMPLE);
			env.put(Context.SECURITY_CREDENTIALS, password);
			env.put(Context.SECURITY_PRINCIPAL, username + "@" + domain);
			dirContext = new javax.naming.directory.InitialDirContext(env);
			
			if (password.trim().length() == 0){
				throw new LoginException("Password is empty");
			}
			return true;
		} catch (NamingException e) {
			logger.error("ERROR-LDAP: "+e.getMessage(), e);
			return false;
		} catch (Exception e) {
			logger.error("ERROR-LDAP: Error connecting to the LDAP server", e);
			throw new LDAPException("ERROR-LDAP: Error connecting to the LDAP server "+url, e);
		}
	}

	
	/**
	 * @throws Exception
	 */
	public void disconnect() throws LDAPException {
		try {
			if (dirContext != null) {
				dirContext.close();
				dirContext = null;
			}
		} catch (NamingException e) {
			logger.error("ERROR-LDAP: "+e.getMessage(), e);
			throw new LDAPException("ERROR-LDAP: Error disconnecting the LDAP server " + url, e);
		}

	}
	
	/**
	 * @return
	 */
	public DirContext getDirContext() {
		return dirContext;
	}

	/**
	 * @param dirContext
	 */
	public void setDirContext(DirContext dirContext) {
		this.dirContext = dirContext;
	}

	/**
	 * @return
	 */
	public String getDn() {
		return dn;
	}
	
	/**
	 * @param dn
	 */
	public void setDn(String dn) {
		this.dn = dn;
	}

	/**
	 * @return
	 */
	public String getDomain() {
		return domain;
	}

	/**
	 * @param domain
	 */
	public void setDomain(String domain) {
		this.domain = domain;
	}

	/**
	 * @return
	 */
	public String getHost() {
		return host;
	}
	
	/**
	 * @param host
	 */
	public void setHost(String host) {
		this.host = host;
	}
	
	/**
	 * @return
	 */
	public String getPort() {
		return port;
	}

	/**
	 * @param port
	 */
	public void setPort(String port) {
		this.port = port;
	}

}