--------------------------------------------------------
-- Archivo creado  - lunes-abril-03-2017   
--------------------------------------------------------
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

  CREATE OR REPLACE TYPE "CODES_TYPE" 
  -------------------------------------------------------------------------------------
  -- Name: CODES TYPE
  -- Description: The CODES TYPE allows allows you to send the material stock 
  --              information to be updated on the click after the inventory is 
  --              updated in RM in a material consumption since
  -- see: CODES
  -- Version: 20170310
  --
  -- MODIFICATION HISTORY
  -- Person           Date           Comments
  -- ---------        ------         ------------------------------------------
  -- wlondono         20161101       Initial version
  --
  -------------------------------------------------------------------------------------
  
  AS TABLE OF CODES

/
--------------------------------------------------------
--  DDL for Type ID
--------------------------------------------------------

  CREATE OR REPLACE TYPE "ID" AS OBJECT 
								(
								 EXTERNAL_REF_ID VARCHAR2(255),
								 AVAILABLE NUMBER(19,0)
								)

/
--------------------------------------------------------
--  DDL for Type ID_TYPE
--------------------------------------------------------

  CREATE OR REPLACE TYPE "ID_TYPE" AS TABLE OF ID

/
--------------------------------------------------------
--  DDL for Type OBJECT_ASSI_COMPLETE_COLLECT
--------------------------------------------------------

  CREATE OR REPLACE TYPE "OBJECT_ASSI_COMPLETE_COLLECT" AS OBJECT 
								( 
								  description VARCHAR2(80),
								  external_ref_id VARCHAR2(80),
								  serial  VARCHAR2(80),
								  status VARCHAR2(80)
								)

/
--------------------------------------------------------
--  DDL for Type OBJECT_ASSI_COMPLETE_EQUIPUSED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "OBJECT_ASSI_COMPLETE_EQUIPUSED" AS OBJECT 
								( 
								  description VARCHAR2(80),
								  external_ref_id VARCHAR2(80),
								  id  VARCHAR2(80),
								  serial  VARCHAR2(80),
								  status VARCHAR2(80)
								)

/
--------------------------------------------------------
--  DDL for Type OBJECT_ASSI_COMPLETE_LABORUSED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "OBJECT_ASSI_COMPLETE_LABORUSED" AS OBJECT 
(
  KEY NUMBER(19),
  EXTERNALREFID VARCHAR(128),
  LABORNAME VARCHAR(40),
  QUANTITYUSED NUMBER(19)
);

/
--------------------------------------------------------
--  DDL for Type OBJECT_ASSI_COMPLETE_USED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "OBJECT_ASSI_COMPLETE_USED" AS OBJECT 
								( 
								  description VARCHAR2(80),
								  external_ref_id VARCHAR2(80),
								  code VARCHAR2(80),
								  material_Type_external_ref_id VARCHAR2(80),
								  material_Type_name VARCHAR2(80),
								  units VARCHAR2(80),
								  quantity_used  NUMBER
								)

/
--------------------------------------------------------
--  DDL for Type TYPE_ASSI_COMPLETE_COLLECT
--------------------------------------------------------

  CREATE OR REPLACE TYPE "TYPE_ASSI_COMPLETE_COLLECT" as table of OBJECT_ASSI_COMPLETE_COLLECT

/
--------------------------------------------------------
--  DDL for Type TYPE_ASSI_COMPLETE_EQUIPUSED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "TYPE_ASSI_COMPLETE_EQUIPUSED" as table of OBJECT_ASSI_COMPLETE_EQUIPUSED

/
--------------------------------------------------------
--  DDL for Type TYPE_ASSI_COMPLETE_LABORUSED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "TYPE_ASSI_COMPLETE_LABORUSED" 
								AS TABLE OF OBJECT_ASSI_COMPLETE_LABORUSED

/
--------------------------------------------------------
--  DDL for Type TYPE_ASSI_COMPLETE_USED
--------------------------------------------------------

  CREATE OR REPLACE TYPE "TYPE_ASSI_COMPLETE_USED" as table of OBJECT_ASSI_COMPLETE_USED

/
