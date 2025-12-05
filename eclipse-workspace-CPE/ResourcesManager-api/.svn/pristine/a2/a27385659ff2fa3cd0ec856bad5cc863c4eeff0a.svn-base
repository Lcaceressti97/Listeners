package com.millicom.rm.api.sync;

import java.io.Serializable;
import java.util.List;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.SynchronizationException;

/**
 * @author gquinones
 *
 * @param <T>
 */
public interface ISynchronizer<T extends EntityBase> extends Serializable{
	
	
	/**
	 * @param entity
	 * @param enumDataSync
	 * @return
	 */
	public T create(T entity, EnumDataSync enumDataSync) throws SynchronizationException;
	
	/**
	 * @param entity
	 * @return
	 */
	public void edit(T entity, EnumDataSync enumDataSync) throws SynchronizationException;
	
	/**
	 * @param entities
	 * @param enumDataSync
	 */
	public void edit(List<T> entities, EnumDataSync enumDataSync) throws SynchronizationException;
	
	/**
	 * @param entity
	 * @return
	 */
	public void delete(T entity,EnumDataSync enumDataSync) throws SynchronizationException, EntityWithRelationshipException;
	
	/**
	 * @param entities
	 * @return
	 */
	public void delete(List<T> entities,EnumDataSync enumDataSync) throws SynchronizationException;
	
	/**
	 * @param entity
	 * @return
	 */
	public void getData(EnumDataSync enumDataSync) throws SynchronizationException;
}
