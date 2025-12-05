-- --------------------------------------------
-- author: Harold Johan Castillo
-- version 1.0
-- since 19/11/2014 9:58:14 2014
-- --------------------------------------------
DECLARE

  varO2ComponentId NUMBER;
  varParamId NUMBER;

  CURSOR C_O2COMPONENT_1 IS
    SELECT o2_component_id
                FROM O2_COMPONENT 
                  WHERE o2_id
                    IN (
                        SELECT 
                          O2_Id
                        FROM O2
                        WHERE Product_Id = 9001
                          AND Order_Type = 'ACTIVATE'
                      );

  CURSOR C_O2COMPONENT_2 IS
    SELECT o2_component_id
                FROM O2_COMPONENT 
                  WHERE o2_id
                    IN (
                        SELECT 
                          O2_Id
                        FROM O2
                        WHERE Product_Id = 9002
                          AND Order_Type = 'PURCHASE'
                      );

  CURSOR C_EXECUTION_PARAM IS
    SELECT param_id
               FROM execution_param
                 WHERE execution_param.o2_component_id =  varO2ComponentId;

BEGIN

  OPEN C_O2COMPONENT_1;
    LOOP
      FETCH C_O2COMPONENT_1 INTO varO2ComponentId;
      EXIT WHEN C_O2COMPONENT_1%NOTFOUND;
      OPEN C_EXECUTION_PARAM;
        LOOP
          FETCH C_EXECUTION_PARAM INTO varParamId;
          EXIT WHEN C_EXECUTION_PARAM%NOTFOUND;
          DELETE FROM EXECUTION_PARAM WHERE PARAM_ID = varParamId;
          COMMIT;
        END LOOP;
      CLOSE C_EXECUTION_PARAM;
      DELETE FROM O2_COMPONENT WHERE O2_COMPONENT_ID = varO2ComponentId;
      COMMIT;
    END LOOP;
  CLOSE C_O2COMPONENT_1;
  
  OPEN C_O2COMPONENT_2;
    LOOP
      FETCH C_O2COMPONENT_2 INTO varO2ComponentId;
      EXIT WHEN C_O2COMPONENT_2%NOTFOUND;
      OPEN C_EXECUTION_PARAM;
        LOOP
          FETCH C_EXECUTION_PARAM INTO varParamId;
          EXIT WHEN C_EXECUTION_PARAM%NOTFOUND;
          DELETE FROM EXECUTION_PARAM WHERE PARAM_ID = varParamId;
          COMMIT;
        END LOOP;
      CLOSE C_EXECUTION_PARAM;
      DELETE FROM O2_COMPONENT WHERE O2_COMPONENT_ID = varO2ComponentId;
      COMMIT;
    END LOOP;
  CLOSE C_O2COMPONENT_2;
  
  -- Clean the O2 table.
	DELETE FROM O2 WHERE PRODUCT_ID = 9001 AND ORDER_TYPE = 'ACTIVATE';
	DELETE FROM O2 WHERE PRODUCT_ID = 9002 AND ORDER_TYPE = 'PURCHASE';
	COMMIT;

  -- Clean the PLATFORM_TASK table
	DELETE FROM  PLATFORM_TASK WHERE TASK = 'TASK_BT1';
	DELETE FROM  PLATFORM_TASK WHERE TASK = 'TASK_BT2';
	COMMIT;

	-- Clean the PLATFORM table
	DELETE FROM PLATFORM WHERE PLATFORM_NAME = 'PBT1';
	COMMIT;

END;
