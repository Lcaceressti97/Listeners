/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.invoice.dto;


/**
 *
 * @author htc
 */
public class ExchangeRateTBODTO extends DTO{
	
    private String dataDate;
    private String currencyRate;
	/**
	 * @return the dataDate
	 */
	public final String getDataDate() {
		return dataDate;
	}
	/**
	 * @param dataDate the dataDate to set
	 */
	public final void setDataDate(String dataDate) {
		this.dataDate = dataDate;
	}
	/**
	 * @return the currencyRate
	 */
	public final String getCurrencyRate() {
		return currencyRate;
	}
	/**
	 * @param currencyRate the currencyRate to set
	 */
	public final void setCurrencyRate(String currencyRate) {
		this.currencyRate = currencyRate;
	}

    
    
}
