package com.millicom.rm.api.exceptions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.validations.DetailError;

/**
 * Exception that will be thrown by the business EJB components when a 
 * validation error happens. The exception can contain an error list
 * 
 * @author gquinones
 *
 */
public class ValidationException extends BaseException {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The listDetailErrors
	 */
	private List<DetailError> listDetailErrors;
	
	/**
	 * @param messageValidation
	 */
	public ValidationException(String messageValidation){
		super(messageValidation);
		listDetailErrors = new ArrayList<DetailError>();
	}
	
	/**
	 * @param messageValidation
	 * @param listDetailErrors
	 */
	public ValidationException(String messageValidation, List<DetailError>listDetailErrors){
		super(messageValidation);
		this.listDetailErrors =listDetailErrors;
	}
	
	/**
	 * @param listDetailErrors
	 */
	public ValidationException(List<DetailError>listDetailErrors){
		super(StringUtils.EMPTY);
		this.listDetailErrors =listDetailErrors;
	}
	
	/**
	 * @param detailError
	 */
	public ValidationException(DetailError detailError){
		super(StringUtils.EMPTY);
		this.listDetailErrors = Arrays.asList(detailError);
	}
	
	/**
	 * @param messageValidation
	 * @param detailError
	 */
	public ValidationException(String messageValidation, DetailError detailError){
		super(messageValidation);
		this.listDetailErrors = Arrays.asList(detailError);
	}
	
	/**
	 * @return
	 */
	public List<DetailError> getListErrors() {
		return listDetailErrors;
	}
}
