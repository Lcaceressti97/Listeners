/*
 * Classname: ManagerWarehouseMaterial
 * @version 3.4.1 29/12/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.ejb.manager.business;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.ejb.EJBContext;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.sql.DataSource;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.EnumMaterialOwner;
import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SyncActionException;
import com.millicom.rm.api.exceptions.SyncConnectionException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.reflection.ReflectionUtil;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.api.util.CollectionUtil;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.SPNames;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.ejb.manager.util.AsyncReportUtil;
import com.millicom.rm.entity.audit.ManualLogAudit;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.Assignment;
import com.millicom.rm.entity.business.AssignmentEngineer;
import com.millicom.rm.entity.business.Country;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.HistoricAssignment;
import com.millicom.rm.entity.business.HistoricTaskStatusChange;
import com.millicom.rm.entity.business.Labor;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.entity.business.ShippingTechnician;
import com.millicom.rm.entity.business.ShippingTechnicianMaterial;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.TaskStatus;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote;
import com.millicom.rm.interfaces.manager.business.ShippingTechnicianServiceInterface;
import com.millicom.rm.interfaces.manager.sync.IManagerServiceParamSyncRemote;

/**
 * The Class ManagerWarehouseMaterial.
 */
@Stateless(mappedName = "managerWarehouseMaterialBean")
public class ManagerWarehouseMaterial extends ManagerPersistence<WarehouseMaterial> implements
		IManagerWarehouseMaterialRemote {

	private static final String MESSAGE_ERROR_CONCURRENT_SHIPPING = "message_error_concurrent_shipping";

	/**
	 * The Constant SYNC_PARAM_AREA_NAME.
	 */
	private static final String SYNC_PARAM_AREA_NAME = "area";

	/**
	 * The Constant TASK_STATUS_NA.
	 */
	private static final String TASK_STATUS_NA = "N/A";

	/**
	 * The Constant MANUAL_DOWNLOAD_COMMENT.
	 */
	private static final String MANUAL_DOWNLOAD_COMMENT = "Manual Download OT";

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 2031209257529210175L;

	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(ManagerWarehouseMaterial.class);

	/**
	 * The context.
	 */
	@Resource
	private EJBContext context;

	/**
	 * The EntityManager for JPA objects.
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/**
	 * The ds.
	 */
	@Resource(name = "RM_DS")
	private DataSource ds;

	/**
	 * The shipping technician service.
	 */
	@EJB
	private ShippingTechnicianServiceInterface shippingTechnicianService;
	
	private static Map<String, Object> syncParameters;
	
	/**
	 * The Constant MANUAL_TASK_NUMBER.
	 */
	private static final int MANUAL_TASK_NUMBER = 1;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}
	
	/**
	 * Update material status shipping.
	 *
	 * @param warehouseMaterials the warehouse materials
	 * @param shippingProvider the shipping provider
	 * @param rejectComment the reject comment
	 */
	private void updateMaterialStatusShipping(List<WarehouseMaterial> warehouseMaterials,
			ShippingProvider shippingProvider, String rejectComment) {
		List<List> ids = toListIds(warehouseMaterials);

		StringBuffer  sb = new StringBuffer();
		sb.append("UPDATE ShippingContractWarehouseMaterial sw SET sw.rejectComment = :COMMENT ");
		sb.append("WHERE sw.shippingProvider.id = :SHIPPING_ID ");
		sb.append("AND ( ");
		
		for (int i = 0; i < ids.size(); i++) {
			sb.append("sw.warehouseMaterial.id IN :WAREHOUSE_MATERIALS_ID_");
			sb.append(i);
			
			if(ids.size() > NumberUtils.INTEGER_ONE && (i + NumberUtils.INTEGER_ONE < ids.size())){
				sb.append( " OR ");
			}
		}
		sb.append(" ) ");
		
		Query q = em.createQuery(sb.toString())
				.setParameter("SHIPPING_ID", shippingProvider.getId())
				.setParameter("COMMENT", rejectComment);
		
		for (int i = 0; i < ids.size(); i++) {
			q.setParameter("WAREHOUSE_MATERIALS_ID_"+i, ids.get(i));
		}
		q.executeUpdate();
	}

	/**
	 * To list ids.
	 *
	 * @param warehouseMaterials the warehouse materials
	 * @return the list
	 */
	@SuppressWarnings("rawtypes")
	private List<List> toListIds(List<WarehouseMaterial> warehouseMaterials) {
		List<Long> ids = new ArrayList<Long>(warehouseMaterials.size());

		for (WarehouseMaterial warehouseMaterial : warehouseMaterials) {
			ids.add(warehouseMaterial.getId());
		}
		return CollectionUtil.toSubList(ids, 999);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.
	 * IManagerWarehouseMaterialRemote
	 * #existName(com.millicom.rm.entity.business.WarehouseMaterial)
	 */
	public Boolean existName(WarehouseMaterial material) {

		Long count = (Long) em
				.createQuery(
						"SELECT COUNT(material) " + "FROM WarehouseMaterial material "
								+ "WHERE UPPER(material.name) = UPPER(:NAME) "
								+ "AND material.status = :STATUS " + "AND material.id <> :ID ")
				.setParameter("NAME", material.getName()).setParameter("STATUS", EnumStatus.ACTIVE)
				.setParameter("ID", material.getId() != null ? material.getId() : NumberUtils.LONG_MINUS_ONE)
				.getSingleResult();

		return count.compareTo(NumberUtils.LONG_ZERO) > 0;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.
	 * IManagerWarehouseMaterialRemote
	 * #existCode(com.millicom.rm.entity.business.WarehouseMaterial)
	 */
	public Boolean existCode(WarehouseMaterial material) {

		Long count = (Long) em
				.createQuery(
						"SELECT COUNT(material) " + "FROM WarehouseMaterial material "
								+ "WHERE UPPER(material.code) = UPPER(:CODE) "
								+ "AND material.status = :STATUS " + "AND material.id <> :ID ")
				.setParameter("CODE", material.getCode()).setParameter("STATUS", EnumStatus.ACTIVE)
				.setParameter("ID", material.getId() != null ? material.getId() : NumberUtils.LONG_MINUS_ONE)
				.getSingleResult();

		return count.compareTo(NumberUtils.LONG_ZERO) > 0;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.
	 * IManagerWarehouseMaterialRemote
	 * #rejectWarehouseMaterialContractor(java.util.List,
	 * com.millicom.rm.entity.business.ShippingProvider, java.lang.String)
	 */
	public void rejectWarehouseMaterialContractor(List<WarehouseMaterial> warehouseMaterials,
			ShippingProvider shippingProvider, String rejectComment) throws BasePersistenceException {

		updateMaterialStatusShipping(warehouseMaterials, shippingProvider, rejectComment);

		changeOwnerMaterial(warehouseMaterials, EnumMaterialStatus.REJECTED,
				EnumMaterialOwner.WAREHOUSE_SUPERVISOR, shippingProvider.getWarehouseSupervisor());
	}



	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.
	 * IManagerWarehouseMaterialRemote
	 * #acceptWarehouseMaterialContractor(java.util.List,
	 * com.millicom.rm.entity.business.Provider,
	 * com.millicom.rm.entity.business.ShippingProvider, java.lang.String)
	 */
	public void acceptWarehouseMaterialContractor(List<WarehouseMaterial> warehouseMaterials,
			Provider provider, ShippingProvider shippingProvider, String acceptComment)
			throws BasePersistenceException {
		
		updateMaterialStatusShipping(warehouseMaterials, shippingProvider, acceptComment);

		changeOwnerMaterial(warehouseMaterials, EnumMaterialStatus.ACCEPTED, EnumMaterialOwner.PROVIDER,
				provider);

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.
	 * IManagerWarehouseMaterialRemote #changeOwnerMaterial(java.util.List,
	 * com.millicom.rm.api.enums.EnumMaterialStatus,
	 * com.millicom.rm.api.enums.EnumMaterialOwner,
	 * com.millicom.rm.api.entity.EntityBase)
	 */
	public void changeOwnerMaterial(List<WarehouseMaterial> warehouseMaterials,
			EnumMaterialStatus targetMaterialStatus, EnumMaterialOwner targetMaterialOwnerType,
			EntityBase targetOwner) throws BasePersistenceException {

		for (WarehouseMaterial warehouseMaterial : warehouseMaterials) {

			if (!EnumMaterialType.SERIAL.equals(warehouseMaterial.getType())) {

				WarehouseMaterial exist = getWarehouseMaterialByOwner(warehouseMaterial,
						targetMaterialStatus, targetMaterialOwnerType, targetOwner.getId(), Boolean.FALSE);

				if (exist != null) {

					exist.setAvailable(exist.getAvailable() + warehouseMaterial.getAvailable());

					WarehouseMaterial inactive = warehouseMaterial;
					inactive.setStatus(EnumStatus.INACTIVE);
					inactive.setAvailable(NumberUtils.LONG_ZERO);

					if (inactive.getId() != null) {
						em.merge(inactive);
					}

					warehouseMaterial = exist;
				}

			}

			if (EnumMaterialOwner.PROVIDER.equals(targetMaterialOwnerType)) {

				warehouseMaterial.setProviderOwner((Provider) targetOwner);
				warehouseMaterial.setTechnicianOwner(null);

			} else if (EnumMaterialOwner.WAREHOUSE_SUPERVISOR.equals(targetMaterialOwnerType)) {

				warehouseMaterial.setProviderOwner(null);
				warehouseMaterial.setSupervisorOwner(targetOwner != null ? (Provider) targetOwner
						: warehouseMaterial.getSupervisorOwner());
				warehouseMaterial.setTechnicianOwner(null);

			} else if (EnumMaterialOwner.TECHNICIAN.equals(targetMaterialOwnerType)) {

				warehouseMaterial.setTechnicianOwner((Engineer) targetOwner);

			}

			warehouseMaterial.setMaterialStatus(targetMaterialStatus);
			warehouseMaterial.setOwnerType(targetMaterialOwnerType);

			if (warehouseMaterial.getId() != null) {
				em.merge(warehouseMaterial);
			}

		}
	}
	

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote#updateSupervisorInventory(java.util.List, java.util.List, java.util.List)
	 */
	public List<WarehouseMaterial> updateSupervisorInventory(List<WarehouseMaterial> sendList, 
			List<WarehouseMaterial> persisList, List<WarehouseMaterial> updateList) throws BasePersistenceException {
		
		List<WarehouseMaterial> returnList = new ArrayList<WarehouseMaterial>();
		
		//Se actualizan los materiales para enviar que ya existen 
		if(!sendList.isEmpty()){
			returnList.addAll(update(sendList));
		}
		
		//Se persisten los nuevos registros de material
		if(!persisList.isEmpty()){				
			returnList.addAll(persist(persisList));
		}
		
		//Se actualizan los materiales que quedan en inventario
		if(!updateList.isEmpty()){				
			update(updateList);
		}
		
		return returnList;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#persist(java.util.List)
	 */
	@Override
	public List<WarehouseMaterial> persist(List<WarehouseMaterial> entities) throws BasePersistenceException {
		return update(entities);
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#update(java.util.List)
	 */
	@Override
	public List<WarehouseMaterial> update(List<WarehouseMaterial> entities) throws BasePersistenceException {

		List<WarehouseMaterial> l = new ArrayList<WarehouseMaterial>(entities.size());

		try {
			for (WarehouseMaterial warehouseMaterial : entities) {
				l.add(em.merge(warehouseMaterial));
			}
			
		} catch (org.eclipse.persistence.exceptions.OptimisticLockException e) {
			
			context.setRollbackOnly();
			
			LOGGER.error("Error sending materials to technician", e);
			throw new BasePersistenceException("Error sending materials to provider", MESSAGE_ERROR_CONCURRENT_SHIPPING);
			
		} catch (javax.persistence.OptimisticLockException e) {
			
			context.setRollbackOnly();
			
			LOGGER.error("Error sending materials to technician", e);
			throw new BasePersistenceException("Error sending materials to provider", MESSAGE_ERROR_CONCURRENT_SHIPPING);
		}

		return l;
	}
	
	/**
	 * Gets the warehouse material by call id.
	 *
	 * @param material the material
	 * @param materialStatus the material status
	 * @param ownerId the owner id
	 * @param callId the call id
	 * @return the warehouse material by call id
	 */
	public WarehouseMaterial getWarehouseMaterialByCallId(WarehouseMaterial material,
			EnumMaterialStatus materialStatus, Long ownerId, String callId) {

		try {
			
			StringBuilder sb = new StringBuilder();
			sb.append("SELECT material ");
			sb.append("FROM WarehouseMaterial material ");
			sb.append("WHERE UPPER(material.name) = UPPER(:NAME) ");
			sb.append("AND material.status = :STATUS ");
			sb.append("AND material.materialStatus = :MATERIAL_STATUS ");
			sb.append("AND material.ownerType = :OWNER_TYPE ");
			sb.append(" AND material.technicianOwner.id = :OWNER_ID ");
			sb.append(" AND material.callId = :CALL_ID ");
			sb.append(" AND material.id <> :ID ");
			
			Query query = em.createQuery(sb.toString())
					.setParameter("NAME", material.getName())
					.setParameter("STATUS", EnumStatus.ACTIVE)
					.setParameter("MATERIAL_STATUS", materialStatus)
					.setParameter("ID", material.getId() != null ? material.getId() : NumberUtils.LONG_MINUS_ONE)
					.setParameter("OWNER_TYPE", EnumMaterialOwner.TECHNICIAN)
					.setParameter("OWNER_ID", ownerId)
					.setParameter("CALL_ID", callId);

			query.setMaxResults(NumberUtils.INTEGER_ONE);

			return (WarehouseMaterial) query.getSingleResult();

		} catch (NoResultException e) {
			LOGGER.warn("Warning, not result...", e);
			return null;
		} catch (Exception e) {
			LOGGER.error("Error al consultar el material por propietario", e);
			return null;
		}

	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote#getWarehouseMaterialByOwner(com.millicom.rm.entity.business.WarehouseMaterial, com.millicom.rm.api.enums.EnumMaterialStatus, com.millicom.rm.api.enums.EnumMaterialOwner, java.lang.Long, java.lang.Boolean)
	 */
	public WarehouseMaterial getWarehouseMaterialByOwner(WarehouseMaterial material,
			EnumMaterialStatus materialStatus, EnumMaterialOwner owner, Long ownerId, Boolean findInactive) {

		EnumStatus status = findInactive ? EnumStatus.INACTIVE : EnumStatus.ACTIVE;

		try {
			
			StringBuilder sb = new StringBuilder();
			sb.append("SELECT material ");
			sb.append("FROM WarehouseMaterial material ");
			sb.append("WHERE UPPER(material.name) = UPPER(:NAME) ");
			sb.append("AND material.status = :STATUS ");
			sb.append("AND material.materialStatus = :MATERIAL_STATUS ");
			sb.append("AND material.ownerType = :OWNER_TYPE ");
			
			if(EnumMaterialOwner.TECHNICIAN.equals(owner)){				
				sb.append(" AND material.technicianOwner.id = :OWNER_ID ");
			} else if(EnumMaterialOwner.PROVIDER.equals(owner)) {
				sb.append(" AND material.providerOwner.id = :OWNER_ID ");
			} else if(EnumMaterialOwner.WAREHOUSE_SUPERVISOR.equals(owner)){
				sb.append(" AND material.supervisorOwner.id = :OWNER_ID ");
			}
			
			sb.append(" AND material.id <> :ID ");
			
			if(EnumMaterialStatus.RETURNED.equals(material.getMaterialStatus())){
				sb.append(" AND material.returnStatus = :RETURN_STATUS ");
			}
			
			
			Query query = em.createQuery(sb.toString())
					.setParameter("NAME", material.getName())
					.setParameter("STATUS", status)
					.setParameter("MATERIAL_STATUS", materialStatus)
					.setParameter("OWNER_TYPE", owner)
					.setParameter("ID", material.getId() != null ? material.getId() : NumberUtils.LONG_MINUS_ONE)
					.setParameter("OWNER_ID", ownerId);

			
			if(EnumMaterialStatus.RETURNED.equals(material.getMaterialStatus())){
				query.setParameter("RETURN_STATUS", material.getReturnStatus());
			}

			query.setMaxResults(NumberUtils.INTEGER_ONE);

			return (WarehouseMaterial) query.getSingleResult();

		} catch (NoResultException e) {
			LOGGER.warn("Error, not result...", e);
			return null;
		} catch (Exception e) {
			LOGGER.error("Error al consultar el material por propietario", e);
			return null;
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.manager.business.
	 * IManagerWarehouseMaterialRemote #sentShippingToTechnician(java.util.Map)
	 */
	@SuppressWarnings("unchecked")
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void sentShippingToTechnician(Map<String, Object> parameters) throws SyncActionException,
			SyncConnectionException, UnexpectedException, BasePersistenceException {
			
		
		try {

			List<WarehouseMaterial> persitList = (List<WarehouseMaterial>) parameters.get(SyncParameterKey.TECHNICIAN_SHIPPING_SEND_LIST);
			List<WarehouseMaterial> updateList = (List<WarehouseMaterial>) parameters.get(SyncParameterKey.TECHNICIAN_SHIPPING_UPDATE_LIST);

			// Creating shipping register
			ShippingTechnician shippingTechnician = persistShippingTechnician((ShippingTechnician) parameters.get(SyncParameterKey.TECHNICIAN_SHIPPING_ENTITY));

			// Creating the shipping cloned registers
			if (persitList != null) {
				for (WarehouseMaterial warehouseMaterial : persitList) {
					WarehouseMaterial exist = null;

					if (EnumMaterialType.NO_SERIAL.equals(warehouseMaterial.getType())) {
						exist = getWarehouseMaterialByOwner(warehouseMaterial,
								warehouseMaterial.getMaterialStatus(), warehouseMaterial.getOwnerType(),
								warehouseMaterial.getTechnicianOwner().getId(), Boolean.FALSE);
					}

					if (exist != null) {
						//Se calcula el nuevo disponible
						Long currentQuantity = warehouseMaterial.getAvailable();
						Long quantity = exist.getAvailable() + currentQuantity;
						
						exist.setAvailable(quantity);
						
						if (exist.getExternalRefId() != null) {
							warehouseMaterial.setExternalRefId(exist.getExternalRefId());
							warehouseMaterial.setAvailable(quantity);
						}
						
						warehouseMaterial.setExist(Boolean.TRUE);
						em.merge(exist);
						em.flush();
						
						//Asocia el material enviado al envio
						persistShippingTechnicianMaterial(shippingTechnician, exist, currentQuantity);
					} else {
						warehouseMaterial.setExist(Boolean.FALSE);
						em.persist(warehouseMaterial);
						em.flush();
						
						//Asocia el material enviado al envio
						persistShippingTechnicianMaterial(shippingTechnician, warehouseMaterial, warehouseMaterial.getAvailable());
					}

				}
			}

			// Updating material quantity, owners and status
			if (updateList != null) {
				for (WarehouseMaterial warehouseMaterial : updateList) {
					
					if (warehouseMaterial.getAvailable() == null
							|| warehouseMaterial.getAvailable().compareTo(NumberUtils.LONG_ZERO) == 0) {
						warehouseMaterial.setStatus(EnumStatus.INACTIVE);
						warehouseMaterial.setAvailable(NumberUtils.LONG_ZERO);
					}
					
					em.merge(warehouseMaterial);
					em.flush();
				}
			}

			sendStockToClick(parameters);
		
		} catch (org.eclipse.persistence.exceptions.OptimisticLockException e) {
			context.setRollbackOnly();
			LOGGER.error("Error sending materials to technician", e);
			
			throw new BasePersistenceException("Error sending materials to technician", MESSAGE_ERROR_CONCURRENT_SHIPPING);
			
		} catch (javax.persistence.OptimisticLockException e) {
			context.setRollbackOnly();
			LOGGER.error("Error sending materials to technician", e);
			
			throw new BasePersistenceException("Error sending materials to technician", MESSAGE_ERROR_CONCURRENT_SHIPPING);

		} catch (SyncActionException e) {
			context.setRollbackOnly();
			LOGGER.error("Error sending materials to technician", e);
			throw e;
		} catch (SyncConnectionException e) {
			context.setRollbackOnly();
			LOGGER.error("Error sending materials to technician", e);
			throw e;
		} catch (UnexpectedException e) {
			context.setRollbackOnly();
			LOGGER.error("Error sending materials to technician", e);
			throw e;
		} catch (BasePersistenceException e) {
			context.setRollbackOnly();
			LOGGER.error("Error sending materials to technician", e);
			throw e;
		} 
	}

	/**
	 * Send stock to click.
	 *
	 * @param parameters
	 *            the parameters
	 * @throws SyncActionException
	 *             the sync action exception
	 * @throws SyncConnectionException
	 *             the sync connection exception
	 * @throws UnexpectedException
	 *             the unexpected exception
	 */
	private void sendStockToClick(Map<String, Object> parameters)
			throws SyncActionException, SyncConnectionException, UnexpectedException {
		// added area name to route back from vanstock request
		// <aportiz@stefanini.com>
		parameters.put(SYNC_PARAM_AREA_NAME, getAreaName());
		// Sending technician shipping
		shippingTechnicianService.sendMaterialsToTechnician(parameters);
	}

	/**
	 * Persist shipping technician.
	 *
	 * @param shippingTechnician the shipping technician
	 * @return the shipping technician
	 * @throws BasePersistenceException the base persistence exception
	 */
	private ShippingTechnician persistShippingTechnician(ShippingTechnician shippingTechnician)
			throws BasePersistenceException {

		try {
			shippingTechnician.setStatus(EnumStatus.ACTIVE);
			em.persist(shippingTechnician);
			em.flush();
		} catch (Exception ex) {
			throw new BasePersistenceException("Error saving the entity "
					+ ShippingTechnician.class.getSimpleName() + ". ", ex);
		}
		return shippingTechnician;
	}

	/**
	 * Persist shipping technician material.
	 *
	 * @param shippingTechnician the shipping technician
	 * @param warehouseMaterial the warehouse material
	 * @param shippingQuatity the shipping quatity
	 * @return the shipping technician material
	 * @throws BasePersistenceException the base persistence exception
	 */
	private ShippingTechnicianMaterial persistShippingTechnicianMaterial(
			ShippingTechnician shippingTechnician, WarehouseMaterial warehouseMaterial, Long shippingQuatity)
			throws BasePersistenceException {
		ShippingTechnicianMaterial shippingTechnicianMaterial = new ShippingTechnicianMaterial();
		try {
			shippingTechnicianMaterial.setStatus(EnumStatus.ACTIVE);
			shippingTechnicianMaterial.setWarehouseMaterial(warehouseMaterial);
			shippingTechnicianMaterial.setShippingTechnician(shippingTechnician);
			shippingTechnicianMaterial.setShippingQuantity(shippingQuatity);
			em.persist(shippingTechnicianMaterial);
			em.flush();
		} catch (Exception ex) {
			throw new BasePersistenceException("Error saving the entity "
					+ ShippingTechnicianMaterial.class.getSimpleName() + ". ", ex);
		}
		return shippingTechnicianMaterial;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote
	 * #updateInventory(java.util.List, java.util.List)
	 */
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void updateInventory(List<WarehouseMaterial> persitList, List<WarehouseMaterial> updateList)
			throws UnexpectedException {

		try {

			// Creating the wareHouseMaterial cloned registers
			if (persitList != null) {

				for (WarehouseMaterial warehouseMaterial : persitList) {

					WarehouseMaterial exist = null;

					if (EnumMaterialType.NO_SERIAL.equals(warehouseMaterial.getType())) {

						Boolean findInactive = EnumMaterialStatus.REMOVED.equals(warehouseMaterial
								.getMaterialStatus());

						//if is a material to return owner Id is equals to provider owner id
						Long ownerId = null;
								
						if(EnumMaterialStatus.RETURNED.equals(warehouseMaterial
								.getMaterialStatus())){
							
							ownerId = EnumMaterialOwner.PROVIDER.equals(warehouseMaterial.getOwnerType())
									? warehouseMaterial.getProviderOwner().getId() : warehouseMaterial.getSupervisorOwner().getId();
						}

						exist = getWarehouseMaterialByOwner(warehouseMaterial,
										warehouseMaterial.getMaterialStatus(), warehouseMaterial.getOwnerType(),
										ownerId, findInactive);
					}

					if (exist != null) {
						exist.setAvailable(exist.getAvailable() + warehouseMaterial.getAvailable());
						em.merge(exist);
						em.flush();
					} else {
						em.persist(warehouseMaterial);
						em.flush();
					}

				}
			}

			// Updating material quantity, owners and status
			if (updateList != null) {
				for (WarehouseMaterial warehouseMaterial : updateList) {
					if (warehouseMaterial.getAvailable() == null
							|| warehouseMaterial.getAvailable().compareTo(NumberUtils.LONG_ZERO) == 0) {
						warehouseMaterial.setStatus(EnumStatus.INACTIVE);
						warehouseMaterial.setMaterialStatus(EnumMaterialStatus.REMOVED);
						warehouseMaterial.setAvailable(NumberUtils.LONG_ZERO);
					}
					em.merge(warehouseMaterial);
					em.flush();

				}
			}

		} catch (Exception e) {
			context.setRollbackOnly();
			LOGGER.error("Error sending materials to technician", e);
			throw new UnexpectedException(e.getMessage(), e);
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote#sincronizeReturnMaterial(java.util.Map)
	 */
	public void sincronizeReturnMaterial(Map<String, Object> parameters) throws UnexpectedException{

		try {
			// Sending technician shipping
			shippingTechnicianService.updateQuantityInStock(parameters);
		} catch (Exception e) {
			LOGGER.error("Error to consume materials and labors", e);
			throw new UnexpectedException(e.getMessage(), e);
		} 
	}
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#getDataPage(java.util.Map,
	 * java.util.List, java.util.List, java.lang.Integer, java.lang.Integer,
	 * java.lang.Boolean)
	 */
	@Override
	public DataQueryPage<WarehouseMaterial> getDataPage(Map<String, Object> queryParams,
			List<String> restrictions, List<DataSortField> sortFields, Integer firstResult, Integer pageSize,
			Boolean fullRecords) {
		sortFields = new ArrayList<DataSortField>();
		DataSortField dsf = new DataSortField();
		dsf.setName("id");
		dsf.setSortAsc(Boolean.TRUE);
		sortFields.add(dsf);
		DataQueryPage<WarehouseMaterial> registers = super.loadDataPage(queryParams, restrictions,
				sortFields, firstResult, pageSize, fullRecords);
		return registers;
	}

	/*
	 * Gets the operation area name
	 */
	/**
	 * Gets the area name.
	 *
	 * @return the area name
	 */
	private String getAreaName() {
		
		Long areaId = HandlerLookupEjb.getSystemParameterManager().getSystemParameterLongValue(EnumSystemParameterName.CODE_AREA, 
				NumberUtils.LONG_MINUS_ONE);
		
		return em.find(Area.class, areaId).getName();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote
	 * #searchTechnicianWarehouseMaterials(com.millicom.rm.entity.business.
	 * WarehouseMaterial)
	 */
	@SuppressWarnings("unchecked")
	public List<WarehouseMaterial> searchTechnicianWarehouseMaterials(WarehouseMaterial material) {

		List<WarehouseMaterial> warehouseMaterialList = new ArrayList<WarehouseMaterial>();

		warehouseMaterialList = (List<WarehouseMaterial>) em
				.createQuery(
						"SELECT material FROM WarehouseMaterial material "
								+ "WHERE material.materialStatus = :MATERIAL_STATUS "
								+ "AND material.ownerType = :OWNER_TYPE "
								+ "AND material.technicianOwner.id = :TECHNICIAN_OWNER_ID "
								+ "AND material.status = :STATUS "
								+ "AND material.available != :AVAILABLE_ZERO ")
				.setParameter("MATERIAL_STATUS", EnumMaterialStatus.ACCEPTED)
				.setParameter("OWNER_TYPE", EnumMaterialOwner.TECHNICIAN)
				.setParameter("TECHNICIAN_OWNER_ID", material.getTechnicianOwner().getId())
				.setParameter("STATUS", EnumStatus.ACTIVE)
				.setParameter("AVAILABLE_ZERO", NumberUtils.LONG_ZERO)
				.getResultList();

		return warehouseMaterialList;
	}
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote
	 * #consume(java.util.List, java.util.List, java.util.List,
	 * com.millicom.rm.entity.business.Task, java.lang.String)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void consume(List<WarehouseMaterial> materialsUpdateList, List<Labor> laborsCreateList,
			List<Labor> laborsUpdateList, Task workOrder, String username, Map<String, Object> parameters)
			throws UnexpectedException {

		try {

			// If is a new workOrder
			Boolean isnewOrder = workOrder.getId() == null;
			if (isnewOrder) {
				buildNewOrder(workOrder, parameters);
			}

			if (materialsUpdateList != null) {

				for (WarehouseMaterial warehouseMaterial : materialsUpdateList) {
					WarehouseMaterial exist = null;
					// create a new register with the quantity to consume
					WarehouseMaterial toConsume = prepareMaterialToConsume(warehouseMaterial, workOrder);

					if (EnumMaterialType.NO_SERIAL.equals(warehouseMaterial.getType())) {

						// Validating if a material with the same owner and
						// consumed sttaus exist
						exist = getWarehouseMaterialByCallId(warehouseMaterial, EnumMaterialStatus.CONSUMED,
								warehouseMaterial.getTechnicianOwner().getId(), workOrder.getCallId());
					}

					if (exist != null) {
						// updating existing material
						exist.setAvailable(exist.getAvailable() + toConsume.getAvailable());
						em.merge(exist);
						em.flush();
					} else {
						toConsume.setCallId(workOrder.getCallId());
						em.persist(toConsume);
						em.flush();
					}

					// Updating material quantity and status
					if (warehouseMaterial.getAvailable() == null
							|| warehouseMaterial.getAvailable().compareTo(NumberUtils.LONG_ZERO) == 0) {
						
						warehouseMaterial.setStatus(EnumStatus.INACTIVE);
						warehouseMaterial.setMaterialStatus(EnumMaterialStatus.REMOVED);
						warehouseMaterial.setAvailable(NumberUtils.LONG_ZERO);
						
					}
					
					warehouseMaterial.setExist(StringUtils.isNotEmpty(warehouseMaterial.getExternalRefId()));
					
					em.merge(warehouseMaterial);
					em.flush();
				}

			}

			// New labors
			if (laborsCreateList != null) {
				for (Labor labor : laborsCreateList) {
					// remove temporal interface id
					labor.setId(null);
					// If is anew order
					if (isnewOrder) {
						// Setting the new order
						labor.setTask(workOrder);
					}

					// Validate if the labor was selected to consume
					if (labor.getSelected()) {
						em.persist(labor);
						em.flush();
					}
				}
			}

			// Older labors
			if (laborsUpdateList != null) {
				for (Labor labor : laborsUpdateList) {
					em.merge(labor);
					em.flush();
				}
			}

			// Auditory log
			ManualLogAudit log = new ManualLogAudit();
			buildConsumeLog(log, materialsUpdateList, laborsCreateList, laborsUpdateList, workOrder, username);
			em.merge(log);
			em.flush();

			// Area name
			parameters.put(SyncParameterKey.AREA_NAME, getAreaName());
			// If has materials to update
			if (materialsUpdateList != null && !materialsUpdateList.isEmpty()) {
				// Materials to synchronize
				parameters.put(SyncParameterKey.TECHNICIAN_SHIPPING_SEND_LIST, materialsUpdateList);
				// Sending technician shipping
				

				shippingTechnicianService.sendMaterialsToTechnician(parameters);
				
			}

		} catch (Exception e) {
			context.setRollbackOnly();
			LOGGER.error("Error to consume materials and labors", e);
			throw new UnexpectedException(e.getMessage(), e);
		}
	}

	/**
	 * Builds the new order.
	 *
	 * @param workOrder
	 *            the work order
	 * @param parameters
	 *            the parameters
	 */
	private void buildNewOrder(Task workOrder, Map<String, Object> parameters) {
		
		String countryName = (String) parameters.get(SPNames.PARAM_COUNTRY_NAME);
		Country country = (Country) em
				.createQuery(
						"SELECT country FROM Country country "
								+ "WHERE country.name = :COUNTRY_NAME "
								+ "AND country.status = :STATUS ")
				.setParameter("COUNTRY_NAME", countryName).setParameter("STATUS", EnumStatus.ACTIVE)
				.getSingleResult();

		Engineer technician = (Engineer) parameters.get(SPNames.MANUAL_DOWNLOAD_TECHNICIAN);
		technician = em.find(Engineer.class, technician.getId());
		
		Date openDate = workOrder.getOpenDate();
		
		Calendar c = Calendar.getInstance();
		c.setTime(openDate);
		c.add(Calendar.SECOND, workOrder.getDuration());
		Date finishDate = c.getTime();
		
		workOrder.setCountry(country);
		workOrder.setDistrict(technician.getDistrict());
		workOrder.setRegion(technician.getRegion());
		workOrder.setNumber(MANUAL_TASK_NUMBER);
		workOrder.setNumberRequiredEngineers(NumberUtils.INTEGER_ONE);
		workOrder.setStatus(EnumStatus.ACTIVE);
		workOrder.setComment(MANUAL_DOWNLOAD_COMMENT);
		workOrder.setDisplayStatus(workOrder.getTaskStatus().getName());
		workOrder.setAppointmentStart(openDate);
		workOrder.setAppointmentFinish(finishDate);
		workOrder.setCancellationDate(finishDate);
		workOrder.setEarlyStart(openDate);
		workOrder.setDueDate(finishDate);
		
		em.persist(workOrder);
		em.flush();
		
		Assignment assigment = new Assignment();
		assigment.setStatus(EnumStatus.ACTIVE);
		assigment.setCity(technician.getCity());
		assigment.setCitySubDivision(technician.getCitySubDivision());
		assigment.setCountry(country);
		assigment.setTask(workOrder);
		assigment.setStart(openDate);
		assigment.setFinish(finishDate);
		assigment.setAssignmentEngineers(technician.getName());
		assigment.setComment(MANUAL_DOWNLOAD_COMMENT);
		assigment.setExternalComment(MANUAL_DOWNLOAD_COMMENT);
		
		
		em.persist(assigment);
		em.flush();
		
		AssignmentEngineer assignmentEngineer = new AssignmentEngineer();
		assignmentEngineer.setStatus(EnumStatus.ACTIVE);
		assignmentEngineer.setAssignment(assigment);
		assignmentEngineer.setEngineer(technician);
		
		em.persist(assignmentEngineer);
		em.flush();
		
		
		TaskStatus taskStatusOld = null;
		
		try {
			// Get finished task status
			taskStatusOld = HandlerLookupEjb.getTaskStatusManager().getTaskStatusByName(TASK_STATUS_NA);
			
			HistoricTaskStatusChange historic = new HistoricTaskStatusChange();
			historic.setTask(workOrder);
			historic.setAssignment(assigment);
			historic.setNewStatus(workOrder.getTaskStatus());
			historic.setOldStatus(taskStatusOld);
			historic.setOldDisplayStatus(taskStatusOld.getName());
			historic.setNewDisplayStatus(workOrder.getTaskStatus().getName());
			historic.setChangeDate(new Date());
			historic.setStatus(EnumStatus.ACTIVE);
			
			em.persist(historic);
			
			HistoricAssignment histoass = new HistoricAssignment();
			histoass.setAssignmentEngineers(technician.getName());
			histoass.setChangeDate(new Date());
			histoass.setStart(openDate);
			histoass.setFinish(finishDate);
			histoass.setTask(workOrder);
			histoass.setStatus(EnumStatus.ACTIVE);
			
			em.persist(histoass);
			
			em.flush();
			
						
		} catch (BasePersistenceException e) {
			LOGGER.error("Error getting taskStatus by name : finalizada " + e.getMessage(), e);
		}
		
		
	}
	
	
	
	

	/**
	 * Prepare material to consume.
	 *
	 * @param warehouseMaterial the warehouse material
	 * @param workOrder the work order
	 * @return the warehouse material
	 */
	private WarehouseMaterial prepareMaterialToConsume(WarehouseMaterial warehouseMaterial, Task workOrder) {

		// Subtract quantity to available
		if (EnumMaterialType.NO_SERIAL.equals(warehouseMaterial.getType())) {
			if (warehouseMaterial.getAvailable().compareTo(NumberUtils.LONG_ZERO) == -1) {
				warehouseMaterial.setAvailable(warehouseMaterial.getAvailable()
						+ warehouseMaterial.getQuantity());
			} else {
				warehouseMaterial.setAvailable(warehouseMaterial.getAvailable()
						- warehouseMaterial.getQuantity());
			}
		} else {
			// Set INACTIVE status If material quantity is equals than zero
			warehouseMaterial.setAvailable(NumberUtils.LONG_ZERO);
			warehouseMaterial.setStatus(EnumStatus.INACTIVE);
		}

		// Material Cloned
		
		WarehouseMaterial clone = (WarehouseMaterial) warehouseMaterial.clone();
		clone.setId(null);
		clone.setTask(workOrder);
		clone.setStatus(EnumStatus.ACTIVE);
		clone.setMaterialStatus(EnumMaterialStatus.CONSUMED);
		clone.setAvailable(warehouseMaterial.getQuantity());
		clone.setQuantity(null);

		return clone;
	}

	/**
	 * Builds the consume log.
	 *
	 * @param log the log
	 * @param materialsUpdateList the materials update list
	 * @param laborsCreateList the labors create list
	 * @param laborsUpdateList the labors update list
	 * @param workOrder the work order
	 * @param username the username
	 */
	private void buildConsumeLog(ManualLogAudit log, List<WarehouseMaterial> materialsUpdateList,
			List<Labor> laborsCreateList, List<Labor> laborsUpdateList, Task workOrder, String username) {

		log.setStatus(EnumStatus.ACTIVE);
		// Transaction date
		log.setTransactionDate(new Date());
		// User
		log.setUserExecutor(username);

		List<Labor> labors = new ArrayList<Labor>();
		labors.addAll(laborsUpdateList);
		labors.addAll(laborsCreateList);

		// Build register mark
		StringBuilder registerMark = new StringBuilder("Consumption-[Work order=");
		registerMark.append(workOrder.getCallId()).append("]");

		StringBuilder materials = new StringBuilder("-[Materials=[");
		// Materials consumed
		if (!materialsUpdateList.isEmpty()) {
			for (WarehouseMaterial warehouseMaterial : materialsUpdateList) {
				materials.append("<Name:").append(warehouseMaterial.getName());
				materials.append("-Quantity:").append(warehouseMaterial.getQuantity());
				materials.append(">,");
			}
			materials.deleteCharAt(materials.lastIndexOf(","));
		} else {
			materials.append("NONE");
		}
		registerMark.append(materials.toString()).append("]]");

		StringBuilder laborsCosumed = new StringBuilder("-[Labors=[");
		// Labors consumed
		if (!labors.isEmpty()) {
			for (Labor labor : labors) {

				laborsCosumed.append("<Code:").append(labor.getLaborType().getCode());
				laborsCosumed.append("-Quantity:").append(labor.getQuantity());
				laborsCosumed.append(">,");
			}
			laborsCosumed.deleteCharAt(laborsCosumed.lastIndexOf(","));
		} else {
			laborsCosumed.append("NONE");
		}
		registerMark.append(laborsCosumed.toString()).append("]]");
		log.setRegisterMark(registerMark.toString());
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote#getWarehouseMaterialCount(java.util.Map, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public Integer getWarehouseMaterialCount(Map<String, Object> params, Long limit) throws SQLException {

		Integer count = 0;
		// Validate data source
		if (ds == null)
			throw new SQLException("Can't get data source");

		// get database connection
		Connection con = ds.getConnection();

		// Validate database connection
		if (con == null)
			throw new SQLException("Can't get database connection");

		// Base query
		String baseQuery = "SELECT DISTINCT MATERIAL.ID " + "FROM RM_WAREHOUSE_MATERIAL MATERIAL "
				+ "LEFT JOIN RM_TASK TASK ON MATERIAL.TASK = TASK.ID " 
				+ "WHERE MATERIAL.STATUS = ? ";

		StringBuilder query = new StringBuilder(baseQuery);

		// Parameter Map to relate query filters
		// with prepare statement query parameter position
		Map<Integer, Object> parametersPosition = new HashMap<Integer, Object>();
		parametersPosition.put(1, EnumStatus.ACTIVE.name());
		Integer paramterPosition = 2;

		// Query filters
		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_CODE)) {
			query.append(" AND ");
			query.append(" LOWER(MATERIAL.CODE) = LOWER(?) ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_CODE));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_CALL_ID)) {
			query.append(" AND ");
			query.append(" LOWER(MATERIAL.CALL_ID) = LOWER(?) ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_CALL_ID));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_SERIAL)) {
			query.append(" AND ");
			query.append(" LOWER(MATERIAL.SERIAL) = LOWER(?) ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_SERIAL));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_CUSTOMER)) {
			query.append(" AND ");
			query.append(" LOWER(TASK.CUSTOMER) = LOWER(?) ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_CUSTOMER));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_MC_CUSTOMER_CODE)) {
			query.append(" AND ");
			query.append(" LOWER(TASK.MC_CUSTOMER_CODE) = LOWER(?) ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_MATERIAL_REPORT_MC_CUSTOMER_CODE));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_MATERIAL_STATUS)) {
			query.append(" AND ");
			query.append(" MATERIAL.MATERIAL_STATUS = ? ");
			parametersPosition
					.put(paramterPosition, ((EnumMaterialStatus) params
							.get(Constants.ASYNC_MATERIAL_REPORT_MATERIAL_STATUS)).name());
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_SUPERVISOR_ID)) {
			query.append(" AND ");
			query.append(" MATERIAL.SUPERVISOR_OWNER = ? ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_MATERIAL_REPORT_SUPERVISOR_ID));
			paramterPosition++;
		} else if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_PROVIDER_ID)) {
			query.append(" AND ");
			query.append(" MATERIAL.PROVIDER_OWNER = ? ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_PROVIDER_ID));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_ENGINEERS_ID)) {
			List<Long> engineerIdList = (List<Long>) params.get(Constants.ASYNC_MATERIAL_REPORT_ENGINEERS_ID);
			if (!engineerIdList.isEmpty()) {
				query.append(" AND ");
				StringBuilder inClauseParameters = new StringBuilder("(");
				int countAux = 1;
				// Build IN list
				for (Long taskId : engineerIdList) {
					inClauseParameters.append("?");
					if (countAux < engineerIdList.size()) {
						inClauseParameters.append(",");
						countAux++;
					}
					parametersPosition.put(paramterPosition, taskId);
					paramterPosition++;
				}
				inClauseParameters.append(")");

				query.append(" MATERIAL.TECHNICIAN_OWNER IN ");
				query.append(inClauseParameters);

			}
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_REGION_VALUE)) {

			query.append(" AND ");
			query.append(" TASK.REGION = ? ");
			parametersPosition
					.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_REGION_VALUE));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_DISTRICT_VALUE)) {

			query.append(" AND ");
			query.append(" TASK.DISTRICT = ? ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_MATERIAL_REPORT_DISTRICT_VALUE));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_TYPES_ID)) {
			List<Long> taskTypeIdList = (List<Long>) params.get(Constants.ASYNC_MATERIAL_REPORT_TYPES_ID);
			if (!taskTypeIdList.isEmpty()) {

				query.append(" AND ");
				StringBuilder inClauseParameters = new StringBuilder("(");
				int countAux = 1;
				// Build IN list
				for (Long taskTypeId : taskTypeIdList) {
					inClauseParameters.append("?");
					if (countAux < taskTypeIdList.size()) {
						inClauseParameters.append(",");
						countAux++;
					}
					parametersPosition.put(paramterPosition, taskTypeId);
					paramterPosition++;
				}
				inClauseParameters.append(")");

				query.append(" TASK.TASK_TYPE IN ");
				query.append(inClauseParameters);

			}
		} else if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_CATEGORY)) {

			query.append(" AND ");
			query.append(" TASK.TASK_TYPE_CATEGORY = ? ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_CATEGORY));
			paramterPosition++;
		}

		// Date filters
		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_OPEN_DATE)) {
			paramterPosition = addMaterialDatesFilters(null, null,
					params.get(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_OPEN_DATE), "ID", query,
					parametersPosition, paramterPosition);
		} else {

			paramterPosition = addMaterialDatesFilters(
					params.get(Constants.ASYNC_MATERIAL_REPORT_OPEN_DATE_START),
					params.get(Constants.ASYNC_MATERIAL_REPORT_OPEN_DATE_END), null, "OPEN_DATE", query,
					parametersPosition, paramterPosition);
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_CLOSING_DATE)) {
			paramterPosition = addMaterialDatesFilters(null, null,
					params.get(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_CLOSING_DATE), "ID", query,
					parametersPosition, paramterPosition);
		} else {
			paramterPosition = filterWithCancelationDate(params, query, parametersPosition, paramterPosition);
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_CONFIRMATION_DATE)) {
			paramterPosition = addMaterialDatesFilters(null, null,
					params.get(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_CONFIRMATION_DATE), "ID", query,
					parametersPosition, paramterPosition);
		} else {

			paramterPosition = addMaterialDatesFilters(
					params.get(Constants.ASYNC_MATERIAL_REPORT_CONFIRMATION_DATE_START),
					params.get(Constants.ASYNC_MATERIAL_REPORT_CONFIRMATION_DATE_END), null,
					"CONFIRMATION_DATE", query, parametersPosition, paramterPosition);
		}

		// Count
		StringBuilder finalQuery = new StringBuilder("SELECT COUNT(ID) FROM (");
		finalQuery.append(query);
		finalQuery.append(") WHERE ROWNUM <= ?");
		// Prepare statement instance
		String sql = finalQuery.toString();
		
		LOGGER.debug("Consulta Count "+sql+"\n"+ReflectionUtil.toStringObject(parametersPosition));
		
		PreparedStatement ps = con.prepareStatement(sql);
		parametersPosition.put(paramterPosition, limit + 1);
		// Add prepare statement query parameters
		AsyncReportUtil.setQueryParams(ps, parametersPosition);

		// execute query
		ResultSet result = ps.executeQuery();

		while (result.next()) {
			count = result.getInt(1);
		}

		// close connections
		ps.close();
		con.close();

		return count;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote#searchMaterialData(java.util.Map)
	 */
	@SuppressWarnings("unchecked")
	@Override
	@TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
	public List<WarehouseMaterial> searchMaterialData(Map<String, Object> params) throws SQLException {

		List<WarehouseMaterial> materialList = new ArrayList<WarehouseMaterial>();
		// Validate data source
		if (ds == null) {
			throw new SQLException("Can't get data source");
		}

		// Get database connection
		Connection con = ds.getConnection();

		// Validate connection
		if (con == null) {
			throw new SQLException("Can't get database connection");
		}

		// Base query
		String baseQuery = "SELECT DISTINCT MATERIAL.ID,TASK.CALL_ID as CALL_ID,TASK.CUSTOMER,TT.NAME as TT_NAME,"
				+ "SO.NAME as SO_NAME,PO.NAME AS PO_NAME,MATERIAL.CODE,MATERIAL.NAME,MATERIAL.AVAILABLE,MATERIAL.SERIAL "
				+ "FROM RM_WAREHOUSE_MATERIAL MATERIAL "
				+ "LEFT JOIN RM_TASK TASK ON MATERIAL.TASK = TASK.ID "
				+ "LEFT JOIN RM_TASK_TYPE TT ON TASK.TASK_TYPE = TT.ID "
				+ "LEFT JOIN RM_PROVIDER SO ON MATERIAL.SUPERVISOR_OWNER = SO.ID "
				+ "LEFT JOIN RM_PROVIDER PO ON MATERIAL.PROVIDER_OWNER = PO.ID "
				+ "WHERE MATERIAL.STATUS = ? ";

		StringBuilder query = new StringBuilder(baseQuery);

		Map<Integer, Object> parametersPosition = new HashMap<Integer, Object>();
		parametersPosition.put(1, EnumStatus.ACTIVE.name());
		Integer paramterPosition = 2;

		// Query filters
		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_CODE)) {
			query.append(" AND ");
			query.append(" LOWER(MATERIAL.CODE) = LOWER(?) ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_CODE));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_CALL_ID)) {
			query.append(" AND ");
			query.append(" LOWER(MATERIAL.CALL_ID) = LOWER(?) ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_CALL_ID));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_SERIAL)) {
			query.append(" AND ");
			query.append(" LOWER(MATERIAL.SERIAL) = LOWER(?) ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_SERIAL));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_CUSTOMER)) {
			query.append(" AND ");
			query.append(" LOWER(TASK.CUSTOMER) = LOWER(?) ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_CUSTOMER));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_MC_CUSTOMER_CODE)) {
			query.append(" AND ");
			query.append(" LOWER(TASK.MC_CUSTOMER_CODE) = LOWER(?) ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_MATERIAL_REPORT_MC_CUSTOMER_CODE));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_MATERIAL_STATUS)) {
			query.append(" AND ");
			query.append(" MATERIAL.MATERIAL_STATUS = ? ");
			parametersPosition
					.put(paramterPosition, ((EnumMaterialStatus) params
							.get(Constants.ASYNC_MATERIAL_REPORT_MATERIAL_STATUS)).name());
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_SUPERVISOR_ID)) {
			query.append(" AND ");
			query.append(" MATERIAL.SUPERVISOR_OWNER = ? ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_MATERIAL_REPORT_SUPERVISOR_ID));
			paramterPosition++;
		} else if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_PROVIDER_ID)) {
			query.append(" AND ");
			query.append(" MATERIAL.PROVIDER_OWNER = ? ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_PROVIDER_ID));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_ENGINEERS_ID)) {
			List<Long> engineerIdList = (List<Long>) params.get(Constants.ASYNC_MATERIAL_REPORT_ENGINEERS_ID);
			if (!engineerIdList.isEmpty()) {
				query.append(" AND ");
				StringBuilder inClauseParameters = new StringBuilder("(");
				int countAux = 1;
				// Build IN list
				for (Long taskId : engineerIdList) {
					inClauseParameters.append("?");
					if (countAux < engineerIdList.size()) {
						inClauseParameters.append(",");
						countAux++;
					}
					parametersPosition.put(paramterPosition, taskId);
					paramterPosition++;
				}
				inClauseParameters.append(")");

				query.append(" MATERIAL.TECHNICIAN_OWNER IN ");
				query.append(inClauseParameters);

			}
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_REGION_VALUE)) {

			query.append(" AND ");
			query.append(" TASK.REGION = ? ");
			parametersPosition
					.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_REGION_VALUE));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_DISTRICT_VALUE)) {

			query.append(" AND ");
			query.append(" TASK.DISTRICT = ? ");
			parametersPosition.put(paramterPosition,
					params.get(Constants.ASYNC_MATERIAL_REPORT_DISTRICT_VALUE));
			paramterPosition++;
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_TYPES_ID)) {
			List<Long> taskTypeIdList = (List<Long>) params.get(Constants.ASYNC_MATERIAL_REPORT_TYPES_ID);
			if (!taskTypeIdList.isEmpty()) {

				query.append(" AND ");
				StringBuilder inClauseParameters = new StringBuilder("(");
				int countAux = 1;
				// Build IN list
				for (Long taskTypeId : taskTypeIdList) {
					inClauseParameters.append("?");
					if (countAux < taskTypeIdList.size()) {
						inClauseParameters.append(",");
						countAux++;
					}
					parametersPosition.put(paramterPosition, taskTypeId);
					paramterPosition++;
				}
				inClauseParameters.append(")");

				query.append(" TASK.TASK_TYPE IN ");
				query.append(inClauseParameters);

			}
		} else if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_CATEGORY)) {

			query.append(" AND ");
			query.append(" TASK.TASK_TYPE_CATEGORY = ? ");
			parametersPosition.put(paramterPosition, params.get(Constants.ASYNC_MATERIAL_REPORT_CATEGORY));
			paramterPosition++;
		}

		// Date filters
		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_OPEN_DATE)) {
			paramterPosition = addMaterialDatesFilters(null, null,
					params.get(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_OPEN_DATE), "ID", query,
					parametersPosition, paramterPosition);
		} else {

			paramterPosition = addMaterialDatesFilters(
					params.get(Constants.ASYNC_MATERIAL_REPORT_OPEN_DATE_START),
					params.get(Constants.ASYNC_MATERIAL_REPORT_OPEN_DATE_END), null, "OPEN_DATE", query,
					parametersPosition, paramterPosition);
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_CLOSING_DATE)) {
			paramterPosition = addMaterialDatesFilters(null, null,
					params.get(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_CLOSING_DATE), "ID", query,
					parametersPosition, paramterPosition);
		} else {

			paramterPosition = filterWithCancelationDate(params, query, parametersPosition, paramterPosition);
			
		}

		if (params.containsKey(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_CONFIRMATION_DATE)) {
			paramterPosition = addMaterialDatesFilters(null, null,
					params.get(Constants.ASYNC_MATERIAL_REPORT_TASK_BY_CONFIRMATION_DATE), "ID", query,
					parametersPosition, paramterPosition);
		} else {

			paramterPosition = addMaterialDatesFilters(
					params.get(Constants.ASYNC_MATERIAL_REPORT_CONFIRMATION_DATE_START),
					params.get(Constants.ASYNC_MATERIAL_REPORT_CONFIRMATION_DATE_END), null,
					"CONFIRMATION_DATE", query, parametersPosition, paramterPosition);
		}

		// ORDE BY
		query.append(" ORDER BY ID ASC ");
		String sql = query.toString();
		PreparedStatement ps = con.prepareStatement(sql);
		// Set query parameters by position
		AsyncReportUtil.setQueryParams(ps, parametersPosition);

		// Execute query
		ResultSet result = ps.executeQuery();
		// Build entity list from resultSet result
		buildMaterialList(result, materialList);

		// Close connections
		ps.close();
		con.close();
		return materialList;

	}

	/**
	 * Filter with cancelation date.
	 *
	 * @param params the params
	 * @param query the query
	 * @param parametersPosition the parameters position
	 * @param paramterPosition the paramter position
	 * @return the integer
	 */
	private Integer filterWithCancelationDate(Map<String, Object> params, StringBuilder query,
			Map<Integer, Object> parametersPosition, Integer paramterPosition) {
		
		Date startDate = (Date)params.get(Constants.ASYNC_MATERIAL_REPORT_CLOSING_DATE_START);
		Date endDate = (Date)params.get(Constants.ASYNC_MATERIAL_REPORT_CLOSING_DATE_END);
		
		if(startDate != null && endDate != null){
			query.append(" AND (TASK.ID IN (SELECT A.TASK_ID FROM RM_ASSIGNMENT A WHERE A.TASK_ID = TASK.ID GROUP BY A.TASK_ID HAVING MAX(A.FINISH_DATE) BETWEEN ? AND ? ) "
					+ " OR (NOT EXISTS (SELECT A.TASK_ID FROM RM_ASSIGNMENT A WHERE A.TASK_ID = TASK.ID) AND TASK.cancellation_date BETWEEN ? AND ? )) ");
			
			parametersPosition.put(paramterPosition, startDate);
			paramterPosition++;
			
			parametersPosition.put(paramterPosition, endDate);
			paramterPosition++;
			
		} else if(startDate != null) {
			
			query.append(" AND (TASK.ID IN (SELECT A.TASK_ID FROM RM_ASSIGNMENT A WHERE A.TASK_ID = TASK.ID GROUP BY A.TASK_ID HAVING MAX(A.FINISH_DATE) >= ? ) "
					+ "OR (NOT EXISTS (SELECT A.TASK_ID FROM RM_ASSIGNMENT A WHERE A.TASK_ID = TASK.ID) AND TASK.cancellation_date >= ? )) ) ");
			
			parametersPosition.put(paramterPosition, startDate);
			paramterPosition++;
			
		} else if(endDate != null){
			
			query.append(" AND (TASK.ID IN (SELECT A.TASK_ID FROM RM_ASSIGNMENT A WHERE A.TASK_ID = TASK.ID GROUP BY A.TASK_ID HAVING MAX(A.FINISH_DATE) <= ? ) "
					+ "OR (NOT EXISTS (SELECT A.TASK_ID FROM RM_ASSIGNMENT A WHERE A.TASK_ID = TASK.ID) AND TASK.cancellation_date <= ? )) ) ");
			
			parametersPosition.put(paramterPosition, endDate);
			paramterPosition++;
		}
		
		
		return paramterPosition;
	}

	/**
	 * Builds the material list.
	 *
	 * @param result the result
	 * @param materialList the material list
	 * @throws SQLException the SQL exception
	 */
	private void buildMaterialList(ResultSet result, List<WarehouseMaterial> materialList)
			throws SQLException {

		while (result.next()) {

			WarehouseMaterial warehouseMaterial = new WarehouseMaterial();

			// Task data
			Task task = new Task();
			task.setCallId(result.getString("CALL_ID"));
			task.setCustomer(result.getString("CUSTOMER"));

			TaskType taskType = new TaskType();
			taskType.setName(result.getString("TT_NAME"));
			task.setTaskType(taskType);

			warehouseMaterial.setTask(task);

			// warehouseMaterila data
			warehouseMaterial.setId(result.getLong("ID"));
			warehouseMaterial.setCode(result.getString("CODE"));
			warehouseMaterial.setName(result.getString("NAME"));
			warehouseMaterial.setAvailable(result.getLong("AVAILABLE"));
			warehouseMaterial.setSerial(result.getString("SERIAL"));

			// supervisor
			Provider supervisor = new Provider();
			supervisor.setName(result.getString("SO_NAME"));
			warehouseMaterial.setSupervisorOwner(supervisor);

			// provider
			Provider provider = new Provider();
			provider.setName(result.getString("PO_NAME"));
			warehouseMaterial.setProviderOwner(provider);

			materialList.add(warehouseMaterial);
		}
	}

	/**
	 * Adds the material dates filters.
	 *
	 * @param startDate the start date
	 * @param endDate the end date
	 * @param taskIdFilters the task id filters
	 * @param attribute the attribute
	 * @param query the query
	 * @param parametersPosition the parameters position
	 * @param parameteCount the paramete count
	 * @return the integer
	 */
	@SuppressWarnings("unchecked")
	private Integer addMaterialDatesFilters(Object startDate, Object endDate, Object taskIdFilters,
			String attribute, StringBuilder query, Map<Integer, Object> parametersPosition,
			Integer parameteCount) {

		Integer count = parameteCount;
		if (taskIdFilters != null) {

			List<Long> taskIdList = (List<Long>) taskIdFilters;
			if (!taskIdList.isEmpty()) {

				query.append(" AND ");
				StringBuilder inClauseParameters = new StringBuilder("(");
				int countAux = 1;
				// Build IN list
				for (Long taskId : taskIdList) {
					inClauseParameters.append("?");
					if (countAux < taskIdList.size()) {
						inClauseParameters.append(",");
						countAux++;
					}
					parametersPosition.put(count, taskId);
					count++;
				}
				inClauseParameters.append(")");

				query.append(" TASK." + attribute + " IN ");
				query.append(inClauseParameters);

			}
		} else if (startDate != null && endDate == null) {
			query.append(" AND ");
			query.append(" TASK." + attribute + " >= ?");
			parametersPosition.put(count, (Date) startDate);
			count += 1;
		} else if (startDate == null && endDate != null) {
			query.append(" AND ");
			query.append(" TASK." + attribute + " <= ?");
			parametersPosition.put(count, (Date) endDate);
			count += 1;
		}
		return count;

	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote#existMaterialsMaterialType(com.millicom.rm.entity.business.WarehouseMaterial)
	 */
	@SuppressWarnings("unchecked")
	public Boolean existMaterialsMaterialType(WarehouseMaterial material) {

		List<WarehouseMaterial> warehouseMaterialList = new ArrayList<WarehouseMaterial>();
		List<EnumMaterialStatus> statustList = new ArrayList<EnumMaterialStatus>();
		statustList.add(EnumMaterialStatus.ACCEPTED);
		statustList.add(EnumMaterialStatus.CONSUMED);
		statustList.add(EnumMaterialStatus.RETURNED);
		warehouseMaterialList = (List<WarehouseMaterial>) em
				.createQuery(
						"SELECT material FROM WarehouseMaterial material "
								+ "WHERE material.materialStatus IN :MATERIAL_STATUS_LIST "
								+ "AND material.name = :MATERIAL_NAME "
								+ "AND material.status = :STATUS "
								+ "AND material.available > 0")
				.setParameter("MATERIAL_STATUS_LIST", statustList)
				.setParameter("MATERIAL_NAME", material.getName())
				.setParameter("STATUS", EnumStatus.ACTIVE).getResultList();
		
		if(warehouseMaterialList != null && !warehouseMaterialList.isEmpty()){
			return Boolean.TRUE;
		}else{			
			return Boolean.FALSE;
		}
		
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote#updateTechnicianQuantityStock(java.lang.Long, java.util.Map)
	 */
	@SuppressWarnings("unchecked")
	public void updateTechnicianQuantityStock(Long technicianId) throws BaseException{
		
		StringBuilder sb = new StringBuilder("SELECT m ");
		sb.append(" FROM WarehouseMaterial m ");
		sb.append(" WHERE m.status = :STATUS");
		sb.append(" AND m.materialStatus = :MATERIAL_STATUS ");
		sb.append(" AND m.type = :TYPE ");
		sb.append(" AND m.technicianOwner.id = :TECHNICIAN_OWNER_ID ");
		sb.append(" AND m.externalRefId IS NOT NULL ");
		sb.append(" AND m.available >= 0");
		
		List<WarehouseMaterial> stock = (List<WarehouseMaterial>)em.createQuery(sb.toString())
				.setParameter("STATUS", EnumStatus.ACTIVE)
				.setParameter("MATERIAL_STATUS", EnumMaterialStatus.ACCEPTED)
				.setParameter("TYPE", EnumMaterialType.NO_SERIAL)
				.setParameter("TECHNICIAN_OWNER_ID", technicianId)
				.getResultList();
		
		if(stock != null && !stock.isEmpty()){
			
			LOGGER.debug("Update "+stock.size()+" accepted materials");
			updateTechnicianQuantityStock(buildMapForSync(), stock);
		}		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote#updateTechnicianQuantityStock(java.lang.Long, java.util.Map)
	 */
	@SuppressWarnings("unchecked")
	public void consumeAllTechnicianSerialMaterial(Long technicianId) throws BaseException {
		
		StringBuilder sb = new StringBuilder("SELECT m ");
		sb.append(" FROM WarehouseMaterial m ");
		sb.append(" WHERE m.status = :STATUS");
		sb.append(" AND m.materialStatus = :MATERIAL_STATUS ");
		sb.append(" AND m.type = :TYPE ");
		sb.append(" AND m.technicianOwner.id = :TECHNICIAN_OWNER_ID ");
		sb.append(" AND m.externalRefId IS NOT NULL ");
		
		List<WarehouseMaterial> stock = (List<WarehouseMaterial>)em.createQuery(sb.toString())
				.setParameter("STATUS", EnumStatus.ACTIVE)
				.setParameter("MATERIAL_STATUS", EnumMaterialStatus.CONSUMED)
				.setParameter("TYPE", EnumMaterialType.SERIAL)
				.setParameter("TECHNICIAN_OWNER_ID", technicianId)
				.getResultList();
		
		if(stock != null && !stock.isEmpty()){
			
			LOGGER.debug("Update "+stock.size()+" consume equipments");
			
			for (WarehouseMaterial warehouseMaterial : stock) {
				warehouseMaterial.setAvailable(NumberUtils.LONG_ZERO);
			}
			
			updateTechnicianQuantityStock(buildMapForSync(), stock);
		}		
	}
	

	private void updateTechnicianQuantityStock(Map<String, Object> syncParameters, List<WarehouseMaterial> stock) {
		Map<String, Object> parameters = new HashMap<String, Object>(syncParameters);
		parameters.put(SyncParameterKey.TECHNICIAN_SHIPPING_SEND_LIST, stock);
		
		try {
			shippingTechnicianService.updateQuantityInStock(parameters);
		} catch (SyncActionException e) {
			LOGGER.error("Error update stock "+e.getMessage(), e);
		} catch (SyncConnectionException e) {
			LOGGER.error("Error update stock "+e.getMessage(), e);
		} catch (UnexpectedException e) {
			LOGGER.error("Error update stock "+e.getMessage(), e);
		}
	}
	
	private Map<String, Object> buildMapForSync() throws BaseException{
		
		if(syncParameters == null){
			
			syncParameters = Collections.synchronizedMap(new HashMap<String, Object>());
			
			List<ServiceParamSync> listServiceParamSync = getServiceParamSyncBean().getListServiceParamsSync(
					EnumDataSync.SYNC_SHIPPING_TECHNICIAN.getId());
			
			if (listServiceParamSync != null) {
				for (ServiceParamSync paramSync : listServiceParamSync) {
					syncParameters.put(paramSync.getName(), paramSync.getValue());
				}
			} else {
				throw new BaseException("ShippingTechnician service parameters not found");
			}
		}
		
		return syncParameters;
	}
	
	/**
	 * Gets the service param sync bean.
	 *
	 * @return the service param sync bean
	 */
	private IManagerServiceParamSyncRemote getServiceParamSyncBean() {
		return (IManagerServiceParamSyncRemote) HandlerLookupEjb.getManagerInstance(
				"managerServiceParamSyncBean", IManagerServiceParamSyncRemote.class);
	}
	
}
