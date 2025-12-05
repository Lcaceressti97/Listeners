--------------------------------------------------------
--  DDL for Index RM_TASK_TYPE_SKILL_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_TYPE_SKILL_PK" ON "RM_TASK_TYPE_SKILL" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ROW_CONFIGURATION_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ROW_CONFIGURATION_UQ" ON "RM_ROW_CONFIGURATION" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SHIPPING_PROVIDER_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SHIPPING_PROVIDER_PK" ON "RM_SHIPPING_PROVIDER" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_SKILL_LIST_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_SKILL_LIST_PK" ON "RM_TASK_SKILL_LIST" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_PK" ON "RM_TASK" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_SKILL_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_SKILL_UQ" ON "RM_TASK_SKILL" ("SKILL_ID", "TASK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_MAPPED_FILE_CLASS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_MAPPED_FILE_CLASS_PK" ON "RM_MAPPED_FILE_CLASS" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_LOCATION_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_LOCATION_PK" ON "RM_LOCATION" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_JOB_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_JOB_UQ" ON "RM_JOB" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_SKILL_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_SKILL_UQ" ON "RM_ENGINEER_SKILL" ("ENGINEER_ID", "SKILL_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_STATUS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_STATUS_PK" ON "RM_TASK_STATUS" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_MAPPED_FILE_CLASS_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_MAPPED_FILE_CLASS_UQ" ON "RM_MAPPED_FILE_CLASS" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_MODULE_SYSTEM_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_MODULE_SYSTEM_PK" ON "RM_MODULE_SYSTEM" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_MC_CONTRACT_TYPE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_MC_CONTRACT_TYPE_PK" ON "RM_MC_CONTRACT_TYPE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SHIP_TECHNICIAN_MATERIAL_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SHIP_TECHNICIAN_MATERIAL_PK" ON "RM_SHIP_TECHNICIAN_MATERIAL" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_POSITION_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_POSITION_PK" ON "RM_ENGINEER_POSITION" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_PERMISSION_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_PERMISSION_PK" ON "RM_PERMISSION" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_LOGIN_MODE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_LOGIN_MODE_PK" ON "RM_LOGIN_MODE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_STATUS_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_STATUS_UQ" ON "RM_ENGINEER_STATUS" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_TYPE_CATEGORY_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_TYPE_CATEGORY_UQ" ON "RM_TASK_TYPE_CATEGORY" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_RELATION_SUP_PRO_IDX_1
--------------------------------------------------------

  CREATE INDEX "RM_RELATION_SUP_PRO_IDX_1" ON "RM_RELATION_SUP_PRO" ("SUPERVISOR_ID", "PROVIDER_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_COUNTRY_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_COUNTRY_UQ" ON "RM_COUNTRY" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_ENGINEER_LIST_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_ENGINEER_LIST_PK" ON "RM_TASK_ENGINEER_LIST" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SERVICE_SYNC_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SERVICE_SYNC_UQ" ON "RM_SERVICE_SYNC" ("IMPL_SYNC") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CLOSING_REASON_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CLOSING_REASON_PK" ON "RM_CLOSING_REASON" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_ENGINEER_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_ENGINEER_UQ" ON "RM_TASK_ENGINEER" ("ENGINEER_ID", "TASK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_MENU_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_MENU_PK" ON "RM_MENU" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CALENDAR_INTERVAL_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CALENDAR_INTERVAL_PK" ON "RM_CALENDAR_INTERVAL" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ASSIGNMENT_ENGINEER_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ASSIGNMENT_ENGINEER_UQ" ON "RM_ASSIGNMENT_ENGINEER" ("ASSIGNMENT_ID", "ENGINEER_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_DISTRICT_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_DISTRICT_UQ" ON "RM_ENGINEER_DISTRICT" ("ENGINEER_ID", "DISTRICT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_STATUS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_STATUS_PK" ON "RM_ENGINEER_STATUS" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_WS_AUDIT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_WS_AUDIT_PK" ON "RM_WS_AUDIT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_FIELD_CONFIGURATION_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_FIELD_CONFIGURATION_PK" ON "RM_FIELD_CONFIGURATION" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_FILE_CONFIGURATION_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_FILE_CONFIGURATION_UQ" ON "RM_FILE_CONFIGURATION" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ROW_CONFIGURATION_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ROW_CONFIGURATION_PK" ON "RM_ROW_CONFIGURATION" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_JOB_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_JOB_PK" ON "RM_JOB" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_NON_AVAILABILITY_TYPE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_NON_AVAILABILITY_TYPE_PK" ON "RM_NON_AVAILABILITY_TYPE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_MODULE_SYSTEM_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_MODULE_SYSTEM_UQ" ON "RM_MODULE_SYSTEM" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_AREA_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_AREA_PK" ON "RM_AREA" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_JOB_CLASS_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_JOB_CLASS_UQ" ON "RM_JOB_CLASS" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_DETAIL_CONFIG_AUDIT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_DETAIL_CONFIG_AUDIT_PK" ON "RM_DETAIL_CONFIG_AUDIT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_WS_AUDIT_MASTER_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_WS_AUDIT_MASTER_PK" ON "RM_WS_AUDIT_MASTER" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_NON_AVAILABILITY_TYPE_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_NON_AVAILABILITY_TYPE_UQ" ON "RM_NON_AVAILABILITY_TYPE" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CLOSING_REASON_TYPE_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CLOSING_REASON_TYPE_UQ" ON "RM_CLOSING_REASON_TYPE" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SYSTEM_PARAMETER_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SYSTEM_PARAMETER_PK" ON "RM_SYSTEM_PARAMETER" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_TYPE_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_TYPE_UQ" ON "RM_TASK_TYPE" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_DISTRICT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_DISTRICT_PK" ON "RM_ENGINEER_DISTRICT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_REGION_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_REGION_PK" ON "RM_REGION" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_JOB_PARAMETER_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_JOB_PARAMETER_PK" ON "RM_JOB_PARAMETER" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_MC_CONTRACT_TYPE_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_MC_CONTRACT_TYPE_UQ" ON "RM_MC_CONTRACT_TYPE" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CALENDAR_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CALENDAR_PK" ON "RM_CALENDAR" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_PROVIDER_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_PROVIDER_PK" ON "RM_PROVIDER" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_VANSTOCKUPDATE_ERROR_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_VANSTOCKUPDATE_ERROR_PK" ON "RM_VANSTOCKUPDATE_ERROR" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_PK" ON "RM_ENGINEER" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CONFIGURATION_AUDIT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CONFIGURATION_AUDIT_PK" ON "RM_CONFIGURATION_AUDIT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_NODE_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_NODE_UQ" ON "RM_NODE" ("AREA", "NAME", "REGION", "DISTRICT", "CITY", "STATUS") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_TYPE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_TYPE_PK" ON "RM_TASK_TYPE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_TYPE_CATEGORY_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_TYPE_CATEGORY_PK" ON "RM_TASK_TYPE_CATEGORY" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CALENDAR_INTERVAL_LEVEL_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CALENDAR_INTERVAL_LEVEL_UQ" ON "RM_CALENDAR_INTERVAL_LEVEL" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_ERROR_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_ERROR_PK" ON "RM_TASK_ERROR" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ASSIGNMENT_IDX_3
--------------------------------------------------------

  CREATE INDEX "RM_ASSIGNMENT_IDX_3" ON "RM_ASSIGNMENT" ("TASK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_STATUS_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_STATUS_UQ" ON "RM_TASK_STATUS" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_TYPE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_TYPE_PK" ON "RM_ENGINEER_TYPE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CONTRACT_TYPE_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CONTRACT_TYPE_UQ" ON "RM_CONTRACT_TYPE" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_PASSWORD_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_PASSWORD_PK" ON "RM_PASSWORD" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_REGION_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_REGION_UQ" ON "RM_REGION" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SEQUENCE_GENERATOR_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SEQUENCE_GENERATOR_PK" ON "RM_SEQUENCE_GENERATOR" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_TYPE_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_TYPE_UQ" ON "RM_ENGINEER_TYPE" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CONTRACT_TYPE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CONTRACT_TYPE_PK" ON "RM_CONTRACT_TYPE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_PROVIDER_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_PROVIDER_UQ" ON "RM_PROVIDER" ("NAME", "LEGAL_NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_JOB_CLASS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_JOB_CLASS_PK" ON "RM_JOB_CLASS" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_MANUAL_LOG_AUDIT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_MANUAL_LOG_AUDIT_PK" ON "RM_MANUAL_LOG_AUDIT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ACTION_MENU_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ACTION_MENU_UQ" ON "RM_ACTION_MENU" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CLASS_CONFIG_AUDIT_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CLASS_CONFIG_AUDIT_UQ" ON "RM_CLASS_CONFIG_AUDIT" ("CLASS_ENTITY") 
  ;
--------------------------------------------------------
--  DDL for Index RM_DISTRICT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_DISTRICT_PK" ON "RM_DISTRICT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_AREA_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_AREA_UQ" ON "RM_AREA" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_POSITION_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_POSITION_UQ" ON "RM_ENGINEER_POSITION" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_LABOR_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_LABOR_PK" ON "RM_LABOR" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_HISTORY_ASSIGNMENT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_HISTORY_ASSIGNMENT_PK" ON "RM_HISTORY_ASSIGNMENT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SHIPPING_TECHNICIAN_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SHIPPING_TECHNICIAN_PK" ON "RM_SHIPPING_TECHNICIAN" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_RELATION_SUP_PRO_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_RELATION_SUP_PRO_PK" ON "RM_RELATION_SUP_PRO" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_ENGINEER_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_ENGINEER_PK" ON "RM_TASK_ENGINEER" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_MATERIAL_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_MATERIAL_PK" ON "RM_MATERIAL" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ROLE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ROLE_PK" ON "RM_ROLE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_SKILL_LIST_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_SKILL_LIST_UQ" ON "RM_TASK_SKILL_LIST" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_USER_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_USER_PK" ON "RM_USER" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_LABOR_TYPE_PROVIDER_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_LABOR_TYPE_PROVIDER_UQ" ON "RM_LABOR_TYPE_PROVIDER" ("LABOR_TYPE_ID", "PROVIDER_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_JOB_BATCH_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_JOB_BATCH_UQ" ON "RM_JOB_BATCH" ("JOB_GROUP_ID", "JOB_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SKILL_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SKILL_PK" ON "RM_SKILL" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_HISTORY_TASK_STAUS_CH_IDX_2
--------------------------------------------------------

  CREATE INDEX "RM_HISTORY_TASK_STAUS_CH_IDX_2" ON "RM_HISTORY_TASK_STAUS_CHANGE" ("CHANGE_DATE" DESC) 
  ;
--------------------------------------------------------
--  DDL for Index RM_ACTION_MENU_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ACTION_MENU_PK" ON "RM_ACTION_MENU" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_LABOR_TYPE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_LABOR_TYPE_PK" ON "RM_LABOR_TYPE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SHIPPING_CONT_WAR_MAT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SHIPPING_CONT_WAR_MAT_PK" ON "RM_SHIPPING_CONT_WAR_MAT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CALENDAR_INTERVAL_LEVEL_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CALENDAR_INTERVAL_LEVEL_PK" ON "RM_CALENDAR_INTERVAL_LEVEL" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_FILE_CONFIGURATION_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_FILE_CONFIGURATION_PK" ON "RM_FILE_CONFIGURATION" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_HISTORY_TASK_STAUS_CHA_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_HISTORY_TASK_STAUS_CHA_PK" ON "RM_HISTORY_TASK_STAUS_CHANGE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SERVICE_SYNC_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SERVICE_SYNC_PK" ON "RM_SERVICE_SYNC" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_ENGINEER_LIST_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_ENGINEER_LIST_UQ" ON "RM_TASK_ENGINEER_LIST" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SKILL_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SKILL_UQ" ON "RM_SKILL" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SERVICE_PARAM_SYNC_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SERVICE_PARAM_SYNC_PK" ON "RM_SERVICE_PARAM_SYNC" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ASSIGNMENT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ASSIGNMENT_PK" ON "RM_ASSIGNMENT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CLOSING_REASON_TYPE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CLOSING_REASON_TYPE_PK" ON "RM_CLOSING_REASON_TYPE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_JOB_LOG_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_JOB_LOG_PK" ON "RM_JOB_LOG" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ENGINEER_SKILL_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ENGINEER_SKILL_PK" ON "RM_ENGINEER_SKILL" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_WAREHOUSE_MATERIAL_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_WAREHOUSE_MATERIAL_PK" ON "RM_WAREHOUSE_MATERIAL" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_TYPE_SKILL_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_TYPE_SKILL_UQ" ON "RM_TASK_TYPE_SKILL" ("TASK_TYPE_ID", "SKILL_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_SKILL_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_SKILL_PK" ON "RM_TASK_SKILL" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_COUNTRY_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_COUNTRY_PK" ON "RM_COUNTRY" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_JOB_GROUP_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_JOB_GROUP_PK" ON "RM_JOB_GROUP" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CALENDAR_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CALENDAR_UQ" ON "RM_CALENDAR" ("LOGIN_NAME", "NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ROLE_MENU_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ROLE_MENU_PK" ON "RM_ROLE_MENU" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_SYSTEM_PARAMETER_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_SYSTEM_PARAMETER_UQ" ON "RM_SYSTEM_PARAMETER" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CLASS_CONFIG_AUDIT_IDX_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CLASS_CONFIG_AUDIT_IDX_UQ" ON "RM_CLASS_CONFIG_AUDIT" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_TASK_TYPE_MATERIAL_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_TASK_TYPE_MATERIAL_PK" ON "RM_TASK_TYPE_MATERIAL" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_CLASS_CONFIG_AUDIT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_CLASS_CONFIG_AUDIT_PK" ON "RM_CLASS_CONFIG_AUDIT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_LOCATION_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_LOCATION_UQ" ON "RM_LOCATION" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_JOB_GROUP_UQ
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_JOB_GROUP_UQ" ON "RM_JOB_GROUP" ("NAME") 
  ;
--------------------------------------------------------
--  DDL for Index RM_JOB_BATCH_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_JOB_BATCH_PK" ON "RM_JOB_BATCH" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_RELATIONSHIP_ENTITY_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_RELATIONSHIP_ENTITY_PK" ON "RM_RELATIONSHIP_ENTITY" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_NODE_UK2
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_NODE_UK2" ON "RM_NODE" ("ID", "AREA", "REGION", "DISTRICT", "CITY") 
  ;
--------------------------------------------------------
--  DDL for Index RM_NODE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_NODE_PK" ON "RM_NODE" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_LOG_AUDIT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_LOG_AUDIT_PK" ON "RM_LOG_AUDIT" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_OGM_ERROR_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_OGM_ERROR_PK" ON "RM_OGM_ERROR" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ASSIGNMENT_ENGINEER_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ASSIGNMENT_ENGINEER_PK" ON "RM_ASSIGNMENT_ENGINEER" ("ID") 
  ;
--------------------------------------------------------
--  DDL for Index RM_ERROR_TRANSLATION_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_ERROR_TRANSLATION_PK" ON "RM_ERROR_TRANSLATION" ("ERROR_CODE") 
  ;
--------------------------------------------------------
--  DDL for Index RM_USER_ROLE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RM_USER_ROLE_PK" ON "RM_USER_ROLE" ("ID") 
  ;
--------------------------------------------------------
--  Constraints for Table RM_TASK_ENGINEER_LIST
--------------------------------------------------------

  ALTER TABLE "RM_TASK_ENGINEER_LIST" ADD CONSTRAINT "RM_TASK_ENGINEER_LIST_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_TASK_ENGINEER_LIST" ADD CONSTRAINT "RM_TASK_ENGINEER_LIST_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_TASK_ENGINEER_LIST" MODIFY ("NAME" CONSTRAINT "RM_TASK_ENGINEER_304_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_ENGINEER_LIST" MODIFY ("VERSION" CONSTRAINT "RM_TASK_ENGINEER_303_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_ENGINEER_LIST" MODIFY ("STATUS" CONSTRAINT "RM_TASK_ENGINEER_302_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_ENGINEER_LIST" MODIFY ("ID" CONSTRAINT "RM_TASK_ENGINEER_301_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_MC_CONTRACT_TYPE
--------------------------------------------------------

  ALTER TABLE "RM_MC_CONTRACT_TYPE" MODIFY ("NAME" CONSTRAINT "RM_MC_CONTRACT_T_187_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MC_CONTRACT_TYPE" MODIFY ("STATUS" CONSTRAINT "RM_MC_CONTRACT_T_186_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MC_CONTRACT_TYPE" MODIFY ("ID" CONSTRAINT "RM_MC_CONTRACT_T_185_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MC_CONTRACT_TYPE" ADD CONSTRAINT "RM_MC_CONTRACT_TYPE_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_MC_CONTRACT_TYPE" ADD CONSTRAINT "RM_MC_CONTRACT_TYPE_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_CALENDAR_INTERVAL_LEVEL
--------------------------------------------------------

  ALTER TABLE "RM_CALENDAR_INTERVAL_LEVEL" MODIFY ("STATUS" CONSTRAINT "RM_CALENDAR_INTE_32_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR_INTERVAL_LEVEL" MODIFY ("NAME" CONSTRAINT "RM_CALENDAR_INTE_31_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR_INTERVAL_LEVEL" MODIFY ("ID" CONSTRAINT "RM_CALENDAR_INTE_30_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR_INTERVAL_LEVEL" ADD CONSTRAINT "RM_CALENDAR_INTERVAL_LEVEL_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_CALENDAR_INTERVAL_LEVEL" ADD CONSTRAINT "RM_CALENDAR_INTERVAL_LEVEL_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_NODE
--------------------------------------------------------

  ALTER TABLE "RM_NODE" MODIFY ("NAME" CONSTRAINT "RM_NODE_203_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_NODE" MODIFY ("LATITUDE" CONSTRAINT "RM_NODE_202_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_NODE" MODIFY ("LONGITUDE" CONSTRAINT "RM_NODE_201_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_NODE" MODIFY ("VERSION" CONSTRAINT "RM_NODE_200_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_NODE" MODIFY ("STATUS" CONSTRAINT "RM_NODE_199_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_NODE" MODIFY ("ID" CONSTRAINT "RM_NODE_198_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_NODE" ADD CONSTRAINT "RM_NODE_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_NODE" ADD CONSTRAINT "RM_NODE_UQ" UNIQUE ("AREA", "NAME", "REGION", "DISTRICT", "CITY", "STATUS") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_TASK_SKILL
--------------------------------------------------------

  ALTER TABLE "RM_TASK_SKILL" ADD CONSTRAINT "RM_TASK_SKILL_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_TASK_SKILL" ADD CONSTRAINT "RM_TASK_SKILL_UQ" UNIQUE ("SKILL_ID", "TASK_ID") ENABLE;
  ALTER TABLE "RM_TASK_SKILL" MODIFY ("TASK_SKILL_LIST_ID" CONSTRAINT "RM_TASK_SKILL_310_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_SKILL" MODIFY ("TASK_ID" CONSTRAINT "RM_TASK_SKILL_309_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_SKILL" MODIFY ("SKILL_ID" CONSTRAINT "RM_TASK_SKILL_308_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_SKILL" MODIFY ("VERSION" CONSTRAINT "RM_TASK_SKILL_307_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_SKILL" MODIFY ("STATUS" CONSTRAINT "RM_TASK_SKILL_306_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_SKILL" MODIFY ("ID" CONSTRAINT "RM_TASK_SKILL_305_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_CONFIGURATION_AUDIT
--------------------------------------------------------

  ALTER TABLE "RM_CONFIGURATION_AUDIT" MODIFY ("ENABLE_AUDIT" CONSTRAINT "RM_CONFIGURATION_48_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CONFIGURATION_AUDIT" MODIFY ("VERSION" CONSTRAINT "RM_CONFIGURATION_47_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CONFIGURATION_AUDIT" MODIFY ("STATUS" CONSTRAINT "RM_CONFIGURATION_46_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CONFIGURATION_AUDIT" MODIFY ("ID" CONSTRAINT "RM_CONFIGURATION_45_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CONFIGURATION_AUDIT" ADD CONSTRAINT "RM_CONFIGURATION_AUDIT_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_CLOSING_REASON_TYPE
--------------------------------------------------------

  ALTER TABLE "RM_CLOSING_REASON_TYPE" MODIFY ("NAME" CONSTRAINT "RM_CLOSING_REASO_44_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLOSING_REASON_TYPE" MODIFY ("VERSION" CONSTRAINT "RM_CLOSING_REASO_43_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLOSING_REASON_TYPE" MODIFY ("STATUS" CONSTRAINT "RM_CLOSING_REASO_42_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLOSING_REASON_TYPE" MODIFY ("ID" CONSTRAINT "RM_CLOSING_REASO_41_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLOSING_REASON_TYPE" ADD CONSTRAINT "RM_CLOSING_REASON_TYPE_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_CLOSING_REASON_TYPE" ADD CONSTRAINT "RM_CLOSING_REASON_TYPE_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_LABOR
--------------------------------------------------------

  ALTER TABLE "RM_LABOR" ADD CONSTRAINT "RM_LABOR_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_LABOR" MODIFY ("ID" CONSTRAINT "RM_LABOR_155_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_PASSWORD
--------------------------------------------------------

  ALTER TABLE "RM_PASSWORD" ADD CONSTRAINT "RM_PASSWORD_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_PASSWORD" MODIFY ("USER_ID" CONSTRAINT "RM_PASSWORD_216_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PASSWORD" MODIFY ("PASSWORD" CONSTRAINT "RM_PASSWORD_215_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PASSWORD" MODIFY ("DATE_CREATION" CONSTRAINT "RM_PASSWORD_214_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PASSWORD" MODIFY ("VERSION" CONSTRAINT "RM_PASSWORD_213_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PASSWORD" MODIFY ("STATUS" CONSTRAINT "RM_PASSWORD_212_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PASSWORD" MODIFY ("ID" CONSTRAINT "RM_PASSWORD_211_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_CONTRACT_TYPE
--------------------------------------------------------

  ALTER TABLE "RM_CONTRACT_TYPE" MODIFY ("STATUS" CONSTRAINT "RM_CONTRACT_TYPE_50_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CONTRACT_TYPE" MODIFY ("ID" CONSTRAINT "RM_CONTRACT_TYPE_49_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CONTRACT_TYPE" ADD CONSTRAINT "RM_CONTRACT_TYPE_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_CONTRACT_TYPE" ADD CONSTRAINT "RM_CONTRACT_TYPE_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_CONTRACT_TYPE" MODIFY ("NAME" CONSTRAINT "RM_CONTRACT_TYPE_52_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CONTRACT_TYPE" MODIFY ("VERSION" CONSTRAINT "RM_CONTRACT_TYPE_51_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_TASK_SKILL_LIST
--------------------------------------------------------

  ALTER TABLE "RM_TASK_SKILL_LIST" ADD CONSTRAINT "RM_TASK_SKILL_LIST_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_TASK_SKILL_LIST" ADD CONSTRAINT "RM_TASK_SKILL_LIST_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_TASK_SKILL_LIST" MODIFY ("NAME" CONSTRAINT "RM_TASK_SKILL_LI_314_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_SKILL_LIST" MODIFY ("VERSION" CONSTRAINT "RM_TASK_SKILL_LI_313_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_SKILL_LIST" MODIFY ("STATUS" CONSTRAINT "RM_TASK_SKILL_LI_312_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_SKILL_LIST" MODIFY ("ID" CONSTRAINT "RM_TASK_SKILL_LI_311_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_ROW_CONFIGURATION
--------------------------------------------------------

  ALTER TABLE "RM_ROW_CONFIGURATION" ADD CONSTRAINT "RM_ROW_CONFIGURATION_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_ROW_CONFIGURATION" ADD CONSTRAINT "RM_ROW_CONFIGURATION_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_ROW_CONFIGURATION" MODIFY ("FILE_CONFIGURATION_ID" CONSTRAINT "RM_ROW_CONFIGURA_258_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROW_CONFIGURATION" MODIFY ("NAME" CONSTRAINT "RM_ROW_CONFIGURA_257_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROW_CONFIGURATION" MODIFY ("VERSION" CONSTRAINT "RM_ROW_CONFIGURA_256_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROW_CONFIGURATION" MODIFY ("STATUS" CONSTRAINT "RM_ROW_CONFIGURA_255_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROW_CONFIGURATION" MODIFY ("ID" CONSTRAINT "RM_ROW_CONFIGURA_254_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_TASK_TYPE_CATEGORY
--------------------------------------------------------

  ALTER TABLE "RM_TASK_TYPE_CATEGORY" ADD CONSTRAINT "RM_TASK_TYPE_CATEGORY_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_TASK_TYPE_CATEGORY" ADD CONSTRAINT "RM_TASK_TYPE_CATEGORY_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_TASK_TYPE_CATEGORY" MODIFY ("NAME" CONSTRAINT "RM_TASK_TYPE_CAT_326_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE_CATEGORY" MODIFY ("VERSION" CONSTRAINT "RM_TASK_TYPE_CAT_325_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE_CATEGORY" MODIFY ("STATUS" CONSTRAINT "RM_TASK_TYPE_CAT_324_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE_CATEGORY" MODIFY ("ID" CONSTRAINT "RM_TASK_TYPE_CAT_323_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_DETAIL_CONFIG_AUDIT
--------------------------------------------------------

  ALTER TABLE "RM_DETAIL_CONFIG_AUDIT" ADD CONSTRAINT "RM_DETAIL_CONFIG_AUDIT_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_DETAIL_CONFIG_AUDIT" MODIFY ("CONFIGURATION_AUDIT_ID" CONSTRAINT "RM_DETAIL_CONFIG_62_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_DETAIL_CONFIG_AUDIT" MODIFY ("FIELD_NAME" CONSTRAINT "RM_DETAIL_CONFIG_61_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_DETAIL_CONFIG_AUDIT" MODIFY ("ENABLE_AUDIT" CONSTRAINT "RM_DETAIL_CONFIG_60_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_DETAIL_CONFIG_AUDIT" MODIFY ("VERSION" CONSTRAINT "RM_DETAIL_CONFIG_59_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_DETAIL_CONFIG_AUDIT" MODIFY ("STATUS" CONSTRAINT "RM_DETAIL_CONFIG_58_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_DETAIL_CONFIG_AUDIT" MODIFY ("ID" CONSTRAINT "RM_DETAIL_CONFIG_57_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_ROLE
--------------------------------------------------------

  ALTER TABLE "RM_ROLE" ADD CONSTRAINT "RM_ROLE_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_ROLE" MODIFY ("NAME" CONSTRAINT "RM_ROLE_248_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROLE" MODIFY ("VERSION" CONSTRAINT "RM_ROLE_247_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROLE" MODIFY ("STATUS" CONSTRAINT "RM_ROLE_246_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROLE" MODIFY ("ID" CONSTRAINT "RM_ROLE_245_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_PERMISSION
--------------------------------------------------------

  ALTER TABLE "RM_PERMISSION" ADD CONSTRAINT "RM_PERMISSION_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_PERMISSION" MODIFY ("USER_ID" CONSTRAINT "RM_PERMISSION_225_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PERMISSION" MODIFY ("ROLE_MENU_ID" CONSTRAINT "RM_PERMISSION_224_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PERMISSION" MODIFY ("ALLOW_SEARCH" CONSTRAINT "RM_PERMISSION_223_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PERMISSION" MODIFY ("ALLOW_MODIFY" CONSTRAINT "RM_PERMISSION_222_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PERMISSION" MODIFY ("ALLOW_INSERT" CONSTRAINT "RM_PERMISSION_221_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PERMISSION" MODIFY ("ALLOW_DELETE" CONSTRAINT "RM_PERMISSION_220_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PERMISSION" MODIFY ("VERSION" CONSTRAINT "RM_PERMISSION_219_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PERMISSION" MODIFY ("STATUS" CONSTRAINT "RM_PERMISSION_218_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PERMISSION" MODIFY ("ID" CONSTRAINT "RM_PERMISSION_217_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_ASSIGMENTCOMPLETE_ERROR
--------------------------------------------------------

  ALTER TABLE "RM_ASSIGMENTCOMPLETE_ERROR" MODIFY ("ID" CONSTRAINT "RM_ASSIGMENTCOMP_10_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_PROVIDER
--------------------------------------------------------

  ALTER TABLE "RM_PROVIDER" ADD CONSTRAINT "RM_PROVIDER_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_PROVIDER" ADD CONSTRAINT "RM_PROVIDER_UQ" UNIQUE ("NAME", "LEGAL_NAME") ENABLE;
  ALTER TABLE "RM_PROVIDER" MODIFY ("COUNTRY" CONSTRAINT "RM_PROVIDER_233_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PROVIDER" MODIFY ("NAME" CONSTRAINT "RM_PROVIDER_232_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PROVIDER" MODIFY ("LEGAL_NAME" CONSTRAINT "RM_PROVIDER_231_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PROVIDER" MODIFY ("EMAIL" CONSTRAINT "RM_PROVIDER_230_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PROVIDER" MODIFY ("CONTACT_NAME" CONSTRAINT "RM_PROVIDER_229_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PROVIDER" MODIFY ("VERSION" CONSTRAINT "RM_PROVIDER_228_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PROVIDER" MODIFY ("STATUS" CONSTRAINT "RM_PROVIDER_227_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_PROVIDER" MODIFY ("ID" CONSTRAINT "RM_PROVIDER_226_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_MANUAL_LOG_AUDIT
--------------------------------------------------------

  ALTER TABLE "RM_MANUAL_LOG_AUDIT" ADD CONSTRAINT "RM_MANUAL_LOG_AUDIT_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_MANUAL_LOG_AUDIT" MODIFY ("ID" CONSTRAINT "RM_MANUAL_LOG_AU_179_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_ACTION_MENU
--------------------------------------------------------

  ALTER TABLE "RM_ACTION_MENU" MODIFY ("NAME" CONSTRAINT "RM_ACTION_MENU_5_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ACTION_MENU" MODIFY ("CODE_MESSAGE" CONSTRAINT "RM_ACTION_MENU_4_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ACTION_MENU" MODIFY ("VERSION" CONSTRAINT "RM_ACTION_MENU_3_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ACTION_MENU" MODIFY ("STATUS" CONSTRAINT "RM_ACTION_MENU_2_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ACTION_MENU" MODIFY ("ID" CONSTRAINT "RM_ACTION_MENU_1_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ACTION_MENU" ADD CONSTRAINT "RM_ACTION_MENU_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_ACTION_MENU" ADD CONSTRAINT "RM_ACTION_MENU_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_CALENDAR
--------------------------------------------------------

  ALTER TABLE "RM_CALENDAR" MODIFY ("BASE" CONSTRAINT "RM_CALENDAR_25_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR" MODIFY ("NAME" CONSTRAINT "RM_CALENDAR_24_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR" MODIFY ("VERSION" CONSTRAINT "RM_CALENDAR_23_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR" MODIFY ("STATUS" CONSTRAINT "RM_CALENDAR_22_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR" MODIFY ("ID" CONSTRAINT "RM_CALENDAR_21_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR" ADD CONSTRAINT "RM_CALENDAR_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_CALENDAR" ADD CONSTRAINT "RM_CALENDAR_UQ" UNIQUE ("LOGIN_NAME", "NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_ASSIGNMENT_ENGINEER
--------------------------------------------------------

  ALTER TABLE "RM_ASSIGNMENT_ENGINEER" MODIFY ("ENGINEER_ID" CONSTRAINT "RM_ASSIGNMENT_EN_20_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ASSIGNMENT_ENGINEER" MODIFY ("ASSIGNMENT_ID" CONSTRAINT "RM_ASSIGNMENT_EN_19_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ASSIGNMENT_ENGINEER" MODIFY ("VERSION" CONSTRAINT "RM_ASSIGNMENT_EN_18_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ASSIGNMENT_ENGINEER" MODIFY ("STATUS" CONSTRAINT "RM_ASSIGNMENT_EN_17_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ASSIGNMENT_ENGINEER" MODIFY ("ID" CONSTRAINT "RM_ASSIGNMENT_EN_16_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ASSIGNMENT_ENGINEER" ADD CONSTRAINT "RM_ASSIGNMENT_ENGINEER_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_ASSIGNMENT_ENGINEER" ADD CONSTRAINT "RM_ASSIGNMENT_ENGINEER_UQ" UNIQUE ("ASSIGNMENT_ID", "ENGINEER_ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_TASK
--------------------------------------------------------

  ALTER TABLE "RM_TASK" MODIFY ("ID" CONSTRAINT "RM_TASK_282_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_TASK" MODIFY ("TASK_TYPE_CATEGORY" CONSTRAINT "RM_TASK_294_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("TASK_TYPE" CONSTRAINT "RM_TASK_293_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("TASK_STATUS" CONSTRAINT "RM_TASK_292_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("REGION" CONSTRAINT "RM_TASK_291_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("DISTRICT" CONSTRAINT "RM_TASK_290_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("COUNTRY_ID" CONSTRAINT "RM_TASK_289_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("NUMBER_REQUIRED_ENGINEERS" CONSTRAINT "RM_TASK_288_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("NUMBER_TASK" CONSTRAINT "RM_TASK_287_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("DURATION" CONSTRAINT "RM_TASK_286_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("CALL_ID" CONSTRAINT "RM_TASK_285_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("VERSION" CONSTRAINT "RM_TASK_284_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK" MODIFY ("STATUS" CONSTRAINT "RM_TASK_283_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_VANSTOCKUPDATE_ERROR
--------------------------------------------------------

  ALTER TABLE "RM_VANSTOCKUPDATE_ERROR" ADD CONSTRAINT "RM_VANSTOCKUPDATE_ERROR_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_VANSTOCKUPDATE_ERROR" MODIFY ("ID" CONSTRAINT "RM_VANSTOCKUPDAT_347_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_SHIP_TECHNICIAN_MATERIAL
--------------------------------------------------------

  ALTER TABLE "RM_SHIP_TECHNICIAN_MATERIAL" ADD CONSTRAINT "RM_SHIP_TECHNICIAN_MATERIAL_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_SHIP_TECHNICIAN_MATERIAL" MODIFY ("ID" CONSTRAINT "RM_SHIP_TECHNICI_272_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_JOB_CLASS
--------------------------------------------------------

  ALTER TABLE "RM_JOB_CLASS" ADD CONSTRAINT "RM_JOB_CLASS_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_JOB_CLASS" ADD CONSTRAINT "RM_JOB_CLASS_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_JOB_CLASS" MODIFY ("VERSION" CONSTRAINT "RM_JOB_CLASS_138_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_CLASS" MODIFY ("STATUS" CONSTRAINT "RM_JOB_CLASS_137_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_CLASS" MODIFY ("ID" CONSTRAINT "RM_JOB_CLASS_136_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_OGM_ERROR
--------------------------------------------------------

  ALTER TABLE "RM_OGM_ERROR" ADD CONSTRAINT "RM_OGM_ERROR_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_OGM_ERROR" MODIFY ("ERROR_DATE" CONSTRAINT "RM_OGM_ERROR_210_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_OGM_ERROR" MODIFY ("OUT_GOING_MESSAGE" CONSTRAINT "RM_OGM_ERROR_209_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_OGM_ERROR" MODIFY ("ID" CONSTRAINT "RM_OGM_ERROR_208_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_LOG_AUDIT
--------------------------------------------------------

  ALTER TABLE "RM_LOG_AUDIT" MODIFY ("VERSION" CONSTRAINT "RM_LOG_AUDIT_178_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOG_AUDIT" MODIFY ("STATUS" CONSTRAINT "RM_LOG_AUDIT_177_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOG_AUDIT" MODIFY ("USER_EXECUTOR" CONSTRAINT "RM_LOG_AUDIT_176_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOG_AUDIT" MODIFY ("TYPE_ACTION" CONSTRAINT "RM_LOG_AUDIT_175_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOG_AUDIT" MODIFY ("SOURCE_HOST" CONSTRAINT "RM_LOG_AUDIT_174_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOG_AUDIT" MODIFY ("PK_1" CONSTRAINT "RM_LOG_AUDIT_173_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOG_AUDIT" MODIFY ("DATE_EVENT" CONSTRAINT "RM_LOG_AUDIT_172_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOG_AUDIT" MODIFY ("ID" CONSTRAINT "RM_LOG_AUDIT_171_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOG_AUDIT" ADD CONSTRAINT "RM_LOG_AUDIT_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_SERVICE_SYNC
--------------------------------------------------------

  ALTER TABLE "RM_SERVICE_SYNC" ADD CONSTRAINT "RM_SERVICE_SYNC_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_SERVICE_SYNC" ADD CONSTRAINT "RM_SERVICE_SYNC_UQ" UNIQUE ("IMPL_SYNC") ENABLE;
  ALTER TABLE "RM_SERVICE_SYNC" MODIFY ("IMPL_SYNC" CONSTRAINT "RM_SERVICE_SYNC_268_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SERVICE_SYNC" MODIFY ("VERSION" CONSTRAINT "RM_SERVICE_SYNC_267_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SERVICE_SYNC" MODIFY ("STATUS" CONSTRAINT "RM_SERVICE_SYNC_266_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SERVICE_SYNC" MODIFY ("ID" CONSTRAINT "RM_SERVICE_SYNC_265_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_ENGINEER_TYPE
--------------------------------------------------------

  ALTER TABLE "RM_ENGINEER_TYPE" MODIFY ("NAME" CONSTRAINT "RM_ENGINEER_TYPE_102_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_TYPE" MODIFY ("VERSION" CONSTRAINT "RM_ENGINEER_TYPE_101_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_TYPE" MODIFY ("STATUS" CONSTRAINT "RM_ENGINEER_TYPE_100_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_TYPE" MODIFY ("ID" CONSTRAINT "RM_ENGINEER_TYPE_99_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_TYPE" ADD CONSTRAINT "RM_ENGINEER_TYPE_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER_TYPE" ADD CONSTRAINT "RM_ENGINEER_TYPE_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_WS_AUDIT
--------------------------------------------------------

  ALTER TABLE "RM_WS_AUDIT" ADD CONSTRAINT "RM_WS_AUDIT_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_HISTORY_TASK_STAUS_CHANGE
--------------------------------------------------------

  ALTER TABLE "RM_HISTORY_TASK_STAUS_CHANGE" MODIFY ("VERSION" CONSTRAINT "RM_HISTORY_TASK__126_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_HISTORY_TASK_STAUS_CHANGE" MODIFY ("STATUS" CONSTRAINT "RM_HISTORY_TASK__125_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_HISTORY_TASK_STAUS_CHANGE" MODIFY ("NEW_STATUS_ID" CONSTRAINT "RM_HISTORY_TASK__124_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_HISTORY_TASK_STAUS_CHANGE" MODIFY ("CHANGE_DATE" CONSTRAINT "RM_HISTORY_TASK__123_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_HISTORY_TASK_STAUS_CHANGE" MODIFY ("OLD_STATUS_ID" CONSTRAINT "RM_HISTORY_TASK__122_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_HISTORY_TASK_STAUS_CHANGE" MODIFY ("TASK_ID" CONSTRAINT "RM_HISTORY_TASK__121_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_HISTORY_TASK_STAUS_CHANGE" MODIFY ("ID" CONSTRAINT "RM_HISTORY_TASK__120_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_HISTORY_TASK_STAUS_CHANGE" ADD CONSTRAINT "RM_HISTORY_TASK_STAUS_CHA_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_ERROR_TRANSLATION
--------------------------------------------------------

  ALTER TABLE "RM_ERROR_TRANSLATION" ADD CONSTRAINT "RM_ERROR_TRANSLATION_PK" PRIMARY KEY ("ERROR_CODE") ENABLE;
  ALTER TABLE "RM_ERROR_TRANSLATION" MODIFY ("ERROR_CODE" CONSTRAINT "RM_ERROR_TRANSLA_103_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_RELATIONSHIP_ENTITY
--------------------------------------------------------

  ALTER TABLE "RM_RELATIONSHIP_ENTITY" ADD CONSTRAINT "RM_RELATIONSHIP_ENTITY_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_RELATIONSHIP_ENTITY" MODIFY ("VERSION" CONSTRAINT "RM_RELATIONSHIP__241_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_RELATIONSHIP_ENTITY" MODIFY ("STATUS" CONSTRAINT "RM_RELATIONSHIP__240_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_RELATIONSHIP_ENTITY" MODIFY ("ID" CONSTRAINT "RM_RELATIONSHIP__239_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_COUNTRY
--------------------------------------------------------

  ALTER TABLE "RM_COUNTRY" MODIFY ("NAME" CONSTRAINT "RM_COUNTRY_56_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_COUNTRY" MODIFY ("VERSION" CONSTRAINT "RM_COUNTRY_55_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_COUNTRY" MODIFY ("STATUS" CONSTRAINT "RM_COUNTRY_54_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_COUNTRY" MODIFY ("ID" CONSTRAINT "RM_COUNTRY_53_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_COUNTRY" ADD CONSTRAINT "RM_COUNTRY_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_COUNTRY" ADD CONSTRAINT "RM_COUNTRY_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_TASK_TYPE_MATERIAL
--------------------------------------------------------

  ALTER TABLE "RM_TASK_TYPE_MATERIAL" MODIFY ("EXTERNAL_REF_ID" CONSTRAINT "RM_TASK_TYPE_MAT_328_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE_MATERIAL" ADD CONSTRAINT "RM_TASK_TYPE_MATERIAL_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_TASK_TYPE_MATERIAL" MODIFY ("ID" CONSTRAINT "RM_TASK_TYPE_MAT_327_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_FILE_CONFIGURATION
--------------------------------------------------------

  ALTER TABLE "RM_FILE_CONFIGURATION" ADD CONSTRAINT "RM_FILE_CONFIGURATION_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_FILE_CONFIGURATION" ADD CONSTRAINT "RM_FILE_CONFIGURATION_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_FILE_CONFIGURATION" MODIFY ("NAME" CONSTRAINT "RM_FILE_CONFIGUR_118_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FILE_CONFIGURATION" MODIFY ("FILE_FORMAT" CONSTRAINT "RM_FILE_CONFIGUR_117_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FILE_CONFIGURATION" MODIFY ("FILE_CONFIG_TYPE" CONSTRAINT "RM_FILE_CONFIGUR_116_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FILE_CONFIGURATION" MODIFY ("VERSION" CONSTRAINT "RM_FILE_CONFIGUR_115_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FILE_CONFIGURATION" MODIFY ("STATUS" CONSTRAINT "RM_FILE_CONFIGUR_114_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FILE_CONFIGURATION" MODIFY ("ID" CONSTRAINT "RM_FILE_CONFIGUR_113_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_FIELD_CONFIGURATION
--------------------------------------------------------

  ALTER TABLE "RM_FIELD_CONFIGURATION" ADD CONSTRAINT "RM_FIELD_CONFIGURATION_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_FIELD_CONFIGURATION" MODIFY ("MAPPED_ATTRIBUTE" CONSTRAINT "RM_FIELD_CONFIGU_112_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FIELD_CONFIGURATION" MODIFY ("IS_REQUIRED" CONSTRAINT "RM_FIELD_CONFIGU_111_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FIELD_CONFIGURATION" MODIFY ("DATA_TYPE" CONSTRAINT "RM_FIELD_CONFIGU_110_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FIELD_CONFIGURATION" MODIFY ("VERSION" CONSTRAINT "RM_FIELD_CONFIGU_109_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FIELD_CONFIGURATION" MODIFY ("STATUS" CONSTRAINT "RM_FIELD_CONFIGU_108_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FIELD_CONFIGURATION" MODIFY ("ID" CONSTRAINT "RM_FIELD_CONFIGU_107_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FIELD_CONFIGURATION" MODIFY ("ROW_CONFIGURATION_ID" CONSTRAINT "RM_FIELD_CONFIGU_106_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FIELD_CONFIGURATION" MODIFY ("PROCESSING_ORDER" CONSTRAINT "RM_FIELD_CONFIGU_105_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_FIELD_CONFIGURATION" MODIFY ("NAME" CONSTRAINT "RM_FIELD_CONFIGU_104_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_HISTORY_ASSIGNMENT
--------------------------------------------------------

  ALTER TABLE "RM_HISTORY_ASSIGNMENT" ADD CONSTRAINT "RM_HISTORY_ASSIGNMENT_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_HISTORY_ASSIGNMENT" MODIFY ("ID" CONSTRAINT "RM_HISTORY_ASSIG_119_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_ENGINEER_STATUS
--------------------------------------------------------

  ALTER TABLE "RM_ENGINEER_STATUS" MODIFY ("NAME" CONSTRAINT "RM_ENGINEER_STAT_98_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_STATUS" MODIFY ("VERSION" CONSTRAINT "RM_ENGINEER_STAT_97_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_STATUS" MODIFY ("STATUS" CONSTRAINT "RM_ENGINEER_STAT_96_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_STATUS" MODIFY ("ID" CONSTRAINT "RM_ENGINEER_STAT_95_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_STATUS" ADD CONSTRAINT "RM_ENGINEER_STATUS_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER_STATUS" ADD CONSTRAINT "RM_ENGINEER_STATUS_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_JOB_GROUP
--------------------------------------------------------

  ALTER TABLE "RM_JOB_GROUP" ADD CONSTRAINT "RM_JOB_GROUP_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_JOB_GROUP" ADD CONSTRAINT "RM_JOB_GROUP_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_JOB_GROUP" MODIFY ("NAME" CONSTRAINT "RM_JOB_GROUP_143_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_GROUP" MODIFY ("EXECUTION_TYPE" CONSTRAINT "RM_JOB_GROUP_142_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_GROUP" MODIFY ("VERSION" CONSTRAINT "RM_JOB_GROUP_141_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_GROUP" MODIFY ("STATUS" CONSTRAINT "RM_JOB_GROUP_140_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_GROUP" MODIFY ("ID" CONSTRAINT "RM_JOB_GROUP_139_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_TASK_TYPE_SKILL
--------------------------------------------------------

  ALTER TABLE "RM_TASK_TYPE_SKILL" ADD CONSTRAINT "RM_TASK_TYPE_SKILL_UQ" UNIQUE ("TASK_TYPE_ID", "SKILL_ID") ENABLE;
  ALTER TABLE "RM_TASK_TYPE_SKILL" ADD CONSTRAINT "RM_TASK_TYPE_SKILL_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_TASK_TYPE_SKILL" MODIFY ("VERSION" CONSTRAINT "RM_TASK_TYPE_SKI_333_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE_SKILL" MODIFY ("STATUS" CONSTRAINT "RM_TASK_TYPE_SKI_332_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE_SKILL" MODIFY ("ID" CONSTRAINT "RM_TASK_TYPE_SKI_331_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE_SKILL" MODIFY ("SKILL_ID" CONSTRAINT "RM_TASK_TYPE_SKI_330_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE_SKILL" MODIFY ("TASK_TYPE_ID" CONSTRAINT "RM_TASK_TYPE_SKI_329_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_DISTRICT
--------------------------------------------------------

  ALTER TABLE "RM_DISTRICT" ADD CONSTRAINT "RM_DISTRICT_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_DISTRICT" MODIFY ("NAME" CONSTRAINT "RM_DISTRICT_66_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_DISTRICT" MODIFY ("VERSION" CONSTRAINT "RM_DISTRICT_65_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_DISTRICT" MODIFY ("STATUS" CONSTRAINT "RM_DISTRICT_64_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_DISTRICT" MODIFY ("ID" CONSTRAINT "RM_DISTRICT_63_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_TASK_ERROR
--------------------------------------------------------

  ALTER TABLE "RM_TASK_ERROR" ADD CONSTRAINT "RM_TASK_ERROR_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_TASK_ENGINEER
--------------------------------------------------------

  ALTER TABLE "RM_TASK_ENGINEER" ADD CONSTRAINT "RM_TASK_ENGINEER_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_TASK_ENGINEER" ADD CONSTRAINT "RM_TASK_ENGINEER_UQ" UNIQUE ("ENGINEER_ID", "TASK_ID") ENABLE;
  ALTER TABLE "RM_TASK_ENGINEER" MODIFY ("RM_TASK_ENGINEER_LIST_ID" CONSTRAINT "RM_TASK_ENGINEER_300_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_ENGINEER" MODIFY ("TASK_ID" CONSTRAINT "RM_TASK_ENGINEER_299_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_ENGINEER" MODIFY ("ENGINEER_ID" CONSTRAINT "RM_TASK_ENGINEER_298_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_ENGINEER" MODIFY ("VERSION" CONSTRAINT "RM_TASK_ENGINEER_297_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_ENGINEER" MODIFY ("STATUS" CONSTRAINT "RM_TASK_ENGINEER_296_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_ENGINEER" MODIFY ("ID" CONSTRAINT "RM_TASK_ENGINEER_295_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_ENGINEER
--------------------------------------------------------

  ALTER TABLE "RM_ENGINEER" MODIFY ("REGION_ID" CONSTRAINT "RM_ENGINEER_80_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("PROVIDER_ID" CONSTRAINT "RM_ENGINEER_79_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("ENGINEER_TYPE_ID" CONSTRAINT "RM_ENGINEER_78_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("DISTRICT_ID" CONSTRAINT "RM_ENGINEER_77_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("COUNTRY_ID" CONSTRAINT "RM_ENGINEER_76_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("AREA_ID" CONSTRAINT "RM_ENGINEER_75_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("STREET" CONSTRAINT "RM_ENGINEER_74_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("NAME" CONSTRAINT "RM_ENGINEER_73_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("SO_LICENSE_INACTIVE" CONSTRAINT "RM_ENGINEER_72_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("CITY" CONSTRAINT "RM_ENGINEER_71_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("ACTIVE" CONSTRAINT "RM_ENGINEER_70_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("VERSION" CONSTRAINT "RM_ENGINEER_69_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("STATUS" CONSTRAINT "RM_ENGINEER_68_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" MODIFY ("ID" CONSTRAINT "RM_ENGINEER_67_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER" ADD CONSTRAINT "RM_ENGINEER_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_LOCATION
--------------------------------------------------------

  ALTER TABLE "RM_LOCATION" MODIFY ("ID_NODE" CONSTRAINT "RM_LOCATION_165_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOCATION" MODIFY ("CITY" CONSTRAINT "RM_LOCATION_164_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOCATION" MODIFY ("STREET" CONSTRAINT "RM_LOCATION_163_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOCATION" MODIFY ("ID_DISTRICT" CONSTRAINT "RM_LOCATION_162_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOCATION" MODIFY ("ID_REGION" CONSTRAINT "RM_LOCATION_161_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOCATION" MODIFY ("ID_AREA" CONSTRAINT "RM_LOCATION_160_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOCATION" MODIFY ("VERSION" CONSTRAINT "RM_LOCATION_159_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOCATION" MODIFY ("NAME" CONSTRAINT "RM_LOCATION_158_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOCATION" MODIFY ("STATUS" CONSTRAINT "RM_LOCATION_157_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOCATION" MODIFY ("ID" CONSTRAINT "RM_LOCATION_156_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOCATION" ADD CONSTRAINT "RM_LOCATION_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_LOCATION" ADD CONSTRAINT "RM_LOCATION_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_JOB_BATCH
--------------------------------------------------------

  ALTER TABLE "RM_JOB_BATCH" ADD CONSTRAINT "RM_JOB_BATCH_UQ" UNIQUE ("JOB_GROUP_ID", "JOB_ID") ENABLE;
  ALTER TABLE "RM_JOB_BATCH" ADD CONSTRAINT "RM_JOB_BATCH_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_JOB_BATCH" MODIFY ("JOB_GROUP_ID" CONSTRAINT "RM_JOB_BATCH_135_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_BATCH" MODIFY ("JOB_ID" CONSTRAINT "RM_JOB_BATCH_134_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_BATCH" MODIFY ("VERSION" CONSTRAINT "RM_JOB_BATCH_133_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_BATCH" MODIFY ("STATUS" CONSTRAINT "RM_JOB_BATCH_132_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_BATCH" MODIFY ("ID" CONSTRAINT "RM_JOB_BATCH_131_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_ASSIGNMENT
--------------------------------------------------------

  ALTER TABLE "RM_ASSIGNMENT" MODIFY ("TASK_ID" CONSTRAINT "RM_ASSIGNMENT_15_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ASSIGNMENT" MODIFY ("COUNTRY_ID" CONSTRAINT "RM_ASSIGNMENT_14_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ASSIGNMENT" MODIFY ("VERSION" CONSTRAINT "RM_ASSIGNMENT_13_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ASSIGNMENT" MODIFY ("STATUS" CONSTRAINT "RM_ASSIGNMENT_12_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ASSIGNMENT" MODIFY ("ID" CONSTRAINT "RM_ASSIGNMENT_11_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ASSIGNMENT" ADD CONSTRAINT "RM_ASSIGNMENT_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_ENGINEER_POSITION
--------------------------------------------------------

  ALTER TABLE "RM_ENGINEER_POSITION" MODIFY ("NAME" CONSTRAINT "RM_ENGINEER_POSI_89_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_POSITION" MODIFY ("VERSION" CONSTRAINT "RM_ENGINEER_POSI_88_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_POSITION" MODIFY ("STATUS" CONSTRAINT "RM_ENGINEER_POSI_87_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_POSITION" MODIFY ("ID" CONSTRAINT "RM_ENGINEER_POSI_86_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_POSITION" ADD CONSTRAINT "RM_ENGINEER_POSITION_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER_POSITION" ADD CONSTRAINT "RM_ENGINEER_POSITION_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_SERVICE_PARAM_SYNC
--------------------------------------------------------

  ALTER TABLE "RM_SERVICE_PARAM_SYNC" ADD CONSTRAINT "RM_SERVICE_PARAM_SYNC_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_SERVICE_PARAM_SYNC" MODIFY ("SERVICE_SYNC_ID" CONSTRAINT "RM_SERVICE_PARAM_264_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SERVICE_PARAM_SYNC" MODIFY ("VALUE" CONSTRAINT "RM_SERVICE_PARAM_263_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SERVICE_PARAM_SYNC" MODIFY ("NAME" CONSTRAINT "RM_SERVICE_PARAM_262_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SERVICE_PARAM_SYNC" MODIFY ("VERSION" CONSTRAINT "RM_SERVICE_PARAM_261_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SERVICE_PARAM_SYNC" MODIFY ("STATUS" CONSTRAINT "RM_SERVICE_PARAM_260_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SERVICE_PARAM_SYNC" MODIFY ("ID" CONSTRAINT "RM_SERVICE_PARAM_259_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_USER
--------------------------------------------------------

  ALTER TABLE "RM_USER" ADD CONSTRAINT "RM_USER_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_USER" MODIFY ("USERNAME" CONSTRAINT "RM_USER_340_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER" MODIFY ("LAST_NAME" CONSTRAINT "RM_USER_339_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER" MODIFY ("FIRST_NAME" CONSTRAINT "RM_USER_338_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER" MODIFY ("EMAIL" CONSTRAINT "RM_USER_337_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER" MODIFY ("VERSION" CONSTRAINT "RM_USER_336_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER" MODIFY ("STATUS" CONSTRAINT "RM_USER_335_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER" MODIFY ("ID" CONSTRAINT "RM_USER_334_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_AREA
--------------------------------------------------------

  ALTER TABLE "RM_AREA" MODIFY ("NAME" CONSTRAINT "RM_AREA_9_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_AREA" MODIFY ("VERSION" CONSTRAINT "RM_AREA_8_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_AREA" MODIFY ("STATUS" CONSTRAINT "RM_AREA_7_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_AREA" MODIFY ("ID" CONSTRAINT "RM_AREA_6_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_AREA" ADD CONSTRAINT "RM_AREA_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_AREA" ADD CONSTRAINT "RM_AREA_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_LOGIN_MODE
--------------------------------------------------------

  ALTER TABLE "RM_LOGIN_MODE" MODIFY ("NAME" CONSTRAINT "RM_LOGIN_MODE_170_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOGIN_MODE" MODIFY ("IMPL_CLASS" CONSTRAINT "RM_LOGIN_MODE_169_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOGIN_MODE" MODIFY ("VERSION" CONSTRAINT "RM_LOGIN_MODE_168_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOGIN_MODE" MODIFY ("STATUS" CONSTRAINT "RM_LOGIN_MODE_167_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOGIN_MODE" MODIFY ("ID" CONSTRAINT "RM_LOGIN_MODE_166_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_LOGIN_MODE" ADD CONSTRAINT "RM_LOGIN_MODE_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_ENGINEER_DISTRICT
--------------------------------------------------------

  ALTER TABLE "RM_ENGINEER_DISTRICT" MODIFY ("DISTRICT_ID" CONSTRAINT "RM_ENGINEER_DIST_85_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_DISTRICT" MODIFY ("ENGINEER_ID" CONSTRAINT "RM_ENGINEER_DIST_84_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_DISTRICT" MODIFY ("VERSION" CONSTRAINT "RM_ENGINEER_DIST_83_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_DISTRICT" MODIFY ("STATUS" CONSTRAINT "RM_ENGINEER_DIST_82_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_DISTRICT" MODIFY ("ID" CONSTRAINT "RM_ENGINEER_DIST_81_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_DISTRICT" ADD CONSTRAINT "RM_ENGINEER_DISTRICT_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER_DISTRICT" ADD CONSTRAINT "RM_ENGINEER_DISTRICT_UQ" UNIQUE ("ENGINEER_ID", "DISTRICT_ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_TASK_STATUS
--------------------------------------------------------

  ALTER TABLE "RM_TASK_STATUS" ADD CONSTRAINT "RM_TASK_STATUS_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_TASK_STATUS" ADD CONSTRAINT "RM_TASK_STATUS_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_TASK_STATUS" MODIFY ("NAME" CONSTRAINT "RM_TASK_STATUS_318_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_STATUS" MODIFY ("VERSION" CONSTRAINT "RM_TASK_STATUS_317_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_STATUS" MODIFY ("STATUS" CONSTRAINT "RM_TASK_STATUS_316_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_STATUS" MODIFY ("ID" CONSTRAINT "RM_TASK_STATUS_315_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_NON_AVAILABILITY_TYPE
--------------------------------------------------------

  ALTER TABLE "RM_NON_AVAILABILITY_TYPE" ADD CONSTRAINT "RM_NON_AVAILABILITY_TYPE_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_NON_AVAILABILITY_TYPE" ADD CONSTRAINT "RM_NON_AVAILABILITY_TYPE_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_NON_AVAILABILITY_TYPE" MODIFY ("NAME" CONSTRAINT "RM_NON_AVAILABIL_207_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_NON_AVAILABILITY_TYPE" MODIFY ("VERSION" CONSTRAINT "RM_NON_AVAILABIL_206_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_NON_AVAILABILITY_TYPE" MODIFY ("STATUS" CONSTRAINT "RM_NON_AVAILABIL_205_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_NON_AVAILABILITY_TYPE" MODIFY ("ID" CONSTRAINT "RM_NON_AVAILABIL_204_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_RELATION_SUP_PRO
--------------------------------------------------------

  ALTER TABLE "RM_RELATION_SUP_PRO" MODIFY ("SUPERVISOR_ID" CONSTRAINT "RM_RELATION_SUP__244_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_RELATION_SUP_PRO" MODIFY ("PROVIDER_ID" CONSTRAINT "RM_RELATION_SUP__243_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_RELATION_SUP_PRO" MODIFY ("STATUS" CONSTRAINT "RM_RELATION_SUP__242_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_RELATION_SUP_PRO" ADD CONSTRAINT "RM_RELATION_SUP_PRO_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_SHIPPING_PROVIDER
--------------------------------------------------------

  ALTER TABLE "RM_SHIPPING_PROVIDER" ADD CONSTRAINT "RM_SHIPPING_PROVIDER_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_SHIPPING_PROVIDER" MODIFY ("ID" CONSTRAINT "RM_SHIPPING_PROV_270_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_TASK_TYPE
--------------------------------------------------------

  ALTER TABLE "RM_TASK_TYPE" ADD CONSTRAINT "RM_TASK_TYPE_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_TASK_TYPE" MODIFY ("NAME" CONSTRAINT "RM_TASK_TYPE_322_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE" MODIFY ("VERSION" CONSTRAINT "RM_TASK_TYPE_321_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE" MODIFY ("STATUS" CONSTRAINT "RM_TASK_TYPE_320_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_TASK_TYPE" MODIFY ("ID" CONSTRAINT "RM_TASK_TYPE_319_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_CLASS_CONFIG_AUDIT
--------------------------------------------------------

  ALTER TABLE "RM_CLASS_CONFIG_AUDIT" MODIFY ("VERSION" CONSTRAINT "RM_CLASS_CONFIG__35_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLASS_CONFIG_AUDIT" MODIFY ("STATUS" CONSTRAINT "RM_CLASS_CONFIG__34_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLASS_CONFIG_AUDIT" MODIFY ("ID" CONSTRAINT "RM_CLASS_CONFIG__33_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLASS_CONFIG_AUDIT" ADD CONSTRAINT "RM_CLASS_CONFIG_AUDIT_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_CLASS_CONFIG_AUDIT" ADD CONSTRAINT "RM_CLASS_CONFIG_AUDIT_UQ" UNIQUE ("CLASS_ENTITY") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_USER_ROLE
--------------------------------------------------------

  ALTER TABLE "RM_USER_ROLE" ADD CONSTRAINT "RM_USER_ROLE_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_USER_ROLE" MODIFY ("USER_ID" CONSTRAINT "RM_USER_ROLE_346_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER_ROLE" MODIFY ("ROLE_ID" CONSTRAINT "RM_USER_ROLE_345_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER_ROLE" MODIFY ("IS_MAIN_ROLE" CONSTRAINT "RM_USER_ROLE_344_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER_ROLE" MODIFY ("VERSION" CONSTRAINT "RM_USER_ROLE_343_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER_ROLE" MODIFY ("STATUS" CONSTRAINT "RM_USER_ROLE_342_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_USER_ROLE" MODIFY ("ID" CONSTRAINT "RM_USER_ROLE_341_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_MATERIAL
--------------------------------------------------------

  ALTER TABLE "RM_MATERIAL" MODIFY ("MATERIAL_TYPE_CATEGORY" CONSTRAINT "RM_MATERIAL_184_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MATERIAL" ADD CONSTRAINT "RM_MATERIAL_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_MATERIAL" MODIFY ("ID" CONSTRAINT "RM_MATERIAL_183_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_REGION
--------------------------------------------------------

  ALTER TABLE "RM_REGION" ADD CONSTRAINT "RM_REGION_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_REGION" ADD CONSTRAINT "RM_REGION_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_REGION" MODIFY ("AREA_PARENT" CONSTRAINT "RM_REGION_238_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_REGION" MODIFY ("NAME" CONSTRAINT "RM_REGION_237_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_REGION" MODIFY ("VERSION" CONSTRAINT "RM_REGION_236_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_REGION" MODIFY ("STATUS" CONSTRAINT "RM_REGION_235_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_REGION" MODIFY ("ID" CONSTRAINT "RM_REGION_234_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_SKILL
--------------------------------------------------------

  ALTER TABLE "RM_SKILL" ADD CONSTRAINT "RM_SKILL_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_SKILL" ADD CONSTRAINT "RM_SKILL_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_SKILL" MODIFY ("NAME" CONSTRAINT "RM_SKILL_276_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SKILL" MODIFY ("VERSION" CONSTRAINT "RM_SKILL_275_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SKILL" MODIFY ("STATUS" CONSTRAINT "RM_SKILL_274_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SKILL" MODIFY ("ID" CONSTRAINT "RM_SKILL_273_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_CLOSING_REASON
--------------------------------------------------------

  ALTER TABLE "RM_CLOSING_REASON" MODIFY ("CLOSING_REASON_TYPE" CONSTRAINT "RM_CLOSING_REASO_40_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLOSING_REASON" MODIFY ("NAME" CONSTRAINT "RM_CLOSING_REASO_39_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLOSING_REASON" MODIFY ("VERSION" CONSTRAINT "RM_CLOSING_REASO_38_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLOSING_REASON" MODIFY ("STATUS" CONSTRAINT "RM_CLOSING_REASO_37_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLOSING_REASON" MODIFY ("ID" CONSTRAINT "RM_CLOSING_REASO_36_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CLOSING_REASON" ADD CONSTRAINT "RM_CLOSING_REASON_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_WAREHOUSE_MATERIAL
--------------------------------------------------------

  ALTER TABLE "RM_WAREHOUSE_MATERIAL" ADD CONSTRAINT "RM_WAREHOUSE_MATERIAL_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_WAREHOUSE_MATERIAL" MODIFY ("ID" CONSTRAINT "RM_WAREHOUSE_MAT_348_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_LABOR_TYPE
--------------------------------------------------------

  ALTER TABLE "RM_LABOR_TYPE" ADD CONSTRAINT "RM_LABOR_TYPE_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_JOB_LOG
--------------------------------------------------------

  ALTER TABLE "RM_JOB_LOG" ADD CONSTRAINT "RM_JOB_LOG_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_JOB_LOG" MODIFY ("JOB_ID" CONSTRAINT "RM_JOB_LOG_148_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_LOG" MODIFY ("DETAIL" CONSTRAINT "RM_JOB_LOG_147_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_LOG" MODIFY ("VERSION" CONSTRAINT "RM_JOB_LOG_146_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_LOG" MODIFY ("STATUS" CONSTRAINT "RM_JOB_LOG_145_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_LOG" MODIFY ("ID" CONSTRAINT "RM_JOB_LOG_144_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_JOB_PARAMETER
--------------------------------------------------------

  ALTER TABLE "RM_JOB_PARAMETER" ADD CONSTRAINT "RM_JOB_PARAMETER_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_JOB_PARAMETER" MODIFY ("JOB_BATCH_ID" CONSTRAINT "RM_JOB_PARAMETER_154_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_PARAMETER" MODIFY ("VALUE" CONSTRAINT "RM_JOB_PARAMETER_153_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_PARAMETER" MODIFY ("NAME" CONSTRAINT "RM_JOB_PARAMETER_152_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_PARAMETER" MODIFY ("VERSION" CONSTRAINT "RM_JOB_PARAMETER_151_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_PARAMETER" MODIFY ("STATUS" CONSTRAINT "RM_JOB_PARAMETER_150_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB_PARAMETER" MODIFY ("ID" CONSTRAINT "RM_JOB_PARAMETER_149_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_SYSTEM_PARAMETER
--------------------------------------------------------

  ALTER TABLE "RM_SYSTEM_PARAMETER" ADD CONSTRAINT "RM_SYSTEM_PARAMETER_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_SYSTEM_PARAMETER" ADD CONSTRAINT "RM_SYSTEM_PARAMETER_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_SYSTEM_PARAMETER" MODIFY ("NAME" CONSTRAINT "RM_SYSTEM_PARAME_280_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SYSTEM_PARAMETER" MODIFY ("VERSION" CONSTRAINT "RM_SYSTEM_PARAME_279_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SYSTEM_PARAMETER" MODIFY ("STATUS" CONSTRAINT "RM_SYSTEM_PARAME_278_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_SYSTEM_PARAMETER" MODIFY ("ID" CONSTRAINT "RM_SYSTEM_PARAME_277_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_MAPPED_FILE_CLASS
--------------------------------------------------------

  ALTER TABLE "RM_MAPPED_FILE_CLASS" ADD CONSTRAINT "RM_MAPPED_FILE_CLASS_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_MAPPED_FILE_CLASS" ADD CONSTRAINT "RM_MAPPED_FILE_CLASS_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_MAPPED_FILE_CLASS" MODIFY ("VERSION" CONSTRAINT "RM_MAPPED_FILE_C_182_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MAPPED_FILE_CLASS" MODIFY ("STATUS" CONSTRAINT "RM_MAPPED_FILE_C_181_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MAPPED_FILE_CLASS" MODIFY ("ID" CONSTRAINT "RM_MAPPED_FILE_C_180_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_MENU
--------------------------------------------------------

  ALTER TABLE "RM_MENU" MODIFY ("MODULE" CONSTRAINT "RM_MENU_192_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MENU" MODIFY ("NAME" CONSTRAINT "RM_MENU_191_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MENU" MODIFY ("VERSION" CONSTRAINT "RM_MENU_190_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MENU" MODIFY ("STATUS" CONSTRAINT "RM_MENU_189_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MENU" MODIFY ("ID" CONSTRAINT "RM_MENU_188_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MENU" ADD CONSTRAINT "RM_MENU_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_ENGINEER_SKILL
--------------------------------------------------------

  ALTER TABLE "RM_ENGINEER_SKILL" ADD CONSTRAINT "RM_ENGINEER_SKILL_UQ" UNIQUE ("ENGINEER_ID", "SKILL_ID") ENABLE;
  ALTER TABLE "RM_ENGINEER_SKILL" MODIFY ("SKILL_ID" CONSTRAINT "RM_ENGINEER_SKIL_94_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_SKILL" MODIFY ("ENGINEER_ID" CONSTRAINT "RM_ENGINEER_SKIL_93_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_SKILL" MODIFY ("VERSION" CONSTRAINT "RM_ENGINEER_SKIL_92_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_SKILL" MODIFY ("STATUS" CONSTRAINT "RM_ENGINEER_SKIL_91_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_SKILL" MODIFY ("ID" CONSTRAINT "RM_ENGINEER_SKIL_90_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ENGINEER_SKILL" ADD CONSTRAINT "RM_ENGINEER_SKILL_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_LABOR_TYPE_PROVIDER
--------------------------------------------------------

  ALTER TABLE "RM_LABOR_TYPE_PROVIDER" ADD CONSTRAINT "RM_LABOR_TYPE_PROVIDER_UQ" UNIQUE ("LABOR_TYPE_ID", "PROVIDER_ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_WS_AUDIT_MASTER
--------------------------------------------------------

  ALTER TABLE "RM_WS_AUDIT_MASTER" ADD CONSTRAINT "RM_WS_AUDIT_MASTER_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_SHIPPING_CONT_WAR_MAT
--------------------------------------------------------

  ALTER TABLE "RM_SHIPPING_CONT_WAR_MAT" ADD CONSTRAINT "RM_SHIPPING_CONT_WAR_MAT_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_SHIPPING_CONT_WAR_MAT" MODIFY ("ID" CONSTRAINT "RM_SHIPPING_CONT_269_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_SEQUENCE_GENERATOR
--------------------------------------------------------

  ALTER TABLE "RM_SEQUENCE_GENERATOR" ADD CONSTRAINT "RM_SEQUENCE_GENERATOR_PK" PRIMARY KEY ("NAME") ENABLE;
  ALTER TABLE "RM_SEQUENCE_GENERATOR" MODIFY ("NAME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_JOB
--------------------------------------------------------

  ALTER TABLE "RM_JOB" ADD CONSTRAINT "RM_JOB_UQ" UNIQUE ("NAME") ENABLE;
  ALTER TABLE "RM_JOB" ADD CONSTRAINT "RM_JOB_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_JOB" MODIFY ("NAME" CONSTRAINT "RM_JOB_130_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB" MODIFY ("VERSION" CONSTRAINT "RM_JOB_129_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB" MODIFY ("STATUS" CONSTRAINT "RM_JOB_128_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_JOB" MODIFY ("ID" CONSTRAINT "RM_JOB_127_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_CALENDAR_INTERVAL
--------------------------------------------------------

  ALTER TABLE "RM_CALENDAR_INTERVAL" MODIFY ("CALENDAR_ID" CONSTRAINT "RM_CALENDAR_INTE_29_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR_INTERVAL" MODIFY ("OVER_WRITE_EXISTING" CONSTRAINT "RM_CALENDAR_INTE_28_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR_INTERVAL" MODIFY ("STATUS" CONSTRAINT "RM_CALENDAR_INTE_27_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR_INTERVAL" MODIFY ("ID" CONSTRAINT "RM_CALENDAR_INTE_26_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_CALENDAR_INTERVAL" ADD CONSTRAINT "RM_CALENDAR_INTERVAL_PK" PRIMARY KEY ("ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_ROLE_MENU
--------------------------------------------------------

  ALTER TABLE "RM_ROLE_MENU" ADD CONSTRAINT "RM_ROLE_MENU_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_ROLE_MENU" MODIFY ("ROLE_ID" CONSTRAINT "RM_ROLE_MENU_253_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROLE_MENU" MODIFY ("MENU_ID" CONSTRAINT "RM_ROLE_MENU_252_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROLE_MENU" MODIFY ("VERSION" CONSTRAINT "RM_ROLE_MENU_251_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROLE_MENU" MODIFY ("STATUS" CONSTRAINT "RM_ROLE_MENU_250_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_ROLE_MENU" MODIFY ("ID" CONSTRAINT "RM_ROLE_MENU_249_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table RM_MODULE_SYSTEM
--------------------------------------------------------

  ALTER TABLE "RM_MODULE_SYSTEM" MODIFY ("NAME" CONSTRAINT "RM_MODULE_SYSTEM_197_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MODULE_SYSTEM" MODIFY ("CODE_MESSAGE" CONSTRAINT "RM_MODULE_SYSTEM_196_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MODULE_SYSTEM" MODIFY ("VERSION" CONSTRAINT "RM_MODULE_SYSTEM_195_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MODULE_SYSTEM" MODIFY ("STATUS" CONSTRAINT "RM_MODULE_SYSTEM_194_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MODULE_SYSTEM" MODIFY ("ID" CONSTRAINT "RM_MODULE_SYSTEM_193_NOT_NULL" NOT NULL ENABLE);
  ALTER TABLE "RM_MODULE_SYSTEM" ADD CONSTRAINT "RM_MODULE_SYSTEM_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_MODULE_SYSTEM" ADD CONSTRAINT "RM_MODULE_SYSTEM_UQ" UNIQUE ("NAME") ENABLE;
--------------------------------------------------------
--  Constraints for Table RM_SHIPPING_TECHNICIAN
--------------------------------------------------------

  ALTER TABLE "RM_SHIPPING_TECHNICIAN" ADD CONSTRAINT "RM_SHIPPING_TECHNICIAN_PK" PRIMARY KEY ("ID") ENABLE;
  ALTER TABLE "RM_SHIPPING_TECHNICIAN" MODIFY ("ID" CONSTRAINT "RM_SHIPPING_TECH_271_NOT_NULL" NOT NULL ENABLE);
--------------------------------------------------------
--  Ref Constraints for Table RM_ASSIGNMENT
--------------------------------------------------------

  ALTER TABLE "RM_ASSIGNMENT" ADD CONSTRAINT "RM_ASSIGNMENT_COUNTRY_FK" FOREIGN KEY ("COUNTRY_ID")
	  REFERENCES "RM_COUNTRY" ("ID") ENABLE;
  ALTER TABLE "RM_ASSIGNMENT" ADD CONSTRAINT "RM_ASSIGNMENT_NON_AVAILAB_FK" FOREIGN KEY ("NON_AVAILABILITY_TYPE_ID")
	  REFERENCES "RM_NON_AVAILABILITY_TYPE" ("ID") ENABLE;
  ALTER TABLE "RM_ASSIGNMENT" ADD CONSTRAINT "RM_ASSIGNMENT_TASK_FK" FOREIGN KEY ("TASK_ID")
	  REFERENCES "RM_TASK" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_ASSIGNMENT_ENGINEER
--------------------------------------------------------

  ALTER TABLE "RM_ASSIGNMENT_ENGINEER" ADD CONSTRAINT "RM_ASSIGNMENT_E_ASSIGNMENT_FK" FOREIGN KEY ("ASSIGNMENT_ID")
	  REFERENCES "RM_ASSIGNMENT" ("ID") ENABLE;
  ALTER TABLE "RM_ASSIGNMENT_ENGINEER" ADD CONSTRAINT "RM_ASSIGNMENT_E_ENGINEER_FK" FOREIGN KEY ("ENGINEER_ID")
	  REFERENCES "RM_ENGINEER" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_ASYNC_REPORT
--------------------------------------------------------

  ALTER TABLE "RM_ASYNC_REPORT" ADD CONSTRAINT "RM_ASYNC_REPORT_USER_FK" FOREIGN KEY ("USER_ID")
	  REFERENCES "RM_USER" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_CALENDAR
--------------------------------------------------------

  ALTER TABLE "RM_CALENDAR" ADD CONSTRAINT "RM_CALENDAR_CALENDAR_FK" FOREIGN KEY ("BASE_CALENDAR")
	  REFERENCES "RM_CALENDAR" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_CALENDAR_INTERVAL
--------------------------------------------------------

  ALTER TABLE "RM_CALENDAR_INTERVAL" ADD CONSTRAINT "RM_CALENDAR_INT_CALENDAR_FK" FOREIGN KEY ("CALENDAR_ID")
	  REFERENCES "RM_CALENDAR" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_CLOSING_REASON
--------------------------------------------------------

  ALTER TABLE "RM_CLOSING_REASON" ADD CONSTRAINT "RM_CLOSING_REAS_CLOSING_REA_FK" FOREIGN KEY ("CLOSING_REASON_TYPE")
	  REFERENCES "RM_CLOSING_REASON_TYPE" ("ID") ENABLE;
  ALTER TABLE "RM_CLOSING_REASON" ADD CONSTRAINT "RM_CLOSING_REAS_TASK_TYPE_FK" FOREIGN KEY ("PARENT_TASK_TYPE")
	  REFERENCES "RM_TASK_TYPE" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_CONFIGURATION_AUDIT
--------------------------------------------------------

  ALTER TABLE "RM_CONFIGURATION_AUDIT" ADD CONSTRAINT "RM_CONFIGURATIO_CLASS_CONFI_FK" FOREIGN KEY ("ENTITY")
	  REFERENCES "RM_CLASS_CONFIG_AUDIT" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_DETAIL_CONFIG_AUDIT
--------------------------------------------------------

  ALTER TABLE "RM_DETAIL_CONFIG_AUDIT" ADD CONSTRAINT "RM_DETAIL_CONFI_CONFIGURATI_FK" FOREIGN KEY ("CONFIGURATION_AUDIT_ID")
	  REFERENCES "RM_CONFIGURATION_AUDIT" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_DISTRICT
--------------------------------------------------------

  ALTER TABLE "RM_DISTRICT" ADD CONSTRAINT "RM_DISTRICT_COUNTRY_FK" FOREIGN KEY ("COUNTRY_ID")
	  REFERENCES "RM_COUNTRY" ("ID") ENABLE;
  ALTER TABLE "RM_DISTRICT" ADD CONSTRAINT "RM_DISTRICT_DISTRICT_FK" FOREIGN KEY ("ID_PARENT_DISTRICT")
	  REFERENCES "RM_DISTRICT" ("ID") ENABLE;
  ALTER TABLE "RM_DISTRICT" ADD CONSTRAINT "RM_DISTRICT_REGION_FK" FOREIGN KEY ("REGION_PARENT")
	  REFERENCES "RM_REGION" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_ENGINEER
--------------------------------------------------------

  ALTER TABLE "RM_ENGINEER" ADD CONSTRAINT "RM_ENGINEER_AREA_FK" FOREIGN KEY ("AREA_ID")
	  REFERENCES "RM_AREA" ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER" ADD CONSTRAINT "RM_ENGINEER_CALENDAR_FK" FOREIGN KEY ("CALENDAR_ID")
	  REFERENCES "RM_CALENDAR" ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER" ADD CONSTRAINT "RM_ENGINEER_COUNTRY_FK" FOREIGN KEY ("COUNTRY_ID")
	  REFERENCES "RM_COUNTRY" ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER" ADD CONSTRAINT "RM_ENGINEER_DISTRICT_FK" FOREIGN KEY ("DISTRICT_ID")
	  REFERENCES "RM_DISTRICT" ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER" ADD CONSTRAINT "RM_ENGINEER_ENGINEER_PO_FK" FOREIGN KEY ("ENGINEER_POSITION_ID")
	  REFERENCES "RM_ENGINEER_POSITION" ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER" ADD CONSTRAINT "RM_ENGINEER_ENGINEER_ST_FK" FOREIGN KEY ("ENGINEER_STATUS_ID")
	  REFERENCES "RM_ENGINEER_STATUS" ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER" ADD CONSTRAINT "RM_ENGINEER_ENGINEER_TY_FK" FOREIGN KEY ("ENGINEER_TYPE_ID")
	  REFERENCES "RM_ENGINEER_TYPE" ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER" ADD CONSTRAINT "RM_ENGINEER_PROVIDER_FK" FOREIGN KEY ("PROVIDER_ID")
	  REFERENCES "RM_PROVIDER" ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER" ADD CONSTRAINT "RM_ENGINEER_REGION_FK" FOREIGN KEY ("REGION_ID")
	  REFERENCES "RM_REGION" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_ENGINEER_DISTRICT
--------------------------------------------------------

  ALTER TABLE "RM_ENGINEER_DISTRICT" ADD CONSTRAINT "RM_ENGINEER_DIS_DISTRICT_FK" FOREIGN KEY ("DISTRICT_ID")
	  REFERENCES "RM_DISTRICT" ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER_DISTRICT" ADD CONSTRAINT "RM_ENGINEER_DIS_ENGINEER_FK" FOREIGN KEY ("ENGINEER_ID")
	  REFERENCES "RM_ENGINEER" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_ENGINEER_SKILL
--------------------------------------------------------

  ALTER TABLE "RM_ENGINEER_SKILL" ADD CONSTRAINT "RM_ENGINEER_SKI_ENGINEER_FK" FOREIGN KEY ("ENGINEER_ID")
	  REFERENCES "RM_ENGINEER" ("ID") ENABLE;
  ALTER TABLE "RM_ENGINEER_SKILL" ADD CONSTRAINT "RM_ENGINEER_SKI_SKILL_FK" FOREIGN KEY ("SKILL_ID")
	  REFERENCES "RM_SKILL" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_FIELD_CONFIGURATION
--------------------------------------------------------

  ALTER TABLE "RM_FIELD_CONFIGURATION" ADD CONSTRAINT "RM_FIELD_CONFIG_ROW_CONFIGU_FK" FOREIGN KEY ("ROW_CONFIGURATION_ID")
	  REFERENCES "RM_ROW_CONFIGURATION" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_JOB
--------------------------------------------------------

  ALTER TABLE "RM_JOB" ADD CONSTRAINT "RM_JOB_JOB_CLASS_FK" FOREIGN KEY ("JOB_CLASS_ID")
	  REFERENCES "RM_JOB_CLASS" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_JOB_BATCH
--------------------------------------------------------

  ALTER TABLE "RM_JOB_BATCH" ADD CONSTRAINT "RM_JOB_BATCH_JOB_FK" FOREIGN KEY ("JOB_ID")
	  REFERENCES "RM_JOB" ("ID") ENABLE;
  ALTER TABLE "RM_JOB_BATCH" ADD CONSTRAINT "RM_JOB_BATCH_JOB_GROUP_FK" FOREIGN KEY ("JOB_GROUP_ID")
	  REFERENCES "RM_JOB_GROUP" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_JOB_LOG
--------------------------------------------------------

  ALTER TABLE "RM_JOB_LOG" ADD CONSTRAINT "RM_JOB_LOG_JOB_FK" FOREIGN KEY ("JOB_ID")
	  REFERENCES "RM_JOB" ("ID") ENABLE;
  ALTER TABLE "RM_JOB_LOG" ADD CONSTRAINT "RM_JOB_LOG_JOB_GROUP_FK" FOREIGN KEY ("JOB_GROUP_ID")
	  REFERENCES "RM_JOB_GROUP" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_JOB_PARAMETER
--------------------------------------------------------

  ALTER TABLE "RM_JOB_PARAMETER" ADD CONSTRAINT "RM_JOB_PARAMETE_JOB_FK" FOREIGN KEY ("JOB_BATCH_ID")
	  REFERENCES "RM_JOB" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_LABOR
--------------------------------------------------------

  ALTER TABLE "RM_LABOR" ADD CONSTRAINT "RM_LABOR_ENGINEER_FK" FOREIGN KEY ("ENGINEER_ID")
	  REFERENCES "RM_ENGINEER" ("ID") ENABLE;
  ALTER TABLE "RM_LABOR" ADD CONSTRAINT "RM_LABOR_LABOR_TYPE_FK" FOREIGN KEY ("LABOR_TYPE_ID")
	  REFERENCES "RM_LABOR_TYPE" ("ID") ENABLE;
  ALTER TABLE "RM_LABOR" ADD CONSTRAINT "RM_LABOR_PROVIDER_FK" FOREIGN KEY ("PROVIDER_ID")
	  REFERENCES "RM_PROVIDER" ("ID") ENABLE;
  ALTER TABLE "RM_LABOR" ADD CONSTRAINT "RM_LABOR_TASK_FK" FOREIGN KEY ("TASK_ID")
	  REFERENCES "RM_TASK" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_LABOR_TYPE_PROVIDER
--------------------------------------------------------

  ALTER TABLE "RM_LABOR_TYPE_PROVIDER" ADD CONSTRAINT "RM_LABOR_TYPE_P_LABOR_TYPE_FK" FOREIGN KEY ("LABOR_TYPE_ID")
	  REFERENCES "RM_LABOR_TYPE" ("ID") ENABLE;
  ALTER TABLE "RM_LABOR_TYPE_PROVIDER" ADD CONSTRAINT "RM_LABOR_TYPE_P_PROVIDER_FK" FOREIGN KEY ("PROVIDER_ID")
	  REFERENCES "RM_PROVIDER" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_LABOR_TYPE_TASK_TYPE_CAT
--------------------------------------------------------

  ALTER TABLE "RM_LABOR_TYPE_TASK_TYPE_CAT" ADD CONSTRAINT "RM_LABOR_TYPE_T_LABOR_TYPE_FK" FOREIGN KEY ("LABOR_TYPE_ID")
	  REFERENCES "RM_LABOR_TYPE" ("ID") ENABLE;
  ALTER TABLE "RM_LABOR_TYPE_TASK_TYPE_CAT" ADD CONSTRAINT "RM_LABOR_TYPE_T_TASK_TYPE_C_FK" FOREIGN KEY ("TASK_TYPE_CAT_ID")
	  REFERENCES "RM_TASK_TYPE_CATEGORY" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_LOCATION
--------------------------------------------------------

  ALTER TABLE "RM_LOCATION" ADD CONSTRAINT "RM_LOCATION_AREA_FK" FOREIGN KEY ("ID_AREA")
	  REFERENCES "RM_AREA" ("ID") ENABLE;
  ALTER TABLE "RM_LOCATION" ADD CONSTRAINT "RM_LOCATION_DISTRICT_FK" FOREIGN KEY ("ID_DISTRICT")
	  REFERENCES "RM_DISTRICT" ("ID") ENABLE;
  ALTER TABLE "RM_LOCATION" ADD CONSTRAINT "RM_LOCATION_NODE_FK" FOREIGN KEY ("ID_NODE")
	  REFERENCES "RM_NODE" ("ID") ENABLE;
  ALTER TABLE "RM_LOCATION" ADD CONSTRAINT "RM_LOCATION_REGION_FK" FOREIGN KEY ("ID_REGION")
	  REFERENCES "RM_REGION" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_LOG_AUDIT
--------------------------------------------------------

  ALTER TABLE "RM_LOG_AUDIT" ADD CONSTRAINT "RM_LOG_AUDIT_CLASS_CONFI_FK" FOREIGN KEY ("ENTITY")
	  REFERENCES "RM_CLASS_CONFIG_AUDIT" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_MENU
--------------------------------------------------------

  ALTER TABLE "RM_MENU" ADD CONSTRAINT "RM_MENU_ACTION_MENU_FK" FOREIGN KEY ("ACTION")
	  REFERENCES "RM_ACTION_MENU" ("ID") ENABLE;
  ALTER TABLE "RM_MENU" ADD CONSTRAINT "RM_MENU_MENU_FK" FOREIGN KEY ("ID_PARENT_MENU")
	  REFERENCES "RM_MENU" ("ID") ENABLE;
  ALTER TABLE "RM_MENU" ADD CONSTRAINT "RM_MENU_MODULE_SYST_FK" FOREIGN KEY ("MODULE")
	  REFERENCES "RM_MODULE_SYSTEM" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_PASSWORD
--------------------------------------------------------

  ALTER TABLE "RM_PASSWORD" ADD CONSTRAINT "RM_PASSWORD_USER_FK" FOREIGN KEY ("USER_ID")
	  REFERENCES "RM_USER" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_PERMISSION
--------------------------------------------------------

  ALTER TABLE "RM_PERMISSION" ADD CONSTRAINT "RM_PERMISSION_ROLE_MENU_FK" FOREIGN KEY ("ROLE_MENU_ID")
	  REFERENCES "RM_ROLE_MENU" ("ID") ENABLE;
  ALTER TABLE "RM_PERMISSION" ADD CONSTRAINT "RM_PERMISSION_USER_FK" FOREIGN KEY ("USER_ID")
	  REFERENCES "RM_USER" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_PROVIDER
--------------------------------------------------------

  ALTER TABLE "RM_PROVIDER" ADD CONSTRAINT "RM_PROVIDER_COUNTRY_FK" FOREIGN KEY ("COUNTRY")
	  REFERENCES "RM_COUNTRY" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_REGION
--------------------------------------------------------

  ALTER TABLE "RM_REGION" ADD CONSTRAINT "RM_REGION_AREA_FK" FOREIGN KEY ("AREA_PARENT")
	  REFERENCES "RM_AREA" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_RELATION_SUP_PRO
--------------------------------------------------------

  ALTER TABLE "RM_RELATION_SUP_PRO" ADD CONSTRAINT "RM_RELATION_PROVIDER_FK" FOREIGN KEY ("PROVIDER_ID")
	  REFERENCES "RM_PROVIDER" ("ID") ENABLE;
  ALTER TABLE "RM_RELATION_SUP_PRO" ADD CONSTRAINT "RM_RELATION_SUP_PROVIDER_FK" FOREIGN KEY ("SUPERVISOR_ID")
	  REFERENCES "RM_PROVIDER" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_ROLE_MENU
--------------------------------------------------------

  ALTER TABLE "RM_ROLE_MENU" ADD CONSTRAINT "RM_ROLE_MENU_MENU_FK" FOREIGN KEY ("MENU_ID")
	  REFERENCES "RM_MENU" ("ID") ENABLE;
  ALTER TABLE "RM_ROLE_MENU" ADD CONSTRAINT "RM_ROLE_MENU_ROLE_FK" FOREIGN KEY ("ROLE_ID")
	  REFERENCES "RM_ROLE" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_ROW_CONFIGURATION
--------------------------------------------------------

  ALTER TABLE "RM_ROW_CONFIGURATION" ADD CONSTRAINT "RM_ROW_CONFIGUR_FILE_CONFIG_FK" FOREIGN KEY ("FILE_CONFIGURATION_ID")
	  REFERENCES "RM_FILE_CONFIGURATION" ("ID") ENABLE;
  ALTER TABLE "RM_ROW_CONFIGURATION" ADD CONSTRAINT "RM_ROW_CONFIGUR_MAPPED_FILE_FK" FOREIGN KEY ("MAPPED_FILE_CLASS_ID")
	  REFERENCES "RM_MAPPED_FILE_CLASS" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_SERVICE_PARAM_SYNC
--------------------------------------------------------

  ALTER TABLE "RM_SERVICE_PARAM_SYNC" ADD CONSTRAINT "RM_SERVICE_PARA_SERVICE_SYN_FK" FOREIGN KEY ("SERVICE_SYNC_ID")
	  REFERENCES "RM_SERVICE_SYNC" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_SHIPPING_CONT_WAR_MAT
--------------------------------------------------------

  ALTER TABLE "RM_SHIPPING_CONT_WAR_MAT" ADD CONSTRAINT "RM_SHIPPING_CON_SHIPPING_PR_FK" FOREIGN KEY ("SHIPPING_PROVIDER_ID")
	  REFERENCES "RM_SHIPPING_PROVIDER" ("ID") ENABLE;
  ALTER TABLE "RM_SHIPPING_CONT_WAR_MAT" ADD CONSTRAINT "RM_SHIPPING_CON_WAREHOUSE_M_FK" FOREIGN KEY ("WAREHOUSE_MATERIAL_ID")
	  REFERENCES "RM_WAREHOUSE_MATERIAL" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_SHIPPING_PROVIDER
--------------------------------------------------------

  ALTER TABLE "RM_SHIPPING_PROVIDER" ADD CONSTRAINT "RM_SHIPPING_PROVIDER_FK2" FOREIGN KEY ("WAREHOUSE_SUPERVISOR_ID")
	  REFERENCES "RM_PROVIDER" ("ID") ENABLE;
  ALTER TABLE "RM_SHIPPING_PROVIDER" ADD CONSTRAINT "RM_SHIPPING_PRO_PROVIDER_FK" FOREIGN KEY ("PROVIDER_CONTRACTOR_ID")
	  REFERENCES "RM_PROVIDER" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_SHIPPING_TECHNICIAN
--------------------------------------------------------

  ALTER TABLE "RM_SHIPPING_TECHNICIAN" ADD CONSTRAINT "RM_SHIPPING_TEC_ENGINEER_FK" FOREIGN KEY ("WAREHOUSE_TECHNICIAN_ID")
	  REFERENCES "RM_ENGINEER" ("ID") ENABLE;
  ALTER TABLE "RM_SHIPPING_TECHNICIAN" ADD CONSTRAINT "RM_SHIPPING_TEC_PROVIDER_FK" FOREIGN KEY ("WAREHOUSE_SUPERVISOR_ID")
	  REFERENCES "RM_PROVIDER" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_SHIP_TECHNICIAN_MATERIAL
--------------------------------------------------------

  ALTER TABLE "RM_SHIP_TECHNICIAN_MATERIAL" ADD CONSTRAINT "RM_SHIP_TECHNIC_SHIPPING_TE_FK" FOREIGN KEY ("SHIPPING_TECHNICIAN_ID")
	  REFERENCES "RM_SHIPPING_TECHNICIAN" ("ID") ENABLE;
  ALTER TABLE "RM_SHIP_TECHNICIAN_MATERIAL" ADD CONSTRAINT "RM_SHIP_TECHNIC_WAREHOUSE_M_FK" FOREIGN KEY ("WAREHOUSE_MATERIAL_ID")
	  REFERENCES "RM_WAREHOUSE_MATERIAL" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_TASK
--------------------------------------------------------

  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_CALENDAR_FK" FOREIGN KEY ("CALENDAR_ID")
	  REFERENCES "RM_CALENDAR" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_CLOSING_2_FK" FOREIGN KEY ("REJECTION_REASON")
	  REFERENCES "RM_CLOSING_REASON" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_CLOSING_3_FK" FOREIGN KEY ("INCOMPLETE_REASON")
	  REFERENCES "RM_CLOSING_REASON" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_CLOSING_REA_FK" FOREIGN KEY ("CANCELLATION_REASON")
	  REFERENCES "RM_CLOSING_REASON" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_CONTRACT_TY_FK" FOREIGN KEY ("CONTRACT_TYPE")
	  REFERENCES "RM_CONTRACT_TYPE" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_COUNTRY_FK" FOREIGN KEY ("COUNTRY_ID")
	  REFERENCES "RM_COUNTRY" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_DISTRICT_FK" FOREIGN KEY ("DISTRICT")
	  REFERENCES "RM_DISTRICT" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_ENGINEER_TY_FK" FOREIGN KEY ("ENGINEER_TYPE")
	  REFERENCES "RM_ENGINEER_TYPE" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_REGION_FK" FOREIGN KEY ("REGION")
	  REFERENCES "RM_REGION" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_TASK_STATUS_FK" FOREIGN KEY ("TASK_STATUS")
	  REFERENCES "RM_TASK_STATUS" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_TASK_TYPE_C_FK" FOREIGN KEY ("TASK_TYPE_CATEGORY")
	  REFERENCES "RM_TASK_TYPE_CATEGORY" ("ID") ENABLE;
  ALTER TABLE "RM_TASK" ADD CONSTRAINT "RM_TASK_TASK_TYPE_FK" FOREIGN KEY ("TASK_TYPE")
	  REFERENCES "RM_TASK_TYPE" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_TASK_ENGINEER
--------------------------------------------------------

  ALTER TABLE "RM_TASK_ENGINEER" ADD CONSTRAINT "RM_TASK_ENGINEE_ENGINEER_FK" FOREIGN KEY ("ENGINEER_ID")
	  REFERENCES "RM_ENGINEER" ("ID") ENABLE;
  ALTER TABLE "RM_TASK_ENGINEER" ADD CONSTRAINT "RM_TASK_ENGINEE_TASK_ENGINE_FK" FOREIGN KEY ("RM_TASK_ENGINEER_LIST_ID")
	  REFERENCES "RM_TASK_ENGINEER_LIST" ("ID") ENABLE;
  ALTER TABLE "RM_TASK_ENGINEER" ADD CONSTRAINT "RM_TASK_ENGINEE_TASK_FK" FOREIGN KEY ("TASK_ID")
	  REFERENCES "RM_TASK" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_TASK_SKILL
--------------------------------------------------------

  ALTER TABLE "RM_TASK_SKILL" ADD CONSTRAINT "RM_TASK_SKILL_SKILL_FK" FOREIGN KEY ("SKILL_ID")
	  REFERENCES "RM_SKILL" ("ID") ENABLE;
  ALTER TABLE "RM_TASK_SKILL" ADD CONSTRAINT "RM_TASK_SKILL_TASK_FK" FOREIGN KEY ("TASK_ID")
	  REFERENCES "RM_TASK" ("ID") ENABLE;
  ALTER TABLE "RM_TASK_SKILL" ADD CONSTRAINT "RM_TASK_SKILL_TASK_SKILL__FK" FOREIGN KEY ("TASK_SKILL_LIST_ID")
	  REFERENCES "RM_TASK_SKILL_LIST" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_TASK_TYPE
--------------------------------------------------------

  ALTER TABLE "RM_TASK_TYPE" ADD CONSTRAINT "RM_TASK_TYPE_TASK_TYPE_C_FK" FOREIGN KEY ("TYPE_CATEGORY_ID")
	  REFERENCES "RM_TASK_TYPE_CATEGORY" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_TASK_TYPE_MATERIAL
--------------------------------------------------------

  ALTER TABLE "RM_TASK_TYPE_MATERIAL" ADD CONSTRAINT "RM_TASK_TYPE_MA_MATERIAL_FK" FOREIGN KEY ("MATERIAL_ID")
	  REFERENCES "RM_MATERIAL" ("ID") ENABLE;
  ALTER TABLE "RM_TASK_TYPE_MATERIAL" ADD CONSTRAINT "RM_TASK_TYPE_MA_TASK_TYPE_FK" FOREIGN KEY ("TASK_TYPE_ID")
	  REFERENCES "RM_TASK_TYPE" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_TASK_TYPE_SKILL
--------------------------------------------------------

  ALTER TABLE "RM_TASK_TYPE_SKILL" ADD CONSTRAINT "RM_TASK_TYPE_SK_SKILL_FK" FOREIGN KEY ("SKILL_ID")
	  REFERENCES "RM_SKILL" ("ID") ENABLE;
  ALTER TABLE "RM_TASK_TYPE_SKILL" ADD CONSTRAINT "RM_TASK_TYPE_SK_TASK_TYPE_FK" FOREIGN KEY ("TASK_TYPE_ID")
	  REFERENCES "RM_TASK_TYPE" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_USER_ROLE
--------------------------------------------------------

  ALTER TABLE "RM_USER_ROLE" ADD CONSTRAINT "RM_USER_ROLE_ROLE_FK" FOREIGN KEY ("ROLE_ID")
	  REFERENCES "RM_ROLE" ("ID") ENABLE;
  ALTER TABLE "RM_USER_ROLE" ADD CONSTRAINT "RM_USER_ROLE_USER_FK" FOREIGN KEY ("USER_ID")
	  REFERENCES "RM_USER" ("ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table RM_WAREHOUSE_MATERIAL
--------------------------------------------------------

  ALTER TABLE "RM_WAREHOUSE_MATERIAL" ADD CONSTRAINT "RM_WAREHOUSE_MATERIAL_FK2" FOREIGN KEY ("PROVIDER_OWNER")
	  REFERENCES "RM_PROVIDER" ("ID") ENABLE;
  ALTER TABLE "RM_WAREHOUSE_MATERIAL" ADD CONSTRAINT "RM_WAREHOUSE_MA_PROVIDER_FK" FOREIGN KEY ("SUPERVISOR_OWNER")
	  REFERENCES "RM_PROVIDER" ("ID") ENABLE;
