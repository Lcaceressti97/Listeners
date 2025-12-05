/*
 * 
 */
package com.millicom.rm.web.beans.handler;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumClosingReasonType;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.entity.async.Job;
import com.millicom.rm.entity.async.JobClass;
import com.millicom.rm.entity.audit.ClassConfigAudit;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.Calendar;
import com.millicom.rm.entity.business.ClosingReason;
import com.millicom.rm.entity.business.ClosingReasonType;
import com.millicom.rm.entity.business.ContractType;
import com.millicom.rm.entity.business.Country;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.EngineerHistoryCategory;
import com.millicom.rm.entity.business.EngineerPosition;
import com.millicom.rm.entity.business.EngineerStatus;
import com.millicom.rm.entity.business.EngineerType;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.MCContractType;
import com.millicom.rm.entity.business.Material;
import com.millicom.rm.entity.business.Node;
import com.millicom.rm.entity.business.NodeEventCause;
import com.millicom.rm.entity.business.NodeEventHistory;
import com.millicom.rm.entity.business.NodeOperativeState;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.business.TaskStatus;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.files.MappedFileClass;
import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.entity.security.ActionMenu;
import com.millicom.rm.entity.security.Menu;
import com.millicom.rm.entity.security.ModuleSystem;
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * The Class HandlerEntityValues.
 *
 * @author stefanini
 */
@ManagedBean(name = "handlerEntityValues")
@ViewScoped
public class HandlerEntityValues implements Serializable {

    /** The logger attribute. */
    private static RMLogger logger = RMLoggerFactory.getLogger(HandlerEntityValues.class);

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;

    /**
     * Gets the list.
     *
     * @param obj
     *            the obj
     * @param id
     *            the id
     * @return the list
     */
    public List<? extends EntityBase> getList(Object obj, Long id) {

	if (obj instanceof TaskTypeCategory) {
	    return getTypesCategory();
	}

	else if (obj instanceof MCContractType) {
	    return getMCContractTypes();
	}

	else if (obj instanceof Provider) {
	    return getProviders();
	}

	else if (obj instanceof Skill) {
	    return getSkills();
	}

	else if (obj instanceof TaskType) {
	    return getTaskTypes();
	}

	else if (obj instanceof ClosingReasonType) {
	    return getClosingReasonTypes();
	}

	else if (obj instanceof EngineerStatus) {
	    return getEngineerStatus();
	}

	else if (obj instanceof EngineerPosition) {
	    return getEngineerPosition();
	}

	else if (obj instanceof EngineerType) {
	    return getEngineerType();
	}

	else if (obj instanceof Area) {
	    return getArea();
	}

	else if (obj instanceof District) {
	    return getDistrict();
	}

	else if (obj instanceof Calendar) {
	    return getCalendar();
	}

	else if (obj instanceof Engineer) {
	    return getEngineer();
	}

	else if (obj instanceof Region) {
	    return getRegion();
	}

	else if (obj instanceof ModuleSystem) {
	    return getModule();
	}

	else if (obj instanceof ActionMenu) {
	    return getActionsNotAssigned();
	}

	else if (obj instanceof Role) {
	    return getRole();
	}

	else if (obj instanceof Menu) {
	    return getMenu();
	}

	else if (obj instanceof Country) {
	    return getCountry();
	}

	else if (obj instanceof TaskStatus) {
	    return getTaskStatus();
	}

	else if (obj instanceof ClosingReason) {
	    return getClosingReason();
	}

	else if (obj instanceof JobClass) {
	    return getJobClassNotAssigned();
	}

	else if (obj instanceof Node) {
	    return getNode();
	}

	else if (obj instanceof Job) {
	    return getJob();
	}

	else if (obj instanceof MappedFileClass) {
	    return getMappedFileClass();
	}

	else if (obj instanceof RowConfiguration) {
	    return getRowConfiguration();
	}

	else if (obj instanceof ClassConfigAudit) {
	    return getClassConfigAudit();
	}

	else if (obj instanceof Material) {
	    return getMaterialbyId(id);
	}

	else if (obj instanceof LaborType) {
	    return getLaborTypebyId(id);
	}

	else if (obj instanceof NodeEventHistory) {
	    return getNodeEventHistory();
	}

	else if (obj instanceof NodeEventCause) {
	    return getNodeEventCause();
	}

	else if (obj instanceof NodeOperativeState) {
	    return getNodeOperativeState();
	}

	else if (obj instanceof EngineerHistoryCategory) {
	    return getEngineerHistoryCategory();
	} else if (obj instanceof ContractType) {
	    return getContractType();
	}

	return Collections.emptyList();
    }

    /**
     * Gets the types category.
     *
     * @return the types category
     */
    public List<TaskTypeCategory> getTypesCategory() {

	try {
	    return HandlerLookupEjb.getTaskTypeCategoryManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of types category", e);
	    return new ArrayList<TaskTypeCategory>();
	}
    }

    /**
     * Gets a list of the all MCContractTypes with ACTIVE status.
     *
     * @return the MC contract types
     */
    public List<MCContractType> getMCContractTypes() {

	try {
	    return HandlerLookupEjb.getMCContractTypeManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of MContractTypes", e);
	    return new ArrayList<MCContractType>();
	}
    }

    /**
     * Gets a list of the all Providers with ACTIVE status.
     *
     * @return the providers no warehouse supervisor
     */
    public List<Provider> getProvidersNoWarehouseSupervisor() {

	try {
	    return HandlerLookupEjb.getProviderManager().getProvidersNoWerehouseMaterial();
	} catch (Exception e) {
	    logger.error("Error getting the list of providers", e);
	    return new ArrayList<Provider>();
	}
    }

    /**
     * Gets a list of the all Providers with ACTIVE status.
     *
     * @return the providers
     */
    public List<Provider> getProviders() {

	try {
	    return HandlerLookupEjb.getProviderManager().getOrderedActiveCompleteList("name");
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of providers", e);
	    return new ArrayList<Provider>();
	}
    }

    /**
     * Gets a list of the all Skills with ACTIVE status.
     *
     * @return the skills
     */
    public List<Skill> getSkills() {

	try {
	    return HandlerLookupEjb.getSkillManager().getOrderedActiveCompleteList("name");
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of Skills", e);
	    return new ArrayList<Skill>();
	}
    }

    /**
     * Gets a list of the all TaskType with ACTIVE status.
     *
     * @return the task types
     */
    public List<TaskType> getTaskTypes() {

	try {
	    return HandlerLookupEjb.getTaskTypeManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of TaskType", e);
	    return new ArrayList<TaskType>();
	}
    }

    /**
     * Gets a list of the all ClosingReasonTypes with ACTIVE status.
     *
     * @return the closing reason types
     */
    public List<ClosingReasonType> getClosingReasonTypes() {

	try {
	    return HandlerLookupEjb.getClosingReasonTypeManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of ClosingReasonTypes", e);
	    return new ArrayList<ClosingReasonType>();
	}
    }

    /**
     * Gets a list of the all EngineerStatus with ACTIVE status.
     *
     * @return the engineer status
     */
    public List<EngineerStatus> getEngineerStatus() {

	try {
	    return HandlerLookupEjb.getEngineerStatusManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of engineer status", e);
	    return new ArrayList<EngineerStatus>();
	}
    }

    /**
     * Gets a list of the all EngineerPosition with ACTIVE status.
     *
     * @return the engineer position
     */
    public List<EngineerPosition> getEngineerPosition() {

	try {
	    return HandlerLookupEjb.getEngineerPositionManager().getOrderedActiveCompleteList("name");
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of engineer position", e);
	    return new ArrayList<EngineerPosition>();
	}
    }

    /**
     * Gets a list of the all EngineerType with ACTIVE status.
     *
     * @return the engineer type
     */
    public List<EngineerType> getEngineerType() {

	try {
	    return HandlerLookupEjb.getEngineerTypeManager().getOrderedActiveCompleteList("name");
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of engineer type", e);
	    return new ArrayList<EngineerType>();
	}
    }

    /**
     * Gets a list of the all Area with ACTIVE status.
     *
     * @return the area
     */
    public List<Area> getArea() {

	try {
	    return HandlerLookupEjb.getAreaManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of areas", e);
	    return new ArrayList<Area>();
	}
    }

    /**
     * Gets a list of the all Districts with ACTIVE status.
     *
     * @return the district
     */
    public List<District> getDistrict() {

	try {
	    return HandlerLookupEjb.getDistrictManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of districts", e);
	    return new ArrayList<District>();
	}
    }

    /**
     * Gets a list of the all Calendars with ACTIVE status.
     *
     * @return the calendar
     */
    public List<Calendar> getCalendar() {

	try {
	    return HandlerLookupEjb.getCalendarManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of calendars", e);
	    return new ArrayList<Calendar>();
	}
    }

    /**
     * Gets a list of the all Engineers with ACTIVE status.
     *
     * @return the engineer
     */
    public List<Engineer> getEngineer() {

	try {
	    return HandlerLookupEjb.getEngineerManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of engineers", e);
	    return new ArrayList<Engineer>();
	}
    }

    /**
     * Gets a list of the all Engineers by providers with ACTIVE status.
     *
     * @param providers
     *            the providers
     * @return the engineer
     */
    public List<Engineer> getEngineer(List<Provider> providers) {

	try {
	    // TODO Refactor
	    List<Engineer> result = new ArrayList<Engineer>();
	    Iterator<Provider> i = providers.iterator();
	    Provider provider;

	    while (i.hasNext() && (provider = i.next()) != null)
		result.addAll(HandlerLookupEjb.getEngineerManager().getEngineersByProvider(provider));

	    return result;
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of engineers", e);
	    return new ArrayList<Engineer>();
	}
    }

    /**
     * Gets a list of the all auxiliary engineers .
     *
     * @param position
     *            the position
     * @return the engineer list by position
     */
    public List<Engineer> getEngineerListByPosition(Long position) {

	try {
	    return HandlerLookupEjb.getEngineerManager().getEngineerListByPosition(position);
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of auxiliary engineers", e);
	    return new ArrayList<Engineer>();
	}
    }

    /**
     * Gets a list of the all regions .
     *
     * @return the region
     */
    public List<Region> getRegion() {

	try {
	    return HandlerLookupEjb.getRegionManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of regions", e);
	    return new ArrayList<Region>();
	}
    }

    /**
     * Gets a list of the all Engineers with ACTIVE status.
     *
     * @return the supervisor engineer
     */
    public List<Engineer> getSupervisorEngineer() {

	try {
	    return HandlerLookupEjb.getEngineerManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of engineers", e);
	    return new ArrayList<Engineer>();
	}
    }

    /**
     * Gets all the base calendars.
     *
     * @return the base calendar
     */

    public List<Calendar> getBaseCalendar() {

	try {
	    return HandlerLookupEjb.getCalendarManager().getBaseCalendars();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of base calendars", e);
	    return new ArrayList<Calendar>();
	}
    }

    /**
     * Gets all the base calendars.
     *
     * @return the no base calendar
     */

    public List<Calendar> getNoBaseCalendar() {

	try {
	    return HandlerLookupEjb.getCalendarManager().getNoBaseCalendars();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of base calendars", e);
	    return new ArrayList<Calendar>();
	}
    }

    /**
     * Get the modules with ACTIVE status.
     *
     * @return the module
     */
    public List<ModuleSystem> getModule() {
	try {
	    return HandlerLookupEjb.getModuleManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of modules", e);
	    return new ArrayList<ModuleSystem>();
	}
    }

    /**
     * Get the assigned actions menu.
     *
     * @return the actions not assigned
     */
    public List<ActionMenu> getActionsNotAssigned() {
	try {
	    return HandlerLookupEjb.getActionMenuManager().getActionsNotAssigned();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of actions menu not assigned", e);
	    return new ArrayList<ActionMenu>();
	}
    }

    /**
     * Get the roles with ACTIVE status.
     *
     * @return the role
     */
    public List<Role> getRole() {
	try {
	    return HandlerLookupEjb.getRoleManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of roles", e);
	    return new ArrayList<Role>();
	}
    }

    /**
     * Get the jobs with ACTIVE status.
     *
     * @return the job
     */
    public List<Job> getJob() {
	try {
	    return HandlerLookupEjb.getJobManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of jobs", e);
	    return new ArrayList<Job>();
	}
    }

    /**
     * Get the menus with ACTIVE status.
     *
     * @return the menu
     */
    public List<Menu> getMenu() {
	try {
	    return HandlerLookupEjb.getMenuManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of menus", e);
	    return new ArrayList<Menu>();
	}
    }

    /**
     * Get the cancellation reasons.
     *
     * @return the cancellation reason
     */
    public List<ClosingReason> getCancellationReason() {
	try {
	    return HandlerLookupEjb.getClosingReasonManager()
		    .getClosinReasonByType(EnumClosingReasonType.CANCELLATION_REASON);
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of cancellation reasons", e);
	    return new ArrayList<ClosingReason>();
	}
    }

    /**
     * Get the incomplete reasons .
     *
     * @return the incomplete reason
     */
    public List<ClosingReason> getIncompleteReason() {
	try {
	    return HandlerLookupEjb.getClosingReasonManager()
		    .getClosinReasonByType(EnumClosingReasonType.INCOMPLETE_REASON);
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of incomplete reasons", e);
	    return new ArrayList<ClosingReason>();
	}
    }

    /**
     * Get the rejection reasons .
     *
     * @return the rejection reason
     */
    public List<ClosingReason> getRejectionReason() {
	try {
	    return HandlerLookupEjb.getClosingReasonManager()
		    .getClosinReasonByType(EnumClosingReasonType.REJECTION_REASON);
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of rejection reasons", e);
	    return new ArrayList<ClosingReason>();
	}
    }

    /**
     * Get the rejection reasons .
     *
     * @return the country
     */
    public List<Country> getCountry() {
	try {
	    return HandlerLookupEjb.getCountryManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of countries", e);
	    return new ArrayList<Country>();
	}
    }

    /**
     * Get the task status .
     *
     * @return the task status
     */
    public List<TaskStatus> getTaskStatus() {
	try {
	    return HandlerLookupEjb.getTaskStatusManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of task status", e);
	    return new ArrayList<TaskStatus>();
	}
    }

    /**
     * Get the closing reasons .
     *
     * @return the closing reason
     */
    public List<ClosingReason> getClosingReason() {
	try {
	    return HandlerLookupEjb.getClosingReasonManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of closing reason", e);
	    return new ArrayList<ClosingReason>();
	}
    }

    /**
     * Get the closing reasons type cancellation.
     *
     * @return the closing reason cancellation
     */
    public List<ClosingReason> getClosingReasonCancellation() {
	try {
	    return HandlerLookupEjb.getClosingReasonManager()
		    .getClosinReasonByType(EnumClosingReasonType.CANCELLATION_REASON);
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of closing reason cancelation", e);
	    return new ArrayList<ClosingReason>();
	}
    }

    /**
     * Get the not assigned job class.
     *
     * @return the job class not assigned
     */
    public List<JobClass> getJobClassNotAssigned() {
	try {
	    return HandlerLookupEjb.getJobClassManager().getJobClassNotAssigned();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of implementations of jobs not assigned", e);
	    return new ArrayList<JobClass>();
	}
    }

    /**
     * Get the nodes.
     *
     * @return the node
     */
    public List<Node> getNode() {
	try {
	    return HandlerLookupEjb.getNodeManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of implementations of nodes", e);
	    return new ArrayList<Node>();
	}
    }

    /**
     * Get the mapped file class.
     *
     * @return the mapped file class
     */
    public List<MappedFileClass> getMappedFileClass() {
	try {
	    return HandlerLookupEjb.getMappedFileClassManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of mapped file class", e);
	    return new ArrayList<MappedFileClass>();
	}
    }

    /**
     * Get the row configurations.
     *
     * @return the row configuration
     */
    public List<RowConfiguration> getRowConfiguration() {
	try {
	    return HandlerLookupEjb.getRowConfigurationManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of row configurations", e);
	    return new ArrayList<RowConfiguration>();
	}
    }

    /**
     * Get the classes to audit.
     *
     * @return the class config audit
     */
    public List<ClassConfigAudit> getClassConfigAudit() {
	try {
	    return HandlerLookupEjb.getClassConfigAuditManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of classes to audit", e);
	    return new ArrayList<ClassConfigAudit>();
	}
    }

    /**
     * Gets the material complete list.
     *
     * @return the material complete list
     */
    public List<Material> getMaterialCompleteList() {

	try {
	    return HandlerLookupEjb.getMaterialManager().getOrderedActiveCompleteList("name");
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of active materials", e);
	    return new ArrayList<Material>();
	}
    }

    /**
     * Gets the materialby id.
     *
     * @param id
     *            the id
     * @return the materialby id
     */
    public List<Material> getMaterialbyId(Long id) {

	try {
	    List<Material> result = new ArrayList<Material>();
	    Material object = (Material) HandlerLookupEjb.getMaterialManager().findById(id);
	    result.add(object);
	    return result;
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of active materials", e);
	    return new ArrayList<Material>();
	}
    }

    /**
     * Gets the engineer by provider.
     *
     * @param provider
     *            the provider
     * @return the engineer by provider
     */
    public List<Engineer> getEngineerByProvider(Provider provider) {

	try {
	    List<Engineer> result = new ArrayList<Engineer>();
	    result = (List<Engineer>) HandlerLookupEjb.getEngineerManager().getEngineersByProvider(provider);
	    return result;
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of active engineer by provider", e);
	    return new ArrayList<Engineer>();
	}
    }

    /**
     * Gets the ware house super visor.
     *
     * @return the ware house super visor
     */
    public Provider getWareHouseSuperVisor() {

	try {
	    Provider result = new Provider();
	    result = (Provider) HandlerLookupEjb.getProviderManager().getWarehouseMaterialSupervisor();
	    return result;
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the wareHouse supervisorr", e);
	    return null;
	}
    }

    /**
     * Gets the materialby id.
     *
     * @param id
     *            the id
     * @return the materialby id
     */
    public List<LaborType> getLaborTypebyId(Long id) {

	try {
	    List<LaborType> result = new ArrayList<LaborType>();
	    LaborType object = (LaborType) HandlerLookupEjb.getLaborTypeManager().findById(id);
	    result.add(object);
	    return result;
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of active LaborType", e);
	    return new ArrayList<LaborType>();
	}
    }

    /**
     * Gets the node event history.
     *
     * @return the node event history
     */
    public List<NodeEventHistory> getNodeEventHistory() {
	try {
	    return HandlerLookupEjb.getManagerNodeEventHistoryBean().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of implementations of nodes", e);
	    return new ArrayList<NodeEventHistory>();
	}
    }

    /**
     * Gets the node event cause.
     *
     * @return the node event cause
     */
    public List<NodeEventCause> getNodeEventCause() {
	try {
	    return HandlerLookupEjb.getManagerCauseBean().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of implementations of nodes", e);
	    return new ArrayList<NodeEventCause>();
	}
    }

    /**
     * Gets the node operative state.
     *
     * @return the node operative state
     */
    public List<NodeOperativeState> getNodeOperativeState() {
	try {
	    return HandlerLookupEjb.getManagerOperativeStateBean().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of implementations of nodes", e);
	    return new ArrayList<NodeOperativeState>();
	}
    }

    private List<EngineerHistoryCategory> getEngineerHistoryCategory() {
	try {
	    return HandlerLookupEjb.getEngineerHistoryCategoryManagerBean().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of types category", e);
	    return new ArrayList<EngineerHistoryCategory>();
	}

    }

    private List<ContractType> getContractType() {
	try {
	    return HandlerLookupEjb.getContractTypeManager().getActiveCompleteList();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the list of types category", e);
	    return new ArrayList<ContractType>();
	}
    }
}
