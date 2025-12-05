package com.millicom.rm.interfaces.manager.business;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.ejb.Remote;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumMaterialOwner;
import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.entity.business.Labor;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.interfaces.manager.IManagerPersistence;


/**
 * The Interface IManagerWarehouseMaterialRemote.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 18-oct-2016 0:32:35 2016
 */
@Remote
public interface IManagerWarehouseMaterialRemote extends IManagerPersistence<WarehouseMaterial> {
	
	/**
	 * Exist name.
	 *
	 * @param material the material
	 * @return the boolean
	 */
	Boolean existName(WarehouseMaterial material);
	
	/**
	 * Exist code.
	 *
	 * @param material the material
	 * @return the boolean
	 */
	Boolean existCode(WarehouseMaterial material);

	
	/**
	 * Reject warehouse material contractor.
	 *
	 * @param warehouseMaterials the warehouse materials
	 * @param shippingProvider the shipping provider
	 * @param rejectComment the reject comment
	 * @throws BasePersistenceException the base persistence exception
	 */
	void rejectWarehouseMaterialContractor(List<WarehouseMaterial> warehouseMaterials, ShippingProvider shippingProvider, String rejectComment)
			throws BasePersistenceException;
	
	/**
	 * Accept warehouse material contractor.
	 *
	 * @param warehouseMaterials the warehouse materials
	 * @param provider the provider
	 * @param shippingProvider the shipping provider
	 * @param acceptComment the accept comment
	 * @throws BasePersistenceException the base persistence exception
	 */
	void acceptWarehouseMaterialContractor(List<WarehouseMaterial> warehouseMaterials, Provider provider, ShippingProvider shippingProvider, String acceptComment)
			throws BasePersistenceException;
	
	/**
	 * Change owner material.
	 *
	 * @param warehouseMaterials the warehouse materials
	 * @param targetMaterialStatus the target material status
	 * @param targetMaterialOwnerType the target material owner type
	 * @param targetOwner the target owner
	 * @throws BasePersistenceException the base persistence exception
	 */
	void changeOwnerMaterial(List<WarehouseMaterial> warehouseMaterials,
			EnumMaterialStatus targetMaterialStatus, EnumMaterialOwner targetMaterialOwnerType, EntityBase targetOwner)
			throws BasePersistenceException;
	
	
	/**
	 * Update supervisor inventory.
	 *
	 * @param sendList
	 *            the send list
	 * @param persisList
	 *            the persis list
	 * @param updateList
	 *            the update list
	 * @return the list
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	List<WarehouseMaterial> updateSupervisorInventory(List<WarehouseMaterial> sendList, 
			List<WarehouseMaterial> persisList, List<WarehouseMaterial> updateList) throws BasePersistenceException;
	
	
	/**
	 * Sent shipping to technician.
	 *
	 * @param parameters            the parameters
	 * @throws SyncActionException             the sync action exception
	 * @throws SyncConnectionException             the sync connection exception
	 * @throws UnexpectedException             the unexpected exception
	 * @throws BasePersistenceException the base persistence exception
	 */
	void sentShippingToTechnician(Map<String, Object> parameters) throws SyncActionException,
			SyncConnectionException, UnexpectedException, BasePersistenceException;
	
  
    /**
     * Update inventory.
     *
     * @param persitList the persit list
     * @param updateList the update list
     * @param syncParameters the sync parameters
     * @throws UnexpectedException the unexpected exception
     */
    void updateInventory(List<WarehouseMaterial> persitList, List<WarehouseMaterial> updateList)
			throws UnexpectedException;
    
    /**
     * Sincronize return material.
     *
     * @param parameters the parameters
     * @throws UnexpectedException the unexpected exception
     */
    void sincronizeReturnMaterial(Map<String, Object> parameters) throws UnexpectedException;
    
    /**
     * Search technician warehouse materials.
     *
     * @param material the material
     * @return the list
     */
    List<WarehouseMaterial> searchTechnicianWarehouseMaterials(WarehouseMaterial material);
    

    /**
     * Consume.
     *
     * @param materialsUpdateList the materials update list
     * @param laborsCreateList the labors create list
     * @param laborsUpdateList the labors update list
     * @param workOrder the work order
     * @param username the username
     * @param parameters the parameters
     * @throws UnexpectedException the unexpected exception
     */
    void consume(List<WarehouseMaterial> materialsUpdateList, List<Labor> laborsCreateList,
			List<Labor> laborsUpdateList, Task workOrder, String username,Map<String, Object> parameters) throws UnexpectedException;

	/**
	 * Gets the warehouse material count.
	 *
	 * @param params the params
	 * @param limit the limit
	 * @return the warehouse material count
	 * @throws SQLException the SQL exception
	 */
	Integer getWarehouseMaterialCount(Map<String, Object> params, Long limit) throws SQLException;

	/**
	 * Search material data.
	 *
	 * @param params the params
	 * @return the list
	 * @throws SQLException the SQL exception
	 */
	List<WarehouseMaterial> searchMaterialData(Map<String, Object> params) throws SQLException;
	
	/**
	 * Gets the warehouse material by owner.
	 *
	 * @param material the material
	 * @param materialStatus the material status
	 * @param owner the owner
	 * @param ownerId the owner id
	 * @param findInactive the find inactive
	 * @return the warehouse material by owner
	 */
	WarehouseMaterial getWarehouseMaterialByOwner(WarehouseMaterial material,
			EnumMaterialStatus materialStatus, EnumMaterialOwner owner, Long ownerId, Boolean findInactive);
	
	/**
	 * Exist materials material type.
	 *
	 * @param material the material
	 * @return the boolean
	 */
	Boolean existMaterialsMaterialType(WarehouseMaterial material);
	
	/**
	 * Update all technician stock in click.
	 *
	 * @param technicianId
	 *            the technician id
	 * @return the list
	 * @throws BaseException 
	 */
	void updateTechnicianQuantityStock(Long technicianId) throws BaseException;
	
	/**
	 * Consume all technician serial material.
	 *
	 * @param technicianId
	 *            the technician id
	 * @throws BaseException
	 *             the base exception
	 */
	void consumeAllTechnicianSerialMaterial(Long technicianId) throws BaseException;

}
