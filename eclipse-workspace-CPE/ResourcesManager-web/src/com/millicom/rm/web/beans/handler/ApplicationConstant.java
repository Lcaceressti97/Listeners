/*
 * Classname: ApplicationConstant.java
 * @version 4/05/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.handler;

import java.io.Serializable;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.faces.bean.ApplicationScoped;
import javax.faces.bean.ManagedBean;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.util.Constants;

/**
 * The Class ApplicationConstant.
 */
@ApplicationScoped
@ManagedBean(name = "APP_CONSTANTS")
public class ApplicationConstant implements Serializable {

	/**
	 * The logger.
	 */
	private static RMLogger LOGGER = RMLoggerFactory
			.getLogger(ApplicationConstant.class);

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = -2906272983715484089L;

	/**
	 * The constant.
	 */
	private Map<String, Object> constant;

	/**
	 * Inits the.
	 */
	@PostConstruct
	public void init() {
		loadConstansInFacesContext();
	}

	/**
	 * Load constans in faces context.
	 */
	private void loadConstansInFacesContext() {
		try {
			final Map<String, Object> publicConstants = ReflectionUtil
					.getPublicConstants(Constants.class);

			constant = publicConstants;

		} catch (Exception e) {
			LOGGER.error(
					"Error in loadConstansInFacesContext " + e.getMessage(), e);
		}

	}

	/**
	 * Gets the constant.
	 *
	 * @return the constant
	 */
	public Map<String, Object> getConstant() {
		return constant;
	}

}
