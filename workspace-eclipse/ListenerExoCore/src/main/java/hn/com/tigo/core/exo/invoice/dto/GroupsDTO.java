/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.exo.invoice.dto;

import java.util.Date;


/**
 *
 * @author htc
 */
public class GroupsDTO extends DTO{
    private long id;
    private String groupCug;
    private String groupName;
    private String idasSet;
    private String idCostumer;
    private String serviceAccount;
    private String idServiceAccount;
    private String billingAccount;
    private String idBillingAccount;
    private String circleCategory;
    private Date createDate;
    private String status;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getGroupCug() {
        return groupCug;
    }

    public void setGroupCug(String groupCug) {
        this.groupCug = groupCug;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getIdasSet() {
        return idasSet;
    }

    public void setIdasSet(String idasSet) {
        this.idasSet = idasSet;
    }

    public String getIdCostumer() {
        return idCostumer;
    }

    public void setIdCostumer(String idCostumer) {
        this.idCostumer = idCostumer;
    }

    public String getServiceAccount() {
        return serviceAccount;
    }

    public void setServiceAccount(String serviceAccount) {
        this.serviceAccount = serviceAccount;
    }

    public String getIdServiceAccount() {
        return idServiceAccount;
    }

    public void setIdServiceAccount(String idServiceAccount) {
        this.idServiceAccount = idServiceAccount;
    }

    public String getBillingAccount() {
        return billingAccount;
    }

    public void setBillingAccount(String billingAccount) {
        this.billingAccount = billingAccount;
    }

    public String getIdBillingAccount() {
        return idBillingAccount;
    }

    public void setIdBillingAccount(String idBillingAccount) {
        this.idBillingAccount = idBillingAccount;
    }

    public String getCircleCategory() {
        return circleCategory;
    }

    public void setCircleCategory(String circleCategory) {
        this.circleCategory = circleCategory;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
}
