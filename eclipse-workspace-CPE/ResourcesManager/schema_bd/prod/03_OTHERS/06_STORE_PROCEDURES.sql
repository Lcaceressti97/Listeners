--------------------------------------------------------
--  DDL for Trigger RM_CREATE_ASC_ERROR_TRG
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "RM_CREATE_ASC_ERROR_TRG" 
BEFORE INSERT ON RM_ASSIGMENTCOMPLETE_ERROR 
FOR EACH ROW

BEGIN
  SELECT SEQ_RM_ASSIGMENTCOMPLETE_ERROR.NEXTVAL
  INTO   :new.id
  FROM   dual;
END;
/
ALTER TRIGGER "RM_CREATE_ASC_ERROR_TRG" ENABLE;
--------------------------------------------------------
--  DDL for Trigger RM_CREATE_OT_ERROR_TRG
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "RM_CREATE_OT_ERROR_TRG" BEFORE INSERT ON RM_TASK_ERROR 
FOR EACH ROW 
BEGIN
  <<COLUMN_SEQUENCES>>
  BEGIN
    SELECT RM_CREATE_OT_ERROR_SEQ.NEXTVAL INTO :NEW.ID FROM DUAL;
  END COLUMN_SEQUENCES;
END;
/
ALTER TRIGGER "RM_CREATE_OT_ERROR_TRG" ENABLE;
--------------------------------------------------------
--  DDL for Trigger RM_CREATE_VSU_ERROR_TRG
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "RM_CREATE_VSU_ERROR_TRG" 
BEFORE INSERT ON RM_VANSTOCKUPDATE_ERROR 
FOR EACH ROW

BEGIN
  SELECT SEQ_RM_VANSTOCKUPDATE_ERROR.NEXTVAL
  INTO   :new.id
  FROM   dual;
END;
/
ALTER TRIGGER "RM_CREATE_VSU_ERROR_TRG" ENABLE;
--------------------------------------------------------
--  DDL for Trigger RM_OGM_ERROR_TRG
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "RM_OGM_ERROR_TRG" BEFORE INSERT ON RM_OGM_ERROR 
FOR EACH ROW 
BEGIN
  <<COLUMN_SEQUENCES>>
  BEGIN
    IF :NEW.ID IS NULL THEN
      SELECT SEQ_OGM_ERROR.NEXTVAL INTO :NEW.ID FROM DUAL;
    END IF;
  END COLUMN_SEQUENCES;
END;
/
ALTER TRIGGER "RM_OGM_ERROR_TRG" ENABLE;
--------------------------------------------------------
--  DDL for Trigger RM_WS_AUDITORY_MASTER_TRG
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "RM_WS_AUDITORY_MASTER_TRG" BEFORE INSERT ON RM_WS_AUDIT_MASTER 
FOR EACH ROW 
BEGIN
  <<COLUMN_SEQUENCES>>
  BEGIN
    SELECT RM_WS_AUDITORY_MASTER_SEQ.NEXTVAL INTO :NEW.ID FROM DUAL;
  END COLUMN_SEQUENCES;
END;
/
ALTER TRIGGER "RM_WS_AUDITORY_MASTER_TRG" ENABLE;
--------------------------------------------------------
--  DDL for Trigger RM_WS_AUDITORY_TRG
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "RM_WS_AUDITORY_TRG" BEFORE INSERT ON RM_WS_AUDIT 
FOR EACH ROW 
BEGIN
  <<COLUMN_SEQUENCES>>
  BEGIN
    SELECT RM_WS_AUDITORY_SEQ.NEXTVAL INTO :NEW.ID FROM DUAL;
  END COLUMN_SEQUENCES;
END;
/
ALTER TRIGGER "RM_WS_AUDITORY_TRG" ENABLE;
--------------------------------------------------------
--  DDL for Trigger TR_TASK_ASSIGNMENT
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "TR_TASK_ASSIGNMENT" 
BEFORE INSERT
   ON RM_ASSIGNMENT
   FOR EACH ROW
  -------------------------------------------------------------------------------------
  -- Name: TR_TASK_ASSIGNMENT
  -- Description: Update de DISPLAY_ASSIGNMENT_START, DISPLAY_ASSIGNMENT_FINISH and
  --              DISPLAY_ASSIGNMENT_ENGINEER from last insert RM_ASSIGNMENT
  -- Version: 20170308
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- jperez           20170308       [Phase III CC003] Add Trigger for optimization
  --                                  material report y labor report
  --
  -------------------------------------------------------------------------------------

BEGIN

	 UPDATE rm_task
        SET DISPLAY_ASSIGNMENT_START    = :new.START_DATE,
            DISPLAY_ASSIGNMENT_FINISH   = :new.FINISH_DATE,
            DISPLAY_ASSIGNMENT_ENGINEER = :new.ASSIGNMENT_ENGINEERS
        WHERE id = :new.TASK_ID;

END;
/
ALTER TRIGGER "TR_TASK_ASSIGNMENT" ENABLE;
--------------------------------------------------------
--  DDL for Trigger TR_TASK_ASSIGNMENT_ENGINEER
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "TR_TASK_ASSIGNMENT_ENGINEER" 
BEFORE INSERT
   ON RM_ASSIGNMENT_ENGINEER
   FOR EACH ROW
  -------------------------------------------------------------------------------------
  -- Name: TR_TASK_ASSIGNMENT_ENGINEER
  -- Description: Update de LAST_ASSIGNMENT_ENGINEER_ID from last insert 
  --              RM_ASSIGNMENT_ENGINEER
  -- Version: 20170308
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- jperez           20170308       [Phase III CC003] Add Trigger for optimization
  --                                  material report y labor report
  --
  -------------------------------------------------------------------------------------

BEGIN

	 UPDATE rm_task
        SET LAST_ASSIGNMENT_ENGINEER_ID    = :new.ENGINEER_ID
        WHERE id = (SELECT TASK_ID FROM RM_ASSIGNMENT WHERE ID = :new.ASSIGNMENT_ID);

END;
/
ALTER TRIGGER "TR_TASK_ASSIGNMENT_ENGINEER" ENABLE;
--------------------------------------------------------
--  DDL for Trigger TR_TASK_STATUS_HISTORY
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "TR_TASK_STATUS_HISTORY" BEFORE
  UPDATE OF TASK_STATUS ON RM_TASK FOR EACH ROW
    -------------------------------------------------------------------------------------
    -- Name: TR_TASK_STATUS_HISTORY
    -- Description: Insert on RM_HISTORY_TASK_STAUS_CHANGE and update the last update 
    --              status change en RM_TASK
    -- Version: 20170419
    --
    -- MODIFICATION HISTORY
    -- Person           Date           Comments
    -- ---------        ------         ------------------------------------------
    -- jperez           20170419       [Phase III CC003] Add Trigger for optimization
    --                                  material report y labor report
    --
    -------------------------------------------------------------------------------------
    DECLARE ASSIGNMENT_ID NUMBER;
  BEGIN
    BEGIN
      SELECT ID
      INTO ASSIGNMENT_ID
      FROM rm_assignment
      WHERE task_id = :NEW.ID
      AND STATUS    = 'ACTIVE';
    EXCEPTION
    WHEN OTHERS THEN
      ASSIGNMENT_ID := 0;
    END;
    IF :OLD.TASK_STATUS = :NEW.TASK_STATUS THEN
      NULL;
    ELSE
      INSERT
      INTO RM_HISTORY_TASK_STAUS_CHANGE
        (
          ID,
          TASK_ID,
          OLD_STATUS_ID,
          CHANGE_DATE,
          ASSIGMENT_ID,
          NEW_STATUS_ID,
          OLD_DISPLAY_STATUS,
          NEW_DISPLAY_STATUS
        )
        VALUES
        (
          SEQ_HISTORY_TASK_STATUS_CHANGE.nextval,
          :NEW.ID,
          :OLD.TASK_STATUS,
          SYSDATE,
          ASSIGNMENT_ID,
          :NEW.TASK_STATUS,
          :OLD.display_status,
          :NEW.display_status
        );
    END IF;
    NULL;
  END;
/
ALTER TRIGGER "TR_TASK_STATUS_HISTORY" ENABLE;
--------------------------------------------------------
--  DDL for Procedure PS_INSERT_TASK
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "PS_INSERT_TASK" 
(
STATUS IN VARCHAR2,
VERSION_ IN NUMBER,
APPOINTMENT_FINISH IN VARCHAR2,
APPOINTMENT_START IN VARCHAR2,
BINARY_DATA IN CLOB,
CALL_ID IN VARCHAR2,
CANCELLATION_DATE IN VARCHAR2,
CITY IN VARCHAR2,
CITY_SUB_DIVISION IN VARCHAR2,
COMMENT_TASK IN VARCHAR2,
CONFIRMATION_DATE IN VARCHAR2,
CONTACT_DATE IN VARCHAR2,
CONTACT_NAME IN VARCHAR2,
CONTACT_PHONE_NUMBER IN VARCHAR2,
CRITICAL IN NUMBER,
CUSTOMER IN VARCHAR2,
CUSTOMER_EMAIL IN VARCHAR2,
CUSTOMER_REFERENCE IN VARCHAR2,
DESCRIPTION IN VARCHAR2,
DISPATCH_DATE IN VARCHAR2,
DISPLAY_DATE IN VARCHAR2,
DISPLAY_STATUS IN VARCHAR2,
DUE_DATE IN VARCHAR2,
DURATION_ IN NUMBER,
EARLY_START IN VARCHAR2,
EXTERNAL_REF_ID IN VARCHAR2,
GIS_DATA_SOURCE IN FLOAT,
IN_JEOPARDY IN NUMBER,
IS_APPOINTMENT IN NUMBER,
IS_BUNDLED IN NUMBER,
IS_CREW_TASK IN NUMBER,
IS_MANUALLY_BUNDLED IN NUMBER,
IS_MEGA_TASK IN NUMBER,
IS_SCHEDULED IN NUMBER,
JEOPARDY_STATE IN NUMBER,
KEY_ IN NUMBER,
LATE_START IN VARCHAR2,
LATITUDE IN FLOAT,
LONGITUDE IN FLOAT,
MC_BILLING_ACCOUNT_INFO IN VARCHAR2,
MC_COMMENT IN VARCHAR2,
MC_CONNECTION_DATA IN VARCHAR2,
MC_CONTACT_EMAIL IN VARCHAR2,
MC_CUSTOMER_CODE IN VARCHAR2,
MC_CUSTOMER_PHONE_NUMBER IN VARCHAR2,
MC_SALDO_PENDING IN VARCHAR2,
MC_WORK_PACKAGE_DESCRIPTION IN VARCHAR2,
MEGA_TASK_PURE_DURATION IN NUMBER,
NUMBER_TASK IN NUMBER,
NUMBER_REQUIRED_ENGINEERS IN NUMBER,
ON_SITE_DATE IN VARCHAR2,
OPEN_DATE IN VARCHAR2,
PINNED IN NUMBER,
POST_CODE IN VARCHAR2,
PRIORITY IN NUMBER,
REJECTED_DATE IN VARCHAR2,
REQUIRED_CREW_SIZE IN NUMBER,
REVISION IN NUMBER,
SCHEDULE_DATE IN VARCHAR2,
SIGNATURE IN VARCHAR2,
STATE IN VARCHAR2,
STATE_SUBDIVISION IN VARCHAR2,
STREET IN VARCHAR2,
TASK_STATUS_CONTEXT IN NUMBER,
CALENDAR_ID IN NUMBER,
CANCELLATION_REASON IN NUMBER,
CONTRACT_TYPE IN NUMBER,
COUNTRY_ID IN NUMBER,
DISTRICT IN NUMBER,
ENGINEER_TYPE IN NUMBER,
INCOMPLETE_REASON IN NUMBER,
REGION IN NUMBER,
REJECTION_REASON IN NUMBER,
TASK_STATUS IN NUMBER,
TASK_TYPE IN NUMBER,
TASK_TYPE_CATEGORY IN NUMBER
) AS 

ID_CURRENT_TASK NUMBER;
CURRENT_VERSION NUMBER;

ID_TASK_TYPE_CATEGORY NUMBER;
ID_CONTRACT_TYPE NUMBER;
ID_REGION NUMBER;
ID_COUNTRY_ID NUMBER;
ID_CANCELLATION_REASON NUMBER;
ID_TASK_TYPE NUMBER;
ID_TASK_STATUS NUMBER;
ID_CALENDAR_ID NUMBER;
ID_DISTRICT NUMBER;
ID_INCOMPLETE_REASON NUMBER;
ID_REJECTION_REASON NUMBER;
ID_ENGINEER_TYPE NUMBER;

MOD_APPOINTMENT_FINISH TIMESTAMP;
MOD_APPOINTMENT_START TIMESTAMP;
MOD_CANCELLATION_DATE TIMESTAMP;
MOD_CONFIRMATION_DATE TIMESTAMP;
MOD_CONTACT_DATE TIMESTAMP;
MOD_DISPATCH_DATE TIMESTAMP;
MOD_DISPLAY_DATE TIMESTAMP;
MOD_DUE_DATE TIMESTAMP;
MOD_EARLY_START TIMESTAMP;
MOD_LATE_START TIMESTAMP;
MOD_ON_SITE_DATE TIMESTAMP;
MOD_OPEN_DATE TIMESTAMP;
MOD_REJECTED_DATE TIMESTAMP;
MOD_SCHEDULE_DATE TIMESTAMP;

BEGIN

MOD_APPOINTMENT_FINISH := TO_TIMESTAMP( APPOINTMENT_FINISH, 'RR-MM-DD HH24:MI:SS');
MOD_APPOINTMENT_START := TO_TIMESTAMP( APPOINTMENT_START, 'RR-MM-DD HH24:MI:SS');
MOD_CANCELLATION_DATE :=TO_TIMESTAMP(CANCELLATION_DATE, 'RR-MM-DD HH24:MI:SS');
MOD_CONFIRMATION_DATE :=TO_TIMESTAMP(CONFIRMATION_DATE, 'RR-MM-DD HH24:MI:SS');
MOD_CONTACT_DATE :=TO_TIMESTAMP(CONTACT_DATE, 'RR-MM-DD HH24:MI:SS');
MOD_DISPATCH_DATE :=TO_TIMESTAMP(DISPATCH_DATE, 'RR-MM-DD HH24:MI:SS');
MOD_DISPLAY_DATE :=TO_TIMESTAMP(DISPLAY_DATE, 'RR-MM-DD HH24:MI:SS');
MOD_DUE_DATE :=TO_TIMESTAMP(DUE_DATE, 'RR-MM-DD HH24:MI:SS');
MOD_EARLY_START :=TO_TIMESTAMP(EARLY_START, 'RR-MM-DD HH24:MI:SS');
MOD_LATE_START :=TO_TIMESTAMP(LATE_START, 'RR-MM-DD HH24:MI:SS');
MOD_ON_SITE_DATE :=TO_TIMESTAMP(ON_SITE_DATE, 'RR-MM-DD HH24:MI:SS');
MOD_OPEN_DATE :=TO_TIMESTAMP(OPEN_DATE, 'RR-MM-DD HH24:MI:SS');
MOD_REJECTED_DATE :=TO_TIMESTAMP(REJECTED_DATE, 'RR-MM-DD HH24:MI:SS');
MOD_SCHEDULE_DATE :=TO_TIMESTAMP(SCHEDULE_DATE, 'RR-MM-DD HH24:MI:SS');



BEGIN
  select ID into ID_TASK_TYPE_CATEGORY from rm_task_type_category where key = TASK_TYPE_CATEGORY;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_TASK_TYPE_CATEGORY from rm_task_type_category where name = 'generic';
END;

BEGIN
  select ID into ID_CONTRACT_TYPE from rm_contract_type where key = CONTRACT_TYPE;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_CONTRACT_TYPE from rm_contract_type where name = 'generic';
END;

BEGIN
  select ID into ID_REGION from rm_region where key = REGION;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_REGION from rm_region where name = 'generic';
END; 

BEGIN
  select ID into ID_COUNTRY_ID from rm_country where key = COUNTRY_ID;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_COUNTRY_ID from rm_country where name = 'generic';
END; 

BEGIN
  select ID into ID_CANCELLATION_REASON from rm_closing_reason where key = CANCELLATION_REASON;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_CANCELLATION_REASON from rm_closing_reason where name = 'generic';
END; 

BEGIN
  select ID into ID_TASK_TYPE from rm_task_type where key = TASK_TYPE;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_TASK_TYPE from rm_task_type where name = 'generic';
END; 

BEGIN
  select ID into ID_TASK_STATUS from rm_task_status where key = TASK_STATUS;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_TASK_STATUS from rm_task_status where name = 'generic';
END; 

BEGIN
  select ID into ID_CALENDAR_ID from rm_calendar where key = CALENDAR_ID;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_CALENDAR_ID from rm_calendar where name = 'generic';
END; 

BEGIN
  select ID into ID_DISTRICT from rm_district where key = DISTRICT;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_DISTRICT from rm_district where name = 'generic';
END; 

BEGIN
  select ID into ID_INCOMPLETE_REASON from rm_closing_reason where key = INCOMPLETE_REASON;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_INCOMPLETE_REASON from rm_closing_reason where name = 'generic';
END; 

BEGIN
  select ID into ID_REJECTION_REASON from rm_closing_reason where key = REJECTION_REASON;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_REJECTION_REASON from rm_closing_reason where name = 'generic';
END; 

BEGIN
  select ID into ID_ENGINEER_TYPE from rm_engineer_type where key = ENGINEER_TYPE;
  EXCEPTION   
  when NO_DATA_FOUND then select ID into ID_ENGINEER_TYPE from rm_engineer_type where name = 'generic';
END; 

BEGIN
  select ID into ID_CURRENT_TASK from rm_task where KEY = KEY_;
  EXCEPTION
  when NO_DATA_FOUND then ID_CURRENT_TASK:=-1;
END;

IF ID_CURRENT_TASK = -1 then

  INSERT INTO RM_TASK
  (
    ID,
    STATUS,
    VERSION,
    APPOINTMENT_FINISH,
    APPOINTMENT_START,
    BINARY_DATA,
    CALL_ID,
    CANCELLATION_DATE,
    CITY,
    CITY_SUB_DIVISION,
    COMMENT_TASK,
    CONFIRMATION_DATE,
    CONTACT_DATE,
    CONTACT_NAME,
    CONTACT_PHONE_NUMBER,
    CRITICAL,
    CUSTOMER,
    CUSTOMER_EMAIL,
    CUSTOMER_REFERENCE,
    DESCRIPTION,
    DISPATCH_DATE,
    DISPLAY_DATE,
    DISPLAY_STATUS,
    DUE_DATE,
    DURATION,
    EARLY_START,
    EXTERNAL_REF_ID,
    GIS_DATA_SOURCE,
    IN_JEOPARDY,
    IS_APPOINTMENT,
    IS_BUNDLED,
    IS_CREW_TASK,
    IS_MANUALLY_BUNDLED,
    IS_MEGA_TASK,
    IS_SCHEDULED,
    JEOPARDY_STATE,
    KEY,
    LATE_START,
    LATITUDE,
    LONGITUDE,
    MC_BILLING_ACCOUNT_INFO,
    MC_COMMENT,
    MC_CONNECTION_DATA,
    MC_CONTACT_EMAIL,
    MC_CUSTOMER_CODE,
    MC_CUSTOMER_PHONE_NUMBER,
    MC_SALDO_PENDING,
    MC_WORK_PACKAGE_DESCRIPTION,
    MEGA_TASK_PURE_DURATION,
    NUMBER_TASK,
    NUMBER_REQUIRED_ENGINEERS,
    ON_SITE_DATE,
    OPEN_DATE,
    PINNED,
    POST_CODE,
    PRIORITY,
    REJECTED_DATE,
    REQUIRED_CREW_SIZE,
    REVISION,
    SCHEDULE_DATE,
    SIGNATURE,
    STATE,
    STATE_SUBDIVISION,
    STREET,
    TASK_STATUS_CONTEXT,
    CALENDAR_ID,
    CANCELLATION_REASON,
    CONTRACT_TYPE,
    COUNTRY_ID,
    DISTRICT,
    ENGINEER_TYPE,
    INCOMPLETE_REASON,
    REGION,
    REJECTION_REASON,
    TASK_STATUS,
    TASK_TYPE,
    TASK_TYPE_CATEGORY
  )
  VALUES
  (SEQ_TASK.nextval,
    'ACTIVE',
VERSION_,
MOD_APPOINTMENT_FINISH,
MOD_APPOINTMENT_START,
BINARY_DATA,
CALL_ID,
MOD_CANCELLATION_DATE,
CITY,
CITY_SUB_DIVISION,
COMMENT_TASK,
MOD_CONFIRMATION_DATE,
MOD_CONTACT_DATE,
CONTACT_NAME,
CONTACT_PHONE_NUMBER,
CRITICAL,
CUSTOMER,
CUSTOMER_EMAIL,
CUSTOMER_REFERENCE,
DESCRIPTION,
MOD_DISPATCH_DATE,
MOD_DISPLAY_DATE,
DISPLAY_STATUS,
MOD_DUE_DATE,
DURATION_,
MOD_EARLY_START,
EXTERNAL_REF_ID,
GIS_DATA_SOURCE,
IN_JEOPARDY,
IS_APPOINTMENT,
IS_BUNDLED,
IS_CREW_TASK,
IS_MANUALLY_BUNDLED,
IS_MEGA_TASK,
IS_SCHEDULED,
JEOPARDY_STATE,
KEY_,
MOD_LATE_START,
LATITUDE,
LONGITUDE,
MC_BILLING_ACCOUNT_INFO,
MC_COMMENT,
MC_CONNECTION_DATA,
MC_CONTACT_EMAIL,
MC_CUSTOMER_CODE,
MC_CUSTOMER_PHONE_NUMBER,
MC_SALDO_PENDING,
MC_WORK_PACKAGE_DESCRIPTION,
MEGA_TASK_PURE_DURATION,
NUMBER_TASK,
NUMBER_REQUIRED_ENGINEERS,
MOD_ON_SITE_DATE,
MOD_OPEN_DATE,
PINNED,
POST_CODE,
PRIORITY,
MOD_REJECTED_DATE,
REQUIRED_CREW_SIZE,
REVISION,
MOD_SCHEDULE_DATE,
SIGNATURE,
STATE,
STATE_SUBDIVISION,
STREET,
TASK_STATUS_CONTEXT,
ID_CALENDAR_ID,
ID_CANCELLATION_REASON,
ID_CONTRACT_TYPE,
ID_COUNTRY_ID,
ID_DISTRICT,
ID_ENGINEER_TYPE,
ID_INCOMPLETE_REASON,
ID_REGION,
ID_REJECTION_REASON,
ID_TASK_STATUS,
ID_TASK_TYPE,
ID_TASK_TYPE_CATEGORY
  );

ELSE

select VERSION into CURRENT_VERSION from RM_TASK where ID = ID_CURRENT_TASK;
CURRENT_VERSION:= CURRENT_VERSION+1;

UPDATE RM_TASK
SET 
STATUS='ACTIVE',
VERSION=CURRENT_VERSION,
APPOINTMENT_FINISH=MOD_APPOINTMENT_FINISH,
APPOINTMENT_START=MOD_APPOINTMENT_START,
BINARY_DATA=BINARY_DATA,
CALL_ID=CALL_ID,
CANCELLATION_DATE=MOD_CANCELLATION_DATE,
CITY=CITY,
CITY_SUB_DIVISION=CITY_SUB_DIVISION,
COMMENT_TASK=COMMENT_TASK,
CONFIRMATION_DATE=MOD_CONFIRMATION_DATE,
CONTACT_DATE=MOD_CONTACT_DATE,
CONTACT_NAME=CONTACT_NAME,
CONTACT_PHONE_NUMBER=CONTACT_PHONE_NUMBER,
CRITICAL=CRITICAL,
CUSTOMER=CUSTOMER,
CUSTOMER_EMAIL=CUSTOMER_EMAIL,
CUSTOMER_REFERENCE=CUSTOMER_REFERENCE,
DESCRIPTION=DESCRIPTION,
DISPATCH_DATE=MOD_DISPATCH_DATE,
DISPLAY_DATE=MOD_DISPLAY_DATE,
DISPLAY_STATUS=DISPLAY_STATUS,
DUE_DATE=MOD_DUE_DATE,
DURATION=DURATION_,
EARLY_START=MOD_EARLY_START,
EXTERNAL_REF_ID=EXTERNAL_REF_ID,
GIS_DATA_SOURCE=GIS_DATA_SOURCE,
IN_JEOPARDY=IN_JEOPARDY,
IS_APPOINTMENT=IS_APPOINTMENT,
IS_BUNDLED=IS_BUNDLED,
IS_CREW_TASK=IS_CREW_TASK,
IS_MANUALLY_BUNDLED=IS_MANUALLY_BUNDLED,
IS_MEGA_TASK=IS_MEGA_TASK,
IS_SCHEDULED=IS_SCHEDULED,
JEOPARDY_STATE=JEOPARDY_STATE,
KEY=KEY_,
LATE_START=MOD_LATE_START,
LATITUDE=LATITUDE,
LONGITUDE=LONGITUDE,
MC_BILLING_ACCOUNT_INFO=MC_BILLING_ACCOUNT_INFO,
MC_COMMENT=MC_COMMENT,
MC_CONNECTION_DATA=MC_CONNECTION_DATA,
MC_CONTACT_EMAIL=MC_CONTACT_EMAIL,
MC_CUSTOMER_CODE=MC_CUSTOMER_CODE,
MC_CUSTOMER_PHONE_NUMBER=MC_CUSTOMER_PHONE_NUMBER,
MC_SALDO_PENDING=MC_SALDO_PENDING,
MC_WORK_PACKAGE_DESCRIPTION=MC_WORK_PACKAGE_DESCRIPTION,
MEGA_TASK_PURE_DURATION=MEGA_TASK_PURE_DURATION,
NUMBER_TASK=NUMBER_TASK,
NUMBER_REQUIRED_ENGINEERS=NUMBER_REQUIRED_ENGINEERS,
ON_SITE_DATE=MOD_ON_SITE_DATE,
OPEN_DATE=MOD_OPEN_DATE,
PINNED=PINNED,
POST_CODE=POST_CODE,
PRIORITY=PRIORITY,
REJECTED_DATE=MOD_REJECTED_DATE,
REQUIRED_CREW_SIZE=REQUIRED_CREW_SIZE,
REVISION=REVISION,
SCHEDULE_DATE=MOD_SCHEDULE_DATE,
SIGNATURE=SIGNATURE,
STATE=STATE,
STATE_SUBDIVISION=STATE_SUBDIVISION,
STREET=STREET,
TASK_STATUS_CONTEXT=TASK_STATUS_CONTEXT,
CALENDAR_ID=ID_CALENDAR_ID,
CANCELLATION_REASON=ID_CANCELLATION_REASON,
CONTRACT_TYPE=ID_CONTRACT_TYPE,
COUNTRY_ID=ID_COUNTRY_ID,
DISTRICT=ID_DISTRICT,
ENGINEER_TYPE=ID_ENGINEER_TYPE,
INCOMPLETE_REASON=ID_INCOMPLETE_REASON,
REGION=ID_REGION,
REJECTION_REASON=ID_REJECTION_REASON,
TASK_STATUS=ID_TASK_STATUS,
TASK_TYPE=ID_TASK_TYPE,
TASK_TYPE_CATEGORY=ID_TASK_TYPE_CATEGORY
WHERE ID = ID_CURRENT_TASK;


  
  END IF;
  
END PS_INSERT_TASK;

/
--------------------------------------------------------
--  DDL for Procedure PS_INSERT_TASK2
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "PS_INSERT_TASK2" (
    SP_KEY_                        IN NUMBER,
    SP_REVISION                    IN NUMBER,
    SP_CALL_ID                     IN VARCHAR2,
    SP_NUMBER_TASK                 IN NUMBER,
    SP_EARLY_START                 IN VARCHAR2,
    SP_DUE_DATE                    IN VARCHAR2,
    SP_LATE_START                  IN VARCHAR2,
    SP_PRIORITY                    IN NUMBER,
    SP_TASK_STATUS                 IN VARCHAR2,
    SP_CUSTOMER                    IN VARCHAR2,
    SP_CALENDAR_ID                 IN VARCHAR2,
    SP_REGION                      IN VARCHAR2,
    SP_DISTRICT                    IN VARCHAR2,
    SP_POST_CODE                   IN VARCHAR2,
    SP_CONTRACT_TYPE               IN VARCHAR2,
    SP_OPEN_DATE                   IN VARCHAR2,
    SP_CONTACT_DATE                IN VARCHAR2,
    SP_CONFIRMATION_DATE           IN VARCHAR2,
    SP_TASK_TYPE                   IN VARCHAR2,
    SP_DURATION_                   IN NUMBER,
    SP_NUMBER_REQUIRED_ENGINEERS   IN NUMBER,
    SP_ENGINEER_TYPE               IN VARCHAR2,
    SP_CRITICAL                    IN NUMBER,
    SP_APPOINTMENT_START           IN VARCHAR2,
    SP_APPOINTMENT_FINISH          IN VARCHAR2,
    SP_CONTACT_NAME                IN VARCHAR2,
    SP_CONTACT_PHONE_NUMBER        IN VARCHAR2,
    SP_BINARY_DATA                 IN VARCHAR2,
    SP_LATITUDE                    IN FLOAT,
    SP_LONGITUDE                   IN FLOAT,
    SP_GIS_DATA_SOURCE             IN FLOAT,
    SP_STREET                      IN VARCHAR2,
    SP_CITY                        IN VARCHAR2,
    SP_STATE                       IN VARCHAR2,
    SP_TASK_STATUS_CONTEXT         IN NUMBER,
    SP_IS_CREW_TASK                IN NUMBER,
    SP_COUNTRY_ID                  IN VARCHAR2,
    SP_IS_SCHEDULED                IN NUMBER,
    SP_CUSTOMER_EMAIL              IN VARCHAR2,
    SP_REQUIRED_CREW_SIZE          IN NUMBER,
    SP_IN_JEOPARDY                 IN NUMBER,
    SP_PINNED                      IN NUMBER,
    SP_JEOPARDY_STATE              IN NUMBER,
    SP_DISPLAY_STATUS              IN VARCHAR2,
    SP_DISPATCH_DATE               IN VARCHAR2,
    SP_SCHEDULE_DATE               IN VARCHAR2,
    SP_DISPLAY_DATE                IN VARCHAR2,
    SP_ON_SITE_DATE                IN VARCHAR2,
    SP_COMMENT_TASK                IN VARCHAR2,
    SP_CUSTOMER_REFERENCE          IN VARCHAR2,
    SP_STATE_SUBDIVISION           IN VARCHAR2,
    SP_CITY_SUB_DIVISION           IN VARCHAR2,
    SP_SIGNATURE                   IN VARCHAR2,
    SP_EXTERNAL_REF_ID             IN VARCHAR2,
    SP_TASK_TYPE_CATEGORY          IN VARCHAR2,
    SP_IS_APPOINTMENT              IN NUMBER,
    SP_CANCELLATION_DATE           IN VARCHAR2,
    SP_IS_MEGA_TASK                IN NUMBER,
    SP_IS_BUNDLED                  IN NUMBER,
    SP_IS_MANUALLY_BUNDLED         IN NUMBER,
    SP_MEGA_TASK_PURE_DURATION     IN NUMBER,
    SP_INCOMPLETE_REASON           IN VARCHAR2,
    SP_MC_WORK_PACKAGE_DESCRIPTION IN VARCHAR2,
    SP_MC_COMMENT                  IN VARCHAR2,
    SP_MC_CONTACT_EMAIL            IN VARCHAR2,
    SP_MC_CUSTOMER_CODE            IN VARCHAR2,
    SP_MC_CUSTOMER_PHONE_NUMBER    IN VARCHAR2,
    SP_MC_SALDO_PENDING            IN VARCHAR2,
    SP_MC_BILLING_ACCOUNT_INFO     IN VARCHAR2,
    SP_MC_CONNECTION_DATA          IN VARCHAR2,
    SP_REJECTED_DATE               IN VARCHAR2,
    SP_REJECTION_REASON            IN VARCHAR2,
    SP_CANCELLATION_REASON         IN VARCHAR2,
    SP_STATUS                      IN VARCHAR2,
    SP_VERSION_                    IN NUMBER,
    SP_DESCRIPTION                 IN VARCHAR2,
    SP_DESCRIPTION2                IN VARCHAR2,
    SP_DESCRIPTION3                IN VARCHAR2,
    SP_WS_SOURCE                   IN VARCHAR2,
    SP_RESPONSE OUT VARCHAR2,
    SP_RESPONSE_CODE OUT NUMBER,
    SP_SOLUTION_REASON IN VARCHAR2 )
    
  -------------------------------------------------------------------------------------
  -- Name: PS_INSERT_TASK2
  -- Description: The SP insert or update the task data
  -- Version: 20170419
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- jperez           20170419       [Phase III CC003] Update LAST_STATUS_UPDATE
  --
  -------------------------------------------------------------------------------------
AS
  ID_CURRENT_TASK        NUMBER;
  CURRENT_VERSION        NUMBER;
  ID_TASK_TYPE_CATEGORY  NUMBER;
  ID_CONTRACT_TYPE       NUMBER;
  ID_REGION              NUMBER;
  ID_COUNTRY_ID          NUMBER;
  ID_CANCELLATION_REASON NUMBER;
  ID_TASK_TYPE           NUMBER;
  ID_TASK_STATUS         NUMBER;
  ID_CALENDAR_ID         NUMBER;
  ID_DISTRICT            NUMBER;
  ID_INCOMPLETE_REASON   NUMBER;
  ID_REJECTION_REASON    NUMBER;
  ID_ENGINEER_TYPE       NUMBER;
  ID_SOLUTION_REASON     NUMBER;
  MOD_APPOINTMENT_FINISH TIMESTAMP;
  MOD_APPOINTMENT_START  TIMESTAMP;
  MOD_CANCELLATION_DATE  TIMESTAMP;
  MOD_CONFIRMATION_DATE  TIMESTAMP;
  MOD_CONTACT_DATE       TIMESTAMP;
  MOD_DISPATCH_DATE      TIMESTAMP;
  MOD_DISPLAY_DATE       TIMESTAMP;
  MOD_DUE_DATE           TIMESTAMP;
  MOD_EARLY_START        TIMESTAMP;
  MOD_LATE_START         TIMESTAMP;
  MOD_ON_SITE_DATE       TIMESTAMP;
  MOD_OPEN_DATE          TIMESTAMP;
  MOD_REJECTED_DATE      TIMESTAMP;
  MOD_SCHEDULE_DATE      TIMESTAMP;
  MSG_ERROR              VARCHAR2(255);
BEGIN
  MOD_APPOINTMENT_FINISH := TO_TIMESTAMP(SP_APPOINTMENT_FINISH, 'RR-MM-DD HH24:MI:SS');
  MOD_APPOINTMENT_START  := TO_TIMESTAMP(SP_APPOINTMENT_START, 'RR-MM-DD HH24:MI:SS');
  MOD_CANCELLATION_DATE  :=TO_TIMESTAMP(SP_CANCELLATION_DATE, 'RR-MM-DD HH24:MI:SS');
  MOD_CONFIRMATION_DATE  :=TO_TIMESTAMP(SP_CONFIRMATION_DATE, 'RR-MM-DD HH24:MI:SS');
  MOD_CONTACT_DATE       :=TO_TIMESTAMP(SP_CONTACT_DATE, 'RR-MM-DD HH24:MI:SS');
  MOD_DISPATCH_DATE      :=TO_TIMESTAMP(SP_DISPATCH_DATE, 'RR-MM-DD HH24:MI:SS');
  MOD_DISPLAY_DATE       :=TO_TIMESTAMP(SP_DISPLAY_DATE, 'RR-MM-DD HH24:MI:SS');
  MOD_DUE_DATE           :=TO_TIMESTAMP(SP_DUE_DATE, 'RR-MM-DD HH24:MI:SS');
  MOD_EARLY_START        :=TO_TIMESTAMP(SP_EARLY_START, 'RR-MM-DD HH24:MI:SS');
  MOD_LATE_START         :=TO_TIMESTAMP(SP_LATE_START, 'RR-MM-DD HH24:MI:SS');
  MOD_ON_SITE_DATE       :=TO_TIMESTAMP(SP_ON_SITE_DATE, 'RR-MM-DD HH24:MI:SS');
  MOD_OPEN_DATE          :=TO_TIMESTAMP(SP_OPEN_DATE, 'RR-MM-DD HH24:MI:SS');
  MOD_REJECTED_DATE      :=TO_TIMESTAMP(SP_REJECTED_DATE, 'RR-MM-DD HH24:MI:SS');
  MOD_SCHEDULE_DATE      :=TO_TIMESTAMP(SP_SCHEDULE_DATE, 'RR-MM-DD HH24:MI:SS');
  BEGIN
    SELECT ID
    INTO ID_TASK_TYPE_CATEGORY
    FROM rm_task_type_category
    WHERE name = SP_TASK_TYPE_CATEGORY
    AND status = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_task_type_category con NAME ='
            ||SP_TASK_TYPE_CATEGORY,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro mas de un registro activo en la tabla rm_task_type_category con NAME ='
            ||SP_TASK_TYPE_CATEGORY,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_task_type_category con NAME ='
            ||SP_TASK_TYPE_CATEGORY,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_CONTRACT_TYPE
    FROM rm_contract_type
    WHERE NAME = SP_CONTRACT_TYPE
    AND status = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_contract_type con NAME ='
            ||SP_CONTRACT_TYPE
            || ' la tarea se registrara  con contractType NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_CONTRACT_TYPE := NULL;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla rm_contract_type con NAME ='
            ||SP_CONTRACT_TYPE
            || ' la tarea se registrara  con contractType NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_CONTRACT_TYPE := NULL;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_contract_type con NAME ='
            ||SP_CONTRACT_TYPE
            || ' la tarea se registrara  con contractType NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_CONTRACT_TYPE := NULL;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_REGION
    FROM rm_region
    WHERE NAME = SP_REGION
    AND status = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_region con NAME ='
            ||SP_REGION,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_region con NAME ='
            ||SP_REGION,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_region con NAME ='
            ||SP_REGION,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_COUNTRY_ID
    FROM rm_country
    WHERE NAME = SP_COUNTRY_ID
    AND status = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_country con NAME ='
            ||SP_COUNTRY_ID,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_country con NAME ='
            ||SP_COUNTRY_ID,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_country con NAME ='
            ||SP_COUNTRY_ID,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_CANCELLATION_REASON
    FROM rm_closing_reason
    WHERE NAME              = SP_CANCELLATION_REASON
    AND STATUS              = 'ACTIVE'
    AND CLOSING_REASON_TYPE = 1;
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            SP_WS_SOURCE
            || 'No se encontro un registro activo en la tabla rm_closing_reason con NAME ='
            ||SP_CANCELLATION_REASON
            || ' la tarea se tratara de registrar con cancellation reason NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_CANCELLATION_REASON := NULL;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_closing_reason con NAME ='
            ||SP_CANCELLATION_REASON
            || ' la tarea se tratara de registrar con cancellation reason NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_CANCELLATION_REASON := NULL;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_closing_reason con NAME ='
            ||SP_CANCELLATION_REASON
            ||' la tarea se tratara de registrar con cancellation reason NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_CANCELLATION_REASON := NULL;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_TASK_TYPE
    FROM rm_task_type
    WHERE NAME = SP_TASK_TYPE
    AND status = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_task_type con NAME ='
            ||SP_TASK_TYPE,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_task_type con NAME ='
            ||SP_TASK_TYPE,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_task_type con NAME ='
            ||SP_TASK_TYPE,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_TASK_STATUS
    FROM rm_task_status
    WHERE NAME = SP_TASK_STATUS
    AND status = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_task_status con NAME ='
            ||SP_TASK_STATUS,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_task_status con NAME ='
            ||SP_TASK_STATUS,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_task_status con NAME ='
            ||SP_TASK_STATUS ,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_CALENDAR_ID
    FROM rm_calendar
    WHERE NAME = SP_CALENDAR_ID
    AND status = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF 'ProcessTaskEx' = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_calendar con NAME ='
            ||SP_CALENDAR_ID
            || ' la tarea se tratara de registrar con calendar_id reason NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_CALENDAR_ID := NULL;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF 'ProcessTaskEx' = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_calendar con NAME ='
            ||SP_CALENDAR_ID
            || ' la tarea se tratara de registrar con calendar_id reason NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_CALENDAR_ID := NULL;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF 'ProcessTaskEx' = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_calendar con NAME ='
            ||SP_CALENDAR_ID
            ||' la tarea se tratara de registrar con calendar_id reason NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_CALENDAR_ID := NULL;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_DISTRICT
    FROM rm_district
    WHERE NAME = SP_DISTRICT
    AND status = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_district con NAME ='
            ||SP_DISTRICT,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_district con NAME ='
            ||SP_DISTRICT,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_district con NAME ='
            ||SP_DISTRICT ,
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_INCOMPLETE_REASON
    FROM rm_closing_reason
    WHERE NAME              = SP_INCOMPLETE_REASON
    AND status              = 'ACTIVE'
    AND CLOSING_REASON_TYPE = 3;
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_closing_reason con NAME ='
            ||SP_INCOMPLETE_REASON
            || ' la tarea se tratara de registrar con incomplete_reason_id NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_INCOMPLETE_REASON := NULL;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_closing_reason con NAME ='
            ||SP_INCOMPLETE_REASON
            || ' la tarea se tratara de registrar con incomplete_reason_id NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_INCOMPLETE_REASON := NULL;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_closing_reason con NAME ='
            ||SP_INCOMPLETE_REASON
            || ' la tarea se tratara de registrar con incomplete_reason_id NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_INCOMPLETE_REASON := NULL;
    END;
  END;
  BEGIN
  
    SELECT ID
    INTO ID_REJECTION_REASON
    FROM rm_closing_reason
    WHERE NAME              = SP_REJECTION_REASON
    AND status              = 'ACTIVE'
    AND CLOSING_REASON_TYPE = 2;
    
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_closing_reason con NAME ='
            ||SP_REJECTION_REASON
            || ' la tarea se tratara de registrar con rejection_reason_id NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_REJECTION_REASON := NULL;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_closing_reason con NAME ='
            ||SP_REJECTION_REASON
            || ' la tarea se tratara de registrar con rejection_reason_id NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_REJECTION_REASON := NULL;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_closing_reason con NAME ='
            ||SP_REJECTION_REASON
            || ' la tarea se tratara de registrar con rejection_reason_id NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_REJECTION_REASON := NULL;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_ENGINEER_TYPE
    FROM rm_engineer_type
    WHERE NAME = SP_ENGINEER_TYPE
    AND status = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'No se encontro un registro activo en la tabla rm_engineer_type con NAME ='
            ||SP_ENGINEER_TYPE
            || ' la tarea se tratara de registrar con engineer_type NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_ENGINEER_TYPE := NULL;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_engineer_type con NAME ='
            ||SP_ENGINEER_TYPE
            || ' la tarea se tratara de registrar con engineer_type NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_ENGINEER_TYPE := NULL;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_engineer_type con NAME ='
            ||SP_ENGINEER_TYPE
            || ' la tarea se tratara de registrar con engineer_type NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_ENGINEER_TYPE := NULL;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_SOLUTION_REASON
    FROM rm_closing_reason
    WHERE NAME              = SP_SOLUTION_REASON
    AND STATUS              = 'ACTIVE'
    AND CLOSING_REASON_TYPE = 4;
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
      
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            SP_WS_SOURCE
            || 'No se encontro un registro activo en la tabla rm_closing_reason con NAME ='
            ||SP_SOLUTION_REASON
            || ' la tarea se tratara de registrar con solution reason NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_SOLUTION_REASON := NULL;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Se encontro mas de un registro activo en la tabla tabla rm_closing_reason con NAME ='
            ||SP_SOLUTION_REASON
            || ' la tarea se tratara de registrar con solution reason NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_SOLUTION_REASON := NULL;
    END;
  WHEN OTHERS THEN
    BEGIN
      IF SP_WS_SOURCE = 'ProcessTaskEx' THEN
        INSERT
        INTO RM_TASK_ERROR
          (
            DETAIL_ERROR,
            CALL_ID,
            TASK_NUMBER,
            REQUEST,
            RESPONSE,
            STATUS,
            STATUS_ERROR,
            VERSION
          )
          VALUES
          (
            'Ocurrio un error al buscar un registro activo en la tabla rm_closing_reason con NAME ='
            ||SP_SOLUTION_REASON
            ||' la tarea se tratara de registrar con solution reason NULL',
            SP_CALL_ID,
            SP_NUMBER_TASK,
            SP_DESCRIPTION2,
            SP_DESCRIPTION3,
            'ACTIVE',
            'PENDING',
            1
          );
      END IF;
      ID_SOLUTION_REASON := NULL;
    END;
  END;
  BEGIN
    SELECT ID
    INTO ID_CURRENT_TASK
    FROM rm_task
    WHERE call_id   = SP_CALL_ID
    AND number_task = SP_NUMBER_TASK
    AND status      = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    ID_CURRENT_TASK:=-1;
  END;
  
  IF ID_CURRENT_TASK = -1 THEN
    
    BEGIN
      IF SP_WS_SOURCE    != 'ProcessTaskEx' THEN
        SP_RESPONSE      := 'La tarea CallId: '||SP_CALL_ID|| ' y number: '||SP_NUMBER_TASK || ' no existe para en la base de datos por lo que no fue posible actualizarla';
        SP_RESPONSE_CODE := -1;
        GOTO pasoFinal;
        
      END IF;
      
      --Inserta la nueva tarea
      INSERT
      INTO RM_TASK
        (
          ID,
          STATUS,
          VERSION,
          APPOINTMENT_FINISH,
          APPOINTMENT_START,
          BINARY_DATA,
          CALL_ID,
          CANCELLATION_DATE,
          CITY,
          CITY_SUB_DIVISION,
          COMMENT_TASK,
          CONFIRMATION_DATE,
          CONTACT_DATE,
          CONTACT_NAME,
          CONTACT_PHONE_NUMBER,
          CRITICAL,
          CUSTOMER,
          CUSTOMER_EMAIL,
          CUSTOMER_REFERENCE,
          DESCRIPTION,
          DISPATCH_DATE,
          DISPLAY_DATE,
          DISPLAY_STATUS,
          DUE_DATE,
          DURATION,
          EARLY_START,
          EXTERNAL_REF_ID,
          GIS_DATA_SOURCE,
          IN_JEOPARDY,
          IS_APPOINTMENT,
          IS_BUNDLED,
          IS_CREW_TASK,
          IS_MANUALLY_BUNDLED,
          IS_MEGA_TASK,
          IS_SCHEDULED,
          JEOPARDY_STATE,
          KEY,
          LATE_START,
          LATITUDE,
          LONGITUDE,
          MC_BILLING_ACCOUNT_INFO,
          MC_COMMENT,
          MC_CONNECTION_DATA,
          MC_CONTACT_EMAIL,
          MC_CUSTOMER_CODE,
          MC_CUSTOMER_PHONE_NUMBER,
          MC_SALDO_PENDING,
          MC_WORK_PACKAGE_DESCRIPTION,
          MEGA_TASK_PURE_DURATION,
          NUMBER_TASK,
          NUMBER_REQUIRED_ENGINEERS,
          ON_SITE_DATE,
          OPEN_DATE,
          PINNED,
          POST_CODE,
          PRIORITY,
          REJECTED_DATE,
          REQUIRED_CREW_SIZE,
          REVISION,
          SCHEDULE_DATE,
          SIGNATURE,
          STATE,
          STATE_SUBDIVISION,
          STREET,
          TASK_STATUS_CONTEXT,
          CALENDAR_ID,
          CANCELLATION_REASON,
          CONTRACT_TYPE,
          COUNTRY_ID,
          DISTRICT,
          ENGINEER_TYPE,
          INCOMPLETE_REASON,
          REGION,
          REJECTION_REASON,
          TASK_STATUS,
          TASK_TYPE,
          TASK_TYPE_CATEGORY,
          SOLUTION_REASON,
          LAST_STATUS_UPDATE
        )
        VALUES
        (
          SEQ_TASK.nextval,
          'ACTIVE',
          SP_VERSION_,
          MOD_APPOINTMENT_FINISH,
          MOD_APPOINTMENT_START,
          SP_BINARY_DATA,
          SP_CALL_ID,
          MOD_CANCELLATION_DATE,
          SP_CITY,
          SP_CITY_SUB_DIVISION,
          SP_COMMENT_TASK,
          MOD_CONFIRMATION_DATE,
          MOD_CONTACT_DATE,
          SP_CONTACT_NAME,
          SP_CONTACT_PHONE_NUMBER,
          SP_CRITICAL,
          SP_CUSTOMER,
          SP_CUSTOMER_EMAIL,
          SP_CUSTOMER_REFERENCE,
          SP_DESCRIPTION,
          MOD_DISPATCH_DATE,
          MOD_DISPLAY_DATE,
          SP_TASK_STATUS,
          MOD_DUE_DATE,
          SP_DURATION_,
          MOD_EARLY_START,
          SP_EXTERNAL_REF_ID,
          SP_GIS_DATA_SOURCE,
          SP_IN_JEOPARDY,
          SP_IS_APPOINTMENT,
          SP_IS_BUNDLED,
          SP_IS_CREW_TASK,
          SP_IS_MANUALLY_BUNDLED,
          SP_IS_MEGA_TASK,
          SP_IS_SCHEDULED,
          SP_JEOPARDY_STATE,
          SP_KEY_,
          MOD_LATE_START,
          SP_LATITUDE,
          SP_LONGITUDE,
          SP_MC_BILLING_ACCOUNT_INFO,
          SP_MC_COMMENT,
          SP_MC_CONNECTION_DATA,
          SP_MC_CONTACT_EMAIL,
          SP_MC_CUSTOMER_CODE,
          SP_MC_CUSTOMER_PHONE_NUMBER,
          SP_MC_SALDO_PENDING,
          SP_MC_WORK_PACKAGE_DESCRIPTION,
          SP_MEGA_TASK_PURE_DURATION,
          SP_NUMBER_TASK,
          SP_NUMBER_REQUIRED_ENGINEERS,
          MOD_ON_SITE_DATE,
          MOD_OPEN_DATE,
          SP_PINNED,
          SP_POST_CODE,
          SP_PRIORITY,
          MOD_REJECTED_DATE,
          SP_REQUIRED_CREW_SIZE,
          SP_REVISION,
          MOD_SCHEDULE_DATE,
          SP_SIGNATURE,
          SP_STATE,
          SP_STATE_SUBDIVISION,
          SP_STREET,
          SP_TASK_STATUS_CONTEXT,
          ID_CALENDAR_ID,
          ID_CANCELLATION_REASON,
          ID_CONTRACT_TYPE,
          ID_COUNTRY_ID,
          ID_DISTRICT,
          ID_ENGINEER_TYPE,
          ID_INCOMPLETE_REASON,
          ID_REGION,
          ID_REJECTION_REASON,
          ID_TASK_STATUS,
          ID_TASK_TYPE,
          ID_TASK_TYPE_CATEGORY,
          ID_SOLUTION_REASON,
          SYSDATE
        );
        
        
    EXCEPTION
    WHEN OTHERS THEN
      SP_RESPONSE      := 'Error al insertar la tarea CallId: '||SP_CALL_ID|| ' y number: '||SP_NUMBER_TASK;
      SP_RESPONSE_CODE := -1;
      MSG_ERROR        := SQLERRM;
      INSERT
      INTO RM_TASK_ERROR
        (
          DETAIL_ERROR,
          CALL_ID,
          TASK_NUMBER,
          REQUEST,
          RESPONSE,
          STATUS,
          STATUS_ERROR,
          VERSION
        )
        VALUES
        (
          'Ocurrio un error al tratar de insertar la tarea el error reportador por la DB:'
          || MSG_ERROR,
          SP_CALL_ID,
          SP_NUMBER_TASK,
          SP_DESCRIPTION2,
          SP_DESCRIPTION3,
          'ACTIVE',
          'PENDING',
          1
        );
      GOTO pasoFinal;
    END;
  ELSE
    BEGIN
    
      SELECT VERSION INTO CURRENT_VERSION FROM RM_TASK WHERE ID = ID_CURRENT_TASK;
      CURRENT_VERSION:= CURRENT_VERSION+1;
      
      --Actualiza la tarea si ya existe
      UPDATE RM_TASK
      SET STATUS                   ='ACTIVE',
        VERSION                    =CURRENT_VERSION,
        APPOINTMENT_FINISH         =MOD_APPOINTMENT_FINISH,
        APPOINTMENT_START          =MOD_APPOINTMENT_START,
        BINARY_DATA                =SP_BINARY_DATA,
        CALL_ID                    =SP_CALL_ID,
        CANCELLATION_DATE          =MOD_CANCELLATION_DATE,
        CITY                       =SP_CITY,
        CITY_SUB_DIVISION          =SP_CITY_SUB_DIVISION,
        COMMENT_TASK               =SP_COMMENT_TASK,
        CONFIRMATION_DATE          =MOD_CONFIRMATION_DATE,
        CONTACT_DATE               =MOD_CONTACT_DATE,
        CONTACT_NAME               =SP_CONTACT_NAME,
        CONTACT_PHONE_NUMBER       =SP_CONTACT_PHONE_NUMBER,
        CRITICAL                   =SP_CRITICAL,
        CUSTOMER                   =SP_CUSTOMER,
        CUSTOMER_EMAIL             =SP_CUSTOMER_EMAIL,
        CUSTOMER_REFERENCE         =SP_CUSTOMER_REFERENCE,
        DESCRIPTION                =SP_DESCRIPTION,
        DISPATCH_DATE              =MOD_DISPATCH_DATE,
        DISPLAY_DATE               =MOD_DISPLAY_DATE,
        DISPLAY_STATUS             =SP_TASK_STATUS,
        DUE_DATE                   =MOD_DUE_DATE,
        DURATION                   =SP_DURATION_,
        EARLY_START                =MOD_EARLY_START,
        EXTERNAL_REF_ID            =SP_EXTERNAL_REF_ID,
        GIS_DATA_SOURCE            =SP_GIS_DATA_SOURCE,
        IN_JEOPARDY                =SP_IN_JEOPARDY,
        IS_APPOINTMENT             =SP_IS_APPOINTMENT,
        IS_BUNDLED                 =SP_IS_BUNDLED,
        IS_CREW_TASK               =SP_IS_CREW_TASK,
        IS_MANUALLY_BUNDLED        =SP_IS_MANUALLY_BUNDLED,
        IS_MEGA_TASK               =SP_IS_MEGA_TASK,
        IS_SCHEDULED               =SP_IS_SCHEDULED,
        JEOPARDY_STATE             =SP_JEOPARDY_STATE,
        KEY                        =SP_KEY_,
        LATE_START                 =MOD_LATE_START,
        LATITUDE                   =SP_LATITUDE,
        LONGITUDE                  =SP_LONGITUDE,
        MC_BILLING_ACCOUNT_INFO    =SP_MC_BILLING_ACCOUNT_INFO,
        MC_COMMENT                 =SP_MC_COMMENT,
        MC_CONNECTION_DATA         =SP_MC_CONNECTION_DATA,
        MC_CONTACT_EMAIL           =SP_MC_CONTACT_EMAIL,
        MC_CUSTOMER_CODE           =SP_MC_CUSTOMER_CODE,
        MC_CUSTOMER_PHONE_NUMBER   =SP_MC_CUSTOMER_PHONE_NUMBER,
        MC_SALDO_PENDING           =SP_MC_SALDO_PENDING,
        MC_WORK_PACKAGE_DESCRIPTION=SP_MC_WORK_PACKAGE_DESCRIPTION,
        MEGA_TASK_PURE_DURATION    =SP_MEGA_TASK_PURE_DURATION,
        NUMBER_TASK                =SP_NUMBER_TASK,
        NUMBER_REQUIRED_ENGINEERS  =SP_NUMBER_REQUIRED_ENGINEERS,
        ON_SITE_DATE               =MOD_ON_SITE_DATE,
        OPEN_DATE                  =MOD_OPEN_DATE,
        PINNED                     =SP_PINNED,
        POST_CODE                  =SP_POST_CODE,
        PRIORITY                   =SP_PRIORITY,
        REJECTED_DATE              =MOD_REJECTED_DATE,
        REQUIRED_CREW_SIZE         =SP_REQUIRED_CREW_SIZE,
        REVISION                   =SP_REVISION,
        SCHEDULE_DATE              =MOD_SCHEDULE_DATE,
        SIGNATURE                  =SP_SIGNATURE,
        STATE                      =SP_STATE,
        STATE_SUBDIVISION          =SP_STATE_SUBDIVISION,
        STREET                     =SP_STREET,
        TASK_STATUS_CONTEXT        =SP_TASK_STATUS_CONTEXT,
        CALENDAR_ID                =ID_CALENDAR_ID,
        CANCELLATION_REASON        =ID_CANCELLATION_REASON,
        CONTRACT_TYPE              =ID_CONTRACT_TYPE,
        COUNTRY_ID                 =ID_COUNTRY_ID,
        DISTRICT                   =ID_DISTRICT,
        ENGINEER_TYPE              =ID_ENGINEER_TYPE,
        INCOMPLETE_REASON          =ID_INCOMPLETE_REASON,
        REGION                     =ID_REGION,
        REJECTION_REASON           =ID_REJECTION_REASON,
        TASK_STATUS                =ID_TASK_STATUS,
        TASK_TYPE                  =ID_TASK_TYPE,
        TASK_TYPE_CATEGORY         =ID_TASK_TYPE_CATEGORY,
        SOLUTION_REASON            =ID_SOLUTION_REASON,
        LAST_STATUS_UPDATE         =SYSDATE
      WHERE ID                     = ID_CURRENT_TASK;
      
      SP_RESPONSE                 := 'OK';
      SP_RESPONSE_CODE            := 0;
      
      
    EXCEPTION
    WHEN OTHERS THEN
      SP_RESPONSE      := 'Error al actualizar la tarea CallId: '||SP_CALL_ID|| ' y number: '||SP_NUMBER_TASK;
      SP_RESPONSE_CODE := -1;
      MSG_ERROR        := SQLERRM;
      INSERT
      INTO RM_TASK_ERROR
        (
          DETAIL_ERROR,
          CALL_ID,
          TASK_NUMBER,
          REQUEST,
          RESPONSE,
          STATUS,
          STATUS_ERROR,
          VERSION
        )
        VALUES
        (
          'Ocurrio un error al tratar de actualizar la tarea el error reportador por la DB:'
          || MSG_ERROR,
          SP_CALL_ID,
          SP_NUMBER_TASK,
          SP_DESCRIPTION2,
          SP_DESCRIPTION3,
          'ACTIVE',
          'PENDING',
          1
        );
      GOTO pasoFinal;
    END;
  END IF;
  SP_RESPONSE      := 'OK';
  SP_RESPONSE_CODE := 0;
  <<pasoFinal>>
  NULL;
END PS_INSERT_TASK2;

/
--------------------------------------------------------
--  DDL for Procedure SP_COLLECT_EQUIPMENT
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_COLLECT_EQUIPMENT" (
    COLLECTED_LIST      IN TYPE_ASSI_COMPLETE_COLLECT,
    RM_SUPERVISOR_OWNER IN RM_PROVIDER.ID%TYPE,
    RM_PROVIDER_ID      IN RM_PROVIDER.ID%TYPE,
    ID_ENGINEER         IN RM_ENGINEER.ID%TYPE,
    SP_CALL_ID          IN VARCHAR2,
    ID_TASK             IN RM_TASK.ID%TYPE,
    SP_REQUEST          IN VARCHAR2,
    SP_RESPONSE OUT VARCHAR2,
    SP_RESPONSE_CODE OUT NUMBER)
AS
  VF_SERIAL RM_WAREHOUSE_MATERIAL.SERIAL%TYPE;
  VF_EXTERNAL_REF_ID RM_WAREHOUSE_MATERIAL.EXTERNAL_REF_ID%TYPE;
  VF_TYPE_NAME RM_WAREHOUSE_MATERIAL.NAME%TYPE;
  VF_STATUS RM_WAREHOUSE_MATERIAL.MATERIAL_STATUS%TYPE;
  VF_COLLECT_STATUS RM_WAREHOUSE_MATERIAL.COLLECT_STATUS%TYPE;
  TMP_MATERIAL_CODE RM_MATERIAL.CODE%TYPE;
  TMP_MATERIAL_NAME RM_MATERIAL.NAME%TYPE;
  TMP_MATERIAL_DESCRIPTION RM_MATERIAL.DESCRIPTION%TYPE;
  TMP_MATERIAL_TYPE RM_MATERIAL.TYPE%TYPE;
  TMP_MATERIAL_MEASURE RM_MATERIAL.MEASURE%TYPE;
  TMP_MATERIAL_CATEGORY RM_MATERIAL.MATERIAL_TYPE_CATEGORY%TYPE;
BEGIN
  ---
  ---
  ---
  SP_RESPONSE_CODE := 0;
  SP_RESPONSE      := 'OK';
  ---
  ---
  ---
  IF COLLECTED_LIST.COUNT > 0 THEN
    FOR i IN COLLECTED_LIST.FIRST..COLLECTED_LIST.LAST
    LOOP
      IF COLLECTED_LIST ( i ) .EXTERNAL_REF_ID IS NOT NULL THEN
        BEGIN
          ---
          --- Se asigna el valor en cada iteracion para cuando suceda una excepcion
          ---
          VF_SERIAL          := COLLECTED_LIST(i).SERIAL;
          VF_EXTERNAL_REF_ID := COLLECTED_LIST(i).EXTERNAL_REF_ID;
          VF_TYPE_NAME       := COLLECTED_LIST(i).TYPE_NAME;
          VF_STATUS          := COLLECTED_LIST(i).STATUS;
          VF_COLLECT_STATUS  := COLLECTED_LIST(i).COLLECT_STATUS;
          ---
          --- Se validan los parámetros obligatorios
          ---
          IF VF_TYPE_NAME    IS NULL THEN
            SP_RESPONSE_CODE := -20;
            SP_RESPONSE      := 'El MCMVEquipmentCollected->MaterialType->Name es obligatorio, verificar el registro con ExternalRefID='||VF_EXTERNAL_REF_ID;
            ROLLBACK;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                SP_REQUEST
              );
            RETURN;
          END IF;
          ---
          --- Se valida la existencia del tipo material
          ---
          SELECT /*+ RESULT_CACHE */ CODE,
            NAME,
            DESCRIPTION,
            TYPE,
            MEASURE,
            MATERIAL_TYPE_CATEGORY
          INTO TMP_MATERIAL_CODE,
            TMP_MATERIAL_NAME,
            TMP_MATERIAL_DESCRIPTION,
            TMP_MATERIAL_TYPE,
            TMP_MATERIAL_MEASURE,
            TMP_MATERIAL_CATEGORY
          FROM RM_MATERIAL
          WHERE NAME = VF_TYPE_NAME;
          ---
          ---
          ---
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          BEGIN
            ---
            ---
            ---
            SP_RESPONSE_CODE := -21;
            SP_RESPONSE      := 'No existe RM_MATERIAL para el equipo recuperado con nombre '||VF_TYPE_NAME;
            ---
            ---
            ---
            ROLLBACK;
            ---
            ---
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_TYPE_NAME,
                SP_REQUEST
              );
          END;
          ---
          ---
          ---
          RETURN;
          ---
          ---
          ---
        WHEN TOO_MANY_ROWS THEN
          BEGIN
            ---
            ---
            ---
            SP_RESPONSE_CODE := -22;
            SP_RESPONSE      := 'Se encontraron varios registros activos en la tabla RM_MATERIAL para material recuperado '||VF_TYPE_NAME;
            ---
            ---
            ---
            ROLLBACK;
            ---
            ---
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_TYPE_NAME,
                SP_REQUEST
              );
            ---
            ---
            ---
            RETURN;
            ---
            ---
            ---
          END;
        WHEN OTHERS THEN
          BEGIN
            ---
            ---
            ---
            SP_RESPONSE_CODE := -23;
            SP_RESPONSE      := 'Ocurrió un error al buscar un registro activo en la tabla RM_MATERIAL '||VF_TYPE_NAME||' '||SQLERRM;
            ---
            ---
            ---
            ROLLBACK;
            ---
            ---
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_TYPE_NAME,
                SP_REQUEST
              );
            ---
            ---
            ---
            RETURN;
            ---
            ---
            ---
          END;
        END;
        BEGIN
          ---
          --- Siempre se genera un nuevo registro para materiales recuperados
          ---
          INSERT
          INTO RM_WAREHOUSE_MATERIAL
            (
              ID,
              CODE,
              NAME,
              SERIAL,
              DESCRIPTION,
              TYPE,
              MEASURE,
              AVAILABLE,
              MATERIAL_STATUS,
              OWNER_TYPE,
              SUPERVISOR_OWNER,
              PROVIDER_OWNER,
              TECHNICIAN_OWNER,
              STATUS,
              VERSION,
              EXTERNAL_REF_ID,
              CALL_ID,
              TASK,
              MATERIAL_TYPE_CATEGORY,
              COLLECT_STATUS
            )
            VALUES
            (
              SEQ_WAREHOUSE_MATERIAL.nextval,
              TMP_MATERIAL_CODE,
              TMP_MATERIAL_NAME,
              VF_SERIAL,
              TMP_MATERIAL_DESCRIPTION,
              TMP_MATERIAL_TYPE,
              TMP_MATERIAL_MEASURE,
              1,
              VF_STATUS,
              'TECHNICIAN',
              RM_SUPERVISOR_OWNER,
              RM_PROVIDER_ID,
              ID_ENGINEER,
              'ACTIVE',
              1,
              VF_EXTERNAL_REF_ID,
              SP_CALL_ID,
              ID_TASK,
              TMP_MATERIAL_CATEGORY,
              VF_COLLECT_STATUS
            );
          ---
          ---
          ---
          SP_RESPONSE      := 'OK';
          SP_RESPONSE_CODE := 0;
          ---
          ---
          ---
        EXCEPTION
        WHEN OTHERS THEN
          ---
          ---
          ---
          SP_RESPONSE      := 'Error al insertar equipo recuperado '||VF_TYPE_NAME||' con el SERIAL = ' || COLLECTED_LIST(i).SERIAL || ' y EXTERNALREFID = ' || COLLECTED_LIST(i).EXTERNAL_REF_ID||' '||SQLERRM;
          SP_RESPONSE_CODE := -24;
          ---
          ---
          ---
          ROLLBACK;
          ---
          ---
          ---
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              EXTERNALREFID,
              SERIAL,
              NAME,
              REQUEST
            )
            VALUES
            (
              SUBSTR(SP_RESPONSE, 0, 3999),
              VF_EXTERNAL_REF_ID,
              VF_SERIAL,
              VF_TYPE_NAME,
              SP_REQUEST
            );
          ---
          ---
          ---
        END;
        ---
        ---
        ---
      END IF;
    END LOOP;
  END IF;
END SP_COLLECT_EQUIPMENT;

/
--------------------------------------------------------
--  DDL for Procedure SP_CONSUME_EQUIPMENT
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_CONSUME_EQUIPMENT" (
    EQUIPMENT_USE       IN TYPE_ASSI_COMPLETE_EQUIPUSED,
    RM_SUPERVISOR_OWNER IN RM_PROVIDER.ID%TYPE,
    RM_PROVIDER_ID      IN RM_PROVIDER.ID%TYPE,
    ID_ENGINEER         IN RM_ENGINEER.ID%TYPE,
    SP_CALL_ID          IN VARCHAR2,
    ID_TASK             IN RM_TASK.ID%TYPE,
    SP_REQUEST          IN VARCHAR2,
    SP_RESPONSE OUT VARCHAR2,
    SP_RESPONSE_CODE OUT NUMBER )
AS
  ID_MATERIAL RM_WAREHOUSE_MATERIAL.ID%TYPE;
  ENGINEER_OWNER_ID RM_WAREHOUSE_MATERIAL.TECHNICIAN_OWNER%TYPE;
  VF_SERIAL          VARCHAR2(255);
  VF_EXTERNAL_REF_ID VARCHAR2(255);
  VF_DESCRIPTION     VARCHAR2(255);
  VF_NAME            VARCHAR2(255);
  VF_CODE            VARCHAR2(255);
  RM_MATERIAL_TYPE_CATEGORY RM_WAREHOUSE_MATERIAL.MATERIAL_TYPE_CATEGORY%TYPE;
  RM_DESCRIPTION RM_WAREHOUSE_MATERIAL.DESCRIPTION%TYPE;
  RM_NAME RM_WAREHOUSE_MATERIAL.NAME%TYPE;
BEGIN
  ---
  ---
  ---
  SP_RESPONSE_CODE := 0;
  SP_RESPONSE      := 'OK';
  ---
  ---
  ---
  IF EQUIPMENT_USE.COUNT > 0 THEN
    FOR i IN EQUIPMENT_USE.FIRST..EQUIPMENT_USE.LAST
    LOOP
      IF EQUIPMENT_USE ( i ) .EXTERNAL_REF_ID IS NOT NULL THEN
        BEGIN
          ---
          ---
          ---
          VF_SERIAL          := EQUIPMENT_USE(i).SERIAL;
          VF_EXTERNAL_REF_ID := EQUIPMENT_USE(i).EXTERNAL_REF_ID;
          VF_DESCRIPTION     := EQUIPMENT_USE(i).DESCRIPTION;
          VF_CODE            := EQUIPMENT_USE(i).ID;
          ---
          --- Se validan los parámetros obligatorios
          ---
          IF VF_CODE         IS NULL THEN
            SP_RESPONSE_CODE := -30;
            SP_RESPONSE      := 'El MCMVEquipmentUsed->ID es obligatorio, verificar el registro con ExternalRefID='||VF_EXTERNAL_REF_ID;
            ROLLBACK;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                SP_REQUEST
              );
            RETURN;
          END IF;
          ---
          --- Validacion del material
          ---
          SELECT ID,
            TECHNICIAN_OWNER
          INTO ID_MATERIAL,
            ENGINEER_OWNER_ID
          FROM RM_WAREHOUSE_MATERIAL rmwm
          WHERE rmwm.CODE          = VF_CODE
          AND rmwm.SERIAL          = VF_SERIAL
          AND rmwm.EXTERNAL_REF_ID = VF_EXTERNAL_REF_ID
          AND rmwm.STATUS          = 'ACTIVE';
          ---
          --- Validacion del inventario del técnico
          ---
          IF ENGINEER_OWNER_ID != ID_ENGINEER THEN
            ---
            --- Se genera un error en caso de que el material exista pero en otro técnico
            ---
            SP_RESPONSE_CODE := -31;
            SP_RESPONSE      := 'El equipo existe pero no se encuentra en el inventario del técnico';
            ---
            --- Se genera un error en caso de que el material exista pero en otro técnico
            ---
            ROLLBACK;
            ---
            --- Se genera un error en caso de encontrar varios equipos iguales
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            ---
            --- Se genera un error en caso de que el material exista pero en otro técnico
            ---
            --
            RETURN;
          END IF;
          ---
          ---
          ---
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          BEGIN
            ---
            --- Se genera un warning en caso de no encontrar el material
            ---
            SP_RESPONSE_CODE := 0;
            SP_RESPONSE      := 'No se encontro un registro activo en la tabla RM_WAREHOUSE_MATERIAL, se procede a insertar el equipo';
            ---
            --- Validacion del material
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            ---
            --- Busca el material para insertar
            ---
            SELECT /*+ RESULT_CACHE */ MATERIAL_TYPE_CATEGORY,
              NAME,
              DESCRIPTION
            INTO RM_MATERIAL_TYPE_CATEGORY,
              RM_NAME,
              RM_DESCRIPTION
            FROM RM_MATERIAL
            WHERE CODE = VF_CODE
            AND STATUS = 'ACTIVE';
            ---
            --- Inserta el material en caso de que no exista
            ---
            INSERT
            INTO RM_WAREHOUSE_MATERIAL
              (
                ID,
                CODE,
                NAME,
                SERIAL,
                DESCRIPTION,
                TYPE,
                MEASURE,
                AVAILABLE,
                MATERIAL_STATUS,
                OWNER_TYPE,
                SUPERVISOR_OWNER,
                PROVIDER_OWNER,
                TECHNICIAN_OWNER,
                STATUS,
                VERSION,
                EXTERNAL_REF_ID,
                CALL_ID,
                TASK,
                MATERIAL_TYPE_CATEGORY
              )
              VALUES
              (
                SEQ_WAREHOUSE_MATERIAL.nextval,
                VF_CODE,
                VF_DESCRIPTION,
                VF_SERIAL,
                RM_DESCRIPTION,
                'SERIAL',
                'UNITS',
                1,
                'CONSUMED',
                'TECHNICIAN',
                RM_SUPERVISOR_OWNER,
                RM_PROVIDER_ID,
                ID_ENGINEER,
                'ACTIVE',
                1,
                VF_EXTERNAL_REF_ID,
                SP_CALL_ID,
                ID_TASK,
                RM_MATERIAL_TYPE_CATEGORY
              );
            ---
            --- respuesta de exito
            ---
            SP_RESPONSE      := 'OK';
            SP_RESPONSE_CODE := 0;
            ---
            ---
            ---
          EXCEPTION
          WHEN OTHERS THEN
            ---
            ---
            ---
            SP_RESPONSE      := 'Error al insertar el equipo '||VF_CODE||', '||VF_DESCRIPTION||' con el SERIAL = ' || VF_SERIAL || ' y EXTERNALREFID = ' || VF_EXTERNAL_REF_ID || ' '||SQLERRM;
            SP_RESPONSE_CODE := -35;
            ---
            ---
            ---
            ROLLBACK;
            ---
            ---
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                SUBSTR(SP_RESPONSE, 0, 3999),
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            ---
            ---
            ---
            RETURN;
            ---
            ---
            ---
          END;
        WHEN TOO_MANY_ROWS THEN
          BEGIN
            ---
            --- Se genera un error en caso de encontrar varios equipos iguales
            ---
            SP_RESPONSE_CODE := -32;
            SP_RESPONSE      := 'Se encontraron varios registros activos en la tabla RM_WAREHOUSE_MATERIAL con external_ref_id='||VF_EXTERNAL_REF_ID;
            ---
            --- Se genera rollback
            ---
            ROLLBACK;
            ---
            --- Se genera un error en caso de encontrar varios equipos iguales
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            ---
            ---
            ---
            RETURN;
          END;
        WHEN OTHERS THEN
          BEGIN
            ---
            --- Se genera un error desconocido
            ---
            SP_RESPONSE_CODE := -33;
            SP_RESPONSE      := 'Ocurrió un error al buscar un registro activo en la tabla RM_WAREHOUSE_MATERIAL con SERIAL = '||VF_SERIAL;
            ---
            --- Se genera rollback
            ---
            ROLLBACK;
            ---
            ---
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            ---
            ---
            ---
            RETURN;
          END;
        END;
        BEGIN
          ---
          --- Se actualiza el equipo a consumido
          ---
          UPDATE RM_WAREHOUSE_MATERIAL
          SET MATERIAL_STATUS = 'CONSUMED',
            CALL_ID           = SP_CALL_ID,
            TASK              = ID_TASK,
            VERSION           = VERSION + 1
          WHERE ID            = ID_MATERIAL;
          ---
          --- Se genera un error desconocido
          ---
          SP_RESPONSE      := 'OK';
          SP_RESPONSE_CODE := 0;
          ---
          ---
          ---
        EXCEPTION
        WHEN OTHERS THEN
          ---
          --- Se genera un error desconocido
          ---
          SP_RESPONSE      := 'Error al actualizar el equipo con el SERIAL = ' || EQUIPMENT_USE(i).SERIAL || 'y EXTERNALREFID = ' || EQUIPMENT_USE(i).EXTERNAL_REF_ID||' '||SQLERRM;
          SP_RESPONSE_CODE := -34;
          ---
          --- Rollback
          ---
          ROLLBACK;
          ---
          --- Se genera un error desconocido
          ---
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              EXTERNALREFID,
              SERIAL,
              NAME,
              REQUEST
            )
            VALUES
            (
              SUBSTR(SP_RESPONSE, 0, 3999),
              VF_EXTERNAL_REF_ID,
              VF_SERIAL,
              VF_DESCRIPTION,
              SP_REQUEST
            );
          ---
          --- Se genera un error en caso de que el material exista pero en otro técnico
          ---
          RETURN;
        END;
      END IF;
    END LOOP;
  END IF;
END SP_CONSUME_EQUIPMENT;

/
--------------------------------------------------------
--  DDL for Procedure SP_CONSUME_LABORS
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_CONSUME_LABORS" (
    LABORS_USED    IN TYPE_ASSI_COMPLETE_LABORUSED,
    RM_PROVIDER_ID IN RM_PROVIDER.ID%TYPE,
    ID_ENGINEER    IN RM_ENGINEER.ID%TYPE,
    SP_CALL_ID     IN VARCHAR2,
    ID_TASK        IN RM_TASK.ID%TYPE,
    SP_REQUEST     IN VARCHAR2,
    SP_RESPONSE OUT VARCHAR2,
    SP_RESPONSE_CODE OUT NUMBER )
  -------------------------------------------------------------------------------------
  -- Name: SP_CONSUME_LABORS
  -- Description: This SP is called in the OMA assigmentComplete service, the SP allow
  --              insert new row in RM_LABOR for each labor consume
  -- Version: 20170530
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- jperez           20170530       [ISSUE] Refactor for optimization
  -------------------------------------------------------------------------------------
AS
  RM_LABOR_TYPE_ID RM_LABOR.ID%TYPE;
BEGIN
  ---
  ---
  ---
  SP_RESPONSE_CODE := 0;
  SP_RESPONSE      := 'OK';
  ---
  ---
  ---
  IF LABORS_USED.COUNT > 0 THEN
    ---
    ---
    ---
    FOR i IN LABORS_USED.FIRST..LABORS_USED.LAST
    LOOP
      ---
      ---
      ---
      IF LABORS_USED ( i ) .LABORNAME IS NOT NULL THEN
        ---
        ---
        ---
        BEGIN
          ---
          --- Se validan los parámetros obligatorios
          ---
          IF LABORS_USED(i).LABORNAME    IS NULL THEN
            SP_RESPONSE_CODE := -20;
            SP_RESPONSE      := 'El MCLaboresUsed->LaboresType->Name es obligatorio, verificar el registro con ExternalRefID='||LABORS_USED(i).EXTERNALREFID;
            ROLLBACK;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                LABORS_USED(i).EXTERNALREFID,
                SP_REQUEST
              );
            RETURN;
          END IF;
          ---
          --- Se valida la existencia del labor type
          ---
          SELECT /*+ RESULT_CACHE */ ID
          INTO RM_LABOR_TYPE_ID
          FROM RM_LABOR_TYPE rmlt
          WHERE rmlt.NAME = LABORS_USED(i).LABORNAME
          AND rmlt.STATUS = 'ACTIVE';
          ---
          ---
          ---
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          ---
          ---
          ---
          SP_RESPONSE_CODE := -41;
          SP_RESPONSE      := 'No se encontro un registro activo en la tabla RM_LABOR_TYPE con NAME = ' ||LABORS_USED(i).LABORNAME;
          ---
          ---
          ---
          ROLLBACK;
          ---
          ---
          ---
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              REQUEST
            )
            VALUES
            (
              SP_RESPONSE,
              SP_REQUEST
            );
          ---
          ---
          ---
          RETURN;
          ---
          ---
          ---
        WHEN TOO_MANY_ROWS THEN
          ---
          ---
          ---
          ROLLBACK;
          ---
          ---
          ---
          SP_RESPONSE_CODE := -42;
          SP_RESPONSE      := 'Se encontraron varios registros activos en la tabla RM_LABOR_TYPE con NAME = ' ||LABORS_USED(i).LABORNAME;
          ---
          ---
          ---
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              REQUEST
            )
            VALUES
            (
              SP_RESPONSE,
              SP_REQUEST
            );
          ---
          ---
          ---
          RETURN;
          ---
          ---
          ---
        WHEN OTHERS THEN
          ---
          ---
          ---
          ROLLBACK;
          ---
          ---
          ---
          SP_RESPONSE_CODE := -43;
          SP_RESPONSE      := 'Ocurrió un error al consultar el registro activo en la tabla RM_LABOR_TYPE con NAME = ' ||LABORS_USED(i).LABORNAME;
          ---
          ---
          ---
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              REQUEST
            )
            VALUES
            (
              SP_RESPONSE,
              SP_REQUEST
            );
          ---
          ---
          ---
          --
          RETURN;
          ---
          ---
          ---
        END;
        BEGIN
          ---
          ---
          ---
          INSERT
          INTO RM_LABOR
            (
              ID,
              WO_NUMBER,
              TASK_ID,
              ENGINEER_ID,
              PROVIDER_ID,
              LABOR_TYPE_ID,
              QUANTITY,
              CREATION_DATE,
              STATUS,
              VERSION,
              KEY,
              EXTERNALREFID
            )
            VALUES
            (
              SEQ_LABOR.NEXTVAL,
              SP_CALL_ID,
              ID_TASK,
              ID_ENGINEER,
              RM_PROVIDER_ID,
              RM_LABOR_TYPE_ID,
              LABORS_USED(i).QUANTITYUSED,
              SYSDATE,
              'ACTIVE',
              1,
              LABORS_USED(i).KEY,
              LABORS_USED(i).EXTERNALREFID
            );
          ---
          ---
          ---
          SP_RESPONSE      := 'OK';
          SP_RESPONSE_CODE := 0;
          ---
          ---
          ---
        EXCEPTION
        WHEN OTHERS THEN
          ---
          ---
          ---
          SP_RESPONSE      := 'Error al tratar de insertar la labor consumida KEY = ' || LABORS_USED(i).KEY || ' y EXTERNALREFID = ' || LABORS_USED(i).EXTERNALREFID||' '||SQLERRM;
          SP_RESPONSE_CODE := -44;
          ---
          ---
          ---
          ROLLBACK;
          ---
          ---
          ---
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              REQUEST
            )
            VALUES
            (
              SP_RESPONSE,
              SP_REQUEST
            );
          ---
          ---
          ---
          --
          RETURN;
          ---
          ---
          ---
        END;
      END IF;
    END LOOP;
  END IF;
END SP_CONSUME_LABORS;

/
--------------------------------------------------------
--  DDL for Procedure SP_CONSUME_MATERIALS
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_CONSUME_MATERIALS" (
    CONSUME_MATERIALS   IN TYPE_ASSI_COMPLETE_USED,
    RM_PROVIDER_ID      IN RM_PROVIDER.ID%TYPE,
    RM_SUPERVISOR_OWNER IN RM_PROVIDER.ID%TYPE,
    ID_ENGINEER         IN RM_ENGINEER.ID%TYPE,
    SP_CALL_ID          IN VARCHAR2,
    ID_TASK             IN RM_TASK.ID%TYPE,
    SP_REQUEST          IN VARCHAR2,
    SP_RESPONSE OUT VARCHAR2,
    SP_RESPONSE_CODE OUT NUMBER)
AS
  VF_EXTERNAL_REF_ID VARCHAR2(255);
  VF_DESCRIPTION     VARCHAR2(255);
  VF_NAME            VARCHAR2(64 CHAR);
  VF_ID RM_WAREHOUSE_MATERIAL.CODE%TYPE;
  VF_QUANTITY_USE RM_WAREHOUSE_MATERIAL.AVAILABLE%TYPE;
  VF_METER_START RM_WAREHOUSE_MATERIAL.USE_METER_START%TYPE;
  VF_METER_FINISH RM_WAREHOUSE_MATERIAL.USE_METER_FINISH%TYPE;
  ID_MATERIAL RM_WAREHOUSE_MATERIAL.ID%TYPE;
BEGIN
  ---
  ---
  ---
  SP_RESPONSE_CODE := 0;
  SP_RESPONSE      := 'OK';
  ---
  ---
  ---
  IF CONSUME_MATERIALS.COUNT > 0 THEN
    FOR i IN CONSUME_MATERIALS.FIRST..CONSUME_MATERIALS.LAST
    LOOP
      IF CONSUME_MATERIALS ( i ) .EXTERNAL_REF_ID IS NOT NULL THEN
        BEGIN
          ---
          --- Se asigna el valor en cada iteracion para cuando suceda una excepcion
          ---
          VF_EXTERNAL_REF_ID := CONSUME_MATERIALS(i).EXTERNAL_REF_ID;
          VF_DESCRIPTION     := CONSUME_MATERIALS(i).DESCRIPTION;
          VF_NAME            := CONSUME_MATERIALS(i).TYPE_NAME;
          VF_QUANTITY_USE    := CONSUME_MATERIALS(i).QUANTITY_USED;
          VF_METER_START     := CONSUME_MATERIALS(i).METER_START;
          VF_METER_FINISH    := CONSUME_MATERIALS(i).METER_FINISH;
          VF_ID              := CONSUME_MATERIALS(i).ID;
          ---
          --- Se validan los parámetros obligatorios
          ---
          IF VF_NAME IS NULL AND VF_ID IS NULL THEN
            ---
            ---
            ---
            SP_RESPONSE_CODE := -30;
            SP_RESPONSE      := 'Se debe suministar el MCMVMaterialUsed->MaterialType->Name o el MCMVMaterialUsed->ID, verificar el registro con ExternalRefID='||VF_EXTERNAL_REF_ID;
            ---
            ---
            ---
            ROLLBACK;
            ---
            ---
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                SP_REQUEST
              );
            RETURN;
            ---
            ---
            ---
          END IF;
          ---
          --- Se valida existencia del stock
          ---
          IF VF_ID IS NOT NULL THEN
            SELECT rmwm.ID
            INTO ID_MATERIAL
            FROM RM_WAREHOUSE_MATERIAL rmwm
            WHERE rmwm.CODE           = VF_ID
            AND rmwm.STATUS           = 'ACTIVE'
            AND rmwm.OWNER_TYPE       = 'TECHNICIAN'
            AND rmwm.MATERIAL_STATUS  = 'ACCEPTED'
            AND rmwm.TECHNICIAN_OWNER = ID_ENGINEER
            AND ROWNUM               <= 1
            ORDER BY rmwm.ID;
          ELSE
            SELECT rmwm.ID
            INTO ID_MATERIAL
            FROM RM_WAREHOUSE_MATERIAL rmwm
            WHERE rmwm.NAME           = VF_NAME
            AND rmwm.STATUS           = 'ACTIVE'
            AND rmwm.OWNER_TYPE       = 'TECHNICIAN'
            AND rmwm.MATERIAL_STATUS  = 'ACCEPTED'
            AND rmwm.TECHNICIAN_OWNER = ID_ENGINEER
            AND ROWNUM               <= 1
            ORDER BY rmwm.ID;
          END IF;
          ---
          ---
          ---
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          BEGIN
            ---
            ---
            ---
            ROLLBACK;
            ---
            ---
            ---
            SP_RESPONSE_CODE := -51;
            SP_RESPONSE      := 'No se encontro un registro activo en la tabla RM_WAREHOUSE_MATERIAL para el name =' || VF_NAME;
            ---
            ---
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                NAME,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            ---
            ---
            ---
            RETURN;
            ---
            ---
            ---
          END;
        WHEN OTHERS THEN
          BEGIN
            ---
            ---
            ---
            ROLLBACK;
            ---
            ---
            ---
            SP_RESPONSE_CODE := -52;
            SP_RESPONSE      := 'Ocurrió un error al buscar un registro activo en la tabla RM_WAREHOUSE_MATERIAL';
            ---
            ---
            ---
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                NAME,
                REQUEST
              )
              VALUES
              (
                SP_RESPONSE,
                VF_EXTERNAL_REF_ID,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            ---
            ---
            ---
            RETURN;
            ---
            ---
            ---
          END;
        END;
        BEGIN
          ---
          ---
          ---
          UPDATE RM_WAREHOUSE_MATERIAL
          SET AVAILABLE = (AVAILABLE - VF_QUANTITY_USE)
          WHERE ID      = ID_MATERIAL;
          ---
          ---
          ---
          INSERT
          INTO RM_WAREHOUSE_MATERIAL
            (
              ID,
              CODE,
              NAME,
              SERIAL,
              DESCRIPTION,
              TYPE,
              MEASURE,
              AVAILABLE,
              MATERIAL_STATUS,
              OWNER_TYPE,
              SUPERVISOR_OWNER,
              PROVIDER_OWNER,
              TECHNICIAN_OWNER,
              STATUS,
              VERSION,
              EXTERNAL_REF_ID,
              CALL_ID,
              TASK,
              MATERIAL_TYPE_CATEGORY,
              USE_METER_START,
              USE_METER_FINISH
            )
          SELECT SEQ_WAREHOUSE_MATERIAL.nextval,
            CODE,
            NAME,
            SERIAL,
            DESCRIPTION,
            TYPE,
            MEASURE,
            VF_QUANTITY_USE,
            'CONSUMED',
            'TECHNICIAN',
            RM_SUPERVISOR_OWNER,
            RM_PROVIDER_ID,
            ID_ENGINEER,
            STATUS,
            1,
            VF_EXTERNAL_REF_ID,
            SP_CALL_ID,
            ID_TASK,
            MATERIAL_TYPE_CATEGORY,
            VF_METER_START,
            VF_METER_FINISH
          FROM Rm_Warehouse_Material
          WHERE id = ID_MATERIAL;
          ---
          ---
          ---
          SP_RESPONSE      := 'OK';
          SP_RESPONSE_CODE := 0;
          ---
          ---
          ---
        EXCEPTION
        WHEN OTHERS THEN
          ---
          ---
          ---
          SP_RESPONSE      := 'Error al actualizar el material con el EXTERNALREFID = ' || CONSUME_MATERIALS(i).EXTERNAL_REF_ID||' '||SQLERRM;
          SP_RESPONSE_CODE := -53;
          ---
          ---
          ---
          ROLLBACK;
          ---
          ---
          ---
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              EXTERNALREFID,
              NAME,
              REQUEST
            )
            VALUES
            (
              SUBSTR(SP_RESPONSE, 3999),
              VF_EXTERNAL_REF_ID,
              VF_DESCRIPTION,
              SP_REQUEST
            );
          ---
          ---
          ---
          RETURN;
          ---
          ---
          ---
        END;
      END IF;
    END LOOP;
  END IF;
END SP_CONSUME_MATERIALS;

/
--------------------------------------------------------
--  DDL for Procedure SP_COOR_BY_NODO
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_COOR_BY_NODO" 
(
  SP_NODO IN VARCHAR2  
, SP_LONGITUDE OUT NUMBER  
, SP_LATITUDE OUT NUMBER  
, SP_RESPONSE OUT VARCHAR2  
, SP_RESPONSE_CODE OUT NUMBER
, SP_AREA IN VARCHAR2  
, SP_REGION IN VARCHAR2
, SP_DISTRICT IN VARCHAR2
, SP_CITY IN VARCHAR2
) AS 

VERSION NUMBER;




BEGIN
VERSION := 1;

 

  IF VERSION = 1 then 
    BEGIN
      SELECT LONGITUDE INTO SP_LONGITUDE FROM RM_NODE WHERE NAME = SP_NODO AND STATUS = 'ACTIVE' AND AREA = SP_AREA AND REGION = SP_REGION AND DISTRICT = SP_DISTRICT AND CITY = SP_CITY;
      EXCEPTION
        WHEN others THEN
          SP_RESPONSE_CODE := -1;
          SP_RESPONSE := 'Error al consultar la longitud para el nodo '||  SP_NODO;
          GOTO pasoFinal;
    END;
    BEGIN
      SELECT LATITUDE INTO SP_LATITUDE FROM RM_NODE WHERE NAME = SP_NODO AND STATUS = 'ACTIVE' AND AREA = SP_AREA AND REGION = SP_REGION AND DISTRICT = SP_DISTRICT AND CITY = SP_CITY;
      EXCEPTION
        WHEN others THEN
          SP_RESPONSE_CODE := -1;
          SP_RESPONSE := 'Error al consultar la latitud para el nodo '||  SP_NODO;
          GOTO pasoFinal;
    END;
  
  END IF;
  
  IF VERSION = 2 then 
    BEGIN
      SELECT LONGITUDE INTO SP_LONGITUDE FROM RM_NODE WHERE NAME = SP_NODO AND STATUS = 'ACTIVE'
      AND area = SP_AREA 
      AND region = SP_REGION
      AND district = SP_DISTRICT
      AND city = SP_CITY;
      EXCEPTION
        WHEN others THEN
          SP_RESPONSE_CODE := -1;
          SP_RESPONSE := 'Error al consultar la longitud para el nodo '||  SP_NODO;
          GOTO pasoFinal;
    END;
    BEGIN
      SELECT LATITUDE INTO SP_LATITUDE FROM RM_NODE WHERE NAME = SP_NODO
      AND area = SP_AREA 
      AND region = SP_REGION
      AND district = SP_DISTRICT
      AND city = SP_CITY;
      EXCEPTION
        WHEN others THEN
          SP_RESPONSE_CODE := -1;
          SP_RESPONSE := 'Error al consultar la latitud para el nodo '||  SP_NODO;
          GOTO pasoFinal;
    END;
  
  END IF;
  
  
  SP_RESPONSE_CODE := 0;
  SP_RESPONSE := 'Consulta de coordenadas para el nodo '||  SP_NODO || ' exitosa';
  
  <<pasoFinal>>
  NULL;
END SP_COOR_BY_NODO;

/
--------------------------------------------------------
--  DDL for Procedure SP_COOR_BY_UBICATION
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_COOR_BY_UBICATION" 
(
  SP_AREA IN VARCHAR2  
, SP_REGION IN VARCHAR2  
, SP_DISTRICT IN VARCHAR2  
, SP_CITY IN VARCHAR2  
, SP_STREET IN VARCHAR2  
, SP_LATITUDE OUT NUMBER  
, SP_LONGITUDE OUT NUMBER  
, SP_RESPONSE_CODE OUT NUMBER  
, SP_RESPONSE OUT VARCHAR2  
) AS 

AREA_ID NUMBER;
REGION_ID NUMBER;
DISTRICT_ID NUMBER;
NODE_ID NUMBER;
BEGIN
  BEGIN
    SELECT ID INTO AREA_ID FROM RM_AREA WHERE NAME = SP_AREA;
    EXCEPTION
      WHEN OTHERS THEN
      SP_RESPONSE_CODE := -1; 
      SP_RESPONSE := 'Error al consultar el area solicitada: ' || SP_AREA;
      GOTO pasoFInal;
  END;
  BEGIN
    SELECT ID INTO REGION_ID FROM RM_REGION WHERE NAME = SP_REGION;
    EXCEPTION
      WHEN OTHERS THEN
      SP_RESPONSE_CODE := -1; 
      SP_RESPONSE := 'Error al consultar la region solicitada: ' || SP_REGION;
      GOTO pasoFInal;
  END;
  BEGIN
    SELECT ID INTO DISTRICT_ID FROM RM_DISTRICT WHERE NAME = SP_DISTRICT;
    EXCEPTION
      WHEN OTHERS THEN
      SP_RESPONSE_CODE := -1; 
      SP_RESPONSE := 'Error al consultar el distrito solicitado: ' || SP_DISTRICT;
      GOTO pasoFInal;
  END;
  BEGIN
    SELECT ID_NODE INTO NODE_ID FROM RM_LOCATION WHERE ID_AREA = AREA_ID AND ID_REGION = REGION_ID AND ID_DISTRICT = DISTRICT_ID AND STREET = SP_STREET AND CITY = SP_CITY;
    EXCEPTION
      WHEN OTHERS THEN
      SP_RESPONSE_CODE := -1; 
      SP_RESPONSE := 'Error al consultra el nodo para el AREA: ' || SP_AREA || ' REGION: ' || SP_REGION || ' DISTRICT: ' || SP_DISTRICT || 
      ' CITY: ' || SP_CITY || ' STREET:' || SP_STREET;
      GOTO pasoFInal;
  END;
  BEGIN
    SELECT LONGITUDE INTO SP_LONGITUDE FROM RM_NODE WHERE ID = NODE_ID;
    EXCEPTION
      WHEN OTHERS THEN
      SP_RESPONSE_CODE := -1; 
      SP_RESPONSE := 'Error al consultar la longitud del nodo ID: ' || NODE_ID;
      GOTO pasoFInal;
  END;
  BEGIN
    SELECT LATITUDE INTO SP_LATITUDE FROM RM_NODE WHERE ID = NODE_ID;
    EXCEPTION
      WHEN OTHERS THEN
      SP_RESPONSE_CODE := -1; 
      SP_RESPONSE := 'Error al consultar la latitud del nodo ID: ' || NODE_ID;
      GOTO pasoFInal;
  END;
  BEGIN
    SP_RESPONSE_CODE := 0; 
    SP_RESPONSE := 'Consulta de cordenadas por ubicacion exitoso';
  END;
  <<pasoFinal>>
  NULL;
END SP_COOR_BY_UBICATION;

/
--------------------------------------------------------
--  DDL for Procedure SP_GET_DUR_PRIO
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_GET_DUR_PRIO" 
(
  SP_TASK_TYPE IN VARCHAR2  
, SP_DURATION OUT NUMBER  
, SP_PRIORITY OUT NUMBER  
, SP_RESPONSE_CODE OUT NUMBER  
, SP_RESPONSE OUT VARCHAR2  
) AS 

ID_TASK_TYPE NUMBER;
COUNT_DURATION NUMBER;
COUNT_PRIORITY NUMBER;
BEGIN
  BEGIN
    SELECT ID INTO ID_TASK_TYPE FROM rm_task_type where name = SP_TASK_TYPE and status = 'ACTIVE';
    EXCEPTION
        WHEN others THEN
          SP_RESPONSE_CODE := -1;
          SP_RESPONSE := 'Error al consultar un id activo para el TaskType '||  SP_TASK_TYPE;
          GOTO pasoFinal;
  END;
  BEGIN
    SELECT count(duration) INTO COUNT_DURATION from rm_task_type where id = ID_TASK_TYPE;
    if COUNT_DURATION = 0 then
      SP_RESPONSE_CODE := -1;
      SP_RESPONSE := 'El TaskType '||  SP_TASK_TYPE || ' no tiene una duracion configurada';
      GOTO pasoFinal;
    else
       SELECT duration INTO SP_DURATION from rm_task_type where id = ID_TASK_TYPE;
    end if;
  END;
  BEGIN
    SELECT count(priority) INTO COUNT_PRIORITY from rm_task_type where id = ID_TASK_TYPE;
    if COUNT_PRIORITY = 0 then
      SP_RESPONSE_CODE := -1;
      SP_RESPONSE := 'El TaskType '||  SP_TASK_TYPE || ' no tiene una prioridad configurada';
      GOTO pasoFinal;
    else
       SELECT priority INTO SP_PRIORITY from rm_task_type where id = ID_TASK_TYPE;
    end if;
  END;
  BEGIN
    SP_RESPONSE_CODE := 0;
    SP_RESPONSE := 'consulta de duracion y prioridad para el TaskType '||  SP_TASK_TYPE || ' exitosa';
  END;

  NULL;
  <<pasoFinal>>
  NULL;
END SP_GET_DUR_PRIO;

/
--------------------------------------------------------
--  DDL for Procedure SP_GET_ID_RM_TASK
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_GET_ID_RM_TASK" 
(
  SP_TASK_CALLID IN VARCHAR2  
, SP_TASK_NUMBER IN VARCHAR2  
, SP_RESPONSE OUT VARCHAR2  
, SP_RESPONSE_CODE OUT NUMBER  
) AS 

ID_CURRENT_TASK NUMBER;
BEGIN
  BEGIN
    SELECT id INTO ID_CURRENT_TASK FROM rm_task WHERE call_id = SP_TASK_CALLID AND number_task = SP_TASK_NUMBER;
    EXCEPTION 
      WHEN TOO_MANY_ROWS THEN
        SP_RESPONSE := CONCAT('Existe mas de una tarea con el CallID: ', SP_TASK_CALLID);
        SP_RESPONSE := CONCAT(SP_RESPONSE,' y el Number: ');
        SP_RESPONSE := CONCAT(SP_RESPONSE,SP_TASK_NUMBER);
        SP_RESPONSE_CODE := -1;
        GOTO pasoFinal;
      WHEN NO_DATA_FOUND THEN 
        SP_RESPONSE := CONCAT('No una tarea con el CallID: ', SP_TASK_CALLID);
        SP_RESPONSE := CONCAT(SP_RESPONSE,' y el Number: ');
        SP_RESPONSE := CONCAT(SP_RESPONSE,SP_TASK_NUMBER);
        SP_RESPONSE_CODE := -1;
        GOTO pasoFinal;
      WHEN others THEN 
        SP_RESPONSE := CONCAT('Error desconocido al consultar el ID de la tarea con el CallID: ', SP_TASK_CALLID);
        SP_RESPONSE := CONCAT(SP_RESPONSE,' y el Number: ');
        SP_RESPONSE := CONCAT(SP_RESPONSE,SP_TASK_NUMBER);
        SP_RESPONSE_CODE := -1;
        GOTO pasoFinal;
  END;
  
  <<pasoFinal>>
  NULL;
END SP_GET_ID_RM_TASK;

/
--------------------------------------------------------
--  DDL for Procedure SP_INACTIVE_ASSIGNMENT_BY_TASK
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_INACTIVE_ASSIGNMENT_BY_TASK" 
(
  SP_TASK_CALL_ID IN VARCHAR2  
, SP_TASK_NUMBER IN NUMBER  
, SP_RESPONSE OUT VARCHAR2  
, SP_RESPONSE_CODE OUT NUMBER  
) AS 

ID_CURRENT_TASK NUMBER;
BEGIN
  BEGIN
    select ID into ID_CURRENT_TASK from RM_TASK where CALL_ID = SP_TASK_CALL_ID and NUMBER_TASK =  SP_TASK_NUMBER;
    exception 
    when NO_DATA_FOUND then
      SP_RESPONSE := 'error al ubicar el ID de la tarea CALLID: ' || SP_TASK_CALL_ID || ' y Number: '|| SP_TASK_NUMBER;
      SP_RESPONSE_CODE := -1;
      GOTO pasoFinal;
    when others then
      SP_RESPONSE := 'error al ubicar el ID de la tarea CALLID: ' || SP_TASK_CALL_ID || ' y Number: '|| SP_TASK_NUMBER;
      SP_RESPONSE_CODE := -1;
      GOTO pasoFinal;
  END;
  
  BEGIN
    update RM_ASSIGNMENT
      SET
      STATUS = 'INACTIVE'
      WHERE
      TASK_ID = ID_CURRENT_TASK;
  END;
  <<pasoFinal>>  
  NULL;
END SP_INACTIVE_ASSIGNMENT_BY_TASK;

/
--------------------------------------------------------
--  DDL for Procedure SP_INSERT_ASSIGMENT
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_INSERT_ASSIGMENT" 
(
SP_KEY IN NUMBER,
SP_REVISION IN NUMBER,
SP_TASK_CALLID IN VARCHAR2,
SP_TASK_NUMBER IN VARCHAR2,
SP_START_DATE IN VARCHAR2,
SP_FINISH_DATE IN VARCHAR2,
SP_COMMENT_ASSIGMENT IN VARCHAR2,
SP_LOCATION IN VARCHAR2,
SP_BINARY_DATA IN CLOB,
SP_LATITUDE IN FLOAT,
SP_LONGITUDE IN FLOAT,
SP_GIS_DATA_SOURCE IN FLOAT,
SP_ASSIGNMENT_ENGINEERS IN VARCHAR2,
SP_LOGIC_POLICY IN VARCHAR2,
SP_IS_CREW_ASSIGNMENT IN NUMBER,
SP_COUNTRY IN VARCHAR2,
SP_STREET IN VARCHAR2,
SP_CITY IN VARCHAR2,
SP_STATE IN VARCHAR2,
SP_POST_CODE IN VARCHAR2,
SP_NON_AVAILABILITY_TYPE_KEY IN VARCHAR2,
SP_IGNORE_IN_ROSTER IN NUMBER,
SP_CONTRACTOR_INDEX IN NUMBER,
SP_STATE_SUB_DIVISION IN VARCHAR2,
SP_CITY_SUB_DIVISION IN VARCHAR2,
SP_ASSIGN_ID IN VARCHAR2,
SP_WORK_AGREEMENT_ID IN VARCHAR2,
SP_EXTERNAL_REFERENCE_ID IN VARCHAR2,
SP_IS_BREAK_INCLUDE IN NUMBER,
SP_INCLUDE_BREAK_DURATION IN NUMBER,
SP_ABSENCE_REQUEST IN VARCHAR2,
SP_EXTERNAL_COMMENT IN VARCHAR2,
SP_ASSIGNMENT_SOURCE IN NUMBER,
SP_STATUS IN VARCHAR2,
SP_VERSION IN NUMBER,
SP_RESPONSE OUT VARCHAR2,
SP_RESPONSE_CODE OUT NUMBER
) AS 

MOD_SP_START_DATE TIMESTAMP;
MOD_SP_FINISH_DATE TIMESTAMP;

ID_COUNTRY_ID NUMBER;
ID_TASK_ID NUMBER;
ID_NON_AVAILABILITY_TYPE_ID NUMBER;

ID_CURRENT_ASSIGNMENT NUMBER;
CURRENT_VERSION NUMBER;
ID_ENGINEER NUMBER;
ID_ASSIGNMENT NUMBER;

BEGIN

MOD_SP_START_DATE := TO_TIMESTAMP( SP_START_DATE, 'RRRR-MM-DD HH24:MI:SS');
MOD_SP_FINISH_DATE := TO_TIMESTAMP( SP_FINISH_DATE, 'RRRR-MM-DD HH24:MI:SS');

BEGIN
  select ID into ID_COUNTRY_ID from rm_country where NAME = SP_COUNTRY;
  EXCEPTION   
  when NO_DATA_FOUND then 
    ID_COUNTRY_ID := NULL;
  when others then
    BEGIN
        SP_RESPONSE := 'Error al obtener el ID del COUNTRY NAME = ' || SP_COUNTRY || ' y no fue posible encontrar en COUNTRY NAME = generic';
        SP_RESPONSE_CODE := -1;
        GOTO pasoFinal;
    END;
END;

BEGIN
  select ID into ID_TASK_ID from rm_task where call_id = SP_TASK_CALLID AND number_task = SP_TASK_NUMBER;
   
  EXCEPTION
  WHEN others THEN
    SP_RESPONSE := 'Error al obtener el ID de la task CALLID = ' || SP_TASK_CALLID || ' y NUMBER = ' || SP_TASK_NUMBER || ' para el Assignment ID = ' || ID_CURRENT_ASSIGNMENT || ' KEY = ' || SP_KEY;
    SP_RESPONSE_CODE := -1;
    GOTO pasoFinal;
END;


BEGIN
  select ID into ID_NON_AVAILABILITY_TYPE_ID from rm_non_availability_type where NAME = SP_NON_AVAILABILITY_TYPE_KEY;
  EXCEPTION   
  when NO_DATA_FOUND then 
  BEGIN
  ID_NON_AVAILABILITY_TYPE_ID := NULL;
  EXCEPTION
      when others then
        SP_RESPONSE := 'Error al obtener el ID del NON AVAILABILITY TYPE NAME = ' || SP_NON_AVAILABILITY_TYPE_KEY || ' y no fue posible encontrar en NON AVAILABILITY TYPE NAME = generic';
        SP_RESPONSE_CODE := -1;
        GOTO pasoFinal;
  END;
END;


BEGIN
  select ID into ID_CURRENT_ASSIGNMENT from rm_assignment where TASK_ID = ID_TASK_ID;
  EXCEPTION   
  when NO_DATA_FOUND then 
    BEGIN
     INSERT
  INTO RM_ASSIGNMENT
    (
      ID,
      KEY,
      REVISION,
      TASK_ID,
      START_DATE,
      FINISH_DATE,
      COMMENT_ASSIGMENT,
      LOCATION,
      BINARY_DATA,
      LATITUDE,
      LONGITUDE,
      GIS_DATA_SOURCE,
      ASSIGNMENT_ENGINEERS,
      LOGIC_POLICY,
      IS_CREW_ASSIGNMENT,
      COUNTRY_ID,
      STREET,
      CITY,
      STATE,
      POST_CODE,
      NON_AVAILABILITY_TYPE_ID,
      IGNORE_IN_ROSTER,
      CONTRACTOR_INDEX,
      STATE_SUB_DIVISION,
      CITY_SUB_DIVISION,
      ASSIGN_ID,
      WORK_AGREEMENT_ID,
      EXTERNAL_REFERENCE_ID,
      IS_BREAK_INCLUDE,
      INCLUDE_BREAK_DURATION,
      ABSENCE_REQUEST,
      EXTERNAL_COMMENT,
      ASSIGNMENT_SOURCE,
      STATUS,
      VERSION
    )
    VALUES
    (
      SEQ_ASSIGNMENT.nextval,
      SP_KEY,
      SP_REVISION,
      ID_TASK_ID,
      MOD_SP_START_DATE,
      MOD_SP_FINISH_DATE,
      SP_COMMENT_ASSIGMENT,
      SP_LOCATION,
      SP_BINARY_DATA,
      SP_LATITUDE,
      SP_LONGITUDE,
      SP_GIS_DATA_SOURCE,
      SP_ASSIGNMENT_ENGINEERS,
      SP_LOGIC_POLICY,
      SP_IS_CREW_ASSIGNMENT,
      ID_COUNTRY_ID,
      SP_STREET,
      SP_CITY,
      SP_STATE,
      SP_POST_CODE,
      ID_NON_AVAILABILITY_TYPE_ID,
      SP_IGNORE_IN_ROSTER,
      SP_CONTRACTOR_INDEX,
      SP_STATE_SUB_DIVISION,
      SP_CITY_SUB_DIVISION,
      SP_ASSIGN_ID,
      SP_WORK_AGREEMENT_ID,
      SP_EXTERNAL_REFERENCE_ID,
      SP_IS_BREAK_INCLUDE,
      SP_INCLUDE_BREAK_DURATION,
      SP_ABSENCE_REQUEST,
      SP_EXTERNAL_COMMENT,
      SP_ASSIGNMENT_SOURCE,
      'ACTIVE',
      SP_VERSION
    );
    
     INSERT
  INTO RM_HISTORY_ASSIGNMENT
    (
      ID,
      KEY,
      REVISION,
      TASK_ID,
      START_DATE,
      FINISH_DATE,
      COMMENT_ASSIGMENT,
      LOCATION,
      BINARY_DATA,
      LATITUDE,
      LONGITUDE,
      GIS_DATA_SOURCE,
      ASSIGNMENT_ENGINEERS,
      LOGIC_POLICY,
      IS_CREW_ASSIGNMENT,
      COUNTRY_ID,
      STREET,
      CITY,
      STATE,
      POST_CODE,
      NON_AVAILABILITY_TYPE_ID,
      IGNORE_IN_ROSTER,
      CONTRACTOR_INDEX,
      STATE_SUB_DIVISION,
      CITY_SUB_DIVISION,
      ASSIGN_ID,
      WORK_AGREEMENT_ID,
      EXTERNAL_REFERENCE_ID,
      IS_BREAK_INCLUDE,
      INCLUDE_BREAK_DURATION,
      ABSENCE_REQUEST,
      EXTERNAL_COMMENT,
      ASSIGNMENT_SOURCE,
      STATUS,
      VERSION
    )
    VALUES
    (
      SEQ_HISTORY_ASSIGNMENT.nextval,
      SP_KEY,
      SP_REVISION,
      ID_TASK_ID,
      MOD_SP_START_DATE,
      MOD_SP_FINISH_DATE,
      SP_COMMENT_ASSIGMENT,
      SP_LOCATION,
      SP_BINARY_DATA,
      SP_LATITUDE,
      SP_LONGITUDE,
      SP_GIS_DATA_SOURCE,
      SP_ASSIGNMENT_ENGINEERS,
      SP_LOGIC_POLICY,
      SP_IS_CREW_ASSIGNMENT,
      ID_COUNTRY_ID,
      SP_STREET,
      SP_CITY,
      SP_STATE,
      SP_POST_CODE,
      ID_NON_AVAILABILITY_TYPE_ID,
      SP_IGNORE_IN_ROSTER,
      SP_CONTRACTOR_INDEX,
      SP_STATE_SUB_DIVISION,
      SP_CITY_SUB_DIVISION,
      SP_ASSIGN_ID,
      SP_WORK_AGREEMENT_ID,
      SP_EXTERNAL_REFERENCE_ID,
      SP_IS_BREAK_INCLUDE,
      SP_INCLUDE_BREAK_DURATION,
      SP_ABSENCE_REQUEST,
      SP_EXTERNAL_COMMENT,
      SP_ASSIGNMENT_SOURCE,
      'ACTIVE',
      SP_VERSION
    );
      SP_RESPONSE := 'OK';
      SP_RESPONSE_CODE := 0;
      GOTO pasoFinal;
    END;
   
  when TOO_MANY_ROWS then
    BEGIN
    
     DECLARE
      TYPE AssignmentType IS TABLE OF RM_ASSIGNMENT%ROWTYPE;
      c2Assignment AssignmentType;
      BEGIN
        SELECT  *
         BULK COLLECT INTO c2Assignment
        FROM rm_assignment where TASK_ID = ID_TASK_ID;
        FOR i IN c2Assignment.FIRST .. c2Assignment.LAST LOOP
          DELETE FROM RM_ASSIGNMENT_ENGINEER WHERE ASSIGNMENT_ID = c2Assignment(i).ID;
        END LOOP;
      END;
      DELETE FROM RM_ASSIGNMENT WHERE TASK_ID = ID_TASK_ID;
      ID_ASSIGNMENT := SEQ_ASSIGNMENT.nextval;
      INSERT
  INTO RM_ASSIGNMENT
    (
      ID,
      KEY,
      REVISION,
      TASK_ID,
      START_DATE,
      FINISH_DATE,
      COMMENT_ASSIGMENT,
      LOCATION,
      BINARY_DATA,
      LATITUDE,
      LONGITUDE,
      GIS_DATA_SOURCE,
      ASSIGNMENT_ENGINEERS,
      LOGIC_POLICY,
      IS_CREW_ASSIGNMENT,
      COUNTRY_ID,
      STREET,
      CITY,
      STATE,
      POST_CODE,
      NON_AVAILABILITY_TYPE_ID,
      IGNORE_IN_ROSTER,
      CONTRACTOR_INDEX,
      STATE_SUB_DIVISION,
      CITY_SUB_DIVISION,
      ASSIGN_ID,
      WORK_AGREEMENT_ID,
      EXTERNAL_REFERENCE_ID,
      IS_BREAK_INCLUDE,
      INCLUDE_BREAK_DURATION,
      ABSENCE_REQUEST,
      EXTERNAL_COMMENT,
      ASSIGNMENT_SOURCE,
      STATUS,
      VERSION
    )
    VALUES
    (
      ID_ASSIGNMENT,
      SP_KEY,
      SP_REVISION,
      ID_TASK_ID,
      MOD_SP_START_DATE,
      MOD_SP_FINISH_DATE,
      SP_COMMENT_ASSIGMENT,
      SP_LOCATION,
      SP_BINARY_DATA,
      SP_LATITUDE,
      SP_LONGITUDE,
      SP_GIS_DATA_SOURCE,
      SP_ASSIGNMENT_ENGINEERS,
      SP_LOGIC_POLICY,
      SP_IS_CREW_ASSIGNMENT,
      ID_COUNTRY_ID,
      SP_STREET,
      SP_CITY,
      SP_STATE,
      SP_POST_CODE,
      ID_NON_AVAILABILITY_TYPE_ID,
      SP_IGNORE_IN_ROSTER,
      SP_CONTRACTOR_INDEX,
      SP_STATE_SUB_DIVISION,
      SP_CITY_SUB_DIVISION,
      SP_ASSIGN_ID,
      SP_WORK_AGREEMENT_ID,
      SP_EXTERNAL_REFERENCE_ID,
      SP_IS_BREAK_INCLUDE,
      SP_INCLUDE_BREAK_DURATION,
      SP_ABSENCE_REQUEST,
      SP_EXTERNAL_COMMENT,
      SP_ASSIGNMENT_SOURCE,
      'ACTIVE',
      SP_VERSION
    );
    
     INSERT
  INTO RM_HISTORY_ASSIGNMENT
    (
      ID,
      KEY,
      REVISION,
      TASK_ID,
      START_DATE,
      FINISH_DATE,
      COMMENT_ASSIGMENT,
      LOCATION,
      BINARY_DATA,
      LATITUDE,
      LONGITUDE,
      GIS_DATA_SOURCE,
      ASSIGNMENT_ENGINEERS,
      LOGIC_POLICY,
      IS_CREW_ASSIGNMENT,
      COUNTRY_ID,
      STREET,
      CITY,
      STATE,
      POST_CODE,
      NON_AVAILABILITY_TYPE_ID,
      IGNORE_IN_ROSTER,
      CONTRACTOR_INDEX,
      STATE_SUB_DIVISION,
      CITY_SUB_DIVISION,
      ASSIGN_ID,
      WORK_AGREEMENT_ID,
      EXTERNAL_REFERENCE_ID,
      IS_BREAK_INCLUDE,
      INCLUDE_BREAK_DURATION,
      ABSENCE_REQUEST,
      EXTERNAL_COMMENT,
      ASSIGNMENT_SOURCE,
      STATUS,
      VERSION
    )
    VALUES
    (
      SEQ_HISTORY_ASSIGNMENT.nextval,
      SP_KEY,
      SP_REVISION,
      ID_TASK_ID,
      MOD_SP_START_DATE,
      MOD_SP_FINISH_DATE,
      SP_COMMENT_ASSIGMENT,
      SP_LOCATION,
      SP_BINARY_DATA,
      SP_LATITUDE,
      SP_LONGITUDE,
      SP_GIS_DATA_SOURCE,
      SP_ASSIGNMENT_ENGINEERS,
      SP_LOGIC_POLICY,
      SP_IS_CREW_ASSIGNMENT,
      ID_COUNTRY_ID,
      SP_STREET,
      SP_CITY,
      SP_STATE,
      SP_POST_CODE,
      ID_NON_AVAILABILITY_TYPE_ID,
      SP_IGNORE_IN_ROSTER,
      SP_CONTRACTOR_INDEX,
      SP_STATE_SUB_DIVISION,
      SP_CITY_SUB_DIVISION,
      SP_ASSIGN_ID,
      SP_WORK_AGREEMENT_ID,
      SP_EXTERNAL_REFERENCE_ID,
      SP_IS_BREAK_INCLUDE,
      SP_INCLUDE_BREAK_DURATION,
      SP_ABSENCE_REQUEST,
      SP_EXTERNAL_COMMENT,
      SP_ASSIGNMENT_SOURCE,
      'ACTIVE',
      SP_VERSION
    );
    
    SP_RESPONSE := 'OK';
      SP_RESPONSE_CODE := 0;
      GOTO pasoFinal;
      
    END;
   
  
    
   
     
  
END;

DECLARE
  TYPE AssignmentType IS TABLE OF RM_ASSIGNMENT%ROWTYPE;
  cAssignment AssignmentType;
BEGIN
  SELECT  *
   BULK COLLECT INTO cAssignment
   FROM rm_assignment 
   WHERE ID = ID_CURRENT_ASSIGNMENT;


IF 
  cAssignment(1).KEY !=  SP_KEY 
  OR 
  cAssignment(1).REVISION !=  SP_REVISION 
  OR 
  cAssignment(1).START_DATE !=  MOD_SP_START_DATE
  OR 
  cAssignment(1).FINISH_DATE !=  MOD_SP_FINISH_DATE
  OR 
  cAssignment(1).COMMENT_ASSIGMENT !=  SP_COMMENT_ASSIGMENT
  OR 
  cAssignment(1).LOCATION !=  SP_LOCATION
  OR 
  cAssignment(1).LATITUDE !=  SP_LATITUDE
  OR 
  cAssignment(1).LONGITUDE !=  SP_LONGITUDE
  OR 
  cAssignment(1).GIS_DATA_SOURCE !=  SP_GIS_DATA_SOURCE
  OR 
  cAssignment(1).ASSIGNMENT_ENGINEERS !=  SP_ASSIGNMENT_ENGINEERS
  OR 
  cAssignment(1).LOGIC_POLICY !=  SP_LOGIC_POLICY
  OR 
  cAssignment(1).IS_CREW_ASSIGNMENT !=  SP_IS_CREW_ASSIGNMENT
  OR 
  cAssignment(1).COUNTRY_ID !=  ID_COUNTRY_ID
  OR 
  cAssignment(1).STREET !=  SP_STREET
  OR 
  cAssignment(1).CITY !=  SP_CITY
  OR 
  cAssignment(1).STATE !=  SP_STATE
  OR 
  cAssignment(1).POST_CODE !=  SP_POST_CODE
  OR 
  cAssignment(1).NON_AVAILABILITY_TYPE_ID !=  ID_NON_AVAILABILITY_TYPE_ID
  OR 
  cAssignment(1).IGNORE_IN_ROSTER !=  SP_IGNORE_IN_ROSTER
  OR 
  cAssignment(1).CONTRACTOR_INDEX !=  SP_CONTRACTOR_INDEX
  OR 
  cAssignment(1).STATE_SUB_DIVISION !=  SP_STATE_SUB_DIVISION
  OR 
  cAssignment(1).CITY_SUB_DIVISION !=  SP_CITY_SUB_DIVISION
  OR 
  cAssignment(1).ASSIGN_ID !=  SP_ASSIGN_ID
  OR 
  cAssignment(1).WORK_AGREEMENT_ID !=  SP_WORK_AGREEMENT_ID
  OR 
  cAssignment(1).EXTERNAL_REFERENCE_ID !=  SP_EXTERNAL_REFERENCE_ID
  OR 
  cAssignment(1).IS_BREAK_INCLUDE !=  SP_IS_BREAK_INCLUDE
  OR 
  cAssignment(1).INCLUDE_BREAK_DURATION !=  SP_INCLUDE_BREAK_DURATION
  OR 
  cAssignment(1).ABSENCE_REQUEST !=  SP_ABSENCE_REQUEST
  OR 
  cAssignment(1).EXTERNAL_COMMENT !=  SP_EXTERNAL_COMMENT
  OR 
  cAssignment(1).ASSIGNMENT_SOURCE !=  SP_ASSIGNMENT_SOURCE
  OR 
  cAssignment(1).ASSIGNMENT_SOURCE !=  SP_ASSIGNMENT_SOURCE
  
  
    then
     DECLARE
      TYPE AssignmentType IS TABLE OF RM_ASSIGNMENT%ROWTYPE;
      c3Assignment AssignmentType;
      BEGIN
        SELECT  *
         BULK COLLECT INTO c3Assignment
        FROM rm_assignment where TASK_ID = ID_TASK_ID;
        FOR i IN c3Assignment.FIRST .. c3Assignment.LAST LOOP
          DELETE FROM RM_ASSIGNMENT_ENGINEER WHERE ASSIGNMENT_ID = c3Assignment(i).ID;
        END LOOP;
      END;
      DELETE FROM RM_ASSIGNMENT WHERE TASK_ID = ID_TASK_ID;
      
      INSERT
  INTO RM_ASSIGNMENT
    (
      ID,
      KEY,
      REVISION,
      TASK_ID,
      START_DATE,
      FINISH_DATE,
      COMMENT_ASSIGMENT,
      LOCATION,
      BINARY_DATA,
      LATITUDE,
      LONGITUDE,
      GIS_DATA_SOURCE,
      ASSIGNMENT_ENGINEERS,
      LOGIC_POLICY,
      IS_CREW_ASSIGNMENT,
      COUNTRY_ID,
      STREET,
      CITY,
      STATE,
      POST_CODE,
      NON_AVAILABILITY_TYPE_ID,
      IGNORE_IN_ROSTER,
      CONTRACTOR_INDEX,
      STATE_SUB_DIVISION,
      CITY_SUB_DIVISION,
      ASSIGN_ID,
      WORK_AGREEMENT_ID,
      EXTERNAL_REFERENCE_ID,
      IS_BREAK_INCLUDE,
      INCLUDE_BREAK_DURATION,
      ABSENCE_REQUEST,
      EXTERNAL_COMMENT,
      ASSIGNMENT_SOURCE,
      STATUS,
      VERSION
    )
    VALUES
    (
      SEQ_ASSIGNMENT.nextval,
      SP_KEY,
      SP_REVISION,
      ID_TASK_ID,
      MOD_SP_START_DATE,
      MOD_SP_FINISH_DATE,
      SP_COMMENT_ASSIGMENT,
      SP_LOCATION,
      SP_BINARY_DATA,
      SP_LATITUDE,
      SP_LONGITUDE,
      SP_GIS_DATA_SOURCE,
      SP_ASSIGNMENT_ENGINEERS,
      SP_LOGIC_POLICY,
      SP_IS_CREW_ASSIGNMENT,
      ID_COUNTRY_ID,
      SP_STREET,
      SP_CITY,
      SP_STATE,
      SP_POST_CODE,
      ID_NON_AVAILABILITY_TYPE_ID,
      SP_IGNORE_IN_ROSTER,
      SP_CONTRACTOR_INDEX,
      SP_STATE_SUB_DIVISION,
      SP_CITY_SUB_DIVISION,
      SP_ASSIGN_ID,
      SP_WORK_AGREEMENT_ID,
      SP_EXTERNAL_REFERENCE_ID,
      SP_IS_BREAK_INCLUDE,
      SP_INCLUDE_BREAK_DURATION,
      SP_ABSENCE_REQUEST,
      SP_EXTERNAL_COMMENT,
      SP_ASSIGNMENT_SOURCE,
      'ACTIVE',
      SP_VERSION
    );
    
     INSERT
  INTO RM_HISTORY_ASSIGNMENT
    (
      ID,
      KEY,
      REVISION,
      TASK_ID,
      START_DATE,
      FINISH_DATE,
      COMMENT_ASSIGMENT,
      LOCATION,
      BINARY_DATA,
      LATITUDE,
      LONGITUDE,
      GIS_DATA_SOURCE,
      ASSIGNMENT_ENGINEERS,
      LOGIC_POLICY,
      IS_CREW_ASSIGNMENT,
      COUNTRY_ID,
      STREET,
      CITY,
      STATE,
      POST_CODE,
      NON_AVAILABILITY_TYPE_ID,
      IGNORE_IN_ROSTER,
      CONTRACTOR_INDEX,
      STATE_SUB_DIVISION,
      CITY_SUB_DIVISION,
      ASSIGN_ID,
      WORK_AGREEMENT_ID,
      EXTERNAL_REFERENCE_ID,
      IS_BREAK_INCLUDE,
      INCLUDE_BREAK_DURATION,
      ABSENCE_REQUEST,
      EXTERNAL_COMMENT,
      ASSIGNMENT_SOURCE,
      STATUS,
      VERSION
    )
    VALUES
    (
      SEQ_HISTORY_ASSIGNMENT.nextval,
      SP_KEY,
      SP_REVISION,
      ID_TASK_ID,
      MOD_SP_START_DATE,
      MOD_SP_FINISH_DATE,
      SP_COMMENT_ASSIGMENT,
      SP_LOCATION,
      SP_BINARY_DATA,
      SP_LATITUDE,
      SP_LONGITUDE,
      SP_GIS_DATA_SOURCE,
      SP_ASSIGNMENT_ENGINEERS,
      SP_LOGIC_POLICY,
      SP_IS_CREW_ASSIGNMENT,
      ID_COUNTRY_ID,
      SP_STREET,
      SP_CITY,
      SP_STATE,
      SP_POST_CODE,
      ID_NON_AVAILABILITY_TYPE_ID,
      SP_IGNORE_IN_ROSTER,
      SP_CONTRACTOR_INDEX,
      SP_STATE_SUB_DIVISION,
      SP_CITY_SUB_DIVISION,
      SP_ASSIGN_ID,
      SP_WORK_AGREEMENT_ID,
      SP_EXTERNAL_REFERENCE_ID,
      SP_IS_BREAK_INCLUDE,
      SP_INCLUDE_BREAK_DURATION,
      SP_ABSENCE_REQUEST,
      SP_EXTERNAL_COMMENT,
      SP_ASSIGNMENT_SOURCE,
      'ACTIVE',
      SP_VERSION
    );

END IF;
END;


    SP_RESPONSE := 'OK';
    SP_RESPONSE_CODE := 0;
  <<pasoFinal>>
  NULL;
END SP_INSERT_ASSIGMENT;

/
--------------------------------------------------------
--  DDL for Procedure SP_INSERT_ASSIGNMENT_ENGINEER
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_INSERT_ASSIGNMENT_ENGINEER" (
    ASSIGMENT_KEY IN VARCHAR2 ,
    ENGINEER_KEY  IN VARCHAR2 )
  -------------------------------------------------------------------------------------
  -- Name: SP_INSERT_ASSIGNMENT_ENGINEER
  -- Description: The SP update the last assignment engineer
  -- Version: 20170419
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- jperez           20170419       [Phase III CC003] Update LAST_ASSIGNMENT_ENGINEER_ID
  -- jperez           20170425       [ISSUE] Change query for engineer
  --
  -------------------------------------------------------------------------------------
AS
  ID_CURRENT_ASSIGNMENT NUMBER;
  ID_CURRENT_ENGINEER   NUMBER;
  IF_EXIST              NUMBER;
  CURRENT_VERSION       NUMBER;
BEGIN
  BEGIN
  --se busca la asignacion
    SELECT ID
    INTO ID_CURRENT_ASSIGNMENT
    FROM RM_ASSIGNMENT
    WHERE KEY  = ASSIGMENT_KEY
    AND STATUS = 'ACTIVE';
    
  END;
  BEGIN
  --se busca el ingeniero
    SELECT ID
    INTO ID_CURRENT_ENGINEER
    FROM RM_ENGINEER
    WHERE KEY  = ENGINEER_KEY
    AND STATUS ='ACTIVE';
    
  END;
  BEGIN
  
  --se busca la relacion de asignacion e ingeniero
    SELECT ID
    INTO IF_EXIST
    FROM RM_ASSIGNMENT_ENGINEER
    WHERE ASSIGNMENT_ID = ID_CURRENT_ASSIGNMENT
    AND ENGINEER_ID     = ID_CURRENT_ENGINEER
    AND STATUS          = 'ACTIVE';
    
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
  
    IF_EXIST := -1;
    
  WHEN TOO_MANY_ROWS THEN
  
  --si existe se actualiza la version
    UPDATE RM_ASSIGNMENT_ENGINEER
    SET VERSION =
      (SELECT (VERSION + 1)
      FROM RM_ASSIGNMENT_ENGINEER
      WHERE ASSIGNMENT_ID = ASSIGNMENT_ID
      AND ENGINEER_ID     = ID_CURRENT_ENGINEER
      )
    WHERE ASSIGNMENT_ID = ID_CURRENT_ASSIGNMENT
    AND ENGINEER_ID     = ID_CURRENT_ENGINEER;
    
    IF_EXIST           := 1;
    
  END;
  --Si no existe se crea el registro
  IF IF_EXIST = -1 THEN
  
    INSERT
    INTO RM_ASSIGNMENT_ENGINEER
      (
        ID,
        STATUS,
        VERSION,
        ASSIGNMENT_ID,
        ENGINEER_ID
      )
      VALUES
      (
        SEQ_ASSIGNMENT_ENGINEER.NEXTVAL,
        'ACTIVE',
        1,
        ID_CURRENT_ASSIGNMENT,
        ID_CURRENT_ENGINEER
      );
      
  ELSE
  
    SELECT VERSION
    INTO CURRENT_VERSION
    FROM RM_ASSIGNMENT_ENGINEER
    WHERE ID         = IF_EXIST;
    
    CURRENT_VERSION := CURRENT_VERSION+1;
    
    UPDATE RM_ASSIGNMENT_ENGINEER
    SET STATUS = 'ACTIVE',
      VERSION  = CURRENT_VERSION
    WHERE ID   = IF_EXIST;
    
  END IF;
END SP_INSERT_ASSIGNMENT_ENGINEER;

/
--------------------------------------------------------
--  DDL for Procedure SP_INSERT_WS_AUDITORY
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_INSERT_WS_AUDITORY" 
(
  SP_WEB_SERVICE IN VARCHAR2,
  SP_REQUEST IN CLOB,
  SP_RESPONSE IN CLOB,
  SP_OBSERVATIONS IN VARCHAR2,
  SP_RESPONSE_TYPE IN VARCHAR2,
  SP_SUMMARY_ERROR IN VARCHAR2,
  SP_RESULT OUT VARCHAR2
  
) AS 

IS_AUDITORY NUMBER;
BEGIN
  BEGIN
    SELECT IS_AUDITABLE INTO IS_AUDITORY FROM RM_WS_AUDIT_MASTER WHERE WEB_SERVICE = SP_WEB_SERVICE;
    EXCEPTION 
      WHEN OTHERS THEN
        SP_RESULT := 'No fue posible identificar el valor de la auditoria para el servicio ' || SP_WEB_SERVICE;
        GOTO PasoFinal;
  END;
  
  BEGIN
    IF IS_AUDITORY = 1 then 
      INSERT
        INTO RM_WS_AUDIT
      (
        WEB_SERVICE,
        OBSERVATIONS,
        REQUEST,
        RESPONSE,
        RESPONSE_TYPE,
        SUMMARY_ERROR,
        STATUS,
        VERSION
      )
      VALUES
      (
        SP_WEB_SERVICE,
        SP_OBSERVATIONS,
        SP_REQUEST,
        SP_RESPONSE,
        SP_RESPONSE_TYPE,
        SP_SUMMARY_ERROR,
        'ACTIVE',
        1
      );
    END IF;
  END;
  <<PasoFinal>>
  NULL;
END SP_INSERT_WS_AUDITORY;

/
--------------------------------------------------------
--  DDL for Procedure SP_OGM_ASSIGMENT_COMPLETE
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_OGM_ASSIGMENT_COMPLETE" (
    -- Variables de entrada del Store procedure
    SP_COLLECTED       IN TYPE_ASSI_COMPLETE_COLLECT,
    SP_USED            IN TYPE_ASSI_COMPLETE_USED,
    SP_EQUIPUSED       IN TYPE_ASSI_COMPLETE_EQUIPUSED,
    SP_LABORES_USED    IN TYPE_ASSI_COMPLETE_LABORUSED,
    SP_ENGINEER        IN VARCHAR2,
    SP_EXTERNAL_REF_ID IN VARCHAR2,
    SP_REQUEST         IN VARCHAR2,
    SP_ID              IN VARCHAR2,
    SP_IS_USED         IN NUMBER,
    SP_PARTTYPE        IN VARCHAR2,
    SP_STATUS_NAME     IN VARCHAR2,
    SP_UNIT            IN VARCHAR2,
    SP_CALL_ID         IN VARCHAR2,
    SP_RESPONSE OUT VARCHAR2,
    SP_RESPONSE_CODE OUT NUMBER
    )
  -------------------------------------------------------------------------------------
  -- Name: SP_OGM_ASSIGMENT_COMPLETE
  -- Description: This SP is called in the OMA assigmentComplete service, the SP allow
  --              updates the final state of the task, also the data as the hammers
  --              and the data of the works and the materials consumed and the reason
  --              for closing the task
  -- Version: 20170418
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- jperez           20170418       [ISSUE] Add SUPERVISOR_ID in new material consumed
  -- jperez           20170425       [ISSUE] Remove update TASK_ID and CALL_ID in
  --                                         accepted material on consume
  -- jperez           20170418       [ISSUE] Add SUPERVISOR_ID/CATEGORY in collected material
  -- jperez           20170510       [LOG] Add log for errors
  -------------------------------------------------------------------------------------
AS
  --Variables de Seleccion de datos
  ID_MATERIAL               NUMBER;
  ID_ENGINEER               NUMBER;
  ID_MATERIAL_ENGINEER      NUMBER;
  ID_TASK                   NUMBER;
  QUANTITY_AVAILABLE        NUMBER;
  OUT_OF_STOCK              EXCEPTION;
  RM_CODE                   VARCHAR2(255);
  RM_DESCRIPTION            VARCHAR2(255);
  RM_NAME                   VARCHAR(255);
  RM_TYPE                   VARCHAR2(255);
  RM_SERIAL                 VARCHAR(255);
  RM_MEASURE                VARCHAR2(255);
  RM_SUPERVISOR_OWNER       VARCHAR2(255);
  RM_PROVIDER_OWNER         VARCHAR2(255);
  RM_MATERIAL_TYPE_CATEGORY VARCHAR2(255);
  RM_PROVIDER_ID            NUMBER(19);
  RM_LABOR_TYPE_ID          NUMBER(19);
  --Variables para almacenar los datos cuando suceda una excepcion
  VF_SERIAL          VARCHAR2(255);
  VF_EXTERNAL_REF_ID VARCHAR2(255);
  VF_DESCRIPTION     VARCHAR2(255);
  VF_NAME            VARCHAR2(255);
  MSG_ERROR          VARCHAR2(255);
  ERROR_CODE         NUMBER;
BEGIN
  ID_MATERIAL          := -1;
  ID_ENGINEER          := -1;
  ID_MATERIAL_ENGINEER := -1;
  ERROR_CODE           := 0;
  -- Se busca el ID de la tarea
  BEGIN
    SELECT ID
    INTO ID_TASK
    FROM RM_TASK
    WHERE CALL_ID = SP_CALL_ID
    AND STATUS    = 'ACTIVE';
  EXCEPTION
  WHEN OTHERS THEN
    SP_RESPONSE      := 'Error al buscar la tarea con el CALL_ID = ' || SP_CALL_ID;
    SP_RESPONSE_CODE := -1;
    MSG_ERROR        := SQLERRM;
    INSERT
    INTO RM_ASSIGMENTCOMPLETE_ERROR
      (
        DETAIL_ERROR,
        REQUEST
      )
      VALUES
      (
        'Ocurrió un error al tratar de consultar la tarea. Error reportado por la BD: '
        || MSG_ERROR,
        SP_REQUEST
      );
  END;
  --Se valida que el Ingeniero exista
  BEGIN
    SELECT ID,
      rme.PROVIDER_ID
    INTO ID_ENGINEER,
      RM_PROVIDER_ID
    FROM RM_ENGINEER rme
    WHERE rme.TECHNICAL_CODE = SP_ENGINEER
    AND rme.STATUS           = 'ACTIVE';
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      ERROR_CODE := -1;
      INSERT
      INTO RM_ASSIGMENTCOMPLETE_ERROR
        (
          DETAIL_ERROR,
          REQUEST
        )
        VALUES
        (
          'No se encontro un registro activo en la tabla RM_ENGINEER para el EngineerID = '
          || SP_ENGINEER,
          SP_REQUEST
        );
      GOTO FINAL;
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      ERROR_CODE := -1;
      INSERT
      INTO RM_ASSIGMENTCOMPLETE_ERROR
        (
          DETAIL_ERROR,
          REQUEST
        )
        VALUES
        (
          'Se encontraron varios registros activos en la tabla RM_ENGINEER para el EngineerID = '
          || SP_ENGINEER,
          SP_REQUEST
        );
      GOTO FINAL;
    END;
  WHEN OTHERS THEN
    BEGIN
      ERROR_CODE := -1;
      INSERT
      INTO RM_ASSIGMENTCOMPLETE_ERROR
        (
          DETAIL_ERROR,
          REQUEST
        )
        VALUES
        (
          'Ocurrió un error al buscar un registro activo en la tabla RM_ENGINEER para el EngineerID = '
          || SP_ENGINEER,
          SP_REQUEST
        );
      GOTO FINAL;
    END;
  END;
  -- Se recorre la lista de labores consumidas
  IF SP_LABORES_USED.COUNT > 0 THEN
    FOR i IN SP_LABORES_USED.FIRST..SP_LABORES_USED.LAST
    LOOP
      IF SP_LABORES_USED
        (
          i
        )
        .LABORNAME IS NOT NULL THEN
        BEGIN
          --Se valida la existencia del labor type
          SELECT ID
          INTO RM_LABOR_TYPE_ID
          FROM RM_LABOR_TYPE rmlt
          WHERE rmlt.NAME = SP_LABORES_USED(i).LABORNAME
          AND rmlt.STATUS = 'ACTIVE';
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          BEGIN
            ERROR_CODE := -5;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                REQUEST
              )
              VALUES
              (
                'No se encontro un registro activo en la tabla RM_LABOR_TYPE con NAME = '
                ||SP_LABORES_USED(i).LABORNAME,
                SP_REQUEST
              );
          END;
        WHEN TOO_MANY_ROWS THEN
          BEGIN
            ERROR_CODE := -2;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                REQUEST
              )
              VALUES
              (
                'Se encontraron varios registros activos en la tabla RM_LABOR_TYPE con NAME = '
                ||SP_LABORES_USED(i).LABORNAME,
                SP_REQUEST
              );
          END;
        WHEN OTHERS THEN
          BEGIN
            ERROR_CODE := -2;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                REQUEST
              )
              VALUES
              (
                'Ocurrió un error al consultar el registro activo en la tabla RM_LABOR_TYPE con NAME = '
                ||SP_LABORES_USED(i).LABORNAME,
                SP_REQUEST
              );
          END;
        END;
        BEGIN
          INSERT
          INTO RM_LABOR
            (
              ID,
              WO_NUMBER,
              TASK_ID,
              ENGINEER_ID,
              PROVIDER_ID,
              LABOR_TYPE_ID,
              QUANTITY,
              CREATION_DATE,
              STATUS,
              VERSION,
              KEY,
              EXTERNALREFID
            )
            VALUES
            (
              SEQ_LABOR.NEXTVAL,
              SP_CALL_ID,
              ID_TASK,
              ID_ENGINEER,
              RM_PROVIDER_ID,
              RM_LABOR_TYPE_ID,
              SP_LABORES_USED(i).QUANTITYUSED,
              (SELECT CURRENT_DATE FROM DUAL
              ),
              'ACTIVE',
              1,
              SP_LABORES_USED(i).KEY,
              SP_LABORES_USED(i).EXTERNALREFID
            );
          SP_RESPONSE      := 'OK';
          SP_RESPONSE_CODE := 0;
        EXCEPTION
        WHEN OTHERS THEN
          SP_RESPONSE      := 'Error al tratar de insertar la labor consumida KEY = ' || SP_LABORES_USED(i).KEY || 'y EXTERNALREFID = ' || SP_LABORES_USED(i).EXTERNALREFID;
          SP_RESPONSE_CODE := -1;
          MSG_ERROR        := SQLERRM;
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              REQUEST
            )
            VALUES
            (
              'Ocurrió un error al tratar de insertar la labor consumida. Error reportado por la BD: '
              || MSG_ERROR,
              SP_REQUEST
            );
        END;
      END IF;
    END LOOP;
  END IF;
  --Se recorren los valores almacenados en los Type
  IF SP_EQUIPUSED.COUNT > 0 THEN
    FOR i IN SP_EQUIPUSED.FIRST..SP_EQUIPUSED.LAST
    LOOP
      IF SP_EQUIPUSED
        (
          i
        )
        .EXTERNAL_REF_ID IS NOT NULL THEN
        BEGIN
          --Se asigna el valor en cada iteracion para cuando suceda una excepcion
          VF_SERIAL          := SP_EQUIPUSED(i).SERIAL;
          VF_EXTERNAL_REF_ID := SP_EQUIPUSED(i).EXTERNAL_REF_ID;
          VF_DESCRIPTION     := SP_EQUIPUSED(i).DESCRIPTION;
          --Se valida la existencia del material
          SELECT ID
          INTO ID_MATERIAL
          FROM RM_WAREHOUSE_MATERIAL rmwm
          WHERE rmwm.SERIAL        = SP_EQUIPUSED(i).SERIAL
          AND rmwm.EXTERNAL_REF_ID = SP_EQUIPUSED(i).EXTERNAL_REF_ID
          AND rmwm.STATUS          = 'ACTIVE';
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          BEGIN
            ERROR_CODE := -5;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                'No se encontro un registro activo en la tabla RM_WAREHOUSE_MATERIAL, se procede a insertar el equipo',
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO NO_EXISTE;
          END;
        WHEN TOO_MANY_ROWS THEN
          BEGIN
            ERROR_CODE := -2;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                'Se encontraron varios registros activos en la tabla RM_WAREHOUSE_MATERIAL',
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO FINALLOOP;
          END;
        WHEN OTHERS THEN
          BEGIN
            ERROR_CODE := -2;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                'Ocurrió un error al buscar un registro activo en la tabla RM_WAREHOUSE_MATERIAL',
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO FINALLOOP;
          END;
        END;
        BEGIN
          --Se valida la asociacion del material con el tecnico
          SELECT ID
          INTO ID_MATERIAL_ENGINEER
          FROM RM_WAREHOUSE_MATERIAL rmwm
          WHERE rmwm.ID             = ID_MATERIAL
          AND rmwm.OWNER_TYPE       = 'TECHNICIAN'
          AND rmwm.TECHNICIAN_OWNER = ID_ENGINEER
          AND rmwm.STATUS           = 'ACTIVE';
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          BEGIN
            ERROR_CODE := -3;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                'El equipo existe pero no se encuentra en el inventario del técnico',
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO FINALLOOP;
          END;
        END;
        BEGIN
          SELECT ID
          INTO ID_TASK
          FROM RM_TASK
          WHERE CALL_ID = SP_CALL_ID
          AND STATUS    = 'ACTIVE';
          UPDATE RM_WAREHOUSE_MATERIAL
          SET MATERIAL_STATUS = 'CONSUMED',
            CALL_ID           = SP_CALL_ID,
            TASK              = ID_TASK
          WHERE ID            = ID_MATERIAL;
          SP_RESPONSE        := 'OK';
          SP_RESPONSE_CODE   := 0;
          GOTO FINALLOOP;
        EXCEPTION
        WHEN OTHERS THEN
          SP_RESPONSE      := 'Error al actualizar el equipo con el SERIAL = ' || SP_EQUIPUSED(i).SERIAL || 'y EXTERNALREFID = ' || SP_EQUIPUSED(i).EXTERNAL_REF_ID;
          SP_RESPONSE_CODE := -4;
          MSG_ERROR        := SQLERRM;
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              EXTERNALREFID,
              SERIAL,
              NAME,
              REQUEST
            )
            VALUES
            (
              'Ocurrió un error al tratar de actualizar el Equipo. Error reportado por la BD: '
              || MSG_ERROR,
              VF_EXTERNAL_REF_ID,
              VF_SERIAL,
              VF_DESCRIPTION,
              SP_REQUEST
            );
          GOTO FINALLOOP;
        END;
        <<NO_EXISTE>>
        BEGIN
          --Inserta el material en caso de que no exista
          SELECT ID
          INTO ID_TASK
          FROM RM_TASK
          WHERE CALL_ID = SP_CALL_ID
          AND STATUS    = 'ACTIVE';
          SELECT MATERIAL_TYPE_CATEGORY,
            DESCRIPTION,
            CODE
          INTO RM_MATERIAL_TYPE_CATEGORY,
            RM_DESCRIPTION,
            RM_CODE
          FROM RM_MATERIAL
          WHERE NAME = SP_EQUIPUSED(i).DESCRIPTION
          AND ROWNUM = 1;
          -- Se busca el supervisor
          BEGIN
            SELECT supervisor_id
            INTO RM_SUPERVISOR_OWNER
            FROM rm_relation_sup_pro
            WHERE provider_id = RM_PROVIDER_ID
            AND status        = 'ACTIVE';
          EXCEPTION
          WHEN OTHERS THEN
            SELECT id
            INTO RM_SUPERVISOR_OWNER
            FROM rm_provider
            WHERE supervisor = '1'
            AND status       = 'ACTIVE'
            AND rownum      <= 1;
          END;
          INSERT
          INTO RM_WAREHOUSE_MATERIAL
            (
              ID,
              CODE,
              NAME,
              SERIAL,
              DESCRIPTION,
              TYPE,
              MEASURE,
              AVAILABLE,
              MATERIAL_STATUS,
              OWNER_TYPE,
              SUPERVISOR_OWNER,
              PROVIDER_OWNER,
              TECHNICIAN_OWNER,
              STATUS,
              VERSION,
              EXTERNAL_REF_ID,
              CALL_ID,
              TASK,
              MATERIAL_TYPE_CATEGORY
            )
            VALUES
            (
              SEQ_WAREHOUSE_MATERIAL.nextval,
              RM_CODE,
              SP_EQUIPUSED(i).DESCRIPTION,
              SP_EQUIPUSED(i).SERIAL,
              RM_DESCRIPTION,
              'SERIAL',
              'UNITS',
              1,
              'CONSUMED',
              'TECHNICIAN',
              RM_SUPERVISOR_OWNER,
              RM_PROVIDER_ID,
              ID_ENGINEER,
              'ACTIVE',
              1,
              SP_EQUIPUSED(i).EXTERNAL_REF_ID,
              SP_CALL_ID,
              ID_TASK,
              RM_MATERIAL_TYPE_CATEGORY
            );
          GOTO FINALLOOP;
        EXCEPTION
        WHEN OTHERS THEN
          SP_RESPONSE      := 'Error al insertar el equipo con el SERIAL = ' || SP_EQUIPUSED(i).SERIAL || 'y EXTERNALREFID = ' || SP_EQUIPUSED(i).EXTERNAL_REF_ID;
          SP_RESPONSE_CODE := -5;
          MSG_ERROR        := SQLERRM;
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              EXTERNALREFID,
              SERIAL,
              NAME,
              REQUEST
            )
            VALUES
            (
              'Ocurrió un error al tratar de insertar el equipo. Error reportado por la BD: '
              || MSG_ERROR,
              SP_EQUIPUSED(i).EXTERNAL_REF_ID,
              SP_EQUIPUSED(i).SERIAL,
              SP_EQUIPUSED(i).DESCRIPTION,
              SP_REQUEST
            );
        END;
        <<FINALLOOP>>
        IF ERROR_CODE        <> 0 THEN
          IF ERROR_CODE       = -5 THEN
            SP_RESPONSE      := 'Error al buscar el material SERIAL = ' || SP_EQUIPUSED(i).SERIAL || ' y EXTERNALREFID = ' || SP_EQUIPUSED(i).EXTERNAL_REF_ID || ', se procede a ingresar el registro.';
            SP_RESPONSE_CODE := -5;
          END IF;
          IF ERROR_CODE       = -3 THEN
            SP_RESPONSE      := 'Error al buscar el material SERIAL = ' || SP_EQUIPUSED(i).SERIAL || ' en el inventario del técnico ENGINEER_ID = ' || SP_ENGINEER;
            SP_RESPONSE_CODE := -3;
          END IF;
        END IF;
      END IF;
    END LOOP;
  END IF;
  IF SP_COLLECTED.COUNT > 0 THEN
    FOR i IN SP_COLLECTED.FIRST..SP_COLLECTED.LAST
    LOOP
      IF SP_COLLECTED
        (
          i
        )
        .EXTERNAL_REF_ID IS NOT NULL THEN
        BEGIN
          --Se asigna el valor en cada iteracion para cuando suceda una excepcion
          VF_SERIAL          := SP_COLLECTED(i).SERIAL;
          VF_EXTERNAL_REF_ID := SP_COLLECTED(i).EXTERNAL_REF_ID;
          VF_DESCRIPTION     := SP_COLLECTED(i).DESCRIPTION;
          --Se valida la existencia del material
          SELECT ID
          INTO ID_MATERIAL
          FROM RM_WAREHOUSE_MATERIAL rmwm
          WHERE rmwm.SERIAL        = SP_COLLECTED(i).SERIAL
          AND rmwm.EXTERNAL_REF_ID = SP_COLLECTED(i).EXTERNAL_REF_ID
          AND rmwm.STATUS          = 'ACTIVE';
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          BEGIN
            ERROR_CODE := -5;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                'No se encontro un registro activo en la tabla RM_WAREHOUSE_MATERIAL, se procede a insertar el equipo',
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO NO_EXISTE;
          END;
        WHEN TOO_MANY_ROWS THEN
          BEGIN
            ERROR_CODE := -2;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                'Se encontraron varios registros activos en la tabla RM_WAREHOUSE_MATERIAL',
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO FINALLOOP;
          END;
        WHEN OTHERS THEN
          BEGIN
            ERROR_CODE := -2;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                'Ocurrió un error al buscar un registro activo en la tabla RM_WAREHOUSE_MATERIAL',
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO FINALLOOP;
          END;
        END;
        BEGIN
          --Se valida la asociacion del material con el tecnico
          SELECT ID
          INTO ID_MATERIAL_ENGINEER
          FROM RM_WAREHOUSE_MATERIAL rmwm
          WHERE rmwm.ID             = ID_MATERIAL
          AND rmwm.OWNER_TYPE       = 'TECHNICIAN'
          AND rmwm.TECHNICIAN_OWNER = ID_ENGINEER
          AND rmwm.STATUS           = 'ACTIVE';
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          BEGIN
            ERROR_CODE := -3;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                SERIAL,
                NAME,
                REQUEST
              )
              VALUES
              (
                'El equipo existe pero no se encuentra en el inventario del técnico',
                VF_EXTERNAL_REF_ID,
                VF_SERIAL,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO FINALLOOP;
          END;
        END;
        BEGIN
          SELECT ID
          INTO ID_TASK
          FROM RM_TASK
          WHERE CALL_ID = SP_CALL_ID
          AND STATUS    = 'ACTIVE';
          UPDATE RM_WAREHOUSE_MATERIAL
          SET MATERIAL_STATUS = SP_COLLECTED(i).STATUS,
            CALL_ID           = SP_CALL_ID,
            TASK              = ID_TASK
          WHERE ID            = ID_MATERIAL;
          SP_RESPONSE        := 'OK';
          SP_RESPONSE_CODE   := 0;
          GOTO FINALLOOP;
        EXCEPTION
        WHEN OTHERS THEN
          SP_RESPONSE      := 'Error al actualizar el equipo con el SERIAL = ' || SP_COLLECTED(i).SERIAL || 'y EXTERNALREFID = ' || SP_COLLECTED(i).EXTERNAL_REF_ID;
          SP_RESPONSE_CODE := -4;
          MSG_ERROR        := SQLERRM;
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              EXTERNALREFID,
              SERIAL,
              NAME,
              REQUEST
            )
            VALUES
            (
              'Ocurrió un error al tratar de actualizar el material. Error reportado por la BD: '
              || MSG_ERROR,
              VF_EXTERNAL_REF_ID,
              VF_SERIAL,
              VF_DESCRIPTION,
              SP_REQUEST
            );
          GOTO FINALLOOP;
        END;
        <<NO_EXISTE>>
        BEGIN
          SELECT ID
          INTO ID_TASK
          FROM RM_TASK
          WHERE CALL_ID = SP_CALL_ID
          AND STATUS    = 'ACTIVE';
          SELECT CODE,
            DESCRIPTION,
            MATERIAL_TYPE_CATEGORY
          INTO RM_CODE,
            RM_DESCRIPTION,
            RM_MATERIAL_TYPE_CATEGORY
          FROM RM_MATERIAL
          WHERE NAME = SP_COLLECTED(i).DESCRIPTION
          AND STATUS = 'ACTIVE'
          AND ROWNUM = 1;
          -- Se busca el supervisor
          BEGIN
            SELECT supervisor_id
            INTO RM_SUPERVISOR_OWNER
            FROM rm_relation_sup_pro
            WHERE provider_id = RM_PROVIDER_ID
            AND status        = 'ACTIVE';
          EXCEPTION
          WHEN OTHERS THEN
            SELECT id
            INTO RM_SUPERVISOR_OWNER
            FROM rm_provider
            WHERE supervisor = '1'
            AND status       = 'ACTIVE'
            AND rownum      <= 1;
          END;
          INSERT
          INTO RM_WAREHOUSE_MATERIAL
            (
              ID,
              CODE,
              NAME,
              SERIAL,
              DESCRIPTION,
              TYPE,
              MEASURE,
              AVAILABLE,
              MATERIAL_STATUS,
              OWNER_TYPE,
              SUPERVISOR_OWNER,
              PROVIDER_OWNER,
              TECHNICIAN_OWNER,
              STATUS,
              VERSION,
              EXTERNAL_REF_ID,
              CALL_ID,
              TASK,
              MATERIAL_TYPE_CATEGORY
            )
            VALUES
            (
              SEQ_WAREHOUSE_MATERIAL.nextval,
              RM_CODE,
              SP_COLLECTED(i).DESCRIPTION,
              SP_COLLECTED(i).SERIAL,
              RM_DESCRIPTION,
              'SERIAL',
              'UNITS',
              1,
              SP_COLLECTED(i).STATUS,
              'TECHNICIAN',
              RM_SUPERVISOR_OWNER,
              RM_PROVIDER_ID,
              ID_ENGINEER,
              'ACTIVE',
              1,
              SP_COLLECTED(i).EXTERNAL_REF_ID,
              SP_CALL_ID,
              ID_TASK,
              RM_MATERIAL_TYPE_CATEGORY
            );
          GOTO FINALLOOP;
        EXCEPTION
        WHEN OTHERS THEN
          SP_RESPONSE      := 'Error al insertar el material SERIAL = ' || SP_COLLECTED(i).SERIAL || 'y EXTERNALREFID = ' || SP_COLLECTED(i).EXTERNAL_REF_ID;
          SP_RESPONSE_CODE := -5;
          MSG_ERROR        := SQLERRM;
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              EXTERNALREFID,
              SERIAL,
              NAME,
              REQUEST
            )
            VALUES
            (
              'Ocurrió un error al tratar de insertar el material. Error reportado por la BD: '
              || MSG_ERROR,
              SP_COLLECTED(i).EXTERNAL_REF_ID,
              SP_COLLECTED(i).SERIAL,
              SP_COLLECTED(i).DESCRIPTION,
              SP_REQUEST
            );
        END;
        <<FINALLOOP>>
        IF ERROR_CODE        <> 0 THEN
          IF ERROR_CODE       = -5 THEN
            SP_RESPONSE      := 'Error al buscar el material SERIAL = ' || SP_COLLECTED(i).SERIAL || ' y EXTERNALREFID = ' || SP_COLLECTED(i).EXTERNAL_REF_ID || ', se procede a ingresar el registro.';
            SP_RESPONSE_CODE := -5;
          END IF;
          IF ERROR_CODE       = -3 THEN
            SP_RESPONSE      := 'Error al buscar el material SERIAL = ' || SP_COLLECTED(i).SERIAL || ' en el inventario del técnico ENGINEER_ID = ' || SP_ENGINEER;
            SP_RESPONSE_CODE := -3;
          END IF;
        END IF;
      END IF;
    END LOOP;
  END IF;
  IF SP_USED.COUNT > 0 THEN
    FOR i IN SP_USED.FIRST..SP_USED.LAST
    LOOP
      IF SP_USED
        (
          i
        )
        .EXTERNAL_REF_ID IS NOT NULL THEN
        BEGIN
          --Se asigna el valor en cada iteracion para cuando suceda una excepcion
          VF_EXTERNAL_REF_ID := SP_USED(i).EXTERNAL_REF_ID;
          VF_DESCRIPTION     := SP_USED(i).DESCRIPTION;
          VF_NAME            := SP_USED(i).DESCRIPTION;
          SELECT rmwm.ID,
            rmwm.CODE,
            rmwm.NAME,
            rmwm.SERIAL,
            rmwm.TYPE,
            rmwm.MEASURE,
            rmwm.SUPERVISOR_OWNER,
            rmwm.PROVIDER_OWNER,
            rmwm.DESCRIPTION,
            rmwm.MATERIAL_TYPE_CATEGORY
          INTO ID_MATERIAL,
            RM_CODE,
            RM_NAME,
            RM_SERIAL,
            RM_TYPE,
            RM_MEASURE,
            RM_SUPERVISOR_OWNER,
            RM_PROVIDER_OWNER,
            RM_DESCRIPTION,
            RM_MATERIAL_TYPE_CATEGORY
          FROM RM_WAREHOUSE_MATERIAL rmwm
          WHERE rmwm.NAME           = VF_NAME
          AND rmwm.STATUS           = 'ACTIVE'
          AND rmwm.MATERIAL_STATUS  = 'ACCEPTED'
          AND rmwm.TECHNICIAN_OWNER = ID_ENGINEER;
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          BEGIN
            ERROR_CODE := -2;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                NAME,
                REQUEST
              )
              VALUES
              (
                'No se encontro un registro activo en la tabla RM_WAREHOUSE_MATERIAL para el name ='
                || VF_NAME,
                VF_EXTERNAL_REF_ID,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO FINALLOOP;
          END;
        WHEN OTHERS THEN
          BEGIN
            ERROR_CODE := -2;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                NAME,
                REQUEST
              )
              VALUES
              (
                'Ocurrió un error al buscar un registro activo en la tabla RM_WAREHOUSE_MATERIAL',
                VF_EXTERNAL_REF_ID,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO FINALLOOP;
          END;
        END;
        BEGIN
          SELECT ID
          INTO ID_MATERIAL_ENGINEER
          FROM RM_WAREHOUSE_MATERIAL rmwm
          WHERE rmwm.ID             = ID_MATERIAL
          AND rmwm.OWNER_TYPE       = 'TECHNICIAN'
          AND rmwm.TECHNICIAN_OWNER = ID_ENGINEER
          AND rmwm.STATUS           = 'ACTIVE'
          AND rmwm.MATERIAL_STATUS  = 'ACCEPTED';
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
          BEGIN
            ERROR_CODE := -3;
            INSERT
            INTO RM_ASSIGMENTCOMPLETE_ERROR
              (
                DETAIL_ERROR,
                EXTERNALREFID,
                NAME,
                REQUEST
              )
              VALUES
              (
                'El material existe pero no se encuentra en el inventario del técnico',
                VF_EXTERNAL_REF_ID,
                VF_DESCRIPTION,
                SP_REQUEST
              );
            GOTO FINALLOOP;
          END;
        END;
        BEGIN
          SELECT ID
          INTO ID_TASK
          FROM RM_TASK
          WHERE CALL_ID = SP_CALL_ID
          AND STATUS    = 'ACTIVE';
          UPDATE RM_WAREHOUSE_MATERIAL
          SET AVAILABLE = (
            (SELECT AVAILABLE FROM RM_WAREHOUSE_MATERIAL WHERE ID=ID_MATERIAL
            ) - SP_USED(i).QUANTITY_USED)
          WHERE ID             = ID_MATERIAL
          AND MATERIAL_STATUS  = 'ACCEPTED'
          AND TECHNICIAN_OWNER = ID_ENGINEER;
          INSERT
          INTO RM_WAREHOUSE_MATERIAL
            (
              ID,
              CODE,
              NAME,
              SERIAL,
              DESCRIPTION,
              TYPE,
              MEASURE,
              AVAILABLE,
              MATERIAL_STATUS,
              OWNER_TYPE,
              SUPERVISOR_OWNER,
              PROVIDER_OWNER,
              TECHNICIAN_OWNER,
              STATUS,
              VERSION,
              EXTERNAL_REF_ID,
              CALL_ID,
              TASK,
              MATERIAL_TYPE_CATEGORY
            )
            VALUES
            (
              SEQ_WAREHOUSE_MATERIAL.nextval,
              RM_CODE,
              RM_NAME,
              RM_SERIAL,
              RM_DESCRIPTION,
              RM_TYPE,
              RM_MEASURE,
              SP_USED(i).QUANTITY_USED,
              'CONSUMED',
              'TECHNICIAN',
              RM_SUPERVISOR_OWNER,
              RM_PROVIDER_OWNER,
              ID_ENGINEER,
              'ACTIVE',
              1,
              SP_USED(i).EXTERNAL_REF_ID,
              SP_CALL_ID,
              ID_TASK,
              RM_MATERIAL_TYPE_CATEGORY
            );
          SP_RESPONSE      := 'OK';
          SP_RESPONSE_CODE := 0;
          GOTO FINALLOOP;
        EXCEPTION
        WHEN OTHERS THEN
          SP_RESPONSE      := 'Error al actualizar el material con el EXTERNALREFID = ' || SP_USED(i).EXTERNAL_REF_ID;
          SP_RESPONSE_CODE := -4;
          MSG_ERROR        := SQLERRM;
          INSERT
          INTO RM_ASSIGMENTCOMPLETE_ERROR
            (
              DETAIL_ERROR,
              EXTERNALREFID,
              NAME,
              REQUEST
            )
            VALUES
            (
              'Ocurrió un error al tratar de actualizar el material. Error reportado por la BD: '
              || MSG_ERROR,
              VF_EXTERNAL_REF_ID,
              VF_DESCRIPTION,
              SP_REQUEST
            );
          GOTO FINALLOOP;
        END;
        <<FINALLOOP>>
        IF ERROR_CODE        <> 0 THEN
          IF ERROR_CODE       = -2 THEN
            SP_RESPONSE      := 'Error al buscar el material con el NAME = ' || VF_NAME;
            SP_RESPONSE_CODE := -2;
          END IF;
          IF ERROR_CODE       = -3 THEN
            SP_RESPONSE      := 'Error al buscar el material en el inventario del técnico ENGINEER_ID = ' || SP_ENGINEER;
            SP_RESPONSE_CODE := -3;
          END IF;
        END IF;
      END IF;
    END LOOP;
  END IF;
  <<FINAL>>
  IF ERROR_CODE        <> 0 THEN
    IF ERROR_CODE       = -1 THEN
      SP_RESPONSE      := 'Error al buscar el técnico ENGINEER_ID = ' || SP_ENGINEER;
      SP_RESPONSE_CODE := -1;
    END IF;
  END IF;
EXCEPTION
WHEN OTHERS THEN
  MSG_ERROR := SQLERRM;
  
  SP_RESPONSE      := 'Error en SP_OGM_ASSIGMENT_COMPLETE = '||MSG_ERROR;
  SP_RESPONSE_CODE := -1;
  
  INSERT
  INTO RM_ASSIGMENTCOMPLETE_ERROR
    (
      DETAIL_ERROR,
      REQUEST
    )
    VALUES
    (SP_RESPONSE,
      SP_REQUEST
    );

END SP_OGM_ASSIGMENT_COMPLETE;

/
--------------------------------------------------------
--  DDL for Procedure SP_OGM_ASSIGMENT_UPDATE
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_OGM_ASSIGMENT_UPDATE" 
(
  SP_TASK_CALL_ID IN VARCHAR2  
, SP_TASK_NUMBER IN VARCHAR2  
, SP_NEW_START IN VARCHAR2  
, SP_NEW_FINISH IN VARCHAR2  
, SP_REQUEST IN VARCHAR2  
, SP_RESPONSE OUT VARCHAR2  
, SP_RESPONSE_CODE OUT NUMBER  
) AS 

MOD_START TIMESTAMP;
MOD_FINISH TIMESTAMP;
ID_CURRENT_TASK NUMBER;
ID_CURRENT_ASSIGNMENT NUMBER;
CURRENT_ASSIGNMENT_VERSION NUMBER;

BEGIN

MOD_START := TO_TIMESTAMP(SP_NEW_START, 'RR-MM-DD HH24:MI:SS');
MOD_FINISH := TO_TIMESTAMP(SP_NEW_FINISH, 'RR-MM-DD HH24:MI:SS');

BEGIN
  SELECT ID INTO ID_CURRENT_TASK FROM RM_TASK WHERE STATUS = 'ACTIVE' AND call_id = SP_TASK_CALL_ID AND number_task = SP_TASK_NUMBER;
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    SP_RESPONSE := 'No se encontro una tarea activa con CallID: '||SP_TASK_CALL_ID||' y Number: '||SP_TASK_NUMBER;
    SP_RESPONSE_CODE := -1;
    insert into rm_ogm_error (OUT_GOING_MESSAGE,ERROR,ID_TASK,ID_ASSIGNMENT,REQUEST) values ('AssignmentUpdate',SP_RESPONSE,NULL,NULL,SP_REQUEST);
    GOTO pasoFinal;
  WHEN TOO_MANY_ROWS THEN
    SP_RESPONSE := 'Existe mas de una tarea activa con CallID: '||SP_TASK_CALL_ID||' y Number: '||SP_TASK_NUMBER;
    SP_RESPONSE_CODE := -1;
    insert into rm_ogm_error (OUT_GOING_MESSAGE,ERROR,ID_TASK,ID_ASSIGNMENT,REQUEST) values ('AssignmentUpdate',SP_RESPONSE,NULL,NULL,SP_REQUEST);
    GOTO pasoFinal;
  WHEN OTHERS THEN
    SP_RESPONSE := 'Error al consultar la tarea activa para con CallID: '||SP_TASK_CALL_ID||' y Number: '||SP_TASK_NUMBER;
    SP_RESPONSE_CODE := -1;
    insert into rm_ogm_error (OUT_GOING_MESSAGE,ERROR,ID_TASK,ID_ASSIGNMENT,REQUEST) values ('AssignmentUpdate',SP_RESPONSE,NULL,NULL,SP_REQUEST);
    GOTO pasoFinal;
END;

BEGIN 

  SELECT ID INTO ID_CURRENT_ASSIGNMENT FROM RM_ASSIGNMENT WHERE STATUS = 'ACTIVE' AND TASK_ID = ID_CURRENT_TASK;
  
  EXCEPTION
  
  WHEN NO_DATA_FOUND THEN
    SP_RESPONSE := 'No se encontro un Assignement activo para l?a tarea ID: '||ID_CURRENT_TASK;
    SP_RESPONSE_CODE := -1;
    insert into rm_ogm_error (OUT_GOING_MESSAGE,ERROR,ID_TASK,ID_ASSIGNMENT,REQUEST) values ('AssignmentUpdate',SP_RESPONSE,ID_CURRENT_TASK,NULL,SP_REQUEST);
    GOTO pasoFinal;
  WHEN TOO_MANY_ROWS THEN
    SP_RESPONSE := 'Existe mas de un Assignment activo para la tarea ID: '||ID_CURRENT_TASK;
    SP_RESPONSE_CODE := -1;
    insert into rm_ogm_error (OUT_GOING_MESSAGE,ERROR,ID_TASK,ID_ASSIGNMENT,REQUEST) values ('AssignmentUpdate',SP_RESPONSE,ID_CURRENT_TASK,NULL,SP_REQUEST);
    GOTO pasoFinal;
  WHEN OTHERS THEN
    SP_RESPONSE := 'Error al consultar el Assignment activo para la tarea ID: '||ID_CURRENT_TASK;
    SP_RESPONSE_CODE := -1;
    insert into rm_ogm_error (OUT_GOING_MESSAGE,ERROR,ID_TASK,ID_ASSIGNMENT,REQUEST) values ('AssignmentUpdate',SP_RESPONSE,ID_CURRENT_TASK,NULL,SP_REQUEST);
    GOTO pasoFinal;
END;

BEGIN
  SELECT VERSION INTO CURRENT_ASSIGNMENT_VERSION FROM RM_ASSIGNMENT WHERE ID = ID_CURRENT_ASSIGNMENT;
  CURRENT_ASSIGNMENT_VERSION := CURRENT_ASSIGNMENT_VERSION+1;
  
  UPDATE RM_ASSIGNMENT
    SET
    VERSION = CURRENT_ASSIGNMENT_VERSION,
    START_DATE = MOD_START,
    FINISH_DATE = MOD_FINISH
    WHERE
      ID = ID_CURRENT_ASSIGNMENT;
  SP_RESPONSE :='OK';
  SP_RESPONSE_CODE := 0;
  EXCEPTION
    WHEN OTHERS THEN
      SP_RESPONSE := 'Error al actualizar las fechas de inicio y fin para el Assigment ID: '||ID_CURRENT_ASSIGNMENT;
      SP_RESPONSE_CODE := -1;
      insert into rm_ogm_error (OUT_GOING_MESSAGE,ERROR,ID_TASK,ID_ASSIGNMENT,REQUEST) values ('AssignmentUpdate',SP_RESPONSE,ID_CURRENT_TASK,ID_CURRENT_ASSIGNMENT,SP_REQUEST);
      GOTO pasoFinal;
END;
<<pasoFInal>>
  NULL;
END SP_OGM_ASSIGMENT_UPDATE;

/
--------------------------------------------------------
--  DDL for Procedure SP_OGM_ASSIGNMENT_COMPLETE_OUT
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_OGM_ASSIGNMENT_COMPLETE_OUT" (
    -- Variables de entrada del Store procedure
    SP_COLLECTED       IN TYPE_ASSI_COMPLETE_COLLECT,
    SP_USED            IN TYPE_ASSI_COMPLETE_USED,
    SP_EQUIPUSED       IN TYPE_ASSI_COMPLETE_EQUIPUSED,
    SP_LABORES_USED    IN TYPE_ASSI_COMPLETE_LABORUSED,
    SP_ENGINEER        IN VARCHAR2,
    SP_EXTERNAL_REF_ID IN VARCHAR2,
    SP_REQUEST         IN VARCHAR2,
    SP_ID              IN VARCHAR2,
    SP_IS_USED         IN NUMBER,
    SP_PARTTYPE        IN VARCHAR2,
    SP_STATUS_NAME     IN VARCHAR2,
    SP_UNIT            IN VARCHAR2,
    SP_CALL_ID         IN VARCHAR2,
    SP_RESPONSE OUT VARCHAR2,
    SP_RESPONSE_CODE OUT NUMBER,
    SP_CONSUME_RESULT OUT ID_TYPE)
  -------------------------------------------------------------------------------------
  -- Name: SP_OGM_ASSIGMENT_COMPLETE
  -- Description: This SP is called in the OMA assigmentComplete service, the SP allow
  --              updates the final state of the task, also the data as the hammers
  --              and the data of the works and the materials consumed and the reason
  --              for closing the task
  -- Version: 20170530
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- jperez           20170418       [ISSUE] Add SUPERVISOR_ID in new material consumed
  -- jperez           20170425       [ISSUE] Remove update TASK_ID and CALL_ID in
  --                                         accepted material on consume
  -- jperez           20170418       [ISSUE] Add SUPERVISOR_ID/CATEGORY in collected material
  -- jperez           20170510       [LOG] Add log for errors
  -- jperez           20170530       [ISSUE] Refactor for optimization
  -------------------------------------------------------------------------------------
AS
  --Variables de Seleccion de datos
  ID_ENGINEER RM_ENGINEER.ID%TYPE;
  ID_TASK RM_TASK.ID%TYPE;
  RM_SUPERVISOR_OWNER RM_PROVIDER.ID%TYPE;
  RM_PROVIDER_ID RM_PROVIDER.ID%TYPE;
  IS_TASK_COMPLETED RM_TASK.IS_ASSIGNMENT_COMPLETED%TYPE;
  TASK_STATUS RM_TASK.DISPLAY_STATUS%TYPE;
  INDEX_CONSUME NUMBER;
  TOTAL_CONSUME NUMBER;
  STOCK_REF_ID RM_WAREHOUSE_MATERIAL.EXTERNAL_REF_ID%TYPE;
  STOCK_AVAILABLE RM_WAREHOUSE_MATERIAL.AVAILABLE%TYPE;
BEGIN
  ---
  ---
  SP_RESPONSE      := 'OK';
  SP_RESPONSE_CODE := 0;
  ---
  ---
  ---
  BEGIN
    ---
    --- Se busca el ID de la tarea
    ---
    SELECT ID,
      IS_ASSIGNMENT_COMPLETED,
      DISPLAY_STATUS
    INTO ID_TASK,
      IS_TASK_COMPLETED,
      TASK_STATUS
    FROM RM_TASK
    WHERE CALL_ID = SP_CALL_ID
    AND STATUS    = 'ACTIVE';
    ---
    ---
    ---
  EXCEPTION
  WHEN OTHERS THEN
    ---
    ---
    ---
    SP_RESPONSE      := 'Error al buscar la tarea con el CALL_ID = ' || SP_CALL_ID||' '||SQLERRM;
    SP_RESPONSE_CODE := -11;
    ---
    ---
    ---
    INSERT
    INTO RM_ASSIGMENTCOMPLETE_ERROR
      (
        DETAIL_ERROR,
        REQUEST
      )
      VALUES
      (
        SP_RESPONSE,
        SP_REQUEST
      );
    ---
    ---
    ---
    RETURN;
    ---
    ---
    ---
  END;
  BEGIN
    ---
    --- Consulta del id del ingeniero y del proveedor
    ---
    SELECT ID,
      rme.PROVIDER_ID
    INTO ID_ENGINEER,
      RM_PROVIDER_ID
    FROM RM_ENGINEER rme
    WHERE rme.TECHNICAL_CODE = SP_ENGINEER
    AND rme.STATUS           = 'ACTIVE';
    ---
    ---
    ---
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
    BEGIN
      ---
      ---
      ---
      SP_RESPONSE      := 'No se encontro un registro activo en la tabla RM_ENGINEER para el EngineerID = ' || SP_ENGINEER;
      SP_RESPONSE_CODE := -12;
      ---
      ---
      ---
      INSERT
      INTO RM_ASSIGMENTCOMPLETE_ERROR
        (
          DETAIL_ERROR,
          REQUEST
        )
        VALUES
        (
          SP_RESPONSE,
          SP_REQUEST
        );
      ---
      ---
      ---
      RETURN;
      ---
      ---
      ---
    END;
  WHEN TOO_MANY_ROWS THEN
    BEGIN
      ---
      ---
      ---
      SP_RESPONSE      := 'Se encontraron varios registros activos en la tabla RM_ENGINEER para el EngineerID = ' || SP_ENGINEER;
      SP_RESPONSE_CODE := -13;
      ---
      ---
      ---
      INSERT
      INTO RM_ASSIGMENTCOMPLETE_ERROR
        (
          DETAIL_ERROR,
          REQUEST
        )
        VALUES
        (
          'Se encontraron varios registros activos en la tabla RM_ENGINEER para el EngineerID = '
          || SP_ENGINEER,
          SP_REQUEST
        );
      ---
      ---
      ---
      RETURN;
      ---
      ---
      ---
    END;
  WHEN OTHERS THEN
    BEGIN
      ---
      ---
      ---
      SP_RESPONSE      := 'Ocurrió un error al buscar un registro activo en la tabla RM_ENGINEER para el EngineerID = ' || SP_ENGINEER;
      SP_RESPONSE_CODE := -14;
      ---
      ---
      ---
      INSERT
      INTO RM_ASSIGMENTCOMPLETE_ERROR
        (
          DETAIL_ERROR,
          REQUEST
        )
        VALUES
        (
          'Ocurrió un error al buscar un registro activo en la tabla RM_ENGINEER para el EngineerID = '
          || SP_ENGINEER,
          SP_REQUEST
        );
      ---
      ---
      ---
      RETURN;
      ---
      ---
      ---
    END;
  END;
  ---
  --- Validar reintentos de ejecucion de assignmente complete
  ---
  IF TASK_STATUS = 'Finalizada' AND IS_TASK_COMPLETED = 1 THEN
    ---
    ---
    ---
    SP_RESPONSE      := 'OK, pero con advertencia: La OT ' || SP_CALL_ID||' ya fue finalizada desde el AssignmentCompleted';
    SP_RESPONSE_CODE := 0;
    INSERT
    INTO RM_ASSIGMENTCOMPLETE_ERROR
      (
        DETAIL_ERROR,
        REQUEST
      )
      VALUES
      (
        SP_RESPONSE,
        SP_REQUEST
      );
    ---
    ---
    ---
    GOTO GET_STOCK_TO_UPDATE_ON_CLICK;
    ---
    ---
    ---
  END IF;
  ---
  --- Consulta del ID del supervisor
  ---
  BEGIN
    SELECT supervisor_id
    INTO RM_SUPERVISOR_OWNER
    FROM rm_relation_sup_pro
    WHERE provider_id = RM_PROVIDER_ID
    AND status        = 'ACTIVE';
  EXCEPTION
  WHEN OTHERS THEN
    SELECT id
    INTO RM_SUPERVISOR_OWNER
    FROM rm_provider
    WHERE supervisor = '1'
    AND status       = 'ACTIVE'
    AND rownum      <= 1;
  END;
  ---
  --- Inicio de consumo de labores
  ---
  SP_CONSUME_LABORS( LABORS_USED => SP_LABORES_USED, RM_PROVIDER_ID => RM_PROVIDER_ID, ID_ENGINEER => ID_ENGINEER, SP_CALL_ID => SP_CALL_ID, ID_TASK => ID_TASK, SP_REQUEST => SP_REQUEST, SP_RESPONSE => SP_RESPONSE, SP_RESPONSE_CODE => SP_RESPONSE_CODE );
  ---
  --- Validacion del consumo de labores
  ---
  IF SP_RESPONSE_CODE != 0 THEN
    RETURN;
  END IF;
  ---
  --- Fin Consumo de labores
  ---
  ---
  --- Inicio Consumo de equipos
  ---
  SP_CONSUME_EQUIPMENT( EQUIPMENT_USE => SP_EQUIPUSED, RM_SUPERVISOR_OWNER => RM_SUPERVISOR_OWNER, RM_PROVIDER_ID => RM_PROVIDER_ID, ID_ENGINEER => ID_ENGINEER, SP_CALL_ID => SP_CALL_ID, ID_TASK => ID_TASK, SP_REQUEST => SP_REQUEST, SP_RESPONSE => SP_RESPONSE, SP_RESPONSE_CODE => SP_RESPONSE_CODE );
  ---
  --- Validacion del consumo de equipos
  ---
  IF SP_RESPONSE_CODE != 0 THEN
    RETURN;
  END IF;
  ---
  --- Fin Consumo de equipos
  ---
  ---
  --- Inicio materiales recuperados
  ---
  SP_COLLECT_EQUIPMENT( COLLECTED_LIST => SP_COLLECTED, RM_SUPERVISOR_OWNER => RM_SUPERVISOR_OWNER, RM_PROVIDER_ID => RM_PROVIDER_ID, ID_ENGINEER => ID_ENGINEER, SP_CALL_ID => SP_CALL_ID, ID_TASK => ID_TASK, SP_REQUEST => SP_REQUEST, SP_RESPONSE => SP_RESPONSE, SP_RESPONSE_CODE => SP_RESPONSE_CODE );
  ---
  --- Validacion materiales recuperados
  ---
  IF SP_RESPONSE_CODE != 0 THEN
    RETURN;
  END IF;
  ---
  --- Fin materiales recuperados
  ---
  ---
  --- Inicio materiales recuperados
  ---
  SP_CONSUME_MATERIALS( CONSUME_MATERIALS => SP_USED, RM_PROVIDER_ID => RM_PROVIDER_ID, RM_SUPERVISOR_OWNER => RM_SUPERVISOR_OWNER, ID_ENGINEER => ID_ENGINEER, SP_CALL_ID => SP_CALL_ID, ID_TASK => ID_TASK, SP_REQUEST => SP_REQUEST, SP_RESPONSE => SP_RESPONSE, SP_RESPONSE_CODE => SP_RESPONSE_CODE );
  ---
  --- Validacion materiales recuperados
  ---
  IF SP_RESPONSE_CODE != 0 THEN
    RETURN;
  END IF;
  ---
  --- Update IS_ASSIGNMENT_COMPLETED in Task
  ---
  UPDATE RM_TASK
  SET IS_ASSIGNMENT_COMPLETED = 1,
    VERSION                   = VERSION + 1
  WHERE ID                    = ID_TASK;
  ---
  --- Consulta del stock del tecnico para actualizar en click
  ---
  <<GET_STOCK_TO_UPDATE_ON_CLICK>>
  IF SP_EQUIPUSED.COUNT > 0 AND SP_USED.COUNT > 0 AND SP_COLLECTED.COUNT > 0 THEN
    ---
    --- Generar el estado del inventario del tecnico para actualizar en click
    ---
    INDEX_CONSUME     := 1;
    SP_CONSUME_RESULT := id_type();
    ---
    --- Los equipos consumidos se actualizan a cero
    ---
    IF SP_EQUIPUSED.COUNT > 0 THEN
      FOR i IN SP_EQUIPUSED.FIRST..SP_EQUIPUSED.LAST
      LOOP
        BEGIN
          IF SP_EQUIPUSED ( i ) .EXTERNAL_REF_ID IS NOT NULL THEN
            SP_CONSUME_RESULT.EXTEND(1);
            SP_CONSUME_RESULT ( INDEX_CONSUME ) := ID ( SP_EQUIPUSED ( i ) .EXTERNAL_REF_ID, 0 ) ;
            INDEX_CONSUME                       := INDEX_CONSUME+1;
          END IF;
        END;
      END LOOP;
    END IF;
    ---
    --- Los materiales se consultan para conocer el stock restante
    ---
    IF SP_USED.COUNT > 0 THEN
      ---
      ---
      ---
      FOR i IN SP_USED.FIRST..SP_USED.LAST
      LOOP
        BEGIN
          IF SP_USED ( i ) .TYPE_NAME IS NOT NULL THEN
            ---
            ---
            ---
            SELECT RMWM.EXTERNAL_REF_ID,
              RMWM.AVAILABLE
            INTO STOCK_REF_ID,
              STOCK_AVAILABLE
            FROM RM_WAREHOUSE_MATERIAL rmwm
            WHERE rmwm.NAME           = SP_USED ( i ) .TYPE_NAME
            AND rmwm.STATUS           = 'ACTIVE'
            AND rmwm.OWNER_TYPE       = 'TECHNICIAN'
            AND rmwm.MATERIAL_STATUS  = 'ACCEPTED'
            AND rmwm.TECHNICIAN_OWNER = ID_ENGINEER
            AND ROWNUM               <= 1
            ORDER BY rmwm.ID;
            ---
            ---
            ---
            SP_CONSUME_RESULT.EXTEND(1);
            SP_CONSUME_RESULT ( INDEX_CONSUME ) := ID ( STOCK_REF_ID, STOCK_AVAILABLE ) ;
            INDEX_CONSUME                       := INDEX_CONSUME+1;
            ---
            ---
            ---
          ELSIF SP_USED ( i ) .ID IS NOT NULL THEN
            ---
            ---
            ---
            SELECT RMWM.EXTERNAL_REF_ID,
              RMWM.AVAILABLE
            INTO STOCK_REF_ID,
              STOCK_AVAILABLE
            FROM RM_WAREHOUSE_MATERIAL rmwm
            WHERE rmwm.CODE           = SP_USED ( i ) .ID
            AND rmwm.STATUS           = 'ACTIVE'
            AND rmwm.OWNER_TYPE       = 'TECHNICIAN'
            AND rmwm.MATERIAL_STATUS  = 'ACCEPTED'
            AND rmwm.TECHNICIAN_OWNER = ID_ENGINEER
            AND ROWNUM               <= 1
            ORDER BY rmwm.ID;
            ---
            ---
            ---
            SP_CONSUME_RESULT.EXTEND(1);
            SP_CONSUME_RESULT ( INDEX_CONSUME ) := ID ( STOCK_REF_ID, STOCK_AVAILABLE ) ;
            INDEX_CONSUME                       := INDEX_CONSUME+1;
            ---
            ---
            ---
          END IF;
        END;
      END LOOP;
    END IF;
    ---
    --- Los equipos recolectados se ponen con valor 1, ya que regresan al inventario del técnico
    ---
    IF SP_COLLECTED.COUNT > 0 THEN
      ---
      ---
      --
      FOR i IN SP_COLLECTED.FIRST..SP_COLLECTED.LAST
      LOOP
        BEGIN
          IF SP_COLLECTED ( i ) .EXTERNAL_REF_ID IS NOT NULL THEN
            BEGIN
              SP_CONSUME_RESULT.EXTEND(1);
              SP_CONSUME_RESULT ( INDEX_CONSUME ) := ID ( SP_COLLECTED ( i ) .EXTERNAL_REF_ID, 1 ) ;
              INDEX_CONSUME                       := INDEX_CONSUME+1;
            END;
          END IF;
        END;
      END LOOP;
    END IF;
    ---
    ---
    ---
  END IF;
  ---
  ---
  ---
EXCEPTION
WHEN OTHERS THEN
  ---
  ---
  ---
  ROLLBACK;
  ---
  ---
  ---
  SP_RESPONSE      := 'Error en SP_OGM_ASSIGMENT_COMPLETE = '||SQLERRM;
  SP_RESPONSE_CODE := -15;
  ---
  ---
  ---
  INSERT
  INTO RM_ASSIGMENTCOMPLETE_ERROR
    (
      DETAIL_ERROR,
      REQUEST
    )
    VALUES
    (
      SP_RESPONSE,
      SP_REQUEST
    );
  ---
  ---
  ---
  RETURN;
  ---
  ---
  ---
END SP_OGM_ASSIGNMENT_COMPLETE_OUT;

/
--------------------------------------------------------
--  DDL for Procedure SP_OGM_ASSIGNMENT_CREATE
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_OGM_ASSIGNMENT_CREATE" (
    TASK_CALLID     IN VARCHAR2 ,
    TASK_NUMBER     IN VARCHAR2 ,
    NEW_STATUS_NAME IN VARCHAR2 ,
    REQUEST         IN VARCHAR2 ,
    NEW_START       IN VARCHAR2 ,
    NEW_FINISH      IN VARCHAR2 ,
    RESPONSE OUT VARCHAR2 ,
    RESPONSE_CODE OUT NUMBER )
AS
  ID_NEW_STATUS        NUMBER;
  CURRENT_TASK_VERSION NUMBER;
  ID_TASK              NUMBER;
  ID_ASSIGNMENT        NUMBER;
BEGIN

  BEGIN
  
    SELECT id
    INTO id_task
    FROM rm_task
    WHERE call_id   = TASK_CALLID
    AND number_task = TASK_NUMBER;
    
  EXCEPTION
  WHEN OTHERS THEN
  
    RESPONSE      := 'No se ha encontrado un ID valido para la tarea CallID: '||TASK_CALLID|| ' Number: '||TASK_NUMBER;
    RESPONSE_CODE := -1;
    
    INSERT
    INTO rm_ogm_error
      (
        OUT_GOING_MESSAGE,
        ERROR,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      )
      VALUES
      (
        'AssignmentCreate',
        RESPONSE,
        id_task,
        id_assignment,
        REQUEST
      );
      
  END;
  BEGIN
  
    SELECT id
    INTO id_assignment
    FROM rm_assignment
    WHERE task_id = id_task
    AND STATUS    = 'ACTIVE';
    
  EXCEPTION
  WHEN OTHERS THEN
    RESPONSE      := 'No se ha encontrado un Assignment activo para la Task: '||id_task;
    RESPONSE_CODE := -1;
    
    INSERT
    INTO rm_ogm_error
      (
        OUT_GOING_MESSAGE,
        ERROR,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      )
      VALUES
      (
        'AssignmentCreate',
        RESPONSE,
        id_task,
        id_assignment,
        REQUEST
      );
      
  END;
  BEGIN
  
    SELECT ID INTO ID_NEW_STATUS FROM rm_task_status WHERE NAME = NEW_STATUS_NAME;
    
  EXCEPTION
  WHEN OTHERS THEN
  
    RESPONSE      := concat('No se ha encontrado un ID valido para el nuevo estado solicitado ', NEW_STATUS_NAME);
    RESPONSE_CODE := -1;
    
    INSERT
    INTO rm_ogm_error
      (
        OUT_GOING_MESSAGE,
        ERROR,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      )
      VALUES
      (
        'AssignmentCreate',
        RESPONSE,
        id_task,
        id_assignment,
        REQUEST
      );
      
  END;
  IF RESPONSE_CODE = -1 THEN
  
    GOTO paso5;
    
  END IF;
  
  SELECT VERSION
  INTO CURRENT_TASK_VERSION
  FROM rm_task
  WHERE call_id         = TASK_CALLID
  AND number_task       = TASK_NUMBER;
  
  CURRENT_TASK_VERSION := CURRENT_TASK_VERSION+1;
  
  BEGIN
    UPDATE rm_task
    SET task_status  = ID_NEW_STATUS,
      version        = CURRENT_TASK_VERSION,
      display_status = NEW_STATUS_NAME
    WHERE call_id    = TASK_CALLID
    AND number_task  = TASK_NUMBER;
    
    RESPONSE        :='OK';
    RESPONSE_CODE   := 0;
    
  EXCEPTION
  WHEN OTHERS THEN
  
    RESPONSE      := concat('Fallo actualizacion de status para la tarea CallID:', TASK_CALLID);
    RESPONSE      := concat(RESPONSE, ' Number: ');
    RESPONSE      := concat(RESPONSE, TASK_NUMBER);
    RESPONSE_CODE := -1;
    
    INSERT
    INTO rm_ogm_error
      (
        OUT_GOING_MESSAGE,
        ERROR,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      )
      VALUES
      (
        'AssignmentCreate',
        RESPONSE,
        id_task,
        id_assignment,
        REQUEST
      );
      
  END;
  <<paso5>>
  NULL;
END SP_OGM_ASSIGNMENT_CREATE;

/
--------------------------------------------------------
--  DDL for Procedure SP_OGM_INSERT_ERROR
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_OGM_INSERT_ERROR" 
(
  SP_OGM IN VARCHAR2  
, SP_ERROR IN VARCHAR2  
, SP_CALL_ID IN VARCHAR2  
, SP_NUMBER_TASK IN VARCHAR2  
, SP_REQUEST IN VARCHAR2
 
) AS 
BEGIN 
    
    insert into rm_ogm_error (OUT_GOING_MESSAGE,ERROR,ID_TASK,ID_ASSIGNMENT,REQUEST) values (SP_OGM,SP_ERROR,NULL,NULL,SP_REQUEST);
  NULL;
END SP_OGM_INSERT_ERROR;

/
--------------------------------------------------------
--  DDL for Procedure SP_OGM_TASK_STATUS_UPDATE
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_OGM_TASK_STATUS_UPDATE" (
    TASK_CALLID     IN VARCHAR2 ,
    TASK_NUMBER     IN VARCHAR2 ,
    NEW_STATUS_NAME IN VARCHAR2 ,
    REQUEST         IN VARCHAR2 ,
    RESPONSE OUT VARCHAR2 ,
    RESPONSE_CODE OUT NUMBER )
  -------------------------------------------------------------------------------------
  -- Name: SP_OGM_TASK_STATUS_UPDATE
  -- Description: This SP is called in the TaskStatusUpdate OMA service, the SP allow
  --              updates the state of the task
  -- Version: 20170530
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- jperez           20170530       [ISSUE] Refactor for optimization
  -------------------------------------------------------------------------------------
AS
  ID_NEW_STATUS        NUMBER;
  CURRENT_TASK_VERSION NUMBER;
  ID_TASK              NUMBER;
  ID_ASSIGNMENT        NUMBER;
BEGIN
  BEGIN
    ---
    ---
    ---
    SELECT ID, VERSION
    INTO ID_TASK, CURRENT_TASK_VERSION
    FROM RM_TASK
    WHERE CALL_ID   = TASK_CALLID
    AND NUMBER_TASK = TASK_NUMBER;
    ---
    ---
    ---
  EXCEPTION
  WHEN OTHERS THEN
    ---
    ---
    ---
    RESPONSE      := 'No se ha encontrado un ID valido para la tarea CallID: '||TASK_CALLID|| ' Number: '||TASK_NUMBER;
    RESPONSE_CODE := -1;
    ---
    ---
    ---
    INSERT
    INTO RM_OGM_ERROR
      (
        OUT_GOING_MESSAGE,
        ERROR,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      )
      VALUES
      (
        'TaskStatusUpdate',
        RESPONSE,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      );
    ---
    ---
    ---
  END;
  BEGIN
    ---
    ---
    ---
    SELECT ID
    INTO ID_ASSIGNMENT
    FROM RM_ASSIGNMENT
    WHERE TASK_ID = ID_TASK
    AND STATUS    = 'ACTIVE';
    ---
    ---
    ---
  EXCEPTION
  WHEN OTHERS THEN
    ---
    ---
    ---
    RESPONSE      := 'No se ha encontrado un Assignment activo para la Task: '||ID_TASK;
    RESPONSE_CODE := -1;
    ---
    ---
    ---
    INSERT
    INTO RM_OGM_ERROR
      (
        OUT_GOING_MESSAGE,
        ERROR,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      )
      VALUES
      (
        'TaskStatusUpdate',
        RESPONSE,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      );
    ---
    ---
    ---
  END;
  BEGIN
    ---
    ---
    ---
    SELECT ID
    INTO ID_NEW_STATUS
    FROM RM_TASK_STATUS
    WHERE NAME = NEW_STATUS_NAME;
    ---
    ---
    ---
  EXCEPTION
  WHEN OTHERS THEN
    ---
    ---
    ---
    RESPONSE      := CONCAT('No se ha encontrado un ID valido para el nuevo estado solicitado ', NEW_STATUS_NAME);
    RESPONSE_CODE := -1;
    ---
    ---
    ---
    INSERT
    INTO RM_OGM_ERROR
      (
        OUT_GOING_MESSAGE,
        ERROR,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      )
      VALUES
      (
        'TaskStatusUpdate',
        RESPONSE,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      );
    ---
    ---
    ---
  END;
  ---
  ---
  ---
  IF RESPONSE_CODE = -1 THEN
    GOTO PASO5;
  END IF;
  ---
  ---
  ---
  CURRENT_TASK_VERSION := CURRENT_TASK_VERSION+1;
  ---
  ---
  ---
  BEGIN
    ---
    ---
    ---
    UPDATE RM_TASK
    SET TASK_STATUS  = ID_NEW_STATUS,
      VERSION        = CURRENT_TASK_VERSION,
      DISPLAY_STATUS = NEW_STATUS_NAME
    WHERE CALL_ID    = TASK_CALLID
    AND NUMBER_TASK  = TASK_NUMBER;
    ---
    ---
    ---
    RESPONSE      :='OK';
    RESPONSE_CODE := 0;
    ---
    ---
    ---
  EXCEPTION
  WHEN OTHERS THEN
    ---
    ---
    ---
    RESPONSE      := CONCAT('Fallo actualizacion de status para la tarea CallID:', TASK_CALLID);
    RESPONSE      := CONCAT(RESPONSE, ' Number: ');
    RESPONSE      := CONCAT(RESPONSE, TASK_NUMBER);
    RESPONSE_CODE := -1;
    ---
    ---
    ---
    INSERT
    INTO RM_OGM_ERROR
      (
        OUT_GOING_MESSAGE,
        ERROR,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      )
      VALUES
      (
        'TaskStatusUpdate',
        RESPONSE,
        ID_TASK,
        ID_ASSIGNMENT,
        REQUEST
      );
    ---
    ---
    ---
  END;
  ---
  ---
  ---
  <<PASO5>>
  NULL;
  ---
  ---
  ---
END SP_OGM_TASK_STATUS_UPDATE;

/
--------------------------------------------------------
--  DDL for Procedure SP_OGM_VANSTOCKUPDATE
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_OGM_VANSTOCKUPDATE" 
(
SP_DESCRIPTION IN VARCHAR2,
SP_ENGINEER IN VARCHAR2,
SP_EXTERNALREFID IN VARCHAR2,
SP_ID IN VARCHAR2,
SP_USED IN NUMBER,
SP_PARTTYPE IN VARCHAR2,
SP_REQUEST IN VARCHAR2,
SP_SERIAL IN VARCHAR2,
SP_STATUS IN VARCHAR2,
SP_STATUS_NAME IN VARCHAR2,
SP_UNIT IN VARCHAR2,
SP_RESPONSE OUT VARCHAR2,
SP_RESPONSE_CODE OUT NUMBER
)

AS

ID_MATERIAL NUMBER;
ID_ENGINEER NUMBER;
ID_MATERIAL_ENGINEER NUMBER;
MSG_ERROR VARCHAR2(255);
ERROR_CODE NUMBER;
RM_CODE VARCHAR(255);
RM_DESCRIPTION VARCHAR(255);
RM_TYPE VARCHAR(255);
RM_MEASURE VARCHAR(255);
RM_MATERIAL_TYPE_CATEGORY VARCHAR(255);

BEGIN

ID_MATERIAL := -1;
ID_ENGINEER := -1;
ID_MATERIAL_ENGINEER := -1;
ERROR_CODE := 0;

BEGIN
select ID into ID_ENGINEER from RM_ENGINEER rme where rme.TECHNICAL_CODE = SP_ENGINEER AND rme.STATUS = 'ACTIVE';
  EXCEPTION   
  when NO_DATA_FOUND then
	BEGIN
    ERROR_CODE := -1;
		INSERT INTO RM_VANSTOCKUPDATE_ERROR (DETAIL_ERROR, EXTERNALREFID, SERIAL, NAME, REQUEST)
		values ('No se encontro un registro activo en la tabla RM_ENGINEER para el EngineerID = ' || SP_ENGINEER, SP_EXTERNALREFID, SP_SERIAL, SP_DESCRIPTION, SP_REQUEST);
		GOTO FINAL;
	END;
	when TOO_MANY_ROWS then
	BEGIN
    ERROR_CODE := -1;
		INSERT INTO RM_VANSTOCKUPDATE_ERROR (DETAIL_ERROR, EXTERNALREFID, SERIAL, NAME, REQUEST)
		values ('Se encontraron varios registros activos en la tabla RM_ENGINEER para el EngineerID = ' || SP_ENGINEER, SP_EXTERNALREFID, SP_SERIAL, SP_DESCRIPTION, SP_REQUEST);
		GOTO FINAL;
	END;
	when OTHERS then
	BEGIN
    ERROR_CODE := -1;
		INSERT INTO RM_VANSTOCKUPDATE_ERROR (DETAIL_ERROR, EXTERNALREFID, SERIAL, NAME, REQUEST)
		values ('Ocurrió un error al buscar un registro activo en la tabla RM_ENGINEER para el EngineerID = ' || SP_ENGINEER, SP_EXTERNALREFID, SP_SERIAL, SP_DESCRIPTION, SP_REQUEST);
		GOTO FINAL;
	END;
END;

BEGIN
select ID into ID_MATERIAL from RM_WAREHOUSE_MATERIAL rmwm where rmwm.SERIAL = SP_SERIAL AND rmwm.EXTERNAL_REF_ID = SP_EXTERNALREFID AND rmwm.STATUS = 'ACTIVE';
EXCEPTION
	when NO_DATA_FOUND then
	BEGIN
    ERROR_CODE := -5;
		INSERT INTO RM_VANSTOCKUPDATE_ERROR (DETAIL_ERROR, EXTERNALREFID, SERIAL, NAME, REQUEST)
		values ('No se encontro un registro activo en la tabla RM_WAREHOUSE_MATERIAL, se procede a insertar el material', SP_EXTERNALREFID, SP_SERIAL, SP_DESCRIPTION, SP_REQUEST);
		GOTO NO_EXISTE;
	END;
	when TOO_MANY_ROWS then
	BEGIN
    ERROR_CODE := -2;
		INSERT INTO RM_VANSTOCKUPDATE_ERROR (DETAIL_ERROR, EXTERNALREFID, SERIAL, NAME, REQUEST)
		values ('Se encontraron varios registros activos en la tabla RM_WAREHOUSE_MATERIAL', SP_EXTERNALREFID, SP_SERIAL, SP_DESCRIPTION, SP_REQUEST);
		GOTO FINAL;
	END;
	when OTHERS then
	BEGIN
    ERROR_CODE := -2;
		INSERT INTO RM_VANSTOCKUPDATE_ERROR (DETAIL_ERROR, EXTERNALREFID, SERIAL, NAME, REQUEST)
		values ('Ocurrió un error al buscar un registro activo en la tabla RM_WAREHOUSE_MATERIAL', SP_EXTERNALREFID, SP_SERIAL, SP_DESCRIPTION, SP_REQUEST);
		GOTO FINAL;
	END;
END;


BEGIN
select ID INTO ID_MATERIAL_ENGINEER from RM_WAREHOUSE_MATERIAL rmwm where rmwm.ID = ID_MATERIAL AND rmwm.OWNER_TYPE = 'TECHNICIAN' AND rmwm.TECHNICIAN_OWNER = ID_ENGINEER AND rmwm.STATUS = 'ACTIVE';
  EXCEPTION   
  when NO_DATA_FOUND then
	BEGIN
		INSERT INTO RM_VANSTOCKUPDATE_ERROR (DETAIL_ERROR, EXTERNALREFID, SERIAL, NAME, REQUEST)
		values ('El material existe pero no se encuentra en el inventario del técnico', SP_EXTERNALREFID, SP_SERIAL, SP_DESCRIPTION, SP_REQUEST);
		GOTO FINAL;
	END;
END;

BEGIN
	UPDATE RM_WAREHOUSE_MATERIAL SET MATERIAL_STATUS = SP_STATUS WHERE ID = ID_MATERIAL;
	SP_RESPONSE := 'OK';
	SP_RESPONSE_CODE := 0;
  GOTO FINAL;
	EXCEPTION
	WHEN OTHERS THEN
	SP_RESPONSE := 'Error al actualizar el material SERIAL = ' || SP_SERIAL || 'y EXTERNALREFID = ' || SP_EXTERNALREFID;
	SP_RESPONSE_CODE := -4;
	MSG_ERROR := SQLERRM;
	INSERT INTO RM_VANSTOCKUPDATE_ERROR (DETAIL_ERROR, EXTERNALREFID, SERIAL, NAME, REQUEST)
	values ('Ocurrió un error al tratar de actualizar el material. Error reportado por la BD: ' || MSG_ERROR, SP_EXTERNALREFID, SP_SERIAL, SP_DESCRIPTION, SP_REQUEST);
	GOTO FINAL;
END;

<<NO_EXISTE>>
BEGIN
  SELECT CODE, DESCRIPTION, TYPE, MEASURE, MATERIAL_TYPE_CATEGORY INTO RM_CODE, RM_DESCRIPTION, RM_TYPE, RM_MEASURE, RM_MATERIAL_TYPE_CATEGORY FROM RM_MATERIAL WHERE NAME = SP_STATUS_NAME AND ROWNUM = 1;
  
	INSERT INTO RM_WAREHOUSE_MATERIAL (ID,CODE,NAME,SERIAL,DESCRIPTION,TYPE,MEASURE,AVAILABLE,MATERIAL_STATUS,OWNER_TYPE,SUPERVISOR_OWNER,PROVIDER_OWNER,TECHNICIAN_OWNER,STATUS,VERSION,EXTERNAL_REF_ID, MATERIAL_TYPE_CATEGORY)
  
	VALUES (SEQ_WAREHOUSE_MATERIAL.nextval, RM_CODE, SP_STATUS_NAME, SP_SERIAL, RM_DESCRIPTION, RM_TYPE, RM_MEASURE, 1, SP_STATUS, 'TECHNICIAN', NULL, NULL, ID_ENGINEER, 'ACTIVE', 1, SP_EXTERNALREFID, RM_MATERIAL_TYPE_CATEGORY);
	SP_RESPONSE := 'OK';
	SP_RESPONSE_CODE := 0;
	EXCEPTION
	WHEN OTHERS THEN
	SP_RESPONSE := 'Error al insertar el material SERIAL = ' || SP_SERIAL || 'y EXTERNALREFID = ' || SP_EXTERNALREFID;
	SP_RESPONSE_CODE := -5;
	MSG_ERROR := SQLERRM;
	INSERT INTO RM_VANSTOCKUPDATE_ERROR (DETAIL_ERROR, EXTERNALREFID, SERIAL, NAME, REQUEST)
	values ('Ocurrió un error al tratar de insertar el material. Error reportado por la BD: ' || MSG_ERROR, SP_EXTERNALREFID, SP_SERIAL, SP_DESCRIPTION, SP_REQUEST);
END;

<<FINAL>>
IF ERROR_CODE <> 0 THEN
	IF ERROR_CODE = -1 THEN
		SP_RESPONSE := 'Error al buscar el técnico ENGINEER_ID = ' || SP_ENGINEER;
		SP_RESPONSE_CODE := -1;
	END IF;

	IF ERROR_CODE = -2 THEN
		SP_RESPONSE := 'Error al buscar el material SERIAL = ' || SP_SERIAL || ' y EXTERNALREFID = ' || SP_EXTERNALREFID;
		SP_RESPONSE_CODE := -2;
	END IF;

	IF ERROR_CODE = -3 THEN
		SP_RESPONSE := 'Error al buscar el material SERIAL = ' || SP_SERIAL || ' en el inventario del técnico ENGINEER_ID = ' || SP_ENGINEER;
		SP_RESPONSE_CODE := -3;
	END IF;
  
  IF ERROR_CODE = -5 THEN
		SP_RESPONSE := 'Error al buscar el material SERIAL = ' || SP_SERIAL || ' en el inventario del técnico ENGINEER_ID = ' || SP_ENGINEER || ', se procede a insertar el material'; 
		SP_RESPONSE_CODE := -3;
	END IF;
END IF;


END SP_OGM_VANSTOCKUPDATE;

/
--------------------------------------------------------
--  DDL for Procedure SP_TRANSLATE_ERROR
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "SP_TRANSLATE_ERROR" 
(
  SP_ERROR_CODE IN VARCHAR2  
, ERROR_TEXT OUT VARCHAR2  
) AS 

INDEX_AUX NUMBER;
ERROR_CODE_AUX VARCHAR2(255);
BEGIN
  INDEX_AUX := INSTR(SP_ERROR_CODE, ':') + 1;
  ERROR_CODE_AUX := SUBSTR(SP_ERROR_CODE, INDEX_AUX);
  
  SELECT TRANSLATED_TEXT INTO ERROR_TEXT FROM rm_error_translation where error_code = ERROR_CODE_AUX;
  EXCEPTION
  when NO_DATA_FOUND then
    BEGIN
      ERROR_TEXT := 'Error sin traduccion';
    END;
END SP_TRANSLATE_ERROR;

/
--------------------------------------------------------
--  DDL for Procedure WH_IDS_BY_CODES
--------------------------------------------------------


  CREATE OR REPLACE PROCEDURE "WH_IDS_BY_CODES" (
    -- IN parameter constains the code (name of material) and technician_owner (technical_code of rm_engineer)
    codes IN codes_type,
    -- OUT parameter contains the total availaible and external ref id of warehouse_material
    ids OUT id_type )
  -------------------------------------------------------------------------------------
  -- Name: wh_ids_by_codes
  -- Description: The SP allows to search the external ref id and total a availaible
  --              the warehouse materials by the name and that they are in the list of
  --              codes in state accepted and active for the technician
  -- Version: 20170308
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- jperez           20170308       [ISSUE] Add catch and throw user-defined exception
  -- jperez           20170310       [ISSUE] Add support for Equipment consumed
  -- jperez           20170516       [ISSUE] Change in query for equipment consumed
  -------------------------------------------------------------------------------------
IS
  id_technician NUMBER;
BEGIN
  ids := id_type();
  ids.EXTEND(codes.count);
  FOR i IN codes.FIRST..codes.LAST
  LOOP
    ids(i) := ID('', 0);
    --Query for rm_engineer
    BEGIN
      SELECT ID
      INTO id_technician
      FROM rm_engineer
      WHERE technical_code = codes(i).technician_owner
      AND status           = 'ACTIVE';
    EXCEPTION
    WHEN no_data_found THEN
      raise_application_error(-20101,'The technician with code '||codes(i).technician_owner||' not found or no is ACTIVE');
    WHEN OTHERS THEN
      raise_application_error(-20999,'Unknown error when search technician with code '||codes(i).technician_owner);
    END;
    --Search available for update on clic
    IF(codes(i).MATERIAL_STATUS = 'CONSUMED') THEN -- Equipment consumed
      --Always return available 0 for Equipment consumed
      SELECT 0
      INTO ids(i).AVAILABLE
      FROM DUAL;
    ELSE --Material available in technician stock
      BEGIN
        SELECT NVL(SUM(available),0) --Return available in technician stock, if consumed all return 0
        INTO ids(i).available
        FROM rm_warehouse_material
        WHERE NAME           = codes(i).code
        AND material_status  ='ACCEPTED'
        AND owner_type       ='TECHNICIAN'
        AND technician_owner = id_technician;
      EXCEPTION
      WHEN no_data_found THEN
        raise_application_error(-20102,'The available warehouse material with name '||codes(i).code||' and technician owner id '||id_technician||' not found or no is ACTIVE');
      WHEN OTHERS THEN
        raise_application_error(-20999,'Unknown error when search available warehouse material with name '||codes(i).code||' and technician owner id  '||id_technician);
      END;
    END IF;
    --Search external ref id for update on clic
    IF(codes(i).MATERIAL_STATUS = 'CONSUMED') THEN -- Equipment consumed
      BEGIN
        SELECT trim(external_ref_id)
        INTO ids(i).external_ref_id
        FROM
          (SELECT external_ref_id
          FROM rm_warehouse_material
          WHERE serial         = codes(i).serial
          AND material_status  = codes(i).MATERIAL_STATUS
          AND owner_type       ='TECHNICIAN'
          AND technician_owner = id_technician
          )
        WHERE ROWNUM <= 1;
      EXCEPTION
      WHEN no_data_found THEN
        raise_application_error(-20103,'The external ref id for warehouse material with name '||codes(i).code||' and serial ='||codes(i).serial||' and technician owner id '||id_technician||' not found or no is ACTIVE');
      WHEN OTHERS THEN
        raise_application_error(-20999,'Unknown error when search external ref id for warehouse material with name '||codes(i).code||' and technician owner id '||id_technician);
      END;
    ELSE --Material external_ref_id in technician stock
      BEGIN
        SELECT trim(external_ref_id)
        INTO ids(i).external_ref_id
        FROM
          (SELECT external_ref_id
          FROM rm_warehouse_material
          WHERE NAME           = codes(i).code
          AND material_status IN ('ACCEPTED', 'CONSUMED')
          AND owner_type       ='TECHNICIAN'
          AND technician_owner = id_technician
          )
        WHERE ROWNUM <= 1;
      EXCEPTION
      WHEN no_data_found THEN
        raise_application_error(-20103,'The external ref id for warehouse material with name '||codes(i).code||' and technician owner id '||id_technician||' not found or no is ACTIVE');
      WHEN OTHERS THEN
        raise_application_error(-20999,'Unknown error when search external ref id for warehouse material with name '||codes(i).code||' and technician owner id '||id_technician);
      END;
    END IF;
    IF ids(i).external_ref_id IS NULL THEN
      raise_application_error(-20104,'The external ref id for warehouse material with name '||codes(i).code||' and technician owner id '||id_technician||' is null');
    END IF;
  END LOOP;
END wh_ids_by_codes;

/
