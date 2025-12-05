package com.millicom.rm.ejb.manager.business;

import java.io.Serializable;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.xml.namespace.QName;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.util.SerializationUtil;
import com.millicom.rm.api.util.WebServiceUtil;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerRemote;
import com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote;
import com.millicom.rm.sync.client.click.getobjects.GetObjectsRequest;
import com.millicom.rm.sync.client.click.getobjects.GetObjectsRequest.GetObjects;
import com.millicom.rm.sync.client.click.getobjects.GetObjectsRequest.GetObjects.Indexes;
import com.millicom.rm.sync.client.click.getobjects.GetObjectsRequest.GetObjects.Indexes.Index;
import com.millicom.rm.sync.client.click.getobjects.GetObjectsRequest.GetObjects.Indexes.Index.HighBound;
import com.millicom.rm.sync.client.click.getobjects.GetObjectsRequest.GetObjects.Indexes.Index.HighBound.Property;
import com.millicom.rm.sync.client.click.getobjects.GetObjectsRequest.GetObjects.Indexes.Index.LowBound;
import com.millicom.rm.sync.client.click.getobjects.GetObjectsRequest.GetObjects.Indexes.RequestedProperties;
import com.millicom.rm.sync.client.click.getobjects.GetObjectsResponse;
import com.millicom.rm.sync.client.click.getobjects.GetObjectsSOAPQSService;
import com.millicom.rm.sync.client.clicklicense.ObjectFactory;
import com.millicom.rm.sync.client.clicklicense.QueryClicLicenses;
import com.millicom.rm.sync.client.clicklicense.QueryClicLicensesManagerSOAPQSService;
import com.millicom.rm.sync.client.clicklicense.QueryLicensesRequest;
import com.millicom.rm.sync.client.clicklicense.QueryLicensesResponse;
import com.sun.xml.ws.developer.WSBindingProvider;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerEngineerBean")
public class ManagerEngineerBean extends ManagerPersistence<Engineer> implements IManagerEngineerRemote {
    /**
     * The serialVersionUID attribute
     */
    private static final long serialVersionUID = 1L;

    /**
     * The logger.
     */
    private static RMLogger logger = RMLoggerFactory.getLogger(ManagerEngineerBean.class);

    /**
     * The em attribute
     */
    @PersistenceContext(unitName = "RESOURCES_MANAGER")
    private EntityManager em;

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
     */
    @Override
    protected EntityManager getEntityManager() {
	return em;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.business.managers.IManagerEngineerRemote#
     * existEngineerItem(com.millicom.rm.entity.business.Engineer, java.lang.String,
     * java.lang.Object)
     */
    @Override
    public Boolean existEngineerItem(Engineer engineer, String item, Serializable itemValue)
	    throws BasePersistenceException {

	StringBuilder query = new StringBuilder();

	query.append("SELECT engineer ");
	query.append("FROM Engineer engineer ");
	query.append("WHERE engineer.");
	query.append(item);
	query.append("= :ENGINEER_ITEM ");
	query.append("AND engineer.status = :STATUS ");

	if (engineer.getId() != null) {
	    query.append("AND engineer.id <> :ENGINEER_ID ");
	}

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("ENGINEER_ITEM", itemValue);
	params.put("STATUS", EnumStatus.ACTIVE);

	if (engineer.getId() != null) {
	    params.put("ENGINEER_ID", engineer.getId());
	}

	try {
	    return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the engineer existEngineerItem(" + engineer + ")", ex);
	    throw ex;
	}
    }

    /*
     * ´ (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.business.managers.IManagerEngineerRemote#
     * getEngineerListByPosition()
     */
    @Override
    public List<Engineer> getEngineerListByPosition(Long position) throws BasePersistenceException {

	StringBuilder query = new StringBuilder();

	query.append("SELECT engineer ");
	query.append("FROM Engineer engineer ");
	query.append("WHERE engineer.engineerPosition.id ");
	query.append("= :ENGINEER_POSITION ");
	query.append("AND engineer.status = :STATUS ");
	query.append("ORDER BY engineer.name");

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("ENGINEER_POSITION", position);
	params.put("STATUS", EnumStatus.ACTIVE);

	try {

	    return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);

	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the engineers getEngineerListByPosition()", ex);
	    throw ex;
	}
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.business.managers.IManagerEngineerRemote#
     * getSupervisor(java.lang.Long)
     */
    @Override
    public Engineer getSupervisor(Long engineerId) throws BasePersistenceException {
	StringBuilder query = new StringBuilder();

	query.append("SELECT engineer.supervisor ");
	query.append("FROM Engineer engineer ");
	query.append("WHERE engineer.id ");
	query.append("= :ENGINEER_ID ");
	query.append("AND engineer.status = :STATUS ");

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("ENGINEER_ID", engineerId);
	params.put("STATUS", EnumStatus.ACTIVE);

	try {
	    Engineer engineer = findById(engineerId);

	    engineer.getSupervisor();

	    return engineer;

	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the supervisor engineer getSupervisor()", ex);
	    throw ex;
	}
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.business.managers.IManagerEngineerRemote#
     * getAuxiliary(java.lang.Long)
     */
    @Override
    public Engineer getAuxiliary(Long engineerId) throws BasePersistenceException {
	StringBuilder query = new StringBuilder();

	query.append("SELECT engineer.auxiliarEngineer ");
	query.append("FROM Engineer engineer ");
	query.append("WHERE engineer.id ");
	query.append("= :ENGINEER_ID ");
	query.append("AND engineer.status = :STATUS ");

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("ENGINEER_ID", engineerId);
	params.put("STATUS", EnumStatus.ACTIVE);

	try {
	    Engineer engineer = getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);

	    return engineer != null ? engineer : new Engineer();

	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the auxiliary engineer getAuxiliary()", ex);
	    throw ex;
	}
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.millicom.rm.ejb.manager.ManagerPersistence#update(com.millicom.rm.api.
     * entity.EntityBase)
     */
    @Override
    public Engineer update(Engineer entity) throws BasePersistenceException {
	List<District> districts = new ArrayList<District>();
	List<Skill> skills = new ArrayList<Skill>();
	Long latitude = entity.getLatitudeLong();
	Long longitude = entity.getLongitudeLong();
	districts.addAll(entity.getDistricts());
	skills.addAll(entity.getSkills());
	entity.setLongitude(longitude.doubleValue());
	entity.setLatitude(latitude.doubleValue());
	entity = super.update(entity);
	entity.setDistricts(districts);
	entity.setSkills(skills);
	entity.setLongitudeLong(longitude);
	entity.setLatitudeLong(latitude);

	return entity;
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.millicom.rm.ejb.manager.ManagerPersistence#persist(com.millicom.rm.api.
     * entity.EntityBase)
     */
    @Override
    public Engineer persist(Engineer entity) throws BasePersistenceException {
	Long latitude = entity.getLatitudeLong();
	Long longitude = entity.getLongitudeLong();
	entity = super.persist(entity);
	entity.setLongitudeLong(longitude);
	entity.setLatitudeLong(latitude);
	return entity;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.manager.business.IManagerEngineerRemote#
     * getEngineersByProvider(com.millicom.rm.entity.business.Provider)
     */
    @Override
    public List<Engineer> getEngineersByProvider(Provider provider) throws BasePersistenceException {
	StringBuilder query = new StringBuilder();

	query.append("SELECT engineer ");
	query.append("FROM Engineer engineer ");
	query.append("WHERE engineer.provider.id ");
	query.append("= :PROVIDER_ID ");
	query.append("AND engineer.status = :STATUS ");

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("PROVIDER_ID", provider.getId());
	params.put("STATUS", EnumStatus.ACTIVE);

	try {
	    return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the engineersby its provider", ex);
	    throw ex;
	}
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.manager.business.IManagerEngineerRemote#
     * getEngineerByName(java.lang.String)
     */
    @Override
    public Engineer getEngineerByName(String engineerName) throws BasePersistenceException {
	StringBuilder query = new StringBuilder();

	query.append("SELECT engineer ");
	query.append("FROM Engineer engineer ");
	query.append("WHERE engineer.name ");
	query.append("= :ENGINEER_NAME ");
	query.append("AND engineer.status = :STATUS ");

	HashMap<String, Object> params = new HashMap<String, Object>();
	params.put("ENGINEER_NAME", engineerName);
	params.put("STATUS", EnumStatus.ACTIVE);

	try {
	    return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
	} catch (BasePersistenceException ex) {
	    logger.error("Error getting the engineers by its name", ex);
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
    public DataQueryPage<Engineer> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
	    List<DataSortField> sortFields, Integer firstResult, Integer pageSize, Boolean fullRecords) {
	sortFields = new ArrayList<DataSortField>();
	DataSortField dsf = new DataSortField();
	dsf.setName("name");
	dsf.setSortAsc(Boolean.TRUE);
	sortFields.add(dsf);
	DataQueryPage<Engineer> registers = super.loadDataPage(queryParams, restrictions, sortFields, firstResult,
		pageSize, fullRecords);

	return registers;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.manager.business.IManagerEngineerRemote#
     * getClickLicenses()
     */
    @Override
    public int getClickLicenses() throws Exception {
	IManagerSystemParameterRemote systemParameterBean = HandlerLookupEjb.getSystemParameterManager();

	URL url = new URL(HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameterStringValue(EnumSystemParameterName.FS_PROXY_CLICKLICENSE_URL));

	String userName = systemParameterBean.getSystemParameterStringValue(EnumSystemParameterName.FS_PROXY_USER_NAME);

	String password = systemParameterBean.getSystemParameterStringValue(EnumSystemParameterName.FS_PROXY_PASSWORD);

	QueryClicLicensesManagerSOAPQSService services = new QueryClicLicensesManagerSOAPQSService(url,
		new QName("http://www.resourcesmanager.com", "QueryClicLicensesManagerSOAPQSService"));

	QueryClicLicenses port = services.getQueryClicLicensesManagerSOAPQSPort();

	// adds username token authentication information
	WebServiceUtil.setSecurityHeaderWeblogic(((WSBindingProvider) port), userName, password);

	ObjectFactory objectFactory = new ObjectFactory();
	QueryLicensesRequest queryLicensesRequest = objectFactory.createQueryLicensesRequest();
	// gets CODE_AREA register
	SystemParameter systemParameter = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameter(EnumSystemParameterName.CODE_AREA);
	// gets local Area
	Area area = em.find(Area.class, Long.valueOf(systemParameter.getValue()));
	queryLicensesRequest.setOperationName(area.getName());

	// write request to log file
	logger.debug(SerializationUtil.marshallXMLObject(QueryLicensesRequest.class, queryLicensesRequest));
	QueryLicensesResponse queryLicensesResponse = port.queryLicenses(queryLicensesRequest);

	return queryLicensesResponse.getLicensesNumber().intValue();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.manager.business.IManagerEngineerRemote#
     * getUsedClickLicenses()
     */
    @Override
    public int getUsedClickLicenses() {
	Query query = em.createNativeQuery("select count(id) from rm_engineer where active = 1");
	Object result = query.getSingleResult();
	return Integer.valueOf(result.toString());
    }

    @Override
    public boolean existsLoginName(String loginName) {
	try {
	    IManagerSystemParameterRemote systemParameterBean = HandlerLookupEjb.getSystemParameterManager();
	    com.millicom.rm.sync.client.click.getobjects.ObjectFactory objectFactory = new com.millicom.rm.sync.client.click.getobjects.ObjectFactory();

	    String userName = systemParameterBean
		    .getSystemParameterStringValue(EnumSystemParameterName.FS_PROXY_USER_NAME);

	    String password = systemParameterBean
		    .getSystemParameterStringValue(EnumSystemParameterName.FS_PROXY_PASSWORD);

	    String url = systemParameterBean
		    .getSystemParameterStringValue(EnumSystemParameterName.FS_PROXY_GETOBJECTS_URL);

	    GetObjectsSOAPQSService service = new GetObjectsSOAPQSService(new URL(url),
		    GetObjectsSOAPQSService.GETOBJECTSSOAPQSSERVICE_QNAME);

	    com.millicom.rm.sync.client.click.getobjects.GetObjects port = service.getGetObjectsSOAPQSPort();

	    ((WSBindingProvider) port).setOutboundHeaders(RMUtil.getSOAPHeader(userName, password));

	    GetObjectsRequest request = objectFactory.createGetObjectsRequest();
	    GetObjects payload = objectFactory.createGetObjectsRequestGetObjects();
	    payload.setObjectType("Engineer");
	    Indexes indexes = objectFactory.createGetObjectsRequestGetObjectsIndexes();
	    Index index = objectFactory.createGetObjectsRequestGetObjectsIndexesIndex();

	    // low and high bound properties
	    HighBound highBound = objectFactory.createGetObjectsRequestGetObjectsIndexesIndexHighBound();
	    Property highBoundProperty = objectFactory.createGetObjectsRequestGetObjectsIndexesIndexHighBoundProperty();
	    highBoundProperty.setName("LoginName");
	    highBoundProperty.setValue(loginName);
	    LowBound lowBound = objectFactory.createGetObjectsRequestGetObjectsIndexesIndexLowBound();
	    com.millicom.rm.sync.client.click.getobjects.GetObjectsRequest.GetObjects.Indexes.Index.LowBound.Property lowBoundProperty = objectFactory
		    .createGetObjectsRequestGetObjectsIndexesIndexLowBoundProperty();
	    lowBoundProperty.setName("LoginName");
	    lowBoundProperty.setValue(loginName);

	    // adds properties to lowBound and highBound lists
	    lowBound.getProperty().add(lowBoundProperty);
	    highBound.getProperty().add(highBoundProperty);

	    // adds lowBound and highBound lists to index
	    index.setLowBound(lowBound);
	    index.setHighBound(highBound);

	    // adds index to indexes list
	    indexes.getIndex().add(index);

	    // creates requested properties
	    RequestedProperties requestedProperties = objectFactory
		    .createGetObjectsRequestGetObjectsIndexesRequestedProperties();
	    requestedProperties.getItem().addAll(Arrays.asList("LoginName", "Name", "Active"));

	    // sets requested properties
	    indexes.setRequestedProperties(requestedProperties);

	    // adds indexes to payload
	    payload.setIndexes(indexes);

	    // adds payload to request
	    request.setGetObjects(payload);

	    GetObjectsResponse response = port.getObjects(request);

	    if (response == null) {
		return true;
	    }

	} catch (Exception e) {
	    logger.debug(e.getStackTrace());
	}

	return false;
    }
}
