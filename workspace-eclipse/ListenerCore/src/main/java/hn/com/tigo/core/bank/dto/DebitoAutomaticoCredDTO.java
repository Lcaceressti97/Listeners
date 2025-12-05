/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.bank.dto;


/**
 * Class DebitoAutomaticoCredDTO.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class DebitoAutomaticoCredDTO extends DTO{
   private String tcnfol;
   private String accountCode;

    public String getTcnfol() {
        return tcnfol;
    }

    public void setTcnfol(String tcnfol) {
        this.tcnfol = tcnfol;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public void setAccountCode(String accountCode) {
        this.accountCode = accountCode;
    }
}
