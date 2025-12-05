	package com.millicom.rm.web.auth;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.security.auth.Subject;
import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.NameCallback;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.callback.UnsupportedCallbackException;
import javax.security.auth.login.LoginException;
import javax.security.auth.spi.LoginModule;

import org.apache.commons.lang.BooleanUtils;

import com.millicom.rm.api.enums.EnumAuthMode;
import com.millicom.rm.api.enums.EnumProviderType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.LDAPException;
import com.millicom.rm.api.exceptions.RMLoginException;
import com.millicom.rm.api.exceptions.TechnicalException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.EncryptionUtil;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.security.Permission;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 *
 * @author gquinones
 *
 */
public class SecurityLoginModule implements LoginModule, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(SecurityLoginModule.class);
	
	/**
	 * 
	 */
	private Subject subject;
	
	/**
	 * 
	 */
	private CallbackHandler callbackHandler;
	
	/**
	 * 
	 */
	private Map<String, ?> options;
	
	/**
	 * 
	 */
	protected String username;
	
	/**
	 * 
	 */
    private boolean loginOk;

	/**
	 * 
	 */
	private char[] credential;

	/**
	 * 
	 */
	private String encryptedPassword;
	
	/**
	 * 
	 */
	private LDAPAuthentication ldapAuthentication;

	/**
	 * 
	 */
	private User user;
	
	/**
	 * User provider
	 */
	private Provider provider;
	
	
	/**
	 * Providers by provider
	 */
	private List<Provider> providers;
	
	/**
	 * Provider type
	 */
	private EnumProviderType providerType;

	
	/* (non-Javadoc)
	 * @see javax.security.auth.spi.LoginModule#initialize(javax.security.auth.Subject, javax.security.auth.callback.CallbackHandler, java.util.Map, java.util.Map)
	 */
	@Override
	public void initialize(Subject subject, CallbackHandler callbackHandler,
			Map<String, ?> sharedState, Map<String, ?> options) {
		logger.debug("Initialize login module");
		this.subject = subject;
		this.callbackHandler = callbackHandler;
		this.options = options;
		logger.debug("Initialize login module end");
	}

	/* (non-Javadoc)
	 * @see javax.security.auth.spi.LoginModule#login()
	 */
	@Override
	public boolean login() throws LoginException {
		loginOk = false;
		
		// Invoke callback
		getUsernameAndPassword();
		logger.debug("Check login for user: " + username);

			try{
				user = HandlerLookupEjb.getUserManager().getUser(username);
			}catch (BasePersistenceException e) {
				logger.error("Login Failed, error getting user",e);
				throw new TechnicalException("Login Failed, error getting user");
			}

			if (user == null) {
				logger.error("Login Failed. User not found: " + username);
				String message = MessagesProperties.getProperty(KeyMessages.ERROR_LOGIN_NOT_EXIST_USER, username);
				throw new RMLoginException(message);
			}

			// validate user's status
			if (EnumStatus.INACTIVE.equals(user.getStatus())) {
				logger.error("Login Failed. User is in disabled state");
				String message = MessagesProperties.getProperty(KeyMessages.ERROR_LOGIN_INACTIVE_USER, username);
				throw new RMLoginException(message);
			}
			
			// validate provider status
			provider = user.getProvider();
			if(provider != null && provider.getId() != null){
				if(!EnumStatus.ACTIVE.equals(provider.getStatus())) {
					logger.error("Login Failed. User provider is in disabled state");
					String message = MessagesProperties.getProperty(
							KeyMessages.ERROR_LOGIN_INACTIVE_USER_PROVIDER,
							provider.getName()
					);
					
					throw new RMLoginException(message);
				}
				
				if(BooleanUtils.isTrue(provider.getSupervisor())){
					try {
						providers = HandlerLookupEjb.getProviderManager().getProvidersBySupervisor(provider);
						
						if(providers != null && !providers.isEmpty()){
							providerType = EnumProviderType.SUPERVISOR;
						} else{
							providerType = EnumProviderType.SUPERVISOR_GLOBAL;
							providers = HandlerLookupEjb.getProviderManager().getOrderedActiveCompleteList("name");
							providers.remove(provider);
						}
					} catch (BasePersistenceException e) {
						logger.error("Login Failed, error getting all providers",e);
						throw new TechnicalException("Login Failed, error getting all providers");
					}
				} else
					providerType = EnumProviderType.PROVIDER;
			} else
				providerType = EnumProviderType.NONE;

			// validate date lock user
			if (user.getDateLock() != null) {
				logger.error("Login Failed. User is locked");
				String message = MessagesProperties.getProperty(KeyMessages.ERROR_LOGIN_LOCKED_USER, username);
				throw new RMLoginException(message);
			}

			// Validate the password
			boolean expected = false;
			
			if(EnumAuthMode.BD.equals(user.getAuthMode())){
				
				try {
					expected = HandlerLookupEjb.getUserManager().existUser(user.getId(),
							encryptedPassword);
				} catch (BasePersistenceException e) {
					logger.error("Login Failed, error validating password",e);
					throw new TechnicalException("Login Failed, error validating password");
				}
				
			}else{
				
				try {
					ldapAuthentication = new LDAPAuthentication();
					expected = ldapAuthentication.connect(username, String.valueOf(credential));
				} catch (LDAPException e) {
					logger.error("Error, invalid login", e);
					String message = MessagesProperties.getProperty(KeyMessages.ERROR_INVALID_LOGIN);
					throw new RMLoginException(message);
				}finally{
					disconnectLDAP();
				}
			}

			if (!expected) {
				logger.error("Login Failed. Invalid password for user");
				String message = MessagesProperties.getProperty(KeyMessages.ERROR_INVALID_LOGIN);
				throw new RMLoginException(message);
			}

			loginOk = true;

			return loginOk;
	}

	/**
	 * 
	 */
	private void disconnectLDAP() {
		try {
			ldapAuthentication.disconnect();
		} catch (LDAPException e) {
			logger.error("Error disconnecting LDAP ", e);
		}
	}
	
	/* (non-Javadoc)
	 * @see javax.security.auth.spi.LoginModule#commit()
	 */
	@Override
	public boolean commit() throws LoginException {
		logger.debug("Commit init");

		if (!loginOk) {
			return loginOk;
		}
	
		Set<String> permissions = getPermissions();
		
		FacesUtil.setVariableSesion(SessionVariable.USER_PERMISSIONS, permissions);
		
		FacesUtil.setVariableSesion(SessionVariable.USERNAME_LOGGED, user.getUsername());

		FacesUtil.setVariableSesion(SessionVariable.USER_LOGGED, user);
		
		FacesUtil.setVariableSesion(SessionVariable.LOGGED_IN, true);
		
		FacesUtil.setVariableSesion(SessionVariable.USER_PROVIDER_TYPE, providerType);
		
		FacesUtil.setVariableSesion(SessionVariable.USER_PROVIDERS, providers);
		
		if (credential != null) {
			Arrays.fill(credential, (char) 0);
		}

		username = null;
		credential = null;
		 
		logger.debug("Commit end");
		return true;

	}

	/**
	 * Removes the identity and user roles added during the commit.
	 * 
	 * @return true always.
	 */
	@Override
	public boolean logout() throws LoginException {
		// Remove the user identity
		
		FacesUtil.removeVariableSession(SessionVariable.USER_LOGGED);
		FacesUtil.removeVariableSession(SessionVariable.USERNAME_LOGGED);
		FacesUtil.removeVariableSession(SessionVariable.USER_PERMISSIONS);
		FacesUtil.removeVariableSession(SessionVariable.USER_PROVIDER_TYPE);
		FacesUtil.removeVariableSession(SessionVariable.USER_PROVIDERS);
		FacesUtil.removeAllVariableSession();
		FacesUtil.invalidateSession();
		
		logger.debug("Logout start");
		return true;
	}

	/* (non-Javadoc)
	 * @see javax.security.auth.spi.LoginModule#abort()
	 */
	@Override
	public boolean abort() throws LoginException {
		logger.debug("Aborting");
		return true;
	}
	
	/**
	 * @throws LoginException
	 */
	protected void getUsernameAndPassword() throws LoginException {
		logger.debug("Load User Name in " + this.getClass().getName());
		if (username != null) {
			return;
		}

		// prompt for a username and password
		if (callbackHandler == null) {
			throw new LoginException("Error: no CallbackHandler available "
					+ "to collect authentication information");
		}

		NameCallback nc = new NameCallback("User name: ", "guest");
		PasswordCallback pc = new PasswordCallback("Password: ", false);
		Callback[] callbacks = { nc, pc };

		try {
			callbackHandler.handle(callbacks);
			username = nc.getName();
			logger.debug("User Name:  " + username);

			if (pc.getPassword() != null) {
				credential = pc.getPassword();
				encryptedPassword = EncryptionUtil.getInstance()
						.getProcesedPasword(String.valueOf(credential));
				pc.clearPassword();
			}
			
		} catch (java.io.IOException ioe) {
			logger.error("Error...", ioe);
			throw new LoginException(ioe.toString());
		} catch (UnsupportedCallbackException uce) {
			logger.error("Error...", uce);
			throw new LoginException("CallbackHandler does not support: "+ uce.getCallback());
		}
	}
	
	/**
	 * @return
	 * @throws LoginException
	 */
	protected Set<String> getPermissions() throws LoginException {
		List<Permission> permissions = HandlerLookupEjb.getPermissionManager()
				.getPermissionsUser(user.getId());
		Set<String> permissionsUser = new HashSet<String>();

		for (Permission per : permissions) {
			String action = per.getRoleMenu().getMenu().getAction().getName();
			
			boolean hasPermission = false;

			if (Boolean.TRUE.equals(per.getAllowSearch())) {
				permissionsUser.add(action + Constants.SUFFIX_SEARCH);
				hasPermission = true;
			}

			if (Boolean.TRUE.equals(per.getAllowInsert())) {
				permissionsUser.add(action + Constants.SUFFIX_INSERT);
				hasPermission = true;
			}

			if (Boolean.TRUE.equals(per.getAllowModify())) {
				permissionsUser.add(action + Constants.SUFFIX_MODIFY);
				hasPermission = true;
			}

			if (Boolean.TRUE.equals(per.getAllowDelete())) {
				permissionsUser.add(action + Constants.SUFFIX_DELETE);
				hasPermission = true;
			}

			if (hasPermission) {
				permissionsUser.add(action);
			}
		}

		return permissionsUser;
	}

	/**
	 * @return
	 */
	public Subject getSubject() {
		return subject;
	}

	/**
	 * @param subject
	 */
	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	/**
	 * @return
	 */
	public Map<String, ?> getOptions() {
		return options;
	}

	/**
	 * @param options
	 */
	public void setOptions(Map<String, ?> options) {
		this.options = options;
	}
}
