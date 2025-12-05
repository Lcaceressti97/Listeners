package com.millicom.rm.api.async;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.millicom.rm.api.enums.EnumExecutionStatusJob;
import com.millicom.rm.api.lang.MessagesProperties;

/**
 * 
 * @author gquinones
 *
 */
public class ResultJob implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private EnumExecutionStatusJob executionStatusJob;
	
	/**
	 * 
	 */
	private List<String> resultMessages;
	
	/**
	 * 
	 */
	public ResultJob(){
		resultMessages = new ArrayList<String>();
	}
	/**
	 * Determina si hay mensajes de respuesta en la lista
	 * 
	 * @return
	 */
	public boolean hasResultMessages(){
		return resultMessages.size() > 0;
	}
	
	/**
	 * Agrega un mensaje respuesta a la lista
	 * 
	 * @param mensaje
	 */
	public void addResultMessage(String keyMessage, Object... params){		
		String message = MessagesProperties.getProperty(keyMessage, params);
		this.resultMessages.add(message);
	}
	
	/**
	 * @return
	 */
	public EnumExecutionStatusJob getExecutionStatusJob() {
		return executionStatusJob;
	}
	
	/**
	 * @param executionStatusJob
	 */
	public void setExecutionStatusJob(EnumExecutionStatusJob executionStatusJob) {
		this.executionStatusJob = executionStatusJob;
	}
	
	/**
	 * @return
	 */
	public List<String> getResultMessages() {
		return resultMessages;
	}
	
	/**
	 * @param resultMessages
	 */
	public void setResultMessages(List<String> resultMessages) {
		this.resultMessages = resultMessages;
	}
}