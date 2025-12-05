--------------------------------------------------------
--  DDL for View RM_VW_TASK_JOIN
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "RM_VW_TASK_JOIN" ("OT_ID", "OT_NUMBER", "OT_OPEN_DATE", "OT_FINISH_DATE", "OT_CUSTOMER_CODE", "OT_CUSTOMER_NAME", "OT_CUSTOMER_ADDRESS", "OT_REGION_ID", "OT_DISTRICT_ID", "OT_DISTRICT_NAME", "OT_NODE_ID", "OT_NODE_NAME", "OT_TYPE_CATEGORY_ID", "OT_TYPE_CATEGORY", "OT_TYPE_ID", "OT_TYPE", "OT_CRM_DESCRIPTION", "OT_TASK_STATUS", "OT_CUSTOM_SEAL", "OT_CODE_BOBINA_1", "OT_CODE_BOBINA_2", "OT_CLIC_COMMENT", "OT_DESCRIPTION", "OT_START_ASSIGNMENT", "OT_FINISH_ASSIGNMENT", "OT_INCOMPLETE_REASON", "OT_SOLUTION_REASON", "OT_CANCELL_REASON", "OT_REJECT_REASON", "OT_CLOSING_REASON", "VERSION", "STATUS") AS 
  SELECT t.ID                                                                 AS ot_id,
  t.call_id                                                                 AS ot_number,
  t.open_date                                                               AS ot_open_date,
  decode(t.display_status, 
          'Finalizada', t.display_assignment_finish,
		      'Cancelado', t.cancellation_date,
          'Incompleto', t.last_status_update,
          NULL)                                                             AS ot_finish_date,
  t.mc_customer_code                                                        AS ot_customer_code,
  t.customer                                                                AS ot_customer_name,
  t.mc_billing_account_info                                                 AS ot_customer_address,
  t.region                                                                  AS ot_region_id,
  d.id                                                                      AS ot_district_id,
  d.name                                                                    AS ot_district_name,
  n.id                                                                      AS ot_node_id,
  n.name                                                                    AS ot_node_name,
  tc.id                                                                     AS ot_type_category_id,
  tc.name                                                                   AS ot_type_category,
  tt.id                                                                     AS ot_type_id,
  tt.name                                                                   AS ot_type,
  t.comment_task                                                            AS ot_crm_description,
  t.display_status                                                          AS ot_task_status,
  t.custom_seal                                                             AS ot_custom_seal,
  t.code_bobina1                                                            AS ot_code_bobina_1,
  t.code_bobina2                                                            AS ot_code_bobina_2,
  t.mc_comment                                                              AS ot_clic_comment,
  t.mc_work_package_description                                             AS ot_description,
  t.display_assignment_start                                                AS ot_start_assignment,
  t.display_assignment_finish                                               AS ot_finish_assignment,
  ir.name                                                                   AS ot_incomplete_reason,
  sr.name                                                                   AS ot_solution_reason,
  cr.name                                                                   AS ot_cancell_reason,
  rr.name                                                                   AS ot_reject_reason,
  nvl2(t.solution_reason, sr.name, 
	   nvl2(t.cancellation_reason,cr.name, 
	   nvl2(t.rejection_reason, rr.name, 
	   null)) )                                                               AS ot_closing_reason,
  t.version                                                                 AS version,
  t.status                                                                  AS status
FROM rm_task t
JOIN rm_district d
ON(t.district=d.ID)
LEFT OUTER JOIN rm_node n
ON(t.longitude = n.longitude and t.latitude = n.latitude and n.status = 'ACTIVE') 
JOIN rm_task_type_category tc
ON(t.task_type_category = tc.ID)
JOIN rm_task_type tt
ON(t.task_type = tt.ID)
LEFT OUTER JOIN rm_closing_reason ir
ON(t.incomplete_reason=ir.ID)
LEFT OUTER JOIN rm_closing_reason sr
ON(t.solution_reason = sr.ID)
LEFT OUTER JOIN rm_closing_reason cr
ON(t.cancellation_reason = cr.ID)
LEFT OUTER JOIN rm_closing_reason rr
ON(t.rejection_reason = rr.ID)
ORDER BY ot_open_date DESC;

   COMMENT ON TABLE "RM_VW_TASK_JOIN"  IS '
-------------------------------------------------------------------------------------
 Name: RM_VW_TASK_JOIN
 Description: The RM_VW_TASK_JOIN allows query the information of the 
                     OTs and Join with RM_VW_MATERIAL_TASK and join with
                     RM_VW_LABOR_TASK
 Version: 20170309 Phase III CC003

 MODIFICATION HISTORY
 Person           Date                Comments
 ---------      ------------       --------------------------------------------------
 jperez          20170309          Creation View for AR Phase III CC003
 
-------------------------------------------------------------------------------------''';
--------------------------------------------------------
--  DDL for View RM_VW_LABOR_TASK
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "RM_VW_LABOR_TASK" ("LABOR_ID", "LABOR_ENGINEER_ID", "OT_CLIC_ENGINEER_ID", "OT_ENGINEER_NAME", "OT_PROVIDER_ID", "OT_PROVIDER_NAME", "OT_NUMBER", "OT_OPEN_DATE", "OT_CUSTOMER_CODE", "OT_CUSTOMER_NAME", "OT_CUSTOMER_ADDRESS", "OT_DISTRICT_ID", "OT_REGION_ID", "OT_DISTRICT_NAME", "OT_NODE_ID", "OT_NODE_NAME", "OT_TYPE_CATEGORY_ID", "OT_TYPE_CATEGORY", "OT_TYPE_ID", "OT_TYPE", "OT_CRM_DESCRIPTION", "OT_TASK_STATUS", "OT_CLIC_COMMENT", "OT_DESCRIPTION", "OT_CLOSING_REASON", "OT_INCOMPLETE_REASON", "OT_FINISH_DATE", "LABOR_CODE", "LABOR_DESCRIPTION", "LABOR_UNITARY_PRICE", "LABOR_QUANTITY", "LABOR_TOTAL_PRICE", "LABOR_CREATION_DATE", "STATUS", "VERSION") AS 
  SELECT l.id               AS labor_id,
  e.id                    AS labor_engineer_id,
  e.engineer_id           AS ot_clic_engineer_id,
  e.name                  AS ot_engineer_name,
  p.id                    AS ot_provider_id,
  p.name                  AS ot_provider_name,
  vt.ot_number            AS ot_number,
  vt.ot_open_date         AS ot_open_date,
  vt.ot_customer_code     AS ot_customer_code,
  vt.ot_customer_name     AS ot_customer_name,
  vt.ot_customer_address  AS ot_customer_address,
  vt.ot_district_id       AS ot_district_id,
  vt.ot_region_id         AS ot_region_id,
  vt.ot_district_name     AS ot_district_name,
  vt.ot_node_id           AS ot_node_id,
  vt.ot_node_name         AS ot_node_name,
  vt.ot_type_category_id  AS ot_type_category_id,
  vt.ot_type_category     AS ot_type_category,
  vt.ot_type_id           AS ot_type_id,
  vt.ot_type              AS ot_type,
  vt.ot_crm_description   AS ot_crm_description,
  vt.ot_task_status       AS ot_task_status,
  vt.ot_clic_comment      AS ot_clic_comment,
  vt.ot_description       AS ot_description,
  vt.ot_closing_reason    AS ot_closing_reason,
  vt.ot_incomplete_reason AS ot_incomplete_reason,
  vt.ot_finish_date       AS ot_finish_date,
  t.code                  AS labor_code,
  t.description           AS labor_description,
  t.price                 AS labor_unitary_price,
  l.quantity              AS labor_quantity,
  (t.price*l.quantity)    AS labor_total_price,
  l.creation_date         AS labor_creation_date,
  l.status                AS status,
  l.version               AS version
FROM rm_labor l
JOIN rm_labor_type t
ON(l.labor_type_id=t.ID)
JOIN rm_vw_task_join vt
ON(l.task_id=vt.ot_id)
JOIN rm_engineer e
ON(l.engineer_id = e.id)
JOIN rm_provider p
ON(e.provider_id = p.id);

   COMMENT ON TABLE "RM_VW_LABOR_TASK"  IS '
-------------------------------------------------------------------------------------
 Name: RM_VW_LABOR_TASK
 Description: The RM_VW_LABOR_TASK allows query the information 
                    of the consumed Labors and OTs, such as status, 
                    engineers, basic information, etc
 Version: 20170309 Phase III CC003

 MODIFICATION HISTORY
 Person          Date                                 Comments
 ---------         ------------                         --------------------------------------------------
 jperez           20170309                         Creation View for AR Phase III CC003
 jhernandezo 20170917                         Implementation Entity
-------------------------------------------------------------------------------------';
--------------------------------------------------------
--  DDL for View RM_VW_MATERIAL_TASK
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "RM_VW_MATERIAL_TASK" ("MATERIAL_ID", "OT_NUMBER", "OT_OPEN_DATE", "OT_FINISH_DATE", "OT_START_ASSIGNMENT", "OT_CUSTOMER_CODE", "OT_CUSTOMER_NAME", "OT_CUSTOMER_ADDRESS", "OT_DISTRICT_ID", "OT_REGION_ID", "OT_DISTRICT_NAME", "OT_NODE_ID", "OT_NODE_NAME", "OT_TYPE_CATEGORY_ID", "OT_TYPE_CATEGORY", "OT_TYPE_ID", "OT_TYPE", "OT_CRM_DESCRIPTION", "OT_TASK_STATUS", "OT_CUSTOM_SEAL", "OT_CODE_BOBINA1", "OT_CODE_BOBINA2", "OT_CLIC_COMMENT", "OT_DESCRIPTION", "OT_CLOSING_REASON", "OT_INCOMPLETE_REASON", "MATERIAL_CODE", "MATERIAL_TYPE", "MATERIAL_NAME", "MATERIAL_QUANTITY", "MATERIAL_SERIAL", "MATERIAL_STATUS", "MATERIAL_RETURN_STATUS", "MATERIAL_OWNER_TYPE", "MATERIAL_SUPERVISOR_ID", "MATERIAL_SUPERVISOR", "MATERIAL_PROVIDER_ID", "MATERIAL_PROVIDER", "MATERIAL_RM_ENGINEER_ID", "MATERIAL_CLIC_ENGINEER_ID", "MATERIAL_ENGINEER_NAME", "MATERIAL_OWNER_NAME", "STATUS", "VERSION") AS 
  SELECT m.id                AS material_id,
  t.ot_number              AS ot_number,
  t.ot_open_date           AS ot_open_date,
  t.ot_finish_date         AS ot_finish_date,
  t.ot_start_assignment    AS ot_start_assignment,
  t.ot_customer_code       AS ot_customer_code,
  t.ot_customer_name       AS ot_customer_name,
  t.ot_customer_address    AS ot_customer_address,
  t.ot_district_id         AS ot_district_id,
  t.ot_region_id           AS ot_region_id,
  t.ot_district_name       AS ot_district_name,
  t.ot_node_id             AS ot_node_id,
  t.ot_node_name           AS ot_node_name,
  t.ot_type_category_id    AS ot_type_category_id,
  t.ot_type_category       AS ot_type_category,
  t.ot_type_id             AS ot_type_id,
  t.ot_type                AS ot_type,
  t.ot_crm_description     AS ot_crm_description,
  t.ot_task_status         AS ot_task_status,
  t.ot_custom_seal         AS ot_custom_seal,
  t.ot_code_bobina_1       AS ot_code_bobina1,
  t.ot_code_bobina_2       AS ot_code_bobina2,
  t.ot_clic_comment        AS ot_clic_comment,
  t.ot_description         AS ot_description,
  t.ot_closing_reason      AS ot_closing_reason,
  t.ot_incomplete_reason   AS ot_incomplete_reason,
  m.code                   AS material_code,
  m.type                   AS material_type,
  m.name                   AS material_name,
  m.available              AS material_quantity,
  m.serial                 AS material_serial,
  m.material_status        AS material_status,
  m.material_return_status AS material_return_status,
  m.owner_type             AS material_owner_type,
  s.id                     AS material_supervisor_id,
  s.name                   AS material_supervisor,
  p.id                     AS material_provider_id,
  p.name                   AS material_provider,
  e.id                     AS material_rm_engineer_id,
  e.engineer_id            AS material_clic_engineer_id,
  e.name                   AS material_engineer_name,
  decode(m.owner_type,
    'WAREHOUSE_SUPERVISOR', s.name,
    'PROVIDER', p.name,
    'TECHNICIAN', e.name)  AS material_owner_name,
  m.status                 AS status,
  m.version                AS version
FROM rm_warehouse_material m
JOIN rm_provider s
ON(m.supervisor_owner = s.id)
LEFT OUTER JOIN rm_engineer e
ON(m.technician_owner = e.ID)
LEFT OUTER JOIN rm_provider p
ON(m.provider_owner=p.ID)
LEFT OUTER JOIN rm_vw_task_join t
ON(m.call_id     = t.ot_number)
WHERE m.status   = 'ACTIVE'
AND m.available != '0';

   COMMENT ON TABLE "RM_VW_MATERIAL_TASK"  IS '
-------------------------------------------------------------------------------------
 Name: RM_VW_MATERIAL_TASK
 Description: The RM_VW_MATERIAL_TASK allows query the information
                     of the Material in inventory of technician or provider and
                     of consume materials asociate con Task
 Version: 20170309 Phase III CC003

 MODIFICATION HISTORY
 Person           Date                Comments
 ---------      ------------       --------------------------------------------------
 jperez          20170309          Creation View for AR Phase III CC003
 
-------------------------------------------------------------------------------------''';

--------------------------------------------------------
--  DDL for View VW_GET_ASSIGNMENT
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "VW_GET_ASSIGNMENT" ("ID", "STATUS", "VERSION", "ABSENCE_REQUEST", "ASSIGNMENT_ENGINEERS", "ASSIGN_ID", "ASSIGNMENT_SOURCE", "BINARY_DATA", "CITY", "CITY_SUB_DIVISION", "CONTRACTOR_INDEX", "EXTERNAL_COMMENT", "EXTERNAL_REFERENCE_ID", "GIS_DATA_SOURCE", "IGNORE_IN_ROSTER", "INCLUDE_BREAK_DURATION", "IS_BREAK_INCLUDE", "IS_CREW_ASSIGNMENT", "KEY", "LATITUDE", "LOCATION", "LOGIC_POLICY", "LONGITUDE", "POST_CODE", "REVISION", "STATE", "STATE_SUB_DIVISION", "STREET", "WORK_AGREEMENT_ID", "COUNTRY_ID", "NON_AVAILABILITY_TYPE_ID", "TASK_ID", "FINISH_DATE", "START_DATE", "COMMENT_ASSIGMENT", "COUNTRY_ID_NAME", "NON_AVAILABILITY_TYPE_NAME") AS 
  SELECT
    RM_ASSIGNMENT.ID ID,
    RM_ASSIGNMENT.STATUS STATUS,
    RM_ASSIGNMENT.VERSION VERSION,
    RM_ASSIGNMENT.ABSENCE_REQUEST ABSENCE_REQUEST,
    RM_ASSIGNMENT.ASSIGNMENT_ENGINEERS ASSIGNMENT_ENGINEERS,
    RM_ASSIGNMENT.ASSIGN_ID ASSIGN_ID,
    RM_ASSIGNMENT.ASSIGNMENT_SOURCE ASSIGNMENT_SOURCE,
    RM_ASSIGNMENT.BINARY_DATA BINARY_DATA,
    RM_ASSIGNMENT.CITY CITY,
    RM_ASSIGNMENT.CITY_SUB_DIVISION CITY_SUB_DIVISION,
    RM_ASSIGNMENT.CONTRACTOR_INDEX CONTRACTOR_INDEX,
    RM_ASSIGNMENT.EXTERNAL_COMMENT EXTERNAL_COMMENT,
    RM_ASSIGNMENT.EXTERNAL_REFERENCE_ID EXTERNAL_REFERENCE_ID,
    RM_ASSIGNMENT.GIS_DATA_SOURCE GIS_DATA_SOURCE,
    RM_ASSIGNMENT.IGNORE_IN_ROSTER IGNORE_IN_ROSTER,
    RM_ASSIGNMENT.INCLUDE_BREAK_DURATION INCLUDE_BREAK_DURATION,
    RM_ASSIGNMENT.IS_BREAK_INCLUDE IS_BREAK_INCLUDE,
    RM_ASSIGNMENT.IS_CREW_ASSIGNMENT IS_CREW_ASSIGNMENT,
    RM_ASSIGNMENT.KEY KEY,
    RM_ASSIGNMENT.LATITUDE LATITUDE,
    RM_ASSIGNMENT.LOCATION LOCATION,
    RM_ASSIGNMENT.LOGIC_POLICY LOGIC_POLICY,
    RM_ASSIGNMENT.LONGITUDE LONGITUDE,
    RM_ASSIGNMENT.POST_CODE POST_CODE,
    RM_ASSIGNMENT.REVISION REVISION,
    RM_ASSIGNMENT.STATE STATE,
    RM_ASSIGNMENT.STATE_SUB_DIVISION STATE_SUB_DIVISION,
    RM_ASSIGNMENT.STREET STREET,
    RM_ASSIGNMENT.WORK_AGREEMENT_ID WORK_AGREEMENT_ID,
    RM_ASSIGNMENT.COUNTRY_ID COUNTRY_ID,
    RM_ASSIGNMENT.NON_AVAILABILITY_TYPE_ID NON_AVAILABILITY_TYPE_ID,
    RM_ASSIGNMENT.TASK_ID TASK_ID,
    RM_ASSIGNMENT.FINISH_DATE FINISH_DATE,
    RM_ASSIGNMENT.START_DATE START_DATE,
    RM_ASSIGNMENT.COMMENT_ASSIGMENT COMMENT_ASSIGMENT,
    RM_COUNTRY.NAME COUNTRY_ID_NAME,
    RM_NON_AVAILABILITY_TYPE.NAME NON_AVAILABILITY_TYPE_NAME
FROM
    RM_ASSIGNMENT,
    RM_ASSIGNMENT RM_ASSIGNMENT1 JOIN RM_COUNTRY ON RM_ASSIGNMENT1.COUNTRY_ID = RM_COUNTRY.ID,
    RM_ASSIGNMENT RM_ASSIGNMENT2 JOIN RM_NON_AVAILABILITY_TYPE ON RM_ASSIGNMENT2.NON_AVAILABILITY_TYPE_ID = RM_NON_AVAILABILITY_TYPE.ID
WHERE
    RM_ASSIGNMENT.ID = RM_ASSIGNMENT1.ID AND RM_ASSIGNMENT.ID = RM_ASSIGNMENT2.ID;
--------------------------------------------------------
--  DDL for View VW_GET_TASK
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "VW_GET_TASK" ("ID", "STATUS", "VERSION", "APPOINTMENT_FINISH", "APPOINTMENT_START", "BINARY_DATA", "CALL_ID", "CANCELLATION_DATE", "CITY", "CITY_SUB_DIVISION", "COMMENT_TASK", "CONFIRMATION_DATE", "CONTACT_DATE", "CONTACT_NAME", "CONTACT_PHONE_NUMBER", "CRITICAL", "CUSTOMER", "CUSTOMER_EMAIL", "CUSTOMER_REFERENCE", "DESCRIPTION", "DISPATCH_DATE", "DISPLAY_DATE", "DISPLAY_STATUS", "DUE_DATE", "DURATION", "EARLY_START", "EXTERNAL_REF_ID", "GIS_DATA_SOURCE", "IN_JEOPARDY", "IS_APPOINTMENT", "IS_BUNDLED", "IS_CREW_TASK", "IS_MANUALLY_BUNDLED", "IS_MEGA_TASK", "IS_SCHEDULED", "JEOPARDY_STATE", "KEY", "LATE_START", "LATITUDE", "LONGITUDE", "MC_BILLING_ACCOUNT_INFO", "MC_COMMENT", "MC_CONNECTION_DATA", "MC_CONTACT_EMAIL", "MC_CUSTOMER_CODE", "MC_CUSTOMER_PHONE_NUMBER", "MC_SALDO_PENDING", "MC_WORK_PACKAGE_DESCRIPTION", "MEGA_TASK_PURE_DURATION", "NUMBER_TASK", "NUMBER_REQUIRED_ENGINEERS", "ON_SITE_DATE", "OPEN_DATE", "PINNED", "POST_CODE", "PRIORITY", "REJECTED_DATE", "REQUIRED_CREW_SIZE", "REVISION", "SCHEDULE_DATE", "SIGNATURE", "STATE", "STATE_SUBDIVISION", "STREET", "TASK_STATUS_CONTEXT", "COUNTRY_ID_NAME", "CANCELLATION_REASON_NAME", "TASK_TYPE_NAME", "TASK_STATUS_NAME", "CALENDAR_NAME", "DISTRICT_NAME", "INCOMPLETE_REASON_NAME", "REJECTION_REASON_NAME", "ENGINEER_TYPE_NAME", "TASK_TYPE_CATEGORY_NAME", "CONTRACT_TYPE_NAME", "REGION_NAME", "AREA_NAME", "COUNTRY_ID") AS 
  SELECT
    RM_TASK.ID ID,
    RM_TASK.STATUS STATUS,
    RM_TASK.VERSION VERSION,
    RM_TASK.APPOINTMENT_FINISH APPOINTMENT_FINISH,
    RM_TASK.APPOINTMENT_START APPOINTMENT_START,
    RM_TASK.BINARY_DATA BINARY_DATA,
    RM_TASK.CALL_ID CALL_ID,
    RM_TASK.CANCELLATION_DATE CANCELLATION_DATE,
    RM_TASK.CITY CITY,
    RM_TASK.CITY_SUB_DIVISION CITY_SUB_DIVISION,
    RM_TASK.COMMENT_TASK COMMENT_TASK,
    RM_TASK.CONFIRMATION_DATE CONFIRMATION_DATE,
    RM_TASK.CONTACT_DATE CONTACT_DATE,
    RM_TASK.CONTACT_NAME CONTACT_NAME,
    RM_TASK.CONTACT_PHONE_NUMBER CONTACT_PHONE_NUMBER,
    RM_TASK.CRITICAL CRITICAL,
    RM_TASK.CUSTOMER CUSTOMER,
    RM_TASK.CUSTOMER_EMAIL CUSTOMER_EMAIL,
    RM_TASK.CUSTOMER_REFERENCE CUSTOMER_REFERENCE,
    RM_TASK.DESCRIPTION DESCRIPTION,
    RM_TASK.DISPATCH_DATE DISPATCH_DATE,
    RM_TASK.DISPLAY_DATE DISPLAY_DATE,
    RM_TASK.DISPLAY_STATUS DISPLAY_STATUS,
    RM_TASK.DUE_DATE DUE_DATE,
    RM_TASK.DURATION DURATION,
    RM_TASK.EARLY_START EARLY_START,
    RM_TASK.EXTERNAL_REF_ID EXTERNAL_REF_ID,
    RM_TASK.GIS_DATA_SOURCE GIS_DATA_SOURCE,
    RM_TASK.IN_JEOPARDY IN_JEOPARDY,
    RM_TASK.IS_APPOINTMENT IS_APPOINTMENT,
    RM_TASK.IS_BUNDLED IS_BUNDLED,
    RM_TASK.IS_CREW_TASK IS_CREW_TASK,
    RM_TASK.IS_MANUALLY_BUNDLED IS_MANUALLY_BUNDLED,
    RM_TASK.IS_MEGA_TASK IS_MEGA_TASK,
    RM_TASK.IS_SCHEDULED IS_SCHEDULED,
    RM_TASK.JEOPARDY_STATE JEOPARDY_STATE,
    RM_TASK.KEY KEY,
    RM_TASK.LATE_START LATE_START,
    RM_TASK.LATITUDE LATITUDE,
    RM_TASK.LONGITUDE LONGITUDE,
    RM_TASK.MC_BILLING_ACCOUNT_INFO MC_BILLING_ACCOUNT_INFO,
    RM_TASK.MC_COMMENT MC_COMMENT,
    RM_TASK.MC_CONNECTION_DATA MC_CONNECTION_DATA,
    RM_TASK.MC_CONTACT_EMAIL MC_CONTACT_EMAIL,
    RM_TASK.MC_CUSTOMER_CODE MC_CUSTOMER_CODE,
    RM_TASK.MC_CUSTOMER_PHONE_NUMBER MC_CUSTOMER_PHONE_NUMBER,
    RM_TASK.MC_SALDO_PENDING MC_SALDO_PENDING,
    RM_TASK.MC_WORK_PACKAGE_DESCRIPTION MC_WORK_PACKAGE_DESCRIPTION,
    RM_TASK.MEGA_TASK_PURE_DURATION MEGA_TASK_PURE_DURATION,
    RM_TASK.NUMBER_TASK NUMBER_TASK,
    RM_TASK.NUMBER_REQUIRED_ENGINEERS NUMBER_REQUIRED_ENGINEERS,
    RM_TASK.ON_SITE_DATE ON_SITE_DATE,
    RM_TASK.OPEN_DATE OPEN_DATE,
    RM_TASK.PINNED PINNED,
    RM_TASK.POST_CODE POST_CODE,
    RM_TASK.PRIORITY PRIORITY,
    RM_TASK.REJECTED_DATE REJECTED_DATE,
    RM_TASK.REQUIRED_CREW_SIZE REQUIRED_CREW_SIZE,
    RM_TASK.REVISION REVISION,
    RM_TASK.SCHEDULE_DATE SCHEDULE_DATE,
    RM_TASK.SIGNATURE SIGNATURE,
    RM_TASK.STATE STATE,
    RM_TASK.STATE_SUBDIVISION STATE_SUBDIVISION,
    RM_TASK.STREET STREET,
    RM_TASK.TASK_STATUS_CONTEXT TASK_STATUS_CONTEXT,
    RM_COUNTRY.NAME COUNTRY_ID_NAME,
    RM_CLOSING_REASON.NAME CANCELLATION_REASON_NAME,
    RM_TASK_TYPE.NAME TASK_TYPE_NAME,
    RM_TASK_STATUS.NAME TASK_STATUS_NAME,
    RM_CALENDAR.NAME CALENDAR_NAME,
    RM_DISTRICT.NAME DISTRICT_NAME,
    RM_CLOSING_REASON1.NAME INCOMPLETE_REASON_NAME,
    RM_CLOSING_REASON2.NAME REJECTION_REASON_NAME,
    RM_ENGINEER_TYPE.NAME ENGINEER_TYPE_NAME,
    RM_TASK_TYPE_CATEGORY.NAME TASK_TYPE_CATEGORY_NAME,
    RM_CONTRACT_TYPE.NAME CONTRACT_TYPE_NAME,
    RM_REGION.NAME REGION_NAME,
    RM_AREA.NAME AREA_NAME,
    RM_TASK.COUNTRY_ID
FROM
    RM_TASK,
    RM_TASK RM_TASK1 JOIN RM_COUNTRY ON RM_TASK1.COUNTRY_ID = RM_COUNTRY.ID,
    RM_TASK RM_TASK2 JOIN RM_CLOSING_REASON ON RM_TASK2.CANCELLATION_REASON = RM_CLOSING_REASON.ID,
    RM_TASK RM_TASK3 JOIN RM_TASK_TYPE ON RM_TASK3.TASK_TYPE = RM_TASK_TYPE.ID,
    RM_TASK RM_TASK4 JOIN RM_TASK_STATUS ON RM_TASK4.TASK_STATUS = RM_TASK_STATUS.ID,
    RM_TASK RM_TASK5 JOIN RM_CALENDAR ON RM_TASK5.CALENDAR_ID = RM_CALENDAR.ID,
    RM_TASK RM_TASK6 JOIN RM_DISTRICT ON RM_TASK6.DISTRICT = RM_DISTRICT.ID,
    RM_TASK RM_TASK7 JOIN RM_CLOSING_REASON RM_CLOSING_REASON1 ON RM_TASK7.INCOMPLETE_REASON = RM_CLOSING_REASON1.ID,
    RM_TASK RM_TASK8 JOIN RM_CLOSING_REASON RM_CLOSING_REASON2 ON RM_TASK8.REJECTION_REASON = RM_CLOSING_REASON2.ID,
    RM_TASK RM_TASK9 JOIN RM_ENGINEER_TYPE ON RM_TASK9.ENGINEER_TYPE = RM_ENGINEER_TYPE.ID,
    RM_TASK RM_TASK10 JOIN RM_TASK_TYPE_CATEGORY ON RM_TASK10.TASK_TYPE_CATEGORY = RM_TASK_TYPE_CATEGORY.ID,
    RM_TASK RM_TASK11 JOIN RM_CONTRACT_TYPE ON RM_TASK11.CONTRACT_TYPE = RM_CONTRACT_TYPE.ID,
    RM_TASK RM_TASK12 JOIN RM_REGION ON RM_TASK12.REGION = RM_REGION.ID,
    (RM_TASK RM_TASK13 JOIN RM_REGION RM_REGION1 ON RM_TASK13.REGION = RM_REGION1.ID) JOIN RM_AREA ON RM_REGION1.AREA_PARENT = RM_AREA.ID
WHERE
    RM_TASK1.ID = RM_TASK.ID AND RM_TASK2.ID = RM_TASK.ID AND RM_TASK3.ID = RM_TASK.ID AND RM_TASK4.ID = RM_TASK.ID AND RM_TASK5.ID = RM_TASK.ID AND RM_TASK6.ID = RM_TASK.ID AND RM_TASK7.ID = RM_TASK.ID AND RM_TASK8.ID = RM_TASK.ID AND RM_TASK9.ID = RM_TASK.ID AND RM_TASK10.ID = RM_TASK.ID AND RM_TASK11.ID = RM_TASK.ID AND RM_TASK12.ID = RM_TASK.ID AND RM_TASK13.ID = RM_TASK.ID;
--------------------------------------------------------
--  DDL for View VW_TASK_PROVIDER
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "VW_TASK_PROVIDER" ("ASSIGMENT_ENGINEER_ID", "CALL_ID", "NUMBER_TASK", "APPOINTMENT_FINISH", "APPOINTMENT_START", "ENGINEER_ID", "ENGINEER_NAME", "PROVIDER_ID", "PROVIDER_NAME") AS 
  SELECT
    RM_ASSIGNMENT_ENGINEER.ID ASSIGMENT_ENGINEER_ID,
    RM_TASK.CALL_ID CALL_ID,
    RM_TASK.NUMBER_TASK NUMBER_TASK,
    RM_TASK.APPOINTMENT_FINISH APPOINTMENT_FINISH,
    RM_TASK.APPOINTMENT_START APPOINTMENT_START,
    RM_ENGINEER.ID ENGINEER_ID,
    RM_ENGINEER.NAME ENGINEER_NAME,
    RM_PROVIDER.ID PROVIDER_ID,
    RM_PROVIDER.NAME PROVIDER_NAME
FROM
    (RM_ASSIGNMENT_ENGINEER JOIN RM_ASSIGNMENT ON RM_ASSIGNMENT_ENGINEER.ASSIGNMENT_ID = RM_ASSIGNMENT.ID) JOIN RM_TASK ON RM_ASSIGNMENT.TASK_ID = RM_TASK.ID,
    RM_ASSIGNMENT_ENGINEER RM_ASSIGNMENT_ENGINEER1 JOIN RM_ENGINEER ON RM_ASSIGNMENT_ENGINEER1.ENGINEER_ID = RM_ENGINEER.ID,
    (RM_ASSIGNMENT_ENGINEER RM_ASSIGNMENT_ENGINEER2 JOIN RM_ENGINEER RM_ENGINEER1 ON RM_ASSIGNMENT_ENGINEER2.ENGINEER_ID = RM_ENGINEER1.ID) JOIN RM_PROVIDER ON RM_ENGINEER1.PROVIDER_ID = RM_PROVIDER.ID
WHERE
    RM_ASSIGNMENT.STATUS = 'active' AND RM_ASSIGNMENT_ENGINEER.ID = RM_ASSIGNMENT_ENGINEER1.ID AND RM_ASSIGNMENT_ENGINEER.ID = RM_ASSIGNMENT_ENGINEER2.ID;
