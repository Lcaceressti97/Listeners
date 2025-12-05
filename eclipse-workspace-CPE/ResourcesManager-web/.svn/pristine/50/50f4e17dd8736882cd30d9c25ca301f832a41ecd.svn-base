package com.millicom.rm.web.beans.business.node;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.List;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumFileConfiguration;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Node;
import com.millicom.rm.entity.business.NodeEventCause;
import com.millicom.rm.entity.business.NodeEventHistory;
import com.millicom.rm.entity.business.NodeOperativeState;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.NodeMappedClass;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerNodeEventHistoryRemote;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorForward;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorImport;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;

/**
 * The Class AdminNodeImpl.
 *
 * @author stefanini
 */
public class AdminNodeImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit,
	BehaviorSave, BehaviorForward, BehaviorImport, Serializable {

    /** The serialVersionUID. */
    private static final long serialVersionUID = 1L;

    /** The node. */
    private Node node;

    /** The event history. */
    private NodeEventHistory nodeEventHistory;

    /** The nodeList. */
    private NodeList nodeList;

    /** The nodeListEdit. */
    private List<Node> nodeListEdit;

    /** The listValidations attribute. */
    private List<DetailError> listValidations;

    /** The regionList. */
    private List<Region> regionList;

    /** The districtList. */
    private List<District> districtList;

    /** The operative state list. */
    private List<NodeOperativeState> operativeStateList;

    /** The event cause list. */
    private List<NodeEventCause> eventCauseList;

    /** The event history list. */
    private List<NodeEventHistory> eventHistoryList;

    /** The node selected. */
    private Node nodeSelected;

    /** The area parameter. */
    private SystemParameter areaParameter;

    /** The logger attribute. */
    private static RMLogger logger = RMLoggerFactory.getLogger(AdminNodeImpl.class);

    /** The Constant PAGE_ADMIN_NODE. */
    private static final String PAGE_ADMIN_NODE = "adminNode.xhtml";

    /** The Constant PAGE_NODE_FORM. */
    private static final String PAGE_NODE_FORM = "nodeForm.xhtml";

    /** The area name. */
    private String areaName;

    /** The ID_FIELD_NAME. */
    private static final String ID_FIELD_NAME = "formNodeAction:name";

    /** The ID_FIELD_NAME. */
    private static final String ID_FIELD_REGION = "formNodeAction:region";

    /** The ID_FIELD_NAME. */
    private static final String ID_FIELD_DISTRICT = "formNodeAction:district";

    /** The ID_FIELD_NAME. */
    private static final String ID_FIELD_CITY = "formNodeAction:city";

    /** The ID_FIELD_LONGITUDE. */
    private static final String ID_FIELD_LONGITUDE = "formNodeAction:longitude";

    /** The ID_FIELD_LATITUDE. */
    private static final String ID_FIELD_LATITUDE = "formNodeAction:latitude";

    /** The ID_FIELD_OPERATIVE_STATE. */
    private static final String ID_FIELD_OPERATIVE_STATE = "formNodeAction:opstate";

    /** The ID_FIELD_CAUSE. */
    private static final String ID_FIELD_CAUSE = "formNodeAction:cause";

    /** The ID_FIELD_RESOLUTION_TIME. */
    private static final String ID_FIELD_RESOLUTION_TIME = "formNodeAction:resoltime";

    private Boolean show = Boolean.FALSE;

    private boolean isDown;
    private boolean isDigital;
    private boolean isDangerous;

    /** The listRequiredFields attribute. */
    private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(
	    new DetailValidationRequiredField(ID_FIELD_NAME, "name"),
	    new DetailValidationRequiredField(ID_FIELD_LONGITUDE, "longitude"),
	    new DetailValidationRequiredField(ID_FIELD_LATITUDE, "latitude"),
	    new DetailValidationRequiredField(ID_FIELD_CAUSE, "cause"),
	    new DetailValidationRequiredField(ID_FIELD_DISTRICT, "district"),
	    new DetailValidationRequiredField(ID_FIELD_REGION, "region"),
	    new DetailValidationRequiredField(ID_FIELD_OPERATIVE_STATE, "operativeState"),
	    new DetailValidationRequiredField(ID_FIELD_RESOLUTION_TIME, "resolutionTime"));

    /**
     * The username logged.
     */
    private static final String USERNAME_LOGGED = RMUtil.getInstance().getUser();

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSave#save()
     */
    @Override
    public ResultMessage save() throws BaseException {
	if (listValidations.isEmpty() && node.getId() == null) {
	    node.setIsDown(isDown);
	    node.setIsDigital(isDigital);
	    node.setIsDangerous(isDangerous);
	    node.setStatus(EnumStatus.ACTIVE);
	    if (node.getArea() != null) {
		node.setAreaName(node.getArea().getName());
	    }
	    if (node.getRegion() != null) {
		node.setRegionName(node.getRegion().getName());
	    }
	    if (node.getDistrict() != null) {
		node.setDistrictName(node.getDistrict().getName());
	    }

	    node = HandlerLookupEjb.getNodeManager().persist(node);
	    nodeEventHistory.setEventResponsible(USERNAME_LOGGED);
	    nodeEventHistory.setEventDate(GregorianCalendar.getInstance().getTime());
	    nodeEventHistory.setStatus(EnumStatus.ACTIVE);
	    nodeEventHistory.setNode(node);
	    HandlerLookupEjb.getManagerNodeEventHistoryBean().persist(nodeEventHistory);

	    String name = node.getName();
	    init();
	    Area area = HandlerLookupEjb.getAreaManager().findById(Long.parseLong(areaParameter.getValue()));
	    node.setArea(area);
	    regionList = HandlerLookupEjb.getRegionManager().getRegionByParentArea(area);

	    operativeStateList = HandlerLookupEjb.getManagerOperativeStateBean().getNodeOperativeStateList();
	    eventCauseList = HandlerLookupEjb.getManagerCauseBean().getNodeEventCauseList();

	    return new ResultMessage(KeyMessages.INFO_NODE_SUCCESS_PERSIST, name);
	}
	return null;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
     */
    @Override
    public void validateSave() throws ValidationException {
	listValidations = new ArrayList<DetailError>();
	if (node != null && node.getId() == null) {
	    listValidations
		    .addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(node, listRequiredFields));
	    listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(nodeEventHistory,
		    listRequiredFields));

	    if (!listValidations.isEmpty()) {
		throw new ValidationException(listValidations);
	    }

	    Boolean existNode = Boolean.FALSE;

	    try {
		existNode = HandlerLookupEjb.getNodeManager().exist(node, EnumStatus.ACTIVE);
	    } catch (BasePersistenceException e) {
		logger.error("Error validating action save", e);
		throw new ValidationException("Error validating action save");
	    }

	    if (existNode) {
		DetailError nameDe = new DetailError();
		nameDe.setCustomCodeError(KeyMessages.ERROR_NODE_EXISTS);
		nameDe.setErrorType(EnumErrorType.CUSTOM);
		nameDe.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_NAME));
		listValidations.add(nameDe);

		DetailError regionDe = new DetailError();
		regionDe.setCustomCodeError(KeyMessages.ERROR_NODE_REGION_EXISTS);
		regionDe.setErrorType(EnumErrorType.CUSTOM);
		regionDe.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_REGION));
		listValidations.add(regionDe);

		DetailError districtDe = new DetailError();
		districtDe.setCustomCodeError(KeyMessages.ERROR_NODE_DISTRICT_EXISTS);
		districtDe.setErrorType(EnumErrorType.CUSTOM);
		districtDe.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_DISTRICT));
		listValidations.add(districtDe);

		DetailError cityDe = new DetailError();
		cityDe.setCustomCodeError(KeyMessages.ERROR_NODE_CITY_EXISTS);
		cityDe.setErrorType(EnumErrorType.CUSTOM);
		cityDe.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_CITY));
		listValidations.add(cityDe);

		DetailError opStateDe = new DetailError();
		opStateDe.setCustomCodeError(KeyMessages.ERROR_NODE_CITY_EXISTS);
		opStateDe.setErrorType(EnumErrorType.CUSTOM);
		opStateDe.setIdFieldError(HandlerValidationFormFields.getIdField(nodeEventHistory.getOperativeState(),
			ID_FIELD_OPERATIVE_STATE));
		listValidations.add(opStateDe);

		DetailError causeDe = new DetailError();
		causeDe.setCustomCodeError(KeyMessages.ERROR_NODE_CITY_EXISTS);
		causeDe.setErrorType(EnumErrorType.CUSTOM);
		causeDe.setIdFieldError(
			HandlerValidationFormFields.getIdField(nodeEventHistory.getCause(), ID_FIELD_CAUSE));
		listValidations.add(causeDe);

	    }

	    String ubication = String.valueOf(node.getLatitude());

	    if (ubication.startsWith("-")) {
		if (ubication.length() != 9) {
		    DetailError de = new DetailError();
		    de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
		    de.setErrorType(EnumErrorType.CUSTOM);
		    de.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_LATITUDE));
		    listValidations.add(de);
		}
	    } else if (ubication.length() != 8) {
		DetailError de = new DetailError();
		de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
		de.setErrorType(EnumErrorType.CUSTOM);
		de.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_LATITUDE));
		listValidations.add(de);
	    }

	    ubication = String.valueOf(node.getLongitude());

	    if (ubication.startsWith("-")) {
		if (ubication.length() != 9) {
		    DetailError de = new DetailError();
		    de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
		    de.setErrorType(EnumErrorType.CUSTOM);
		    de.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_LONGITUDE));
		    listValidations.add(de);
		}
	    } else if (ubication.length() != 8) {
		DetailError de = new DetailError();
		de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
		de.setErrorType(EnumErrorType.CUSTOM);
		de.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_LONGITUDE));
		listValidations.add(de);
	    }

	}

	if (!listValidations.isEmpty()) {
	    throw new ValidationException(listValidations);
	}

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
     */
    @Override
    public String preConfirmationSave() {

	StringBuilder messageConfirmation = new StringBuilder();

	if (node != null && node.getId() == null) {
	    String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_NODE, node.getName());
	    messageConfirmation.append("<p>");
	    messageConfirmation.append(message);
	    messageConfirmation.append("</p>");
	}

	return messageConfirmation.toString();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorEdit#edit()
     */
    @Override
    public ResultMessage edit() throws BaseException {

	if (listValidations.isEmpty() && node.getId() != null) {
	    node.setIsDangerous(isDangerous);
	    node.setIsDigital(isDigital);
	    node.setIsDown(isDown);
	    if (node.getArea() != null) {
		node.setAreaName(node.getArea().getName());
	    }
	    if (node.getRegion() != null) {
		node.setRegionName(node.getRegion().getName());
	    }
	    if (node.getDistrict() != null) {
		node.setDistrictName(node.getDistrict().getName());
	    }
	    HandlerLookupEjb.getNodeManager().update(node);
	    if (!(node.getNodeEventHistoryTemp().getOperativeState().equals(nodeEventHistory.getOperativeState()))
		    || !(node.getNodeEventHistoryTemp().getCause().equals(nodeEventHistory.getCause()))
		    || !(node.getNodeEventHistoryTemp().getResolutionTime()
			    .equals(nodeEventHistory.getResolutionTime()))) {
		nodeEventHistory.setEventResponsible(USERNAME_LOGGED);
		nodeEventHistory.setEventDate(GregorianCalendar.getInstance().getTime());
		nodeEventHistory.setStatus(EnumStatus.ACTIVE);
		NodeEventHistory newNEH = (NodeEventHistory) nodeEventHistory.clone();
		newNEH.setId(null);
		HandlerLookupEjb.getManagerNodeEventHistoryBean().persist(newNEH);
	    }
	    String nodeName = node.getName();
	    node.setNodeEventHistoryTemp(null);

	    return new ResultMessage(KeyMessages.INFO_NODE_SUCCESS_UPDATE, new Object[] { nodeName });

	}
	return null;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorEdit#validateEdit()
     */
    @Override
    public void validateEdit() throws ValidationException {
	listValidations = new ArrayList<DetailError>();

	if (node != null && node.getId() != null) {
	    listValidations
		    .addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(node, listRequiredFields));
	    listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(nodeEventHistory,
		    listRequiredFields));

	    if (!listValidations.isEmpty()) {
		throw new ValidationException(listValidations);
	    }

	    Boolean existNode = Boolean.FALSE;

	    try {
		existNode = HandlerLookupEjb.getNodeManager().exist(node, EnumStatus.ACTIVE);
	    } catch (BasePersistenceException e) {
		logger.error("Error validating action edit", e);
		throw new ValidationException("Error validating action edit");
	    }

	    if (existNode) {
		DetailError nameDe = new DetailError();
		nameDe.setCustomCodeError(KeyMessages.ERROR_NODE_EXISTS);
		nameDe.setErrorType(EnumErrorType.CUSTOM);
		nameDe.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_NAME));
		listValidations.add(nameDe);

		DetailError regionDe = new DetailError();
		regionDe.setCustomCodeError(KeyMessages.ERROR_NODE_REGION_EXISTS);
		regionDe.setErrorType(EnumErrorType.CUSTOM);
		regionDe.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_REGION));
		listValidations.add(regionDe);

		DetailError districtDe = new DetailError();
		districtDe.setCustomCodeError(KeyMessages.ERROR_NODE_DISTRICT_EXISTS);
		districtDe.setErrorType(EnumErrorType.CUSTOM);
		districtDe.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_DISTRICT));
		listValidations.add(districtDe);

		DetailError cityDe = new DetailError();
		cityDe.setCustomCodeError(KeyMessages.ERROR_NODE_CITY_EXISTS);
		cityDe.setErrorType(EnumErrorType.CUSTOM);
		cityDe.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_CITY));
		listValidations.add(cityDe);
	    }

	    String ubication = String.valueOf(node.getLatitude());

	    if (ubication.startsWith("-")) {
		if (ubication.length() != 9) {
		    DetailError de = new DetailError();
		    de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
		    de.setErrorType(EnumErrorType.CUSTOM);
		    de.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_LATITUDE));
		    listValidations.add(de);
		}
	    } else if (ubication.length() != 8) {
		DetailError de = new DetailError();
		de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
		de.setErrorType(EnumErrorType.CUSTOM);
		de.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_LATITUDE));
		listValidations.add(de);
	    }

	    ubication = String.valueOf(node.getLongitude());

	    if (ubication.startsWith("-")) {
		if (ubication.length() != 9) {
		    DetailError de = new DetailError();
		    de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
		    de.setErrorType(EnumErrorType.CUSTOM);
		    de.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_LONGITUDE));
		    listValidations.add(de);
		}
	    } else if (ubication.length() != 8) {
		DetailError de = new DetailError();
		de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
		de.setErrorType(EnumErrorType.CUSTOM);
		de.setIdFieldError(HandlerValidationFormFields.getIdField(node, ID_FIELD_LONGITUDE));
		listValidations.add(de);
	    }

	    if (!listValidations.isEmpty()) {
		throw new ValidationException(listValidations);
	    }
	}

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
     */
    @Override
    public String preConfirmationEdit() {
	StringBuilder messageConfirmation = new StringBuilder();

	if (node != null && node.getId() != null) {
	    String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_NODE, node.getName());
	    messageConfirmation.append("<p>");
	    messageConfirmation.append(message);
	    messageConfirmation.append("</p>");
	}

	return messageConfirmation.toString();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorDelete#delete()
     */
    @Override
    public ResultMessage delete() throws BaseException, ValidationException {
	listValidations = new ArrayList<DetailError>();

	List<Node> selectedNodeList = nodeList.getSelectedRows();

	ResultMessage resultMessage = new ResultMessage();

	if (selectedNodeList == null || selectedNodeList.isEmpty()) {
	    return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
	}

	for (Node selected : selectedNodeList) {

	    String nodeName = selected.getName();

	    if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
		resultMessage.addResultMessage(KeyMessages.ERROR_NODE_INACTIVE, nodeName);
	    }

	    try {

		Node inactiveNode = HandlerLookupEjb.getNodeManager().getNode(selected, EnumStatus.INACTIVE);
		if (inactiveNode != null && inactiveNode.getId() != null) {
		    HandlerLookupEjb.getNodeManager().delete(inactiveNode);
		}

		HandlerLookupEjb.getNodeManager().markAsDisabled(selected);
	    } catch (EntityWithRelationshipException e) {
		logger.debug("The node can not be deleted, it has related information ", e);
		resultMessage.addResultMessage(KeyMessages.ERROR_NODE_INFO_ASSOCIATED, nodeName);
	    }

	    resultMessage.addResultMessage(KeyMessages.INFO_NODE_SUCCESS_DELETE, nodeName);
	}

	init();

	return resultMessage;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
     */
    @Override
    public String preConfirmationDelete() {
	StringBuilder messageConfirmation = new StringBuilder();

	List<Node> listSelectedNode = nodeList.getSelectedRows();

	if (listSelectedNode != null && !listSelectedNode.isEmpty()) {

	    for (Node node : listSelectedNode) {
		String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_NODE, node.getName());
		messageConfirmation.append("<p>");
		messageConfirmation.append(message);
		messageConfirmation.append("</p>");
	    }
	}

	return messageConfirmation.toString();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSearch#search()
     */
    @Override
    public Boolean search() throws BaseException, ValidationException {
	node = (Node) nodeList.getObjNewRow().clone();
	node.setStatus(EnumStatus.ACTIVE);
	nodeList = new NodeList();
	nodeList.populateQueryParams(node);
	return !nodeList.isEmptyResultList();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorClear#clear()
     */
    @Override
    public void clear() throws BaseException {
	nodeList.initExclusiveInsertion();
	listValidations = new ArrayList<DetailError>();

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorGlobal#init()
     */
    @Override
    public void init() throws BaseException {
	node = new Node();
	nodeEventHistory = new NodeEventHistory();
	node.setStatus(EnumStatus.ACTIVE);
	nodeList = new NodeList();
	nodeList.populateQueryParams(node);
	listValidations = new ArrayList<DetailError>();
	regionList = new ArrayList<Region>();
	districtList = new ArrayList<District>();
	operativeStateList = new ArrayList<NodeOperativeState>();
	eventCauseList = new ArrayList<NodeEventCause>();
	areaParameter = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameter(EnumSystemParameterName.CODE_AREA);
	Area area = HandlerLookupEjb.getAreaManager().findById(Long.parseLong(areaParameter.getValue()));
	areaName = area.getName();

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
     */
    @Override
    public void cancel() throws BaseException {

    }

    /**
     * Gets the node.
     *
     * @return the node
     */
    public Node getNode() {
	return node;
    }

    /**
     * Sets the node.
     *
     * @param node
     *            the node to set
     */
    public void setNode(Node node) {
	this.node = node;
    }

    /**
     * Gets the node list.
     *
     * @return the nodeList
     */
    public NodeList getNodeList() {
	return nodeList;
    }

    /**
     * Sets the node list.
     *
     * @param nodeList
     *            the nodeList to set
     */
    public void setNodeList(NodeList nodeList) {
	this.nodeList = nodeList;
    }

    /**
     * Gets the node list edit.
     *
     * @return the nodeListEdit
     */
    public List<Node> getNodeListEdit() {
	return nodeListEdit;
    }

    /**
     * Sets the node list edit.
     *
     * @param nodeListEdit
     *            the nodeListEdit to set
     */
    public void setNodeListEdit(List<Node> nodeListEdit) {
	this.nodeListEdit = nodeListEdit;
    }

    /**
     * Gets the list validations.
     *
     * @return the listValidations
     */
    public List<DetailError> getListValidations() {
	return listValidations;
    }

    /**
     * Sets the list validations.
     *
     * @param listValidations
     *            the listValidations to set
     */
    public void setListValidations(List<DetailError> listValidations) {
	this.listValidations = listValidations;
    }

    /**
     * Gets the list required fields.
     *
     * @return the listRequiredFields
     */
    public List<DetailValidationRequiredField> getListRequiredFields() {
	return listRequiredFields;
    }

    /**
     * Sets the list required fields.
     *
     * @param listRequiredFields
     *            the listRequiredFields to set
     */
    public void setListRequiredFields(List<DetailValidationRequiredField> listRequiredFields) {
	this.listRequiredFields = listRequiredFields;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorImport#importFile(java.util.List)
     */
    @SuppressWarnings("unchecked")
    @Override
    public void importFile(List<? extends MappedFileClassBase> loadedData) throws BaseException {

	List<NodeMappedClass> loadedDataNode = (List<NodeMappedClass>) loadedData;

	List<Node> listNode = new ArrayList<Node>();

	for (NodeMappedClass nodeMapped : loadedDataNode) {
	    Node node = new Node();
	    node.setLatitude(nodeMapped.getLatitude());
	    node.setLongitude(nodeMapped.getLongitude());
	    node.setName(nodeMapped.getName());
	    if (nodeMapped.getArea() != null && !StringUtils.EMPTY.equals(nodeMapped.getArea())) {
		node.setAreaName(nodeMapped.getArea());
	    } else {
		node.setAreaName(areaName);
	    }

	    node.setRegionName(nodeMapped.getRegion());
	    node.setDistrictName(nodeMapped.getDistrict());
	    node.setStreet(nodeMapped.getStreet());
	    node.setCity(nodeMapped.getCity());

	    listNode.add(node);
	}

	HandlerLookupEjb.getNodeManager().persist(listNode);
	init();

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorImport#validateImport(java.util.List)
     */
    @Override
    public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorImport#getFileConfiguration()
     */
    @Override
    public String getFileConfiguration() {
	return EnumFileConfiguration.NODE_FILE_CONFIG.getNameFileConfig();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorForward#forwardCreate()
     */
    @Override
    public String forwardCreate() throws BaseException {
	node = new Node();
	Area area = HandlerLookupEjb.getAreaManager().findById(Long.parseLong(areaParameter.getValue()));
	node.setArea(area);
	regionList = HandlerLookupEjb.getRegionManager().getRegionByParentArea(area);

	operativeStateList = HandlerLookupEjb.getManagerOperativeStateBean().getNodeOperativeStateList();
	eventCauseList = HandlerLookupEjb.getManagerCauseBean().getNodeEventCauseList();

	node.setStatus(EnumStatus.ACTIVE);
	return PAGE_NODE_FORM;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorForward#forwardEdit()
     */
    @Override
    public String forwardEdit() throws BaseException {
	node = nodeList.getSelectedRows().get(0);
	if (node.getAreaName() != null) {
	    Area area = HandlerLookupEjb.getAreaManager().getAreaByName(node.getAreaName());
	    Region region = HandlerLookupEjb.getRegionManager().getRegionByName(node.getRegionName());
	    District district = HandlerLookupEjb.getDistrictManager().getDistrictByName(node.getDistrictName());
	    node.setArea(area);
	    node.setRegion(region);
	    node.setDistrict(district);
	    regionList = HandlerLookupEjb.getRegionManager().getRegionByParentArea(area);
	    districtList = HandlerLookupEjb.getDistrictManager().getDistrictByRegion(region);

	    operativeStateList = HandlerLookupEjb.getManagerOperativeStateBean().getNodeOperativeStateList();
	    eventCauseList = HandlerLookupEjb.getManagerCauseBean().getNodeEventCauseList();

	    if (node.getNodeEventHistory() != null && !node.getNodeEventHistory().isEmpty()) {
		nodeEventHistory = node.getNodeEventHistory().get(node.getNodeEventHistory().size() - 1);
		node.setNodeEventHistoryTemp((NodeEventHistory) nodeEventHistory.clone());
	    }
	    isDangerous = node.getIsDangerous();
	    isDigital = node.getIsDigital();
	    isDown = node.getIsDown();
	}

	return PAGE_NODE_FORM;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorForward#forwardBack()
     */
    @Override
    public String forwardBack() throws BaseException {
	node = new Node();
	nodeList.getSelectedRows().addAll(new ArrayList<Node>());
	init();
	return PAGE_ADMIN_NODE;
    }

    /**
     * On region change.
     */
    public void onRegionChange() {
	try {
	    if (node.getArea() != null) {
		regionList = HandlerLookupEjb.getRegionManager().getRegionByParentArea(node.getArea());
	    } else {
		regionList = new ArrayList<Region>();
	    }

	    districtList = new ArrayList<District>();
	    node.setRegion(null);
	    node.setDistrict(null);

	} catch (BasePersistenceException e) {
	    logger.error("Error getting the regions of the area", e);
	}
    }

    /**
     * On district change.
     */
    public void onDistrictChange() {
	try {
	    if (node.getRegion() != null) {
		districtList = HandlerLookupEjb.getDistrictManager().getDistrictByRegion(node.getRegion());
	    } else {
		districtList = new ArrayList<District>();
	    }
	    node.setDistrict(null);
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the districts of the region", e);
	}
    }

    /**
     * Inits the event history list.
     */
    public void initEventHistoryList() {
	IManagerNodeEventHistoryRemote managerHistory = (IManagerNodeEventHistoryRemote) HandlerLookupEjb
		.getManagerInstance("managerEventNodeHistory", IManagerNodeEventHistoryRemote.class);
	try {
	    eventHistoryList = managerHistory.getNodeEventHistoryListById(this.nodeSelected.getId());
	} catch (BasePersistenceException e) {
	    logger.error("Error getting event history list " + e.getMessage(), e);
	}
    }

    /**
     * Gets the region list.
     *
     * @return the regionList
     */
    public List<Region> getRegionList() {
	return regionList;
    }

    /**
     * Sets the region list.
     *
     * @param regionList
     *            the regionList to set
     */
    public void setRegionList(List<Region> regionList) {
	this.regionList = regionList;
    }

    /**
     * Gets the district list.
     *
     * @return the districtList
     */
    public List<District> getDistrictList() {
	return districtList;
    }

    /**
     * Sets the district list.
     *
     * @param districtList
     *            the districtList to set
     */
    public void setDistrictList(List<District> districtList) {
	this.districtList = districtList;
    }

    /**
     * Gets the operative state list.
     *
     * @return the operativeStateList
     */
    public List<NodeOperativeState> getOperativeStateList() {
	return operativeStateList;
    }

    /**
     * Sets the operative state list.
     *
     * @param operativeStateList
     *            the operativeStateList to set
     */
    public void setOperativeStateList(List<NodeOperativeState> operativeStateList) {
	this.operativeStateList = operativeStateList;
    }

    /**
     * Gets the event cause list.
     *
     * @return the eventCauseList
     */
    public List<NodeEventCause> getEventCauseList() {
	return eventCauseList;
    }

    /**
     * Sets the event cause list.
     *
     * @param eventCauseList
     *            the eventCauseList to set
     */
    public void setEventCauseList(List<NodeEventCause> eventCauseList) {
	this.eventCauseList = eventCauseList;
    }

    /**
     * Gets the event history.
     *
     * @return the eventHistory
     */
    public NodeEventHistory getNodeEventHistory() {
	return nodeEventHistory;
    }

    /**
     * Sets the event history.
     *
     * @param eventHistory
     *            the eventHistory to set
     */
    public void setNodeEventHistory(NodeEventHistory eventHistory) {
	this.nodeEventHistory = eventHistory;
    }

    /**
     * Gets the node selected.
     *
     * @return the nodeSelected
     */
    public Node getNodeSelected() {
	return nodeSelected;
    }

    /**
     * Sets the node selected.
     *
     * @param nodeSelected
     *            the nodeSelected to set
     */
    public void setNodeSelected(Node nodeSelected) {
	this.nodeSelected = nodeSelected;
    }

    /**
     * @return the eventHistoryList
     */
    public List<NodeEventHistory> getEventHistoryList() {
	return eventHistoryList;
    }

    /**
     * @return the show
     */
    public Boolean getShow() {
	return show;
    }

    /**
     * @param show
     *            the show to set
     */
    public void setShow(Boolean show) {
	this.show = show;
    }

    /**
     * @return the isDown
     */
    public boolean getIsDown() {
	return isDown;
    }

    /**
     * @param isDown
     *            the isDown to set
     */
    public void setIsDown(boolean isDown) {
	this.isDown = isDown;
    }

    /**
     * @return the isDigital
     */
    public boolean getIsDigital() {
	return isDigital;
    }

    /**
     * @param isDigital
     *            the isDigital to set
     */
    public void setIsDigital(boolean isDigital) {
	this.isDigital = isDigital;
    }

    /**
     * @return the isDangerous
     */
    public boolean getIsDangerous() {
	return isDangerous;
    }

    /**
     * @param isDangerous
     *            the isDangerous to set
     */
    public void setIsDangerous(boolean isDangerous) {
	this.isDangerous = isDangerous;
    }

}
