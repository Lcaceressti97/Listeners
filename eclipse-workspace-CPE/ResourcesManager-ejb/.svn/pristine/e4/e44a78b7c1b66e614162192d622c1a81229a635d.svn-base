package com.millicom.rm.ejb.manager.business;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.millicom.rm.api.enums.EnumMaterialOwner;
import com.millicom.rm.api.enums.EnumMaterialReturnStatus;
import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.entity.business.ReturnMaterial;
import com.millicom.rm.entity.business.ReturnMaterialDetail;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.interfaces.manager.business.IReturnMaterialManagerRemote;

/**
 * @author jdsoto@stefanini.com
 *
 */

@Stateless(mappedName = "returnMaterialManager")
public class ReturnMaterialManager implements IReturnMaterialManagerRemote {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private static final String ACCEPTED = "ACCEPTED";

    private static final String REJECTED = "REJECTED";

    @PersistenceContext(unitName = "RESOURCES_MANAGER")
    EntityManager em;

    @Override
    public ReturnMaterial insertReturnMaterial(List<WarehouseMaterial> returnedMaterials) {
	List<WarehouseMaterial> list = processReturnMaterials(returnedMaterials);

	ReturnMaterial returnM = new ReturnMaterial();
	returnM.setProvider(returnedMaterials.get(0).getProviderOwner());
	em.persist(returnM);

	for (WarehouseMaterial x : list) {
	    ReturnMaterialDetail returnMaterialD = new ReturnMaterialDetail();
	    returnMaterialD.setReturnMaterial(returnM);
	    returnMaterialD.setWarehouseMaterial(x);
	    returnMaterialD.setReturnStatus("PENDING");
	    em.persist(returnMaterialD);
	}
	return returnM;
    }

    public List<ReturnMaterial> getReturnMaterialData() {

	return em.createQuery(
		"select distinct rm from ReturnMaterial rm join rm.returnMaterialDetail rmd where rmd.returnStatus = :returnStatus order by rm.id asc")
		.setParameter("returnStatus", "PENDING").getResultList();
    }

    private List<WarehouseMaterial> processReturnMaterials(List<WarehouseMaterial> materials) {
	List<WarehouseMaterial> list = new ArrayList<WarehouseMaterial>();
	EnumMaterialReturnStatus returnedStatus = materials.get(0).getReturnStatus();
	for (WarehouseMaterial x : materials) {
	    x.setReturnStatus(returnedStatus);
	    if (x.getType().equals(EnumMaterialType.SERIAL)) {
		x.setMaterialStatus(EnumMaterialStatus.PENDING);
		em.merge(x);
		list.add(x);
	    } else {
		if (x.getAvailable() - x.getQuantity() > 0) {
		    WarehouseMaterial returnedMaterial = (WarehouseMaterial) x.clone();
		    returnedMaterial.setId(null);
		    returnedMaterial.setAvailable(x.getQuantity());
		    returnedMaterial.setMaterialStatus(EnumMaterialStatus.PENDING);
		    em.persist(returnedMaterial);
		    list.add(returnedMaterial);
		    x.setAvailable(x.getAvailable() - x.getQuantity());
		    x.setReturnStatus(null);
		    em.merge(x);
		} else {
		    x.setMaterialStatus(EnumMaterialStatus.PENDING);
		    em.merge(x);
		    list.add(x);
		}
	    }
	}
	return list;
    }

    public void acceptRejectMaterials(List<ReturnMaterialDetail> materials, boolean accepted) {
	if (accepted) {
	    for (ReturnMaterialDetail x : materials) {
		x.setReturnStatus(ACCEPTED);
		x.getWarehouseMaterial().setQuantity(null);
		if (x.getWarehouseMaterial().getType().equals(EnumMaterialType.SERIAL)) {
		    x.getWarehouseMaterial().setOwnerType(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
		    x.getWarehouseMaterial().setMaterialStatus(EnumMaterialStatus.RETURNED);
		    x.getWarehouseMaterial().setProviderOwner(null);
		    em.merge(x.getWarehouseMaterial());
		} else {
		    WarehouseMaterial founded = findSupervisorMaterial(x.getWarehouseMaterial());
		    if (founded != null) {
			founded.setAvailable(founded.getAvailable() + x.getWarehouseMaterial().getAvailable());
			em.merge(founded);
			x.getWarehouseMaterial().setStatus(EnumStatus.INACTIVE);
			em.merge(x.getWarehouseMaterial());
		    } else {
			x.getWarehouseMaterial().setOwnerType(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
			x.getWarehouseMaterial().setProviderOwner(null);
			x.getWarehouseMaterial().setMaterialStatus(EnumMaterialStatus.RETURNED);
			em.merge(x.getWarehouseMaterial());
		    }
		}
		em.merge(x);
	    }
	} else {
	    for (ReturnMaterialDetail x : materials) {
		x.setReturnStatus(REJECTED);
		x.getWarehouseMaterial().setQuantity(null);
		if (x.getWarehouseMaterial().getType().equals(EnumMaterialType.SERIAL)) {
		    x.getWarehouseMaterial().setOwnerType(EnumMaterialOwner.PROVIDER);
		    x.getWarehouseMaterial().setMaterialStatus(EnumMaterialStatus.REJECTED);
		    em.merge(x.getWarehouseMaterial());
		} else {
		    WarehouseMaterial founded = findProviderMaterial(x.getWarehouseMaterial());
		    if (founded != null) {
			founded.setAvailable(founded.getAvailable() + x.getWarehouseMaterial().getAvailable());
			em.merge(founded);
			x.getWarehouseMaterial().setStatus(EnumStatus.INACTIVE);
			em.merge(x.getWarehouseMaterial());
		    } else {
			x.getWarehouseMaterial().setOwnerType(EnumMaterialOwner.PROVIDER);
			x.getWarehouseMaterial().setMaterialStatus(EnumMaterialStatus.REJECTED);
			em.merge(x.getWarehouseMaterial());
		    }
		}
		em.merge(x);
	    }
	}
    }

    private WarehouseMaterial findSupervisorMaterial(WarehouseMaterial material) {
	Query query = em.createQuery(
		"select w from WarehouseMaterial w where w.code = :code and w.supervisorOwner= :supervisorOwner and w.ownerType = :ownerType and w.returnStatus = :returnStatus and w.status = :status");
	query.setParameter("code", material.getCode());
	query.setParameter("supervisorOwner", material.getSupervisorOwner());
	query.setParameter("ownerType", EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
	query.setParameter("returnStatus", material.getReturnStatus());
	query.setParameter("status", EnumStatus.ACTIVE);
	List<WarehouseMaterial> result = query.getResultList();
	if (result.isEmpty()) {
	    return null;
	} else {
	    return result.get(0);
	}
    }

    private WarehouseMaterial findProviderMaterial(WarehouseMaterial material) {
	Query query = em.createQuery(
		"select w from WarehouseMaterial w where w.code = :code and w.providerOwner= :providerOwner and w.ownerType = :ownerType and w.materialStatus = :materialStatus and w.returnStatus = :returnStatus and w.status = :status");
	query.setParameter("code", material.getCode());
	query.setParameter("providerOwner", material.getProviderOwner());
	query.setParameter("ownerType", EnumMaterialOwner.PROVIDER);
	query.setParameter("materialStatus", EnumMaterialStatus.REJECTED);
	query.setParameter("returnStatus", material.getReturnStatus());
	query.setParameter("status", EnumStatus.ACTIVE);
	List<WarehouseMaterial> result = query.getResultList();
	if (result.isEmpty()) {
	    return null;
	} else {
	    return result.get(0);
	}
    }

}
