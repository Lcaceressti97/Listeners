package com.millicom.rm.ejb.manager.business;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.millicom.rm.api.dto.NodeRequestDTO;
import com.millicom.rm.api.dto.NodeResponseDTO;
import com.millicom.rm.api.dto.NodeUpdateRequestDTO;
import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ResourcesManagerWSException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Node;
import com.millicom.rm.entity.business.NodeEventCause;
import com.millicom.rm.entity.business.NodeEventHistory;
import com.millicom.rm.entity.business.NodeOperativeState;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.interfaces.manager.business.IManagerNodeRemote;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerNodeBean")
public class ManagerNodeBean extends ManagerPersistence<Node> implements IManagerNodeRemote {

    /**
     * The serialVersionUID attribute
     */
    private static final long serialVersionUID = 1L;

    /**
     * The logger.
     */
    private static RMLogger logger = RMLoggerFactory.getLogger(ManagerNodeBean.class);

    /**
     * The em attribute
     */
    @PersistenceContext(unitName = "RESOURCES_MANAGER")
    private EntityManager em;

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
     */
    @Override
    protected EntityManager getEntityManager() {

	return em;
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.millicom.rm.interfaces.manager.business.IManagerNodeRemote#existName(com.
     * millicom.rm.entity.business.Node)
     */
    @Override
    public Boolean existName(Node node) throws BasePersistenceException {

	StringBuilder query = new StringBuilder();

	query.append("SELECT node ");
	query.append("FROM Node node ");
	query.append("WHERE node.name = :NODE_NAME ");
	query.append("AND node.status = :STATUS ");

	if (node.getId() != null) {
	    query.append("AND node.id <> :NODE_ID ");
	}

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("NODE_NAME", node.getName());
	params.put("STATUS", EnumStatus.ACTIVE);

	if (node.getId() != null) {
	    params.put("NODE_ID", node.getId());
	}

	try {
	    return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the node existName(" + node + ")", ex);
	    throw ex;
	}
    }

    /**
     * @param name
     * @return
     * @throws BasePersistenceException
     */
    @Override
    public Node getNodeByName(String name) throws BasePersistenceException {
	StringBuilder query = new StringBuilder();

	query.append("SELECT node ");
	query.append("FROM Node node ");
	query.append("WHERE node.name = :NAME ");
	query.append("AND node.status = :STATUS ");

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("NAME", name);
	params.put("STATUS", EnumStatus.ACTIVE);
	try {
	    return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the node with name " + name, ex);
	    throw ex;
	}
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.millicom.rm.ejb.manager.ManagerPersistence#getDataPage(java.util.Map,
     * java.util.List, java.util.List, java.lang.Integer, java.lang.Integer)
     */
    @Override
    public DataQueryPage<Node> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
	    List<DataSortField> sortFields, Integer firstResult, Integer pageSize, Boolean fullRecords) {
	sortFields = new ArrayList<DataSortField>();
	DataSortField dsf = new DataSortField();
	dsf.setName("name");
	dsf.setSortAsc(Boolean.TRUE);
	sortFields.add(dsf);
	DataQueryPage<Node> registers = super.loadDataPage(queryParams, restrictions, sortFields, firstResult, pageSize,
		fullRecords);

	return registers;
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.millicom.rm.interfaces.manager.business.IManagerNodeRemote#exist(com.
     * millicom.rm.entity.business.Node)
     */
    @Override
    public Boolean exist(Node node, EnumStatus status) throws BasePersistenceException {
	StringBuilder query = new StringBuilder();

	query.append("SELECT node ");
	query.append("FROM Node node ");
	query.append("WHERE node.name = :NODE_NAME ");
	query.append("AND node.areaName = :AREA ");
	query.append("AND node.regionName = :REGION ");
	query.append("AND node.districtName = :DISTRICT ");
	query.append("AND node.city = :CITY ");

	query.append("AND node.status = :STATUS ");

	if (node.getId() != null) {
	    query.append("AND node.id <> :NODE_ID ");
	}

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("NODE_NAME", node.getName());
	params.put("AREA", node.getArea().getName());
	params.put("REGION", node.getRegion().getName());
	params.put("DISTRICT", node.getDistrict().getName());
	params.put("CITY", node.getCity());

	params.put("STATUS", status);

	if (node.getId() != null) {
	    params.put("NODE_ID", node.getId());
	}

	try {
	    return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the node existName(" + node + ")", ex);
	    throw ex;
	}
    }

    @Override
    public Node getNode(Node node, EnumStatus status) throws BasePersistenceException {
	StringBuilder query = new StringBuilder();

	query.append("SELECT node ");
	query.append("FROM Node node ");
	query.append("WHERE node.name = :NODE_NAME ");
	query.append("AND node.areaName = :AREA ");
	query.append("AND node.regionName = :REGION ");
	query.append("AND node.districtName = :DISTRICT ");
	query.append("AND node.city = :CITY ");

	query.append("AND node.status = :STATUS ");

	if (node.getId() != null) {
	    query.append("AND node.id <> :NODE_ID ");
	}

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("NODE_NAME", node.getName());
	params.put("AREA", node.getAreaName());
	params.put("REGION", node.getRegionName());
	params.put("DISTRICT", node.getDistrictName());
	params.put("CITY", node.getCity());

	params.put("STATUS", status);

	if (node.getId() != null) {
	    params.put("NODE_ID", node.getId());
	}

	try {
	    return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the node getNode(" + node + ")", ex);
	    throw ex;
	}
    }

    @Override
    public List<Node> getNode(String regionName, String districtName, String city) throws BasePersistenceException {
	StringBuilder query = new StringBuilder();

	query.append("SELECT node ");
	query.append("FROM Node node ");
	query.append("WHERE node.areaName = ");
	query.append(" ( SELECT area.name ");
	query.append("   FROM Area area, SystemParameter systemParameter ");
	query.append("   WHERE area.id = systemParameter.value AND systemParameter.name = :AREA_CODE ) ");
	query.append("AND node.regionName = :REGION ");
	query.append("AND node.districtName = :DISTRICT ");
	query.append("AND node.city = :CITY ");
	query.append("AND node.status = :STATUS ");

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("AREA_CODE", "CODE_AREA");
	params.put("REGION", regionName);
	params.put("DISTRICT", districtName);
	params.put("CITY", city);
	params.put("STATUS", EnumStatus.ACTIVE);

	try {
	    return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the node", ex);
	    throw ex;
	}
    }

    @Override
    public List<Node> getNodes(District district, Area area, Region region) throws BasePersistenceException {
	StringBuilder query = new StringBuilder();

	query.append("SELECT node ");
	query.append("FROM Node node ");
	query.append("WHERE node.districtName = :DISTRICT ");
	query.append("AND node.areaName = :AREA ");
	query.append("AND node.regionName = :REGION ");
	query.append("AND node.status = :STATUS ");

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("DISTRICT", district.getName());
	params.put("AREA", area.getName());
	params.put("REGION", region.getName());
	params.put("STATUS", EnumStatus.ACTIVE);

	try {
	    return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the node ", ex);
	    throw ex;
	}
    }

    @Override
    public List<Node> getNodesByRegion(Region region) throws BasePersistenceException {
	StringBuilder query = new StringBuilder();

	query.append("SELECT node ");
	query.append("FROM Node node ");
	query.append("WHERE node.regionName = :region ");

	HashMap<String, Object> params = new HashMap<String, Object>();

	params.put("region", region.getName());

	try {
	    return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the node ", ex);
	    throw ex;
	}
    }

    /**
     * Node's dynamic query
     */
    @SuppressWarnings("unchecked")
    @Override
    public List<NodeResponseDTO> dynamicQuery(NodeRequestDTO data) {
	List<NodeResponseDTO> nodes = new ArrayList<NodeResponseDTO>();

	Query q = em.createNativeQuery(createDynamicQuery(data));
	List<Object[]> result = q.getResultList();

	for (Object[] x : result) {

	    Query nodeEHQ = em.createNativeQuery(
		    "select cause, operative_state, resolution_time, event_date, event_responsible from RM_NODE_EVENT_HISTORY where node_id= "
			    + String.valueOf(x[12]) + " order by id asc");

	    List<Object[]> nodeEventHistory = nodeEHQ.getResultList();

	    NodeResponseDTO temp = new NodeResponseDTO();
	    temp.setStatus((String) x[0]);
	    temp.setLongitude(((BigDecimal) (x[1])).longValue());
	    temp.setLatitude(((BigDecimal) (x[2])).longValue());
	    temp.setName((String) x[3]);
	    temp.setArea((String) x[4]);
	    temp.setRegion((String) x[5]);
	    temp.setDistrict((String) x[6]);
	    temp.setCity((String) x[7]);
	    temp.setStreet((String) x[8]);
	    temp.setIsDangerous(String.valueOf(x[9]).equals("1") ? true : false);
	    temp.setIsDigital(String.valueOf(x[10]).equals("1") ? true : false);
	    temp.setIsDown(String.valueOf(x[11]).equals("1") ? true : false);

	    if (nodeEventHistory != null && !nodeEventHistory.isEmpty()) {
		temp.setCause(((NodeEventCause) em.createQuery("select c from NodeEventCause c where c.id = :causeId")
			.setParameter("causeId", ((BigDecimal) nodeEventHistory.get(0)[0]).longValue())
			.getSingleResult()).getName());
		temp.setOperativeState(((NodeOperativeState) em
			.createQuery("select o from NodeOperativeState o where o.id = :operativeStateId")
			.setParameter("operativeStateId", ((BigDecimal) nodeEventHistory.get(0)[1]).longValue())
			.getSingleResult()).getName());
		temp.setResolutionTime(((BigDecimal) (nodeEventHistory.get(0)[2])).intValue());
		temp.setEventDate((Date) nodeEventHistory.get(0)[3]);
		temp.setEventResponsible((String) nodeEventHistory.get(0)[4]);
	    }

	    nodes.add(temp);
	}
	return nodes;
    }

    /**
     * Method used to create node query dynamically
     * 
     * @param data
     *            filters
     * @return query
     */
    private String createDynamicQuery(NodeRequestDTO data) {

	StringBuilder sb = new StringBuilder(
		"select n.status, n.longitude, n.latitude, n.name, n.area, n.region, n.district, n.city, n.street, "
			+ "n.is_dangerous, n.is_digital, n.is_down, n.id from RM_NODE n where ");

	boolean filters = false;
	// filters with area
	if (data.getArea() != null && !data.getArea().equals("")) {
	    sb.append("n.area = " + "'" + data.getArea() + "'" + " and ");
	    filters = true;
	}

	// filters with city
	if (data.getCity() != null && !data.getCity().equals("")) {
	    sb.append("n.city = " + "'" + data.getCity() + "'" + " and ");
	    filters = true;
	}

	// filters with district
	if (data.getDistrict() != null && !data.getDistrict().equals("")) {
	    sb.append("n.district = " + "'" + data.getDistrict() + "'" + " and ");
	    filters = true;
	}

	// filters with is_dangerous
	if (data.getIsDangerous() != null) {
	    sb.append("n.is_dangerous = " + (data.getIsDangerous().booleanValue() == true ? 1 : 0) + " and ");
	    filters = true;
	}

	// filters with is_digital
	if (data.getIsDigital() != null) {
	    sb.append("n.is_digital = " + (data.getIsDigital().booleanValue() == true ? 1 : 0) + " and ");
	    filters = true;
	}

	// filters with is_down
	if (data.getIsDown() != null) {
	    sb.append("n.is_down = " + (data.getIsDown().booleanValue() == true ? 1 : 0) + " and ");
	    filters = true;
	}

	// filters with latitude
	if (data.getLatitude() != null && data.getLatitude() != 0) {
	    sb.append("n.latitude = " + "'" + data.getLatitude() + "'" + " and ");
	    filters = true;
	}

	// filters with longitude
	if (data.getLongitude() != null && data.getLongitude() != 0) {
	    sb.append("n.longitude = " + "'" + data.getLongitude() + "'" + " and ");
	    filters = true;
	}

	// filters with name
	if (data.getName() != null && !data.getName().equals("")) {
	    sb.append("n.name = " + "'" + data.getName() + "'" + " and ");
	    filters = true;
	}

	// filters with region
	if (data.getRegion() != null && !data.getRegion().equals("")) {
	    sb.append("n.region = " + "'" + data.getRegion() + "'" + " and ");
	    filters = true;
	}

	// filters with status
	if (data.getStatus() != null && !data.getStatus().equals("")) {
	    sb.append("n.status = " + "'" + data.getStatus() + "'" + " and ");
	    filters = true;
	}

	// filters with street
	if (data.getStreet() != null && !data.getStreet().equals("")) {
	    sb.append("n.street = " + "'" + data.getStreet() + "'" + " and ");
	    filters = true;
	}

	if (filters) {
	    // removes "and" at the end
	    sb.delete(sb.length() - 4, sb.length());
	} else {
	    // removes "where " at the end
	    sb.delete(sb.length() - 7, sb.length());
	}

	return sb.toString();
    }

    @SuppressWarnings("unchecked")
    @Override
    public void insertNodeHistory(NodeUpdateRequestDTO data) throws ResourcesManagerWSException {
	// validates if node exists
	List<Node> nodes = em.createQuery("select n from Node n where n.name = :nodeName")
		.setParameter("nodeName", data.getNodeName()).getResultList();
	if (nodes == null || nodes.isEmpty()) {
	    throw new ResourcesManagerWSException("1", "Invalid node");
	}

	// validates cause
	List<NodeEventCause> causes = em.createQuery("select c from NodeEventCause c where c.name = :causeName")
		.setParameter("causeName", data.getCause()).getResultList();
	if (causes == null || causes.isEmpty()) {
	    causes = em.createQuery("select c from NodeEventCause c ").getResultList();
	    throw new ResourcesManagerWSException("3", "Invalid cause. Correct values are: " + formatCauses(causes));
	}

	// validates operative state
	List<NodeOperativeState> operativeStates = em
		.createQuery("select o from NodeOperativeState o where o.name = :operativeStateName")
		.setParameter("operativeStateName", data.getOperativeState()).getResultList();
	if (operativeStates == null || operativeStates.isEmpty()) {
	    operativeStates = em.createQuery("select o from NodeOperativeState o").getResultList();
	    throw new ResourcesManagerWSException("4",
		    "Invalid operative state. Correct values are: " + formatOperativeStates(operativeStates));
	}

	// persists information
	NodeEventHistory nodeEH = new NodeEventHistory();
	nodeEH.setEventDate(new Date());
	nodeEH.setCause(causes.get(0));
	nodeEH.setEventResponsible(data.getEventResponsible());
	nodeEH.setOperativeState(operativeStates.get(0));
	nodeEH.setResolutionTime(Long.valueOf(data.getResolutionTime()));
	nodeEH.setStatus(EnumStatus.ACTIVE);
	nodeEH.setNode(nodes.get(0));
	if (!(nodeEH.getOperativeState().getId().equals(1l))) {
	    nodeEH.getNode().setIsDown(true);
	} else {
	    nodeEH.getNode().setIsDown(false);
	}
	em.merge(nodeEH.getNode());
	em.persist(nodeEH);
    }

    private String formatCauses(List<NodeEventCause> causes) {

	StringBuilder sb = new StringBuilder();
	for (NodeEventCause x : causes) {
	    sb.append(x.getName());
	    sb.append(", ");
	}
	sb.delete(sb.length() - 2, sb.length());

	return sb.toString();

    }

    private String formatOperativeStates(List<NodeOperativeState> operativeStates) {

	StringBuilder sb = new StringBuilder();
	for (NodeOperativeState x : operativeStates) {
	    sb.append(x.getName());
	    sb.append(", ");
	}
	sb.delete(sb.length() - 2, sb.length());

	return sb.toString();

    }
}
