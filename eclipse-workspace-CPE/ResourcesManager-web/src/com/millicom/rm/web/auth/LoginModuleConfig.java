/*
 * Classname: LoginModuleConfig.java
 * @version 6/04/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.auth;

import java.util.HashMap;

import javax.security.auth.login.AppConfigurationEntry;

import com.millicom.rm.api.exceptions.UnexpectedRuntimeException;

/**
 * The Class LoginModuleConfig.
 */
public class LoginModuleConfig extends javax.security.auth.login.Configuration{
	
	/**
	 * The Constant APP_NAME.
	 */
	private static final String APP_NAME = "LoginModule";
    
    /**
	 * The Constant LOGIN_MODULE_CLASS.
	 */
    private static final String LOGIN_MODULE_CLASS = "com.millicom.rm.web.auth.SecurityLoginModule";

    /*
     * (non-Javadoc)
     * @see javax.security.auth.login.Configuration#getAppConfigurationEntry(java.lang.String)
     */
    @Override
    public AppConfigurationEntry[] getAppConfigurationEntry(String name) {
    	
    	
        if (name.equals(APP_NAME)) {
            
        	AppConfigurationEntry[] configArr = new AppConfigurationEntry[1];

            configArr[0] = new AppConfigurationEntry(
                LOGIN_MODULE_CLASS,
                AppConfigurationEntry.LoginModuleControlFlag.REQUISITE, // or required, sufficient, etc
                new HashMap<String, Object>()); // for any options you have, can't be null
            
            return configArr;
        }
        // something funky happened and we're trying to look up a different app
        throw new UnexpectedRuntimeException("Expected app: " + APP_NAME + ", but got: " + name);
    }

}
