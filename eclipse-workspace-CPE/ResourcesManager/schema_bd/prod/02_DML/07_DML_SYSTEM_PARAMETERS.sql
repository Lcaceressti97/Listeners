

DECLARE
  ASYNC_REPORTS_RECORDS_LIMIT VARCHAR2(100);
  CODE_AREA   VARCHAR2(100);
  COUNTRY_NAME VARCHAR2(100);
  FROM_EMAIL VARCHAR2(100);
  LDAP_DOMAIN VARCHAR2(100);
  LDAP_HOST VARCHAR2(100);
  LDAP_PORT VARCHAR2(100);
  PREFIX_COUNTRY VARCHAR2(100);
  SMTP_PROPERTIES VARCHAR2(100);
  SMTP_PASSWORD VARCHAR2(100);
  SMTP_USERNAME VARCHAR2(100);
  TIME_ZONE VARCHAR2(100);
BEGIN
--------------------------------------------------------
--- CHANGE ME -- CHANGE ME -- CHANGE ME -- CHANGE ME ---
--------------------------------------------------------
	ASYNC_REPORTS_RECORDS_LIMIT := '1000'; 
	CODE_AREA := 'CHANGE ME';
	COUNTRY_NAME := 'CHANGE ME'; --Use name from RM_COUNTRY-->NAME
	FROM_EMAIL := 'CHANGE ME'; --Example no-reply@tigo.com
	LDAP_DOMAIN := 'CHANGE ME';--Example 2014-10-14T19:19:37.312Z
	LDAP_HOST :=  'CHANGE ME';
	LDAP_PORT := 'CHANGE ME';
	PREFIX_COUNTRY := 'CHANGE ME';
	SMTP_PASSWORD := 'CHANGE ME'; --May be null if SMTP Does not use authentication
	SMTP_PROPERTIES := 'CHANGE ME'; --Example smtp ssl security mail.smtp.host=smtp.gmail.com;mail.smtp.socketFactory.port=465;mail.smtp.socketFactory.class=javax.net.ssl.SSLSocketFactory;mail.smtp.auth=true;mail.smtp.port=465
	SMTP_USERNAME := 'CHANGE ME';  --May be null if SMTP Does not use authentication
	TIME_ZONE := 'CHANGE ME'; --Example America/Bogota
--------------------------------------------------------
--- CHANGE ME -- CHANGE ME -- CHANGE ME -- CHANGE ME ---
--------------------------------------------------------
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('1','ASYNC_REPORTS_RECORDS_LIMIT', ASYNC_REPORTS_RECORDS_LIMIT ,'This parameter indicates  the limit of records in a report view','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('2','CODE_AREA',CODE_AREA,'Id of the area code of the RM_AREA table','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('3','CODE_COUNTRY', (SELECT ID FROM RM_COUNTRY WHERE NAME = COUNTRY_NAME),'Parameter that indicates the country where the application is deployed (RM_COUNTRY --> ID)','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('4','COUNTRY_NAME', COUNTRY_NAME ,'Parameter that indicates the name of the country where the application is deployed (RM_COUNTRY --> NAME)','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('5','FROM_EMAIL', FROM_EMAIL ,'From email for notifications','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('6','LDAP_DOMAIN',LDAP_DOMAIN,'LDAP domain for ldap user autentecations','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('7','LDAP_HOST',LDAP_HOST,'LDAP host for ldap user autentecations','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('8','LDAP_PORT',LDAP_PORT,'LDAP port for ldap user autentecations','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('9','NUMBER_OF_RETRIES','0','Parameter that indicates the number of retries','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('10','PARAM_ASSIGNMENT_COMPLETE_WSDL','http://millicom-nonprod-test.apigee.net/tigo/home/field_service_messaging/v2/assignment_complete',null,'ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('11','PARAM_ASSIGNMENT_CREATE_WSDL','http://millicom-nonprod-test.apigee.net/tigo/home/field_service_messaging/v2/assignment_create',null,'ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('12','PARAM_ASSIGNMENT_UPDATE_WSDL','http://millicom-nonprod-test.apigee.net/tigo/home/field_service_messaging/v2/assignment_update',null,'ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('13','PARAM_CONSULT_RE_EXECUTE_REGISTERS_URL','http://millicom-nonprod-test.apigee.net/tigo/home/field_service_messaging/v2/hn/reports/messages/failed?operation=checkForResults',null,'ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('14','PARAM_DELETE_RECORD_URL','http://millicom-nonprod-test.apigee.net/tigo/home/field_service_messaging/v2/hn/reports/messages/failed',null,'ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('15','PARAM_GET_RECORDS_URL','http://millicom-nonprod-test.apigee.net/tigo/home/field_service_messaging/v2/hn/reports/messages/failed',null,'ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('16','PARAM_NUMBER_OF_RECORDS_TO_OBTAIN','100',null,'ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('17','PARAM_TASK_STATUS_UPDATE_WSDL','http://millicom-nonprod-test.apigee.net/tigo/home/field_service_messaging/v2/task_status_update_adapter',null,'ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('18','PREFIX_COUNTRY',PREFIX_COUNTRY,'Parameter that indicates the clic prefix country where the application is deployed (See list in clic)','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('19','RE_EXECUTE_DESTINATION_REGEX','Destination="(.*?)"','This parameter indicates a regex to obtain the Destination node value outgoingMessages body','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('20','RE_EXECUTE_OM_CDATA_END_TAG',']]','This parameter indicates a CDATA end tag into outgoingMessages body','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('21','RE_EXECUTE_OM_CDATA_START_TAG','![CDATA[','This parameter indicates a CDATA start tag into outgoingMessages body','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('22','RE_EXECUTE_OM_SERVICE_URL','http://54.86.158.233:8180/rm-ws-reexecute-1.0/reexecuteOutgoingMessagesWS/ReexecuteOutgoingMessagesWS?wsdl','This Parameter indicates the re-execute service WSDL','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('23','RE_EXECUTE_SERVICE_SUCCESS_CODE','1','This parameter indicates success code value from re-execute service','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('24','SEARCH_RE_EXECUTE_OM_PENDING_STATUS','0','This Parameter indicates  a status pending value to send in the re-execute service request for the action updateMessageStatus','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('25','SEARCH_RE_EXECUTE_OM_REJECTED_STATUS','2','This Parameter indicates  a status rejected value to send in the re-execute service request for the action searchMessages','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('26','SMTP_PASSWORD',SMTP_PASSWORD,'SMTP password','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('27','SMTP_PROPERTIES',SMTP_PROPERTIES, 'SMTP properties','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('28','SMTP_USERNAME',SMTP_USERNAME,'SMTP username','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,NAME,VALUE,DESCRIPTION,STATUS,VERSION) values ('29','TIME_ZONE',TIME_ZONE,'(New Parameter Phase III CC003) Time Zone for web module','ACTIVE','1');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('30','ACTIVE','1','REQ_CREW_SIZE_NEW_TASK','1','Param for RequiredCrewSize tag in New Work Order');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('31','ACTIVE','1','GIS_DATASOURCE','1','Param for GisDataSource tag in New Work Order');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('32','ACTIVE','1','TASK_COUNTRY_CODE','MIL','Country code prefix for generate new call id in new work order');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('33','ACTIVE','1','SOURCE_ID','RM','Source code prefix for generate new call id in new work order');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('34','ACTIVE','1','FIRST_AVAILABE_HOUR','8','Min Hour Available for start a work order, Valid values: 1 to 24');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('35','ACTIVE','12','LAST_AVAILABE_HOUR','18','Max Hour Available for finish a work order, Valid values: 1 to 24');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('36','ACTIVE','5','MARGEN_EARLY_DATE','1','Margin (in hours) to add to open date and calculate the early date');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('37','ACTIVE','1','MARGEN_SEARCH_DATE','1','Margin (in days) to add to search start date in search appoitments');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('38','ACTIVE','1','REQ_ENGINEERS_NEW_TASK','1', 'Param for RequiredEngineers tag in New Work Order');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('39','ACTIVE','1','MANUAL_WO_NUMBER','1','Param for Number tag in New Work Order');
insert into RM_SYSTEM_PARAMETER (ID,STATUS,VERSION,NAME,VALUE,DESCRIPTION) values ('40','ACTIVE','4','LENGTH_CALL_ID','15','Length for call id in New Work Order');


	COMMIT;
END;
/