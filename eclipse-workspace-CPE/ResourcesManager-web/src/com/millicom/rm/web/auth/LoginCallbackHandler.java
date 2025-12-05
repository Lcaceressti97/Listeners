package com.millicom.rm.web.auth;

import java.io.IOException;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.NameCallback;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.callback.UnsupportedCallbackException;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * @author gquinones
 *
 */
public class LoginCallbackHandler implements CallbackHandler {

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(LoginCallbackHandler.class);

	/**
	 * 
	 */
	private String username;
	/**
	 * 
	 */
	private String pass;

	/**
	 * @param name
	 * @param password
	 */
	/**
	 * @param name
	 * @param password
	 */
	public LoginCallbackHandler(String name, String password) {
		logger.debug("Callback Handler - constructor called");
		this.username = name;
		this.pass = password;
	}

	/* (non-Javadoc)
	 * @see javax.security.auth.callback.CallbackHandler#handle(javax.security.auth.callback.Callback[])
	 */
	/* (non-Javadoc)
	 * @see javax.security.auth.callback.CallbackHandler#handle(javax.security.auth.callback.Callback[])
	 */
	@Override
	public void handle(Callback[] callbacks) throws IOException,
			UnsupportedCallbackException {
		logger.debug("Callback Handler - handle called");
		
		for (int i = 0; i < callbacks.length; i++) {
			if (callbacks[i] instanceof NameCallback) {
				NameCallback nameCallback = (NameCallback) callbacks[i];
				nameCallback.setName(username);
			} else if (callbacks[i] instanceof PasswordCallback) {
				PasswordCallback passwordCallback = (PasswordCallback) callbacks[i];
				passwordCallback.setPassword(pass.toCharArray());
			} else {
				throw new UnsupportedCallbackException(callbacks[i],
						"The submitted Callback is unsupported");
			}
		}
	}

}
