package com.millicom.rm.interfaces.lookup;

import java.util.List;

import com.millicom.rm.api.exceptions.ServiceLocatorException;
import com.millicom.rm.api.exceptions.TechnicalException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.entity.business.EngineerHistory;
import com.millicom.rm.entity.business.EngineerHistoryCategory;
import com.millicom.rm.entity.business.ReturnMaterialDetail;
import com.millicom.rm.interfaces.async.ISchedulerJobRemote;
import com.millicom.rm.interfaces.audit.IReExecuteRemote;
import com.millicom.rm.interfaces.files.IFileUploadRemote;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.manager.async.IManagerAsynchronousReportRemote;
import com.millicom.rm.interfaces.manager.async.IManagerJobBatchRemote;
import com.millicom.rm.interfaces.manager.async.IManagerJobClassRemote;
import com.millicom.rm.interfaces.manager.async.IManagerJobGroupRemote;
import com.millicom.rm.interfaces.manager.async.IManagerJobLogRemote;
import com.millicom.rm.interfaces.manager.async.IManagerJobParameterRemote;
import com.millicom.rm.interfaces.manager.async.IManagerJobRemote;
import com.millicom.rm.interfaces.manager.audit.IManagerClassConfigAuditRemote;
import com.millicom.rm.interfaces.manager.audit.IManagerConfigAuditRemote;
import com.millicom.rm.interfaces.manager.audit.IManagerDetailConfigAuditRemote;
import com.millicom.rm.interfaces.manager.audit.IManagerLogAuditRemote;
import com.millicom.rm.interfaces.manager.audit.IManagerWSAuditMasterRemote;
import com.millicom.rm.interfaces.manager.audit.IManagerWSAuditRemote;
import com.millicom.rm.interfaces.manager.business.IEngineerHistoryCategoryRemote;
import com.millicom.rm.interfaces.manager.business.IEngineerHistoryRemote;
import com.millicom.rm.interfaces.manager.business.IManagerAreaRemote;
import com.millicom.rm.interfaces.manager.business.IManagerAssignmentEngineerRemote;
import com.millicom.rm.interfaces.manager.business.IManagerAssignmentRemote;
import com.millicom.rm.interfaces.manager.business.IManagerCalendarIntervalRemote;
import com.millicom.rm.interfaces.manager.business.IManagerCalendarRemote;
import com.millicom.rm.interfaces.manager.business.IManagerCauseRemote;
import com.millicom.rm.interfaces.manager.business.IManagerClosingReasonRemote;
import com.millicom.rm.interfaces.manager.business.IManagerClosingReasonTypeRemote;
import com.millicom.rm.interfaces.manager.business.IManagerContractTypeRemote;
import com.millicom.rm.interfaces.manager.business.IManagerCountryRemote;
import com.millicom.rm.interfaces.manager.business.IManagerDistrictRemote;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerDistrictRemote;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerPositionRemote;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerRemote;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerSkillRemote;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerStatusRemote;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerTypeRemote;
import com.millicom.rm.interfaces.manager.business.IManagerHistoricAssignmentRemote;
import com.millicom.rm.interfaces.manager.business.IManagerHistoricTaskStatusChangeRemote;
import com.millicom.rm.interfaces.manager.business.IManagerLaborRemote;
import com.millicom.rm.interfaces.manager.business.IManagerLaborTypeProviderRemote;
import com.millicom.rm.interfaces.manager.business.IManagerLaborTypeRemote;
import com.millicom.rm.interfaces.manager.business.IManagerLaborTypeTaskTypeCatRemote;
import com.millicom.rm.interfaces.manager.business.IManagerLocationRemote;
import com.millicom.rm.interfaces.manager.business.IManagerMCContractTypeRemote;
import com.millicom.rm.interfaces.manager.business.IManagerMaterialRemote;
import com.millicom.rm.interfaces.manager.business.IManagerNodeEventHistoryRemote;
import com.millicom.rm.interfaces.manager.business.IManagerNodeRemote;
import com.millicom.rm.interfaces.manager.business.IManagerNonAvailabilityTypeRemote;
import com.millicom.rm.interfaces.manager.business.IManagerOgmErrorRemote;
import com.millicom.rm.interfaces.manager.business.IManagerOperativeStateRemote;
import com.millicom.rm.interfaces.manager.business.IManagerProviderRemote;
import com.millicom.rm.interfaces.manager.business.IManagerRegionRemote;
import com.millicom.rm.interfaces.manager.business.IManagerSequenceGenerator;
import com.millicom.rm.interfaces.manager.business.IManagerShippingContractorMaterialRemote;
import com.millicom.rm.interfaces.manager.business.IManagerShippingProviderRemote;
import com.millicom.rm.interfaces.manager.business.IManagerShippingTechnicianMaterialRemote;
import com.millicom.rm.interfaces.manager.business.IManagerShippingTechnicianRemote;
import com.millicom.rm.interfaces.manager.business.IManagerSkillRemote;
import com.millicom.rm.interfaces.manager.business.IManagerSupervisorProviderRemote;
import com.millicom.rm.interfaces.manager.business.IManagerTaskErrorRemote;
import com.millicom.rm.interfaces.manager.business.IManagerTaskRemote;
import com.millicom.rm.interfaces.manager.business.IManagerTaskStatusRemote;
import com.millicom.rm.interfaces.manager.business.IManagerTaskTypeCategoryRemote;
import com.millicom.rm.interfaces.manager.business.IManagerTaskTypeMaterialRemote;
import com.millicom.rm.interfaces.manager.business.IManagerTaskTypeRemote;
import com.millicom.rm.interfaces.manager.business.IManagerTaskTypeSkillRemote;
import com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote;
import com.millicom.rm.interfaces.manager.business.IReturnMaterialManagerRemote;
import com.millicom.rm.interfaces.manager.business.IVersionManagerPersistenceRemote;
import com.millicom.rm.interfaces.manager.business.IVersionManagerRemote;
import com.millicom.rm.interfaces.manager.files.IManagerFieldConfigurationRemote;
import com.millicom.rm.interfaces.manager.files.IManagerFileConfigurationRemote;
import com.millicom.rm.interfaces.manager.files.IManagerMappedFileClassRemote;
import com.millicom.rm.interfaces.manager.files.IManagerRowConfigurationRemote;
import com.millicom.rm.interfaces.manager.security.IManagerActionMenuRemote;
import com.millicom.rm.interfaces.manager.security.IManagerMenuRemote;
import com.millicom.rm.interfaces.manager.security.IManagerModuleRemote;
import com.millicom.rm.interfaces.manager.security.IManagerPasswordRemote;
import com.millicom.rm.interfaces.manager.security.IManagerPermissionRemote;
import com.millicom.rm.interfaces.manager.security.IManagerRoleMenuRemote;
import com.millicom.rm.interfaces.manager.security.IManagerRoleRemote;
import com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote;
import com.millicom.rm.interfaces.manager.security.IManagerUserRemote;
import com.millicom.rm.interfaces.manager.security.IManagerUserRoleRemote;
import com.millicom.rm.interfaces.manager.sync.IManagerServiceParamSyncRemote;
import com.millicom.rm.interfaces.manager.sync.IManagerServiceSyncRemote;
import com.millicom.rm.interfaces.sync.ISyncAreaRemote;
import com.millicom.rm.interfaces.sync.ISyncCalendarRemote;
import com.millicom.rm.interfaces.sync.ISyncClosingReasonRemote;
import com.millicom.rm.interfaces.sync.ISyncContractTypeRemote;
import com.millicom.rm.interfaces.sync.ISyncDistrictRemote;
import com.millicom.rm.interfaces.sync.ISyncEngineerRemote;
import com.millicom.rm.interfaces.sync.ISyncEngineerTypeRemote;
import com.millicom.rm.interfaces.sync.ISyncLaborTypeRemote;
import com.millicom.rm.interfaces.sync.ISyncNonAvailabilityTypeRemote;
import com.millicom.rm.interfaces.sync.ISyncProcessTaskExRemote;
import com.millicom.rm.interfaces.sync.ISyncRegionRemote;
import com.millicom.rm.interfaces.sync.ISyncSkillRemote;
import com.millicom.rm.interfaces.sync.ISyncTaskStatusRemote;
import com.millicom.rm.interfaces.sync.ISyncTaskTypeCategoryRemote;
import com.millicom.rm.interfaces.sync.ISyncTaskTypeMaterialRemote;
import com.millicom.rm.interfaces.sync.ISyncTaskTypeRemote;

/**
 * HandlerLookupEjb.
 *
 * @author gquinones
 */
public final class HandlerLookupEjb {

	/** Attribute that determine logger. */
	private static RMLogger logger = RMLoggerFactory.getLogger(HandlerLookupEjb.class);

	/** Attribute that determine a Constant of EJB_MANAGER_USER. */
	private final static String EJB_MANAGER_USER = "managerUserBean#com.millicom.rm.interfaces.manager.security.IManagerUserRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_PERMISSION. */
	private final static String EJB_MANAGER_PERMISSION = "managerPermissionBean#com.millicom.rm.interfaces.manager.security.IManagerPermissionRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_TASK_TYPE_CATEGORY. */
	private final static String EJB_MANAGER_TASK_TYPE_CATEGORY = "managerTaskTypeCategoryBean#com.millicom.rm.interfaces.manager.business.IManagerTaskTypeCategoryRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_SKILL. */
	private final static String EJB_MANAGER_SKILL = "managerSkillBean#com.millicom.rm.interfaces.manager.business.IManagerSkillRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_TASK_TYPE. */
	private final static String EJB_MANAGER_TASK_TYPE = "managerTaskTypeBean#com.millicom.rm.interfaces.manager.business.IManagerTaskTypeRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_LABOR_TYPE. */
	private final static String EJB_MANAGER_LABOR_TYPE = "managerLaborTypeBean#com.millicom.rm.interfaces.manager.business.IManagerLaborTypeRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_LABOR_TYPE_PROVIDER. */
	private final static String EJB_MANAGER_LABOR_TYPE_PROVIDER = "managerLaborTypeProviderBean#com.millicom.rm.interfaces.manager.business.IManagerLaborTypeProviderRemote";

	/**
	 * Attribute that determine a Constant of EJB_MANAGER_LABOR_TYPE_TASK_TYPE_CAT.
	 */
	private final static String EJB_MANAGER_LABOR_TYPE_TASK_TYPE_CAT = "managerLaborTypeTaskTypeCatBean#com.millicom.rm.interfaces.manager.business.IManagerLaborTypeTaskTypeCatRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_CLOSING_REASON. */
	private final static String EJB_MANAGER_CLOSING_REASON = "managerClosingReasonBean#com.millicom.rm.interfaces.manager.business.IManagerClosingReasonRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_CLOSING_REASON_TYPE. */
	private final static String EJB_MANAGER_CLOSING_REASON_TYPE = "managerClosingReasonTypeBean#com.millicom.rm.interfaces.manager.business.IManagerClosingReasonTypeRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_PROVIDER. */
	private final static String EJB_MANAGER_PROVIDER = "managerProviderBean#com.millicom.rm.interfaces.manager.business.IManagerProviderRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_ENGINEER. */
	private final static String EJB_MANAGER_ENGINEER = "managerEngineerBean#com.millicom.rm.interfaces.manager.business.IManagerEngineerRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_MC_CONTRACT_TYPE. */
	private final static String EJB_MANAGER_MC_CONTRACT_TYPE = "managerMCContractTypeBean#com.millicom.rm.interfaces.manager.business.IManagerMCContractTypeRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_ENGINEER_STATUS. */
	private final static String EJB_MANAGER_ENGINEER_STATUS = "managerEngineerStatusBean#com.millicom.rm.interfaces.manager.business.IManagerEngineerStatusRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_ENGINEER_POSITION. */
	private final static String EJB_MANAGER_ENGINEER_POSITION = "managerEngineerPositionBean#com.millicom.rm.interfaces.manager.business.IManagerEngineerPositionRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_ENGINEER_TYPE. */
	private final static String EJB_MANAGER_ENGINEER_TYPE = "managerEngineerTypeBean#com.millicom.rm.interfaces.manager.business.IManagerEngineerTypeRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_AREA. */
	private final static String EJB_MANAGER_AREA = "managerAreaBean#com.millicom.rm.interfaces.manager.business.IManagerAreaRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_DISTRICT. */
	private final static String EJB_MANAGER_DISTRICT = "managerDistrictBean#com.millicom.rm.interfaces.manager.business.IManagerDistrictRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_CALENDAR. */
	private final static String EJB_MANAGER_CALENDAR = "managerCalendarBean#com.millicom.rm.interfaces.manager.business.IManagerCalendarRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_ENGINEER_SKILL. */
	private final static String EJB_MANAGER_ENGINEER_SKILL = "managerEngineerSkillBean#com.millicom.rm.interfaces.manager.business.IManagerEngineerSkillRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_ENGINEER_DISTRICT. */
	private final static String EJB_MANAGER_ENGINEER_DISTRICT = "managerEngineerDistrictBean#com.millicom.rm.interfaces.manager.business.IManagerEngineerDistrictRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_REGION. */
	private final static String EJB_MANAGER_REGION = "managerRegionBean#com.millicom.rm.interfaces.manager.business.IManagerRegionRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_SYSTEM_PARAMETER. */
	private final static String EJB_MANAGER_SYSTEM_PARAMETER = "managerSystemParameterBean#com.millicom.rm.interfaces.manager.security.IManagerSystemParameterRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_MENU. */
	private final static String EJB_MANAGER_MENU = "managerMenuBean#com.millicom.rm.interfaces.manager.security.IManagerMenuRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_MODULE. */
	private final static String EJB_MANAGER_MODULE = "managerModuleBean#com.millicom.rm.interfaces.manager.security.IManagerModuleRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_SERVICE_SYNC. */
	private final static String EJB_MANAGER_SERVICE_SYNC = "managerServiceSyncBean#com.millicom.rm.interfaces.manager.sync.IManagerServiceSyncRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_SERVICE_PARAM_SYNC. */
	private final static String EJB_MANAGER_SERVICE_PARAM_SYNC = "managerServiceParamSyncBean#com.millicom.rm.interfaces.manager.sync.IManagerServiceParamSyncRemote";

	/**
	 * Attribute that determine a Constant of EJB_SYNCHRONIZER_TASK_TYPE_CATEGORY.
	 */
	private final static String EJB_SYNCHRONIZER_TASK_TYPE_CATEGORY = "syncTaskTypeCategoryBean#com.millicom.rm.interfaces.sync.ISyncTaskTypeCategoryRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_TASK_TYPE. */
	private final static String EJB_SYNCHRONIZER_TASK_TYPE = "syncTaskTypeBean#com.millicom.rm.interfaces.sync.ISyncTaskTypeRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_CLOSING_REASON. */
	private final static String EJB_SYNCHRONIZER_CLOSING_REASON = "syncClosingReasonBean#com.millicom.rm.interfaces.sync.ISyncClosingReasonRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_SKILL. */
	private final static String EJB_SYNCHRONIZER_SKILL = "syncSkillBean#com.millicom.rm.interfaces.sync.ISyncSkillRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_AREA. */
	private final static String EJB_SYNCHRONIZER_AREA = "syncAreaBean#com.millicom.rm.interfaces.sync.ISyncAreaRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_REGION. */
	private final static String EJB_SYNCHRONIZER_REGION = "syncRegionBean#com.millicom.rm.interfaces.sync.ISyncRegionRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_DISTRICT. */
	private final static String EJB_SYNCHRONIZER_DISTRICT = "syncDistrictBean#com.millicom.rm.interfaces.sync.ISyncDistrictRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_TASK_STATUS. */
	private final static String EJB_SYNCHRONIZER_TASK_STATUS = "syncTaskStatusBean#com.millicom.rm.interfaces.sync.ISyncTaskStatusRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_CONTRACT_TYPE. */
	private final static String EJB_SYNCHRONIZER_CONTRACT_TYPE = "syncContractTypeBean#com.millicom.rm.interfaces.sync.ISyncContractTypeRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_ENGINEER_TYPE. */
	private final static String EJB_SYNCHRONIZER_ENGINEER_TYPE = "syncEngineerTypeBean#com.millicom.rm.interfaces.sync.ISyncEngineerTypeRemote";

	/**
	 * Attribute that determine a Constant of
	 * EJB_SYNCHRONIZER_NON_AVAILABILITY_TYPE.
	 */
	private final static String EJB_SYNCHRONIZER_NON_AVAILABILITY_TYPE = "syncNonAvailabilityTypeBean#com.millicom.rm.interfaces.sync.ISyncNonAvailabilityTypeRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_ENGINEER. */
	private final static String EJB_SYNCHRONIZER_ENGINEER = "syncEngineertBean#com.millicom.rm.interfaces.sync.ISyncEngineerRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_CALENDAR. */
	private final static String EJB_SYNCHRONIZER_CALENDAR = "syncCalendarBean#com.millicom.rm.interfaces.sync.ISyncCalendarRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_LABOR_TYPE. */
	private final static String EJB_SYNCHRONIZER_LABOR_TYPE = "syncLaborTypeBean#com.millicom.rm.interfaces.sync.ISyncLaborTypeRemote";

	/** The EJB_MANAGER_CALENDAR_INTERVAL. */
	private static final String EJB_MANAGER_CALENDAR_INTERVAL = "managerCalendarIntervalBean#com.millicom.rm.interfaces.manager.business.IManagerCalendarIntervalRemote";

	/** The EJB_MANAGER_ACTION_MENU. */
	private final static String EJB_MANAGER_ACTION_MENU = "managerActionMenuBean#com.millicom.rm.interfaces.manager.security.IManagerActionMenuRemote";

	/** The EJB_MANAGER_USER_ROLE. */
	private final static String EJB_MANAGER_USER_ROLE = "managerUserRoleBean#com.millicom.rm.interfaces.manager.security.IManagerUserRoleRemote";

	/** The EJB_MANAGER_ROLE. */
	private final static String EJB_MANAGER_ROLE = "managerRoleBean#com.millicom.rm.interfaces.manager.security.IManagerRoleRemote";

	/** The EJB_MANAGER_ROLE_MENU. */
	private final static String EJB_MANAGER_ROLE_MENU = "managerRoleMenuBean#com.millicom.rm.interfaces.manager.security.IManagerRoleMenuRemote";

	/** The EJB_MANAGER_TASK. */
	private final static String EJB_MANAGER_TASK = "managerTaskBean#com.millicom.rm.interfaces.manager.business.IManagerTaskRemote";

	/** The EJB_MANAGER_COUNTRY. */
	private final static String EJB_MANAGER_COUNTRY = "managerCountryBean#com.millicom.rm.interfaces.manager.business.IManagerCountryRemote";

	/** The EJB_MANAGER_TASK_STATUS. */
	private final static String EJB_MANAGER_TASK_STATUS = "managerTaskStatusBean#com.millicom.rm.interfaces.manager.business.IManagerTaskStatusRemote";

	/** The EJB_MANAGER_JOB_GROUP. */
	private final static String EJB_MANAGER_JOB_GROUP = "managerJobGroupBean#com.millicom.rm.interfaces.manager.async.IManagerJobGroupRemote";

	/** The EJB_MANAGER_JOB. */
	private final static String EJB_MANAGER_JOB = "managerJobBean#com.millicom.rm.interfaces.manager.async.IManagerJobRemote";

	/** The EJB_MANAGER_JOB_BATCH. */
	private final static String EJB_MANAGER_JOB_BATCH = "managerJobBatchBean#com.millicom.rm.interfaces.manager.async.IManagerJobBatchRemote";

	/** The EJB_MANAGER_NODE. */
	private final static String EJB_MANAGER_NODE = "managerNodeBean#com.millicom.rm.interfaces.manager.business.IManagerNodeRemote";

	/** The EJB_SCHEDULER_JOB_BEAN. */
	private final static String EJB_SCHEDULER_JOB = "schedulerJobBean#com.millicom.rm.interfaces.async.ISchedulerJobRemote";

	/** The EJB_MANAGER_JOB_LOG. */
	private final static String EJB_MANAGER_JOB_LOG = "managerJobLogBean#com.millicom.rm.interfaces.manager.async.IManagerJobLogRemote";

	/** The EJB_MANAGER_JOB_LOG. */
	private final static String EJB_MANAGER_JOB_CLASS = "managerJobClassBean#com.millicom.rm.interfaces.manager.async.IManagerJobClassRemote";

	/** The EJB_MANAGER_JOB_PARAMETER. */
	private final static String EJB_MANAGER_JOB_PARAMETER = "managerJobParameterBean#com.millicom.rm.interfaces.manager.async.IManagerJobParameterRemote";

	/** The EJB_MANAGER_LOCATION. */
	private final static String EJB_MANAGER_LOCATION = "managerLocationBean#com.millicom.rm.interfaces.manager.business.IManagerLocationRemote";

	/** The EJB_MANAGER_PASSWORD. */
	private final static String EJB_MANAGER_CONT = "managerPasswordBean#com.millicom.rm.interfaces.manager.security.IManagerPasswordRemote";

	/** The EJB_MANAGER_FIELD_CONFIGURATION. */
	private final static String EJB_MANAGER_FIELD_CONFIGURATION = "managerFieldConfigurationBean#com.millicom.rm.interfaces.manager.files.IManagerFieldConfigurationRemote";

	/** The EJB_MANAGER_FILE_CONFIGURATION. */
	private final static String EJB_MANAGER_FILE_CONFIGURATION = "managerFileConfigurationBean#com.millicom.rm.interfaces.manager.files.IManagerFileConfigurationRemote";

	/** The EJB_MANAGER_ROW_CONFIGURATION. */
	private final static String EJB_MANAGER_ROW_CONFIGURATION = "managerRowConfigurationBean#com.millicom.rm.interfaces.manager.files.IManagerRowConfigurationRemote";

	/** The EJB_MANAGER_MAPPED_FILE_CLASS. */
	private final static String EJB_MANAGER_MAPPED_FILE_CLASS = "managerMappedFileClassBean#com.millicom.rm.interfaces.manager.files.IManagerMappedFileClassRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_TASK_TYPE_SKILL. */
	private final static String EJB_MANAGER_TASK_TYPE_SKILL = "managerTaskTypeSkillBean#com.millicom.rm.interfaces.manager.business.IManagerTaskTypeSkillRemote";

	/** Attribute that determine a Constant of EJB_FILE_UPLOAD. */
	private final static String EJB_FILE_UPLOAD = "fileUploadBean#com.millicom.rm.interfaces.files.IFileUploadRemote";

	/** Attribute that determine a Constant of EJB_RE_EXECUTE_REMOTE. */
	private final static String EJB_RE_EXECUTE_REMOTE = "reExecuteBean#com.millicom.rm.interfaces.audit.IReExecuteRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_WS_AUDIT. */
	private final static String EJB_MANAGER_WS_AUDIT = "managerWSAuditBean#com.millicom.rm.interfaces.manager.audit.IManagerWSAuditRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_WS_AUDIT_MASTER. */
	private final static String EJB_MANAGER_WS_AUDIT_MASTER = "managerWSAuditMasterBean#com.millicom.rm.interfaces.manager.audit.IManagerWSAuditMasterRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_TASK_ERROR. */
	private final static String EJB_MANAGER_TASK_ERROR = "managerTaskErrorBean#com.millicom.rm.interfaces.manager.business.IManagerTaskErrorRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_CLASS_CONFIG_AUDIT. */
	private final static String EJB_MANAGER_CLASS_CONFIG_AUDIT = "managerClassConfigAuditBean#com.millicom.rm.interfaces.manager.audit.IManagerClassConfigAuditRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_CONFIG_AUDIT. */
	private final static String EJB_MANAGER_CONFIG_AUDIT = "managerConfigAuditBean#com.millicom.rm.interfaces.manager.audit.IManagerConfigAuditRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_LOG_AUDIT. */
	private final static String EJB_MANAGER_LOG_AUDIT = "managerLogAuditBean#com.millicom.rm.interfaces.manager.audit.IManagerLogAuditRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_DETAIL_CONFIG_AUDIT. */
	private final static String EJB_MANAGER_DETAIL_CONFIG_AUDIT = "managerDetailConfigAuditBean#com.millicom.rm.interfaces.manager.audit.IManagerDetailConfigAuditRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_OGM_ERROR. */
	private final static String EJB_MANAGER_OGM_ERROR = "managerOgmErrorBean#com.millicom.rm.interfaces.manager.business.IManagerOgmErrorRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_CONTRACT_TYPE. */
	private final static String EJB_MANAGER_CONTRACT_TYPE = "managerContractTypeBean#com.millicom.rm.interfaces.manager.business.IManagerContractTypeRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_NON_AVAILABILITY_TYPE. */
	private final static String EJB_MANAGER_NON_AVAILABILITY_TYPE = "managerNonAvailabilityTypeBean#com.millicom.rm.interfaces.manager.business.IManagerNonAvailabilityTypeRemote";

	/**
	 * Attribute that determine a Constant of
	 * EJB_MANAGER_HISTORIC_TASK_STATUS_CHANGE.
	 */
	private final static String EJB_MANAGER_HISTORIC_TASK_STATUS_CHANGE = "managerHistoricTaskStatusChangeBean#com.millicom.rm.interfaces.manager.business.IManagerHistoricTaskStatusChangeRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_ASSIGNMENT_ENGINEER. */
	private final static String EJB_MANAGER_ASSIGNMENT_ENGINEER = "managerAssignmentEngineerBean#com.millicom.rm.interfaces.manager.business.IManagerAssignmentEngineerRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_ASSIGNMENT. */
	private final static String EJB_MANAGER_ASSIGNMENT = "managerAssignmentBean#com.millicom.rm.interfaces.manager.business.IManagerAssignmentRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_ASSIGMENT. */
	private final static String EJB_MANAGER_ASSIGMENT = "managerHistoricAssignmentBean#com.millicom.rm.interfaces.manager.business.IManagerHistoricAssignmentRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_ASYNC_REPORT. */
	private final static String EJB_MANAGER_ASYNC_REPORT = "managerAsyncReportBean#com.millicom.rm.interfaces.manager.async.IManagerAsynchronousReportRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_MATERIAL. */
	private final static String EJB_MANAGER_MATERIAL = "managerMaterialBean#com.millicom.rm.interfaces.manager.business.IManagerMaterialRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_WAREHOUSE_MATERIAL. */
	private final static String EJB_MANAGER_WAREHOUSE_MATERIAL = "managerWarehouseMaterialBean#com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_TASK_TYPE_MATERIAL. */
	private final static String EJB_MANAGER_TASK_TYPE_MATERIAL = "managerTaskTypeMaterialBean#com.millicom.rm.interfaces.manager.business.IManagerTaskTypeMaterialRemote";

	/**
	 * Attribute that determine a Constant of EJB_SYNCHRONIZER_TASK_TYPE_MATERIAL.
	 */
	private final static String EJB_SYNCHRONIZER_TASK_TYPE_MATERIAL = "syncTaskTypeMaterialBean#com.millicom.rm.interfaces.sync.ISyncTaskTypeMaterialRemote";

	/** Attribute that determine a Constant of EJB_SHIPPING_PROVIDER. */
	private final static String EJB_SHIPPING_PROVIDER = "managerShippingProviderBean#com.millicom.rm.interfaces.manager.business.IManagerShippingProviderRemote";

	/** Attribute that determine a Constant of EJB_SHIPPING_TECHNICIAN. */
	private final static String EJB_SHIPPING_TECHNICIAN = "managerShippingTechnicianBean#com.millicom.rm.interfaces.manager.business.IManagerShippingTechnicianRemote";

	/** Attribute that determine a Constant of EJB_SHIPPING_TECHNICIAN_MATERIAL. */
	private final static String EJB_SHIPPING_TECHNICIAN_MATERIAL = "managerShippingTechnicianMaterialBean#com.millicom.rm.interfaces.manager.business.IManagerShippingTechnicianMaterialRemote";

	/** Attribute that determine a Constant of EJB_SHIPPING_CONTRACTOR_MATERIAL. */
	private final static String EJB_SHIPPING_CONTRACTOR_MATERIAL = "managerShippingContractWarehouseMaterialBean#com.millicom.rm.interfaces.manager.business.IManagerShippingContractorMaterialRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_LABOR. */
	private final static String EJB_MANAGER_LABOR = "managerLaborBean#com.millicom.rm.interfaces.manager.business.IManagerLaborRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_SUPERVISOR_PROVIDER. */
	private final static String EJB_MANAGER_SUPERVISOR_PROVIDER = "managerSupervisorProviderBean#com.millicom.rm.interfaces.manager.business.IManagerSupervisorProviderRemote";

	/** Attribute that determine a Constant of EJB_SYNCHRONIZER_PROCESS_TASK_EX. */
	private final static String EJB_SYNCHRONIZER_PROCESS_TASK_EX = "syncProcessTaskExBean#com.millicom.rm.interfaces.sync.ISyncProcessTaskExRemote";

	/** Attribute that determine a Constant of EJB_SEQUENCE_GENERATOR. */
	private final static String EJB_SEQUENCE_GENERATOR = "managerSequenceGenerator#com.millicom.rm.interfaces.manager.business.IManagerSequenceGenerator";

	/** ManagerVersion's remote interface JNDI **/
	private final static String EJB_VERSION_MANAGER = "versionManager#com.millicom.rm.interfaces.manager.business.IVersionManagerRemote";

	/** ManagerPersistenceVersion's remote interface JNDI **/
	private final static String EJB_VERSION_MANAGER_PERSISTENCE = "versionManager#com.millicom.rm.interfaces.manager.business.IVersionManagerPersistenceRemote";
	
	/** Attribute that determine a Constant of EJB_MANAGER_NODE_EVENT_CAUSE. */
	private final static String EJB_MANAGER_NODE_EVENT_CAUSE = "managerCauseBean#com.millicom.rm.interfaces.manager.business.IManagerCauseRemote";
	
	/** Attribute that determine a Constant of EJB_MANAGER_NODE_OPERATIVE_STATE. */
	private final static String EJB_MANAGER_NODE_OPERATIVE_STATE = "managerNodeOperativeState#com.millicom.rm.interfaces.manager.business.IManagerOperativeStateRemote";

	/** Attribute that determine a Constant of EJB_MANAGER_NODE_EVENT_HISTORY. */
	private final static String EJB_MANAGER_NODE_EVENT_HISTORY = "managerEventNodeHistory#com.millicom.rm.interfaces.manager.business.IManagerNodeEventHistoryRemote";
	
	private final static String EJB_MANAGER_RETURN_MATERIAL = "returnMaterialManager#com.millicom.rm.interfaces.manager.business.IReturnMaterialManagerRemote";
	
	private final static String EJB_MANAGER_RETURN_MATERIAL_DETAIL = "returnMaterialManager#com.millicom.rm.interfaces.manager.business.IReturnMaterialManagerRemote";

	/** ManagerPersistenceReturnMaterialDetail's remote interface JNDI **/
	private final static String EJB_RETURN_MATERIAL_MANAGER_PERSISTENCE = "returnMaterialManager#com.millicom.rm.interfaces.manager.business.IReturnMaterialPersistenceRemote";
	
	/** ManagerEngineerHistory's remote interface JNDI **/
	private final static String EJB_ENGINEER_HISTORY_MANAGER = "ManagerEngineerHistoryBean#com.millicom.rm.interfaces.manager.business.IEngineerHistoryRemote";
	
	/** ManagerPersistenceEngineerHistory's remote interface JNDI **/
	
	/** ManagerPersistenceEngineerHistoryCategory's remote interface JNDI **/
	private final static String EJB_ENGINEER_HISTORY_MANAGER_CATEGORY = "ManagerEngineerHistoryCategoryBean#com.millicom.rm.interfaces.manager.business.IEngineerHistoryCategoryRemote";
	
	/** ManagerPersistenceEngineerHistoryCategory's remote interface JNDI **/
	
	
	/**
	 * Instantiates a new handler lookup ejb.
	 */
	private HandlerLookupEjb() {

	}

	/**
	 * Gets the user manager.
	 *
	 * @return the user manager
	 */
	public static IManagerUserRemote getUserManager() {

		try {
			return (IManagerUserRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_USER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting instance EJB ManagerUserBean", e);
			throw new TechnicalException("Error getting instance EJB ManagerUserBean");
		}
	}

	/**
	 * Gets the permission manager.
	 *
	 * @return the permission manager
	 */
	public static IManagerPermissionRemote getPermissionManager() {
		try {
			return (IManagerPermissionRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_PERMISSION);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting instance EJB ManagerPermissionBean", e);
			throw new TechnicalException("Error getting instance EJB ManagerPermissionBean");
		}
	}

	/**
	 * Gets an instance of the ManagerTaskTypeCategoryBean.
	 *
	 * @return the task type category manager
	 */
	public static IManagerTaskTypeCategoryRemote getTaskTypeCategoryManager() {
		try {
			return (IManagerTaskTypeCategoryRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_TASK_TYPE_CATEGORY);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerTaskTypeCategoryBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerTaskTypeCategoryBean");
		}
	}

	/**
	 * Gets an instance of the ManagerSkillBean.
	 *
	 * @return the skill manager
	 */
	public static IManagerSkillRemote getSkillManager() {
		try {
			return (IManagerSkillRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_SKILL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerSkillBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerSkillBean");
		}
	}

	/**
	 * Gets an instance of the ManagerTaskTypeBean.
	 *
	 * @return the task type manager
	 */
	public static IManagerTaskTypeRemote getTaskTypeManager() {
		try {
			return (IManagerTaskTypeRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_TASK_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerTaskTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerTaskTypeBean");
		}
	}

	/**
	 * Gets an instance of the ManagerTaskTypeBean.
	 *
	 * @return the labor type manager
	 */
	public static IManagerLaborTypeRemote getLaborTypeManager() {
		try {
			return (IManagerLaborTypeRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_LABOR_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerLaborTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerLaborTypeBean");
		}
	}

	/**
	 * Gets an instance of the ManagerLaborTypeProviderBean.
	 *
	 * @return the labor type provider manager
	 */
	public static IManagerLaborTypeProviderRemote getLaborTypeProviderManager() {
		try {
			return (IManagerLaborTypeProviderRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_LABOR_TYPE_PROVIDER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerLaborTypeProviderBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerLaborTypeProviderBean");
		}
	}

	/**
	 * Gets an instance of the ManagerLaborTypeTaskTypeCatBean.
	 *
	 * @return the labor type task type cat manager
	 */
	public static IManagerLaborTypeTaskTypeCatRemote getLaborTypeTaskTypeCatManager() {
		try {
			return (IManagerLaborTypeTaskTypeCatRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_LABOR_TYPE_TASK_TYPE_CAT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerLaborTypeTaskTypeCatBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerLaborTypeTaskTypeCatBean");
		}
	}

	/**
	 * Gets an instance of the ManagerClosingReasonBean.
	 *
	 * @return the closing reason manager
	 */
	public static IManagerClosingReasonRemote getClosingReasonManager() {
		try {
			return (IManagerClosingReasonRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_CLOSING_REASON);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerClosingReasonBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerClosingReasonBean");
		}
	}

	/**
	 * Gets an instance of the ManagerProviderBean.
	 *
	 * @return the provider manager
	 */
	public static IManagerProviderRemote getProviderManager() {
		try {
			return (IManagerProviderRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_PROVIDER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerProviderBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerProviderBean");
		}
	}

	/**
	 * Gets an instance of the ManagerEngineerBean.
	 *
	 * @return the engineer manager
	 */
	public static IManagerEngineerRemote getEngineerManager() {
		try {
			return (IManagerEngineerRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_ENGINEER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerEngineerBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerEngineerBean");
		}
	}

	/**
	 * Gets an instance of the ManagerMCContractTypeBean.
	 *
	 * @return the MC contract type manager
	 */
	public static IManagerMCContractTypeRemote getMCContractTypeManager() {
		try {
			return (IManagerMCContractTypeRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_MC_CONTRACT_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerMCContractTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerMCContractTypeBean");
		}
	}

	/**
	 * Gets an instance of the ManagerClosingReasonTypeBean.
	 *
	 * @return the closing reason type manager
	 */
	public static IManagerClosingReasonTypeRemote getClosingReasonTypeManager() {
		try {
			return (IManagerClosingReasonTypeRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_CLOSING_REASON_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerClosingReasonTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerClosingReasonTypeBean");
		}
	}

	/**
	 * Gets an instance of the ManagerEngineerStatusBean.
	 *
	 * @return the engineer status manager
	 */
	public static IManagerEngineerStatusRemote getEngineerStatusManager() {
		try {
			return (IManagerEngineerStatusRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_ENGINEER_STATUS);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerEngineerStatusBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerEngineerStatusBean");
		}
	}

	/**
	 * Gets an instance of the ManagerEngineerPositionBean.
	 *
	 * @return the engineer position manager
	 */
	public static IManagerEngineerPositionRemote getEngineerPositionManager() {
		try {
			return (IManagerEngineerPositionRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_ENGINEER_POSITION);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerEngineerPositionBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerEngineerPositionBean");
		}
	}

	/**
	 * Gets an instance of the ManagerEngineerTypeBean.
	 *
	 * @return the engineer type manager
	 */
	public static IManagerEngineerTypeRemote getEngineerTypeManager() {
		try {
			return (IManagerEngineerTypeRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_ENGINEER_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerEngineerTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerEngineerTypeBean");
		}
	}

	/**
	 * Gets an instance of the ManagerAreaBean.
	 *
	 * @return the area manager
	 */
	public static IManagerAreaRemote getAreaManager() {
		try {
			return (IManagerAreaRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_AREA);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerAreaBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerAreaBean");
		}
	}

	/**
	 * Gets an instance of the ManagerDistrictBean.
	 *
	 * @return the district manager
	 */
	public static IManagerDistrictRemote getDistrictManager() {
		try {
			return (IManagerDistrictRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_DISTRICT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerDistrictBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerDistrictBean");
		}
	}

	/**
	 * Gets an instance of the ManagerCalendarBean.
	 *
	 * @return the calendar manager
	 */
	public static IManagerCalendarRemote getCalendarManager() {
		try {
			return (IManagerCalendarRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_CALENDAR);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerCalendarBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerCalendarBean");
		}
	}

	/**
	 * Gets an instance of the ManagerEngineerSkillBean.
	 *
	 * @return the engineer skill manager
	 */
	public static IManagerEngineerSkillRemote getEngineerSkillManager() {
		try {
			return (IManagerEngineerSkillRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_ENGINEER_SKILL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerEngineerSkillBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerEngineerSkillBean");
		}
	}

	/**
	 * Gets an instance of the ManagerEngineerDistrictBean.
	 *
	 * @return the engineer district manager
	 */
	public static IManagerEngineerDistrictRemote getEngineerDistrictManager() {
		try {
			return (IManagerEngineerDistrictRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_ENGINEER_DISTRICT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerEngineerDistrictBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerEngineerDistrictBean");
		}
	}

	/**
	 * Gets an instance of the ManagerRegionBean.
	 *
	 * @return the region manager
	 */
	public static IManagerRegionRemote getRegionManager() {
		try {
			return (IManagerRegionRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_REGION);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerRegionBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerRegionBean");
		}
	}

	/**
	 * Gets an instance of the ManagerModuleBean.
	 *
	 * @return the module manager
	 */
	public static IManagerModuleRemote getModuleManager() {
		try {
			return (IManagerModuleRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_MODULE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerModuleBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerModuleBean");
		}
	}

	/**
	 * Gets an instance of the ManagerMenuBean.
	 *
	 * @return the menu manager
	 */
	public static IManagerMenuRemote getMenuManager() {
		try {
			return (IManagerMenuRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_MENU);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerMenuBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerMenuBean");
		}
	}

	/**
	 * Gets an instance of the ManagerSystemParameterBean.
	 *
	 * @return the system parameter manager
	 */
	public static IManagerSystemParameterRemote getSystemParameterManager() {
		try {
			return (IManagerSystemParameterRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_SYSTEM_PARAMETER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerSystemParameterBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerSystemParameterBean");
		}
	}

	/**
	 * Gets an instance of the ISyncTaskTypeCategoryRemote.
	 *
	 * @return the sync task type category
	 */
	public static ISyncTaskTypeCategoryRemote getSyncTaskTypeCategory() {
		try {
			return (ISyncTaskTypeCategoryRemote) ServiceLocator.getInstance()
					.getService(EJB_SYNCHRONIZER_TASK_TYPE_CATEGORY);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncTaskTypeCategoryBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncTaskTypeCategoryBean");
		}
	}

	/**
	 * Gets an instance of the ISyncTaskTypeRemote.
	 *
	 * @return the sync task type
	 */
	public static ISyncTaskTypeRemote getSyncTaskType() {
		try {
			return (ISyncTaskTypeRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_TASK_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncTaskTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncTaskTypeBean");
		}
	}

	/**
	 * Gets an instance of the ISyncClosingReasonRemote.
	 *
	 * @return the sync closing reason
	 */
	public static ISyncClosingReasonRemote getSyncClosingReason() {
		try {
			return (ISyncClosingReasonRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_CLOSING_REASON);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncClosingReasonBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncClosingReasonBean");
		}
	}

	/**
	 * Gets an instance of the ISyncSkillRemote.
	 *
	 * @return the sync skill
	 */
	public static ISyncSkillRemote getSyncSkill() {
		try {
			return (ISyncSkillRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_SKILL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncSkillBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncSkillBean");
		}
	}

	/**
	 * Gets an instance of the ISyncAreaRemote.
	 *
	 * @return the sync area
	 */
	public static ISyncAreaRemote getSyncArea() {
		try {
			return (ISyncAreaRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_AREA);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncAreaBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncAreaBean");
		}
	}

	/**
	 * Gets an instance of the ISyncRegionRemote.
	 *
	 * @return the sync region
	 */
	public static ISyncRegionRemote getSyncRegion() {
		try {
			return (ISyncRegionRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_REGION);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncRegionBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncRegionBean");
		}
	}

	/**
	 * Gets an instance of the ISyncDistrictRemote.
	 *
	 * @return the sync disctrict
	 */
	public static ISyncDistrictRemote getSyncDisctrict() {
		try {
			return (ISyncDistrictRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_DISTRICT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncDistrictBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncDistrictBean");
		}
	}

	/**
	 * Gets an instance of the ISyncTaskStatusRemote.
	 *
	 * @return the sync task status
	 */
	public static ISyncTaskStatusRemote getSyncTaskStatus() {
		try {
			return (ISyncTaskStatusRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_TASK_STATUS);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncTaskStatusBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncTaskStatusBean");
		}
	}

	/**
	 * Gets an instance of the ISyncContractTypeRemote.
	 *
	 * @return the sync contract type
	 */
	public static ISyncContractTypeRemote getSyncContractType() {
		try {
			return (ISyncContractTypeRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_CONTRACT_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncContractTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncContractTypeBean");
		}
	}

	/**
	 * Gets an instance of the ISyncNonAvailabilityTypeRemote.
	 *
	 * @return the sync non availability type
	 */
	public static ISyncNonAvailabilityTypeRemote getSyncNonAvailabilityType() {
		try {
			return (ISyncNonAvailabilityTypeRemote) ServiceLocator.getInstance()
					.getService(EJB_SYNCHRONIZER_NON_AVAILABILITY_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncNonAvailabilityTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncNonAvailabilityTypeBean");
		}
	}

	/**
	 * Gets an instance of the ISyncEngineerRemote.
	 *
	 * @return the sync engineer
	 */
	public static ISyncEngineerRemote getSyncEngineer() {
		try {
			return (ISyncEngineerRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_ENGINEER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncEngineerBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncEngineerBean");
		}
	}

	/**
	 * Gets an instance of the ISyncCalendarRemote.
	 *
	 * @return the sync calendar
	 */
	public static ISyncCalendarRemote getSyncCalendar() {
		try {
			return (ISyncCalendarRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_CALENDAR);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncCalendarBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncCalendarBean");
		}
	}

	/**
	 * Gets an instance of the ISyncLaborTypeRemote.
	 *
	 * @return the sync labor type
	 */
	public static ISyncLaborTypeRemote getSyncLaborType() {
		try {
			return (ISyncLaborTypeRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_LABOR_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncLaborTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncLaborTypeBean");
		}
	}

	/**
	 * Gets an instance of the ManagerServiceParamSyncBean.
	 *
	 * @return the service param sync manager
	 */
	public static IManagerServiceParamSyncRemote getServiceParamSyncManager() {
		try {
			return (IManagerServiceParamSyncRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_SERVICE_PARAM_SYNC);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerServiceParamSyncBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerServiceParamSyncBean");
		}
	}

	/**
	 * Gets an instance of the ManagerServiceSyncBean.
	 *
	 * @return the service sync manager
	 */
	public static IManagerServiceSyncRemote getServiceSyncManager() {
		try {
			return (IManagerServiceSyncRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_SERVICE_SYNC);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerServiceSyncBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerServiceSyncBean");
		}
	}

	/**
	 * Gets an instance of the ManagerCalendarBean.
	 *
	 * @return the calendar interval manager
	 */
	public static IManagerCalendarIntervalRemote getCalendarIntervalManager() {
		try {
			return (IManagerCalendarIntervalRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_CALENDAR_INTERVAL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerCalendarIntervalBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerCalendarIntervalBean");
		}
	}

	/**
	 * Gets an instance of the ManagerRoleBean.
	 *
	 * @return the role manager
	 */
	public static IManagerRoleRemote getRoleManager() {

		try {
			return (IManagerRoleRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_ROLE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting instance EJB ManagerRoleBean", e);
			throw new TechnicalException("Error getting instance EJB ManagerRoleBean");
		}
	}

	/**
	 * Gets an instance of the ManagerActionMenuBean.
	 *
	 * @return the action menu manager
	 */
	public static IManagerActionMenuRemote getActionMenuManager() {

		try {
			return (IManagerActionMenuRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_ACTION_MENU);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting instance EJB ManagerActionMenuBean", e);
			throw new TechnicalException("Error getting instance EJB ManagerActionMenuBean");
		}
	}

	/**
	 * Gets an instance of the ManagerRoleMenuBean.
	 *
	 * @return the role menu manager
	 */
	public static IManagerRoleMenuRemote getRoleMenuManager() {

		try {
			return (IManagerRoleMenuRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_ROLE_MENU);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting instance EJB ManagerRoleMenuBean", e);
			throw new TechnicalException("Error getting instance EJB ManagerRoleMenuBean");
		}
	}

	/**
	 * Gets an instance of the ManagerUserRoleBean.
	 *
	 * @return the user role manager
	 */
	public static IManagerUserRoleRemote getUserRoleManager() {

		try {
			return (IManagerUserRoleRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_USER_ROLE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting instance EJB ManagerUserRoleBean", e);
			throw new TechnicalException("Error getting instance EJB ManagerUserRoleBean");
		}
	}

	/**
	 * Gets an instance of the ManagerTaskBean.
	 *
	 * @return the task manager
	 */
	public static IManagerTaskRemote getTaskManager() {
		try {
			return (IManagerTaskRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_TASK);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerTaskBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerTaskBean");
		}
	}

	/**
	 * Gets an instance of the ManagerCountryBean.
	 *
	 * @return the country manager
	 */
	public static IManagerCountryRemote getCountryManager() {
		try {
			return (IManagerCountryRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_COUNTRY);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerCountryBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerCountryBean");
		}
	}

	/**
	 * Gets an instance of the ManagerTaskStatusBean.
	 *
	 * @return the task status manager
	 */
	public static IManagerTaskStatusRemote getTaskStatusManager() {
		try {
			return (IManagerTaskStatusRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_TASK_STATUS);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerTaskStatusBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerTaskStatusBean");
		}
	}

	/**
	 * Gets an instance of the ManagerJobGroupBean.
	 *
	 * @return the job group manager
	 */
	public static IManagerJobGroupRemote getJobGroupManager() {
		try {
			return (IManagerJobGroupRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_JOB_GROUP);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerJobGroupBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerJobGroupBean");
		}
	}

	/**
	 * Gets an instance of the ManagerJobBean.
	 *
	 * @return the job manager
	 */
	public static IManagerJobRemote getJobManager() {
		try {
			return (IManagerJobRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_JOB);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerJobBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerJobBean");
		}
	}

	/**
	 * Gets an instance of the ManagerJobBatchBean.
	 *
	 * @return the job batch manager
	 */
	public static IManagerJobBatchRemote getJobBatchManager() {
		try {
			return (IManagerJobBatchRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_JOB_BATCH);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerJobBatchBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerJobBatchBean");
		}
	}

	/**
	 * Gets an instance of the ManagerNodeBean.
	 *
	 * @return the node manager
	 */
	public static IManagerNodeRemote getNodeManager() {
		try {
			return (IManagerNodeRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_NODE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerNodeBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerNodeBean");
		}
	}

	/**
	 * Gets an instance of the SchedulerJobBean.
	 *
	 * @return the scheduler job
	 */
	public static ISchedulerJobRemote getSchedulerJob() {
		try {
			return (ISchedulerJobRemote) ServiceLocator.getInstance().getService(EJB_SCHEDULER_JOB);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SchedulerJobBean", e);
			throw new TechnicalException("Error getting an instance of EJB SchedulerJobBean");
		}
	}

	/**
	 * Gets an instance of the ManagerJobLogBean.
	 *
	 * @return the job log manager
	 */
	public static IManagerJobLogRemote getJobLogManager() {
		try {
			return (IManagerJobLogRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_JOB_LOG);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerJobLogBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerJobLogBean");
		}
	}

	/**
	 * Gets an instance of the ManagerJobClassBean.
	 *
	 * @return the job class manager
	 */
	public static IManagerJobClassRemote getJobClassManager() {
		try {
			return (IManagerJobClassRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_JOB_CLASS);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerJobClassBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerJobClassBean");
		}
	}

	/**
	 * Gets an instance of the ManagerJobParameterBean.
	 *
	 * @return the job parameter manager
	 */
	public static IManagerJobParameterRemote getJobParameterManager() {
		try {
			return (IManagerJobParameterRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_JOB_PARAMETER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerJobParameterBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerJobParameterBean");
		}
	}

	/**
	 * Gets an instance of the ManagerLocationBean.
	 *
	 * @return the location manager
	 */
	public static IManagerLocationRemote getLocationManager() {
		try {
			return (IManagerLocationRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_LOCATION);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerLocationBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerLocationBean");
		}
	}

	/**
	 * Gets an instance of the ManagerPasswordBean.
	 *
	 * @return the password manager
	 */
	public static IManagerPasswordRemote getPasswordManager() {
		try {
			return (IManagerPasswordRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_CONT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerPasswordBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerPasswordBean");
		}
	}

	/**
	 * Gets an instance of the ManagerFieldConfigurationBean.
	 *
	 * @return the field configuration manager
	 */
	public static IManagerFieldConfigurationRemote getFieldConfigurationManager() {
		try {
			return (IManagerFieldConfigurationRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_FIELD_CONFIGURATION);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerFieldConfigurationBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerFieldConfigurationBean");
		}
	}

	/**
	 * Gets an instance of the ManagerFileConfigurationBean.
	 *
	 * @return the file configuration manager
	 */
	public static IManagerFileConfigurationRemote getFileConfigurationManager() {
		try {
			return (IManagerFileConfigurationRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_FILE_CONFIGURATION);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerFileConfigurationBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerFileConfigurationBean");
		}
	}

	/**
	 * Gets an instance of the ManagerRowConfigurationBean.
	 *
	 * @return the row configuration manager
	 */
	public static IManagerRowConfigurationRemote getRowConfigurationManager() {
		try {
			return (IManagerRowConfigurationRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_ROW_CONFIGURATION);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerRowConfigurationBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerRowConfigurationBean");
		}
	}

	/**
	 * Gets an instance of the ManagerMappedFileClassBean.
	 *
	 * @return the mapped file class manager
	 */
	public static IManagerMappedFileClassRemote getMappedFileClassManager() {
		try {
			return (IManagerMappedFileClassRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_MAPPED_FILE_CLASS);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerMappedFileClassBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerMappedFileClassBean");
		}
	}

	/**
	 * Gets an instance of the ManagerTaskTypeSkillBean.
	 *
	 * @return the task type skill manager
	 */
	public static IManagerTaskTypeSkillRemote getTaskTypeSkillManager() {
		try {
			return (IManagerTaskTypeSkillRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_TASK_TYPE_SKILL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerTaskTypeSkillBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerTaskTypeSkillBean");
		}
	}

	/**
	 * Gets an instance of the FileUploadBean.
	 *
	 * @return the file upload
	 */
	public static IFileUploadRemote getFileUpload() {
		try {
			return (IFileUploadRemote) ServiceLocator.getInstance().getService(EJB_FILE_UPLOAD);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB FileUploadBean", e);
			throw new TechnicalException("Error getting an instance of EJB FileUploadBean");
		}
	}

	/**
	 * Gets an instance of the ReExecuteBean.
	 *
	 * @return the re execute remote
	 */
	public static IReExecuteRemote getReExecuteRemote() {
		try {
			return (IReExecuteRemote) ServiceLocator.getInstance().getService(EJB_RE_EXECUTE_REMOTE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ReExecuteBean", e);
			throw new TechnicalException("Error getting an instance of EJB ReExecuteBean");
		}
	}

	/**
	 * Gets an instance of the ManagerWSAuditBean.
	 *
	 * @return the WS audit manager
	 */
	public static IManagerWSAuditRemote getWSAuditManager() {
		try {
			return (IManagerWSAuditRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_WS_AUDIT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerWSAuditBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerWSAuditBean");
		}
	}

	/**
	 * Gets an instance of the ManagerWSAuditMasterBean.
	 *
	 * @return the WS audit master manager
	 */
	public static IManagerWSAuditMasterRemote getWSAuditMasterManager() {
		try {
			return (IManagerWSAuditMasterRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_WS_AUDIT_MASTER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerWSAuditMasterBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerWSAuditMasterBean");
		}
	}

	/**
	 * Gets an instance of the ManagerTaskErrorBean.
	 *
	 * @return the task error manager
	 */
	public static IManagerTaskErrorRemote getTaskErrorManager() {
		try {
			return (IManagerTaskErrorRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_TASK_ERROR);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerTaskErrorBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerTaskErrorBean");
		}
	}

	/**
	 * Gets an instance of the ManagerClassConfigAuditBean.
	 *
	 * @return the class config audit manager
	 */
	public static IManagerClassConfigAuditRemote getClassConfigAuditManager() {
		try {
			return (IManagerClassConfigAuditRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_CLASS_CONFIG_AUDIT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerClassConfigAuditBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerClassConfigAuditBean");
		}
	}

	/**
	 * Gets an instance of the ManagerConfigAuditBean.
	 *
	 * @return the config audit manager
	 */
	public static IManagerConfigAuditRemote getConfigAuditManager() {
		try {
			return (IManagerConfigAuditRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_CONFIG_AUDIT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerConfigAuditBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerConfigAuditBean");
		}
	}

	/**
	 * Gets an instance of the ManagerLogAuditBean.
	 *
	 * @return the log audit manager
	 */
	public static IManagerLogAuditRemote getLogAuditManager() {
		try {
			return (IManagerLogAuditRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_LOG_AUDIT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerLogAuditBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerLogAuditBean");
		}
	}

	/**
	 * Gets an instance of the ManagerDetailConfigAuditBean.
	 *
	 * @return the detail config audit manager
	 */
	public static IManagerDetailConfigAuditRemote getDetailConfigAuditManager() {
		try {
			return (IManagerDetailConfigAuditRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_DETAIL_CONFIG_AUDIT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerDetailConfigAuditBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerDetailConfigAuditBean");
		}
	}

	/**
	 * Gets an instance of the ManagerOgmErrorBean.
	 *
	 * @return the ogm error manager
	 */
	public static IManagerOgmErrorRemote getOgmErrorManager() {
		try {
			return (IManagerOgmErrorRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_OGM_ERROR);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerOgmErrorBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerOgmErrorBean");
		}
	}

	/**
	 * Gets an instance of the ManagerContractTypeBean.
	 *
	 * @return the contract type manager
	 */
	public static IManagerContractTypeRemote getContractTypeManager() {
		try {
			return (IManagerContractTypeRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_CONTRACT_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerContractTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerContractTypeBean");
		}
	}

	/**
	 * Gets an instance of the ManagerNonAvailabilityTypeBean.
	 *
	 * @return the non availability type manager
	 */
	public static IManagerNonAvailabilityTypeRemote getNonAvailabilityTypeManager() {
		try {
			return (IManagerNonAvailabilityTypeRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_NON_AVAILABILITY_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerNonAvailabilityTypeBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerNonAvailabilityTypeBean");
		}
	}

	/**
	 * Gets an instance of the ManagerHistoricTaskStatusChangeBean.
	 *
	 * @return the historic task status change manager
	 */
	public static IManagerHistoricTaskStatusChangeRemote getHistoricTaskStatusChangeManager() {
		try {
			return (IManagerHistoricTaskStatusChangeRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_HISTORIC_TASK_STATUS_CHANGE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerHistoricTaskStatusChangeBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerHistoricTaskStatusChangeBean");
		}
	}

	/**
	 * Gets an instance of the ManagerAssignmentEngineerBean.
	 *
	 * @return the assignment engineer manager
	 */
	public static IManagerAssignmentEngineerRemote getAssignmentEngineerManager() {
		try {
			return (IManagerAssignmentEngineerRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_ASSIGNMENT_ENGINEER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerAssignmentEngineerBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerAssignmentEngineerBean");
		}
	}

	/**
	 * Gets an instance of the ManagerAssignmentBean.
	 *
	 * @return the assignment manager
	 */
	public static IManagerAssignmentRemote getAssignmentManager() {
		try {
			return (IManagerAssignmentRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_ASSIGNMENT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerAssignmentBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerAssignmentBean");
		}
	}

	/**
	 * Gets an instance of the ManagerHistoricAssignmentBean.
	 *
	 * @return the historic assignment manager
	 */
	public static IManagerHistoricAssignmentRemote getHistoricAssignmentManager() {
		try {
			return (IManagerHistoricAssignmentRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_ASSIGMENT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB ManagerHistoricAssignmentBean", e);
			throw new TechnicalException("Error getting an instance of EJB ManagerHistoricAssignmentBean");
		}
	}

	/**
	 * Gets the async repot manager.
	 *
	 * @return the async repot manager
	 */
	public static IManagerAsynchronousReportRemote getAsyncRepotManager() {
		try {
			return (IManagerAsynchronousReportRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_ASYNC_REPORT);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB managerAsyncReportBean", e);
			throw new TechnicalException("Error getting an instance of EJB managerAsyncReportBean");
		}
	}

	/**
	 * Gets the async repot manager.
	 *
	 * @return the async repot manager
	 */
	public static IManagerMaterialRemote getMaterialManager() {
		try {
			return (IManagerMaterialRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_MATERIAL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB managerMaterialBean", e);
			throw new TechnicalException("Error getting an instance of EJB managerMaterialBean");
		}
	}

	/**
	 * Gets the warehouse material.
	 *
	 * @return the warehouse material
	 */
	public static IManagerWarehouseMaterialRemote getWarehouseMaterial() {
		try {
			return (IManagerWarehouseMaterialRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_WAREHOUSE_MATERIAL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB managerWarehouseMaterialBean", e);
			throw new TechnicalException("Error getting an instance of EJB managerWarehouseMaterialBean");
		}
	}

	/**
	 * Gets the manager instance.
	 *
	 * @param managedBeanName
	 *            the managed bean name
	 * @param interfaceClassName
	 *            the interface class name
	 * @return the manager instance
	 */
	@SuppressWarnings("rawtypes")
	public static IManagerPersistence getManagerInstance(String managedBeanName, Class interfaceClassName) {

		try {
			String jndi = managedBeanName + "#" + interfaceClassName.getName();
			return (IManagerPersistence) ServiceLocator.getInstance().getService(jndi);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB " + managedBeanName, e);
			throw new TechnicalException("Error getting an instance of EJB " + managedBeanName);
		}
	}

	/**
	 * Gets the task type material.
	 *
	 * @return the task type material
	 */
	public static IManagerTaskTypeMaterialRemote getTaskTypeMaterialManager() {
		try {
			return (IManagerTaskTypeMaterialRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_TASK_TYPE_MATERIAL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB managerTaskTypeMaterialBean", e);
			throw new TechnicalException("Error getting an instance of EJB managerTaskTypeMaterialBean");
		}
	}

	/**
	 * Gets the sync task type material.
	 *
	 * @return the sync task type material
	 */
	public static ISyncTaskTypeMaterialRemote getSyncTaskTypeMaterial() {
		try {
			return (ISyncTaskTypeMaterialRemote) ServiceLocator.getInstance()
					.getService(EJB_SYNCHRONIZER_TASK_TYPE_MATERIAL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncTaskTypeMaterialBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncTaskTypeMaterialBean");
		}
	}

	/**
	 * Gets the shipping provider manager.
	 *
	 * @return the shipping provider manager
	 */
	public static IManagerShippingProviderRemote getShippingProviderManager() {
		try {
			return (IManagerShippingProviderRemote) ServiceLocator.getInstance().getService(EJB_SHIPPING_PROVIDER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB managerShippingProviderBean", e);
			throw new TechnicalException("Error getting an instance of EJB managerShippingProviderBean");
		}
	}

	/**
	 * Gets the shipping technician manager.
	 *
	 * @return the shipping technician manager
	 */
	public static IManagerShippingTechnicianRemote getShippingTechnicianManager() {
		try {
			return (IManagerShippingTechnicianRemote) ServiceLocator.getInstance().getService(EJB_SHIPPING_TECHNICIAN);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB managerShippingTechnicianBean", e);
			throw new TechnicalException("Error getting an instance of EJB managerShippingTechnicianBean");
		}
	}

	/**
	 * Gets the shipping technician material manager.
	 *
	 * @return the shipping technician material manager
	 */
	public static IManagerShippingTechnicianMaterialRemote getShippingTechnicianMaterialManager() {
		try {
			return (IManagerShippingTechnicianMaterialRemote) ServiceLocator.getInstance()
					.getService(EJB_SHIPPING_TECHNICIAN_MATERIAL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB managerShippingTechnicianMaterialBean", e);
			throw new TechnicalException("Error getting an instance of EJB managerShippingTechnicianMaterialBean");
		}
	}

	/**
	 * Gets the shipping contractor material manager.
	 *
	 * @return the shipping contractor material manager
	 */
	public static IManagerShippingContractorMaterialRemote getShippingContractorMaterialManager() {
		try {
			return (IManagerShippingContractorMaterialRemote) ServiceLocator.getInstance()
					.getService(EJB_SHIPPING_CONTRACTOR_MATERIAL);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB managerShippingContractorMaterialBean", e);
			throw new TechnicalException("Error getting an instance of EJB managerShippingContractorMaterialBean");
		}
	}

	/**
	 * Gets the labor manager.
	 *
	 * @return the labor manager
	 */
	public static IManagerLaborRemote getLaborManager() {
		try {
			return (IManagerLaborRemote) ServiceLocator.getInstance().getService(EJB_MANAGER_LABOR);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB managerLaborBean", e);
			throw new TechnicalException("Error getting an instance of EJB managerLaborBean");
		}
	}

	/**
	 * Gets the supervisor provider manager.
	 *
	 * @return the supervisor provider manager
	 */
	public static IManagerSupervisorProviderRemote getSupervisorProviderManager() {
		try {
			return (IManagerSupervisorProviderRemote) ServiceLocator.getInstance()
					.getService(EJB_MANAGER_SUPERVISOR_PROVIDER);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB managerSupervisorProviderBean", e);
			throw new TechnicalException("Error getting an instance of EJB managerLaborBean");
		}
	}

	/**
	 * Gets an instance of the ISyncProcessTaskExRemote.
	 *
	 * @return the sync task type category
	 */
	public static ISyncProcessTaskExRemote getSyncProcessTaskEx() {
		try {
			return (ISyncProcessTaskExRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_PROCESS_TASK_EX);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncProcessTaskExBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncProcessTaskExBean");
		}
	}

	/**
	 * Gets an instance of the ISyncEngineerTypeRemote.
	 *
	 * @return the sync task type category
	 */
	public static ISyncEngineerTypeRemote getSyncEngineerType() {
		try {
			return (ISyncEngineerTypeRemote) ServiceLocator.getInstance().getService(EJB_SYNCHRONIZER_ENGINEER_TYPE);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB SyncEngineerTypeRemoteBean", e);
			throw new TechnicalException("Error getting an instance of EJB SyncEngineerTypeRemoteBean");
		}
	}

	/**
	 * Gets an instance of the ISyncProcessTaskExRemote.
	 *
	 * @return the sync task type category
	 */
	public static IManagerSequenceGenerator getSequenceGenerator() {
		try {
			return (IManagerSequenceGenerator) ServiceLocator.getInstance().getService(EJB_SEQUENCE_GENERATOR);
		} catch (ServiceLocatorException e) {
			logger.error("Error getting an instance of EJB Sequence Generator", e);
			throw new TechnicalException("Error getting an instance of EJB Sequence Generator");
		}
	}

	public static IVersionManagerRemote getVersionManagerBean() {
		try {
			return ServiceLocator.getInstance().getService(EJB_VERSION_MANAGER);
		} catch (ServiceLocatorException e) {
			logger.error("Error locating version manager EJB " + e.getStackTrace());
			throw new TechnicalException("Error locating version manager EJB ");
		}
	}

	public static IVersionManagerPersistenceRemote getVersionManagerPersistenceBean() {
		try {
			return ServiceLocator.getInstance().getService(EJB_VERSION_MANAGER_PERSISTENCE);
		} catch (ServiceLocatorException e) {
			logger.error("Error locating version manager EJB " + e.getStackTrace());
			throw new TechnicalException("Error locating version manager EJB ");
		}
	}
	
	public static IManagerCauseRemote getManagerCauseBean() {
		try {
			return ServiceLocator.getInstance().getService(EJB_MANAGER_NODE_EVENT_CAUSE);
		} catch (ServiceLocatorException e) {
			logger.error("Error locating cause manager EJB " + e.getStackTrace());
			throw new TechnicalException("Error locating cause manager EJB ");
		}
	}
	
	public static IManagerOperativeStateRemote getManagerOperativeStateBean() {
		try {
			return ServiceLocator.getInstance().getService(EJB_MANAGER_NODE_OPERATIVE_STATE);
		} catch (ServiceLocatorException e) {
			logger.error("Error locating operative state manager EJB " + e.getStackTrace());
			throw new TechnicalException("Error locating operative state manager EJB ");
		}
	}
	
	public static IManagerNodeEventHistoryRemote getManagerNodeEventHistoryBean() {
		try {
			return ServiceLocator.getInstance().getService(EJB_MANAGER_NODE_EVENT_HISTORY);
		} catch (ServiceLocatorException e) {
			logger.error("Error locating node event history manager EJB " + e.getStackTrace());
			throw new TechnicalException("Error locating node event history manager EJB ");
		}
	}
	public static IReturnMaterialManagerRemote getReturnMaterialBean() {
		try {
			return ServiceLocator.getInstance().getService(EJB_MANAGER_RETURN_MATERIAL);
		} catch (ServiceLocatorException e) {
			logger.error("Error locating  Return Material manager EJB " + e.getStackTrace());
			throw new TechnicalException("Error locating version manager EJB ");
		}
	}
	public static IReturnMaterialManagerRemote getReturnMaterialDetailBean() {
		try {
			return ServiceLocator.getInstance().getService(EJB_MANAGER_RETURN_MATERIAL_DETAIL);
		} catch (ServiceLocatorException e) {
			logger.error("Error locating  Return Material Detail manager EJB " + e.getStackTrace());
			throw new TechnicalException("Error locating version manager EJB ");
		}
	}
	public static IManagerPersistence<ReturnMaterialDetail> getReturnMaterialManagerPersistenceBean() {
		try {
			return ServiceLocator.getInstance().getService(EJB_RETURN_MATERIAL_MANAGER_PERSISTENCE);
		} catch (ServiceLocatorException e) {
			logger.error("Error locating Return Material Detail manager EJB " + e.getStackTrace());
			throw new TechnicalException("Error locating version manager EJB ");
		}
	}
	public static IEngineerHistoryRemote getEngineerHistoryManageBean() {
		try {
			return ServiceLocator.getInstance().getService(EJB_ENGINEER_HISTORY_MANAGER);
		} catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}
	public static IEngineerHistoryCategoryRemote getEngineerHistoryCategoryManagerBean() {
		try {
			return ServiceLocator.getInstance().getService(EJB_ENGINEER_HISTORY_MANAGER_CATEGORY);
		} catch (ServiceLocatorException e) {
			logger.error("Error locating Return Material Detail manager EJB " + e.getStackTrace());
			throw new TechnicalException("Error locating version manager EJB ");
		}
	}
	
}
