package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.entity.business.ReturnMaterial;
import com.millicom.rm.entity.business.ReturnMaterialDetail;
import com.millicom.rm.entity.business.WarehouseMaterial;

@Remote
public interface IReturnMaterialManagerRemote {

    public ReturnMaterial insertReturnMaterial(List<WarehouseMaterial> returnedMaterials);

    public List<ReturnMaterial> getReturnMaterialData();
    
    public void acceptRejectMaterials(List<ReturnMaterialDetail> materials, boolean accepted);

}
