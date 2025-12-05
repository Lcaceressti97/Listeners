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
public class ClientByGroupDTO extends DTO{
   private long idgc;
   private String client;
   private String selected;

    public long getIdgc() {
        return idgc;
    }

    public void setIdgc(long idgc) {
        this.idgc = idgc;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getSelected() {
        return selected;
    }

    public void setSelected(String selected) {
        this.selected = selected;
    }
}
