package com.millicom.rm.api.exceptions;

import java.util.Arrays;
import java.util.List;

import javax.security.auth.login.LoginException;

import com.millicom.rm.api.validations.DetailError;

/**
 * @author gquinones
 *
 */
public class RMLoginException extends LoginException {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The listErrors
	 */
	private List<DetailError> listErrors;

	/**
	 * @param msg
	 */
	public RMLoginException(String msg) {
		super(msg);
	}

	/**
	 * @param validationMessage
	 * @param listErrors
	 */
	public RMLoginException(String validationMessage,
			List<DetailError> listErrors) {
		super(validationMessage);
		this.listErrors = listErrors;
	}

	/**
	 * @param listErrors
	 */
	public RMLoginException(List<DetailError> listErrors) {
		super("");
		this.listErrors = listErrors;
	}

	/**
	 * @param errorDetail
	 */
	public RMLoginException(DetailError errorDetail) {
		super("");
		this.listErrors = Arrays.asList(errorDetail);
	}

	/**
	 * @param validationMessage
	 * @param errorDetail
	 */
	public RMLoginException(String validationMessage, DetailError errorDetail) {
		super(validationMessage);
		this.listErrors = Arrays.asList(errorDetail);
	}

	/**
	 * @return
	 */
	public List<DetailError> getListErrors() {
		return listErrors;
	}

	/**
	 * @param listErrors
	 */
	public void setListErrors(List<DetailError> listErrors) {
		this.listErrors = listErrors;
	}

}
