package com.millicom.rm.api.validations;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 
 * @author stefanini
 *
 */
public class ResultMessage implements Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The informationMessages
	 */
	private List<DataResultMessage> informationMessages;
	
	/**
	 * Default constructor
	 */
	public ResultMessage(){
		informationMessages = new ArrayList<DataResultMessage>();
	}

	/**
	 * 
	 * @param internationalizationCode
	 */
	public ResultMessage(String internationalizationCode) {
		informationMessages = new ArrayList<DataResultMessage>();
		DataResultMessage informationMessageData = new DataResultMessage(internationalizationCode);
		informationMessages.add(informationMessageData);
	}
	
	/**
	 * 
	 * @param internationalizationCode
	 * @param messageParameters
	 */
	public ResultMessage(String internationalizationCode, Object... messageParameters) {
		informationMessages = new ArrayList<DataResultMessage>();
		DataResultMessage informationMessageData = new DataResultMessage(internationalizationCode, messageParameters);
		informationMessages.add(informationMessageData);
	}
	
	/**
	 * 
	 * @param internationalizationCode
	 */
	public void addResultMessage(String internationalizationCode) {
		DataResultMessage informationMessageData = new DataResultMessage(internationalizationCode);
		informationMessages.add(informationMessageData);
	}
	
	/**
	 * 
	 * @param internationalizationCode
	 * @param messageParameters
	 */
	public void addResultMessage(String internationalizationCode, Object... messageParameters) {
		DataResultMessage informationMessageData = new DataResultMessage(internationalizationCode, messageParameters);
		informationMessages.add(informationMessageData);
	}
	
	/**
	 * 
	 * @return
	 */
	public List<DataResultMessage> getResultMessage() {
		return informationMessages;
	}
}
