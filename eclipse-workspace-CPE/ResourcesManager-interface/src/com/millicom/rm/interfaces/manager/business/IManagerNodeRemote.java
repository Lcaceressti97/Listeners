package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.dto.NodeRequestDTO;
import com.millicom.rm.api.dto.NodeResponseDTO;
import com.millicom.rm.api.dto.NodeUpdateRequestDTO;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ResourcesManagerWSException;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Node;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerNodeRemote extends IManagerPersistence<Node> {

	/**
	 * Validates if exist the node name
	 * 
	 * @param node
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existName(Node node) throws BasePersistenceException;

	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	public Node getNodeByName(String name) throws BasePersistenceException;

	/**
	 * Validates if exist the node name with the same attributes
	 * 
	 * @param node
	 * @param status
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean exist(Node node, EnumStatus status) throws BasePersistenceException;

	/**
	 * Gets a node according to its attributes
	 * 
	 * @param node
	 * @param status
	 * @return
	 * @throws BasePersistenceException
	 */
	public Node getNode(Node node, EnumStatus status) throws BasePersistenceException;

	public List<Node> getNodes(District district, Area area, Region region) throws BasePersistenceException;

	/**
	 * Gets a node by area, region, district and city
	 * 
	 * @param areaName
	 * @param regionName
	 * @param districtName
	 * @param city
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Node> getNode(String regionName, String districtName, String city) throws BasePersistenceException;

	public List<Node> getNodesByRegion(Region region) throws BasePersistenceException;

	/** Node's dynamic query **/
	public List<NodeResponseDTO> dynamicQuery(NodeRequestDTO data);

	/**
	 * Updates node's history attributes(cause, operativeState, resolutionTime,
	 * eventResponsible)
	 **/
	public void insertNodeHistory(NodeUpdateRequestDTO data) throws ResourcesManagerWSException;
}
