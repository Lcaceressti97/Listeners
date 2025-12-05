package com.millicom.rm.web.auth;

import com.millicom.rm.api.exceptions.LDAPException;

/**
 * @author gquinones
 *
 */
public class ClientLDAP {

	/**
	 * 
	 */
	private LDAPAuthentication ldapResource = null;

	
	/**
	 * @throws LDAPException 
	 */
	public ClientLDAP() throws LDAPException   {
		this.ldapResource = new LDAPAuthentication();
	}
	
	/**
	 * @param user
	 * @param pwd
	 * @return
	 * @throws LDAPException 
	 */
	public boolean isValidUser(String user, String pwd) throws LDAPException  {
		return ldapResource.connect(user, pwd);
	}
	
	/**
	 * @throws LDAPException 
	 */
	public void disconnect() throws LDAPException  {
		ldapResource.disconnect();
	}
}