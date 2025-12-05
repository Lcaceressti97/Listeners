--------------------------------------------------------
--  DDL for Type CODES
--------------------------------------------------------

  CREATE OR REPLACE TYPE "CODES" 
	AS
	  OBJECT
	  (
  -------------------------------------------------------------------------------------
  -- Name: CODES TYPE BODY
  -- Description: The CODES TYPE allows allows you to send the material stock 
  --              information to be updated on the click after the inventory is 
  --              updated in RM in a material consumption since
  -- Version: 20170310
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- jperez           20170310       [ISSUE] Add for support for Equipment consumed
  --
  -------------------------------------------------------------------------------------
	  
		CODE             VARCHAR(255), --Material/Equipment Code target to search 
		TECHNICIAN_OWNER VARCHAR(255), --Clic technical code for engineer
		MATERIAL_STATUS  VARCHAR(255), --'ACEPTED' for Materials, 'CONSUMED' for Equipment
		SERIAL           VARCHAR(255) )--Only for Equipments, null otherside

/
--------------------------------------------------------
--  DDL for Type CODES_TYPE
--------------------------------------------------------

  CREATE OR REPLACE TYPE "CODES_TYPE" AS TABLE OF CODES

/
--------------------------------------------------------
--  DDL for Type ID
--------------------------------------------------------

  CREATE OR REPLACE TYPE "ID" AS OBJECT 
( /* TODO enter attribute and method declarations here */ 
 EXTERNAL_REF_ID VARCHAR2(255),
 AVAILABLE NUMBER(19,0)
)

/
--------------------------------------------------------
--  DDL for Type ID_TYPE
--------------------------------------------------------

  CREATE OR REPLACE TYPE "ID_TYPE" 
AS TABLE OF ID /* datatype */;

/
--------------------------------------------------------
--  DDL for Type OBJECT_ASSI_COMPLETE_COLLECT
--------------------------------------------------------

  CREATE OR REPLACE TYPE "OBJECT_ASSI_COMPLETE_COLLECT" 
-------------------------------------------------------------------------------------
-- Name: OBJECT_ASSI_COMPLETE_COLLECT TYPE
-- Description: This type use for EQUIPMENT COLLECT in Assignment Complete request
-- Version: 20170531
--
-- MODIFICATION HISTORY
-- Person           Date           Comments
-- ---------        ------         ------------------------------------------
-- jperez           20170531       [ISSUE] Optimized
-------------------------------------------------------------------------------------
AS
  OBJECT
  (
    KEY                    NUMBER(19),
    DESCRIPTION            VARCHAR2(100 CHAR),
    EXTERNAL_REF_ID        VARCHAR2(128 CHAR),
    ID                     VARCHAR2(20 CHAR),
    TYPE_EXTERNAL_REF_ID   VARCHAR2(128 CHAR),
    TYPE_NAME              VARCHAR2(64 CHAR),
    SERIAL                 VARCHAR2(30 CHAR),
    STATUS_EXTERNAL_REF_ID VARCHAR2(128 CHAR),
    STATUS                 VARCHAR2(40 CHAR),
    COLLECT_STATUS         VARCHAR2(64 CHAR))

/
--------------------------------------------------------
--  DDL for Type OBJECT_ASSI_COMPLETE_EQUIPUSED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "OBJECT_ASSI_COMPLETE_EQUIPUSED" 
-------------------------------------------------------------------------------------
-- Name: OBJECT_ASSI_COMPLETE_EQUIPUSED TYPE
-- Description: This type use for EQUIPMENT CONSUMED in Assignment Complete request
-- Version: 20170531
--
-- MODIFICATION HISTORY
-- Person           Date           Comments
-- ---------        ------         ------------------------------------------
-- jperez           20170531       [ISSUE] Optimized
-------------------------------------------------------------------------------------
AS
  OBJECT
  (
    KEY             NUMBER,
    DESCRIPTION     VARCHAR2(100 CHAR),
    EXTERNAL_REF_ID VARCHAR2(128 CHAR),
    ID              VARCHAR2(20 CHAR),
    SERIAL          VARCHAR2(30 CHAR),
    STATUS          VARCHAR2(20 CHAR) )

/
--------------------------------------------------------
--  DDL for Type OBJECT_ASSI_COMPLETE_LABORUSED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "OBJECT_ASSI_COMPLETE_LABORUSED" 
-------------------------------------------------------------------------------------
-- Name: OBJECT_ASSI_COMPLETE_LABORUSED TYPE
-- Description: This type use for LABORS CONSUMED in Assignment Complete request
-- Version: 20170531
--
-- MODIFICATION HISTORY
-- Person           Date           Comments
-- ---------        ------         ------------------------------------------
-- jperez           20170531       [ISSUE] Optimized
-------------------------------------------------------------------------------------
AS
  OBJECT
  (
    KEY           NUMBER(19),
    EXTERNALREFID VARCHAR(128 CHAR),
    LABORNAME     VARCHAR(40 CHAR),
    QUANTITYUSED  NUMBER(19) )

/
--------------------------------------------------------
--  DDL for Type OBJECT_ASSI_COMPLETE_USED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "OBJECT_ASSI_COMPLETE_USED" 
-------------------------------------------------------------------------------------
-- Name: OBJECT_ASSI_COMPLETE_USED TYPE
-- Description: This type use for MATERIALS CONSUMED in Assignment Complete request
-- Version: 20170531
--
-- MODIFICATION HISTORY
-- Person           Date           Comments
-- ---------        ------         ------------------------------------------
-- jperez           20170531       [ISSUE] Optimized
-------------------------------------------------------------------------------------
AS
  OBJECT
  (
    KEY                  NUMBER(19),
    DESCRIPTION          VARCHAR2(100 CHAR),
    EXTERNAL_REF_ID      VARCHAR2(128 CHAR),
    ID                   VARCHAR2(20 CHAR),
    TYPE_EXTERNAL_REF_ID VARCHAR2(128 CHAR),
    TYPE_NAME            VARCHAR2(64 CHAR),
    METER_START          VARCHAR2(10 CHAR),
    METER_FINISH         VARCHAR2(10 CHAR),
    QUANTITY_USED        NUMBER(19),
    UNITS                VARCHAR2(10 CHAR) )

/
--------------------------------------------------------
--  DDL for Type TYPE_ASSI_COMPLETE_COLLECT
--------------------------------------------------------

  CREATE OR REPLACE TYPE "TYPE_ASSI_COMPLETE_COLLECT" 
AS
  TABLE OF OBJECT_ASSI_COMPLETE_COLLECT

/
--------------------------------------------------------
--  DDL for Type TYPE_ASSI_COMPLETE_EQUIPUSED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "TYPE_ASSI_COMPLETE_EQUIPUSED" 
AS
  TABLE OF OBJECT_ASSI_COMPLETE_EQUIPUSED

/
--------------------------------------------------------
--  DDL for Type TYPE_ASSI_COMPLETE_LABORUSED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "TYPE_ASSI_COMPLETE_LABORUSED" 
AS
  TABLE OF OBJECT_ASSI_COMPLETE_LABORUSED

/
--------------------------------------------------------
--  DDL for Type TYPE_ASSI_COMPLETE_USED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "TYPE_ASSI_COMPLETE_USED" 
AS
  TABLE OF OBJECT_ASSI_COMPLETE_USED

/
