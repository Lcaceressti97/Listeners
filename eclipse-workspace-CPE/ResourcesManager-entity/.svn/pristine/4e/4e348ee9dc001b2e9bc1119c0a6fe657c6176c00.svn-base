package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Cacheable;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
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
@Table(name = "RM_RETURN_MATERIAL")
@Cacheable(false)
public class ReturnMaterial extends EntityBase implements Serializable {

    @Transient
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name = "RM_RETURN_MATERIAL_SEQ_GEN", sequenceName = "RM_RETURN_MATERIAL_SEQ", allocationSize = 1)
    @GeneratedValue(generator = "RM_RETURN_MATERIAL_SEQ_GEN", strategy = GenerationType.SEQUENCE)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "PROVIDER_ID")
    private Provider provider;

    @OneToMany(mappedBy = "returnMaterial", fetch = FetchType.EAGER)
    private List<ReturnMaterialDetail> returnMaterialDetail;

    public ReturnMaterial() {
	super.status = EnumStatus.ACTIVE;
    }

    /**
     * @return the providerId
     */
    public Provider getProvider() {
	return provider;
    }

    /**
     * @param providerId
     *            the providerId to set
     */
    public void setProvider(Provider provider) {
	this.provider = provider;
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
     * @return the returnMaterialDetail
     */
    public List<ReturnMaterialDetail> getReturnMaterialDetail() {
	return returnMaterialDetail;
    }

    /**
     * @param returnMaterialDetail
     *            the returnMaterialDetail to set
     */
    public void setReturnMaterialDetail(List<ReturnMaterialDetail> returnMaterialDetail) {
	this.returnMaterialDetail = returnMaterialDetail;
    }

}