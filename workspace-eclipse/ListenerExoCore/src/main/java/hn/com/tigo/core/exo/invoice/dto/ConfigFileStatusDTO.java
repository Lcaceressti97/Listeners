/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.exo.invoice.dto;


/**
 *
 * @author htc
 */
public class ConfigFileStatusDTO extends DTO{
    private long id; //DB: VARCHAR2    
    private String files; //DB: VARCHAR2  
    private long Status; //DB: VARCHAR2  
	/**
	 * @return the id
	 */
	public final long getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public final void setId(long id) {
		this.id = id;
	}
	/**
	 * @return the files
	 */
	public final String getFiles() {
		return files;
	}
	/**
	 * @param files the files to set
	 */
	public final void setFiles(String files) {
		this.files = files;
	}
	/**
	 * @return the status
	 */
	public final long getStatus() {
		return Status;
	}
	/**
	 * @param status the status to set
	 */
	public final void setStatus(long status) {
		Status = status;
	}
	
    
}
