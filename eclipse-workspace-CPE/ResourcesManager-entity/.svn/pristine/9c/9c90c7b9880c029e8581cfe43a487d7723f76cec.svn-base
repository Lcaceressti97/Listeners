package com.millicom.rm.entity.business;

import java.io.Serializable;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumStatus;

/**
 * @author jdsoto@stefanini.com
 *
 */

@Entity
@Table(name = "RM_RETURN_MATERIAL_DETAIL")
@Cacheable(false)
public class ReturnMaterialDetail extends EntityBase implements Serializable {

    /**
     * 
     */
    @Transient
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name = "RM_RETURN_MATERIAL_DETAIL_SEQ_GEN", sequenceName = "RM_RETURN_MATERIAL_DETAIL_SEQ", allocationSize = 1)
    @GeneratedValue(generator = "RM_RETURN_MATERIAL_DETAIL_SEQ_GEN", strategy = GenerationType.SEQUENCE)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "RETURN_MATERIAL_ID")
    private ReturnMaterial returnMaterial;

    @OneToOne
    @JoinColumn(name = "WH_MATERIAL_ID")
    private WarehouseMaterial warehouseMaterial;

    @Column(name = "RETURN_STATUS")
    private String returnStatus;

    public ReturnMaterialDetail() {
	super.status = EnumStatus.ACTIVE;
    }

    /**
     * @return the id
     */
    public Long getId() {
	return id;
    }

    /**
     * @param id
     *            the id to set
     */
    public void setId(Long id) {
	this.id = id;
    }

    /**
     * @return the returnStatus
     */
    public String getReturnStatus() {
	return returnStatus;
    }

    /**
     * @param returnStatus
     *            the returnStatus to set
     */
    public void setReturnStatus(String returnStatus) {
	this.returnStatus = returnStatus;
    }

    /**
     * @return the returnMaterial
     */
    public ReturnMaterial getReturnMaterial() {
	return returnMaterial;
    }

    /**
     * @param returnMaterial
     *            the returnMaterial to set
     */
    public void setReturnMaterial(ReturnMaterial returnMaterial) {
	this.returnMaterial = returnMaterial;
    }

    /**
     * @return the warehouseMaterial
     */
    public WarehouseMaterial getWarehouseMaterial() {
	return warehouseMaterial;
    }

    /**
     * @param warehouseMaterial
     *            the warehouseMaterial to set
     */
    public void setWarehouseMaterial(WarehouseMaterial warehouseMaterial) {
	this.warehouseMaterial = warehouseMaterial;
    }
}
