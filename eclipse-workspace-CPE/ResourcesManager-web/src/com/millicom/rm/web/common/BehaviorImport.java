package com.millicom.rm.web.common;

import java.util.List;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.files.MappedFileClassBase;

public interface BehaviorImport {
	
	/**
	 * Persist the data of the current register.
	 * 
	 * @return
	 * @throws BaseException
	 */
	public void importFile(List<? extends MappedFileClassBase> loadedData) throws BaseException;
	
	/**
	 * Makes the business validations for the insertion from file. For example: 
	 * required fields, date range.<br/>
	 * If this method throws an exception, the operation is not valid and proceeds
	 * with the revision of the contents messages  in the exception	
	 * <br/>
	 * If the process has not validations, only do a logger.info,not throws  an exception.
	 * 
	 * @throws ValidationException
	 */
	public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException;
	
	
	/**
	 * @return
	 */
	public String getFileConfiguration();

}
