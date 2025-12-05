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
public class GroupAccountDTO extends DTO{
    private long idgc; //DB: VARCHAR2    
    private long acctClient; //DB: VARCHAR2  
    private long groupClient; //DB: VARCHAR2  
    private long selected; //DB: VARCHAR2  
	/**
	 * @return the idgc
	 */
	public final long getIdgc() {
		return idgc;
	}
	/**
	 * @param idgc the idgc to set
	 */
	public final void setIdgc(long idgc) {
		this.idgc = idgc;
	}
	/**
	 * @return the acctClient
	 */
	public final long getAcctClient() {
		return acctClient;
	}
	/**
	 * @param acctClient the acctClient to set
	 */
	public final void setAcctClient(long acctClient) {
		this.acctClient = acctClient;
	}
	/**
	 * @return the groupClient
	 */
	public final long getGroupClient() {
		return groupClient;
	}
	/**
	 * @param groupClient the groupClient to set
	 */
	public final void setGroupClient(long groupClient) {
		this.groupClient = groupClient;
	}
	/**
	 * @return the selected
	 */
	public final long getSelected() {
		return selected;
	}
	/**
	 * @param selected the selected to set
	 */
	public final void setSelected(long selected) {
		this.selected = selected;
	}

    
}
