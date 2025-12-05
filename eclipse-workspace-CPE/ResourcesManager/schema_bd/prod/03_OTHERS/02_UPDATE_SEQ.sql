DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_MODULE_SYSTEM';
  P_TABLE := 'RM_MODULE_SYSTEM';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_ACTION_MENU';
  P_TABLE := 'RM_ACTION_MENU';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_MENU';
  P_TABLE := 'RM_MENU';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_ROLE';
  P_TABLE := 'RM_ROLE';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_ROLE_MENU';
  P_TABLE := 'RM_ROLE_MENU';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_USER';
  P_TABLE := 'RM_USER';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_PASSWORD';
  P_TABLE := 'RM_PASSWORD';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_USER_ROLE';
  P_TABLE := 'RM_USER_ROLE';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_PERMISSION';
  P_TABLE := 'RM_PERMISSION';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_MAPPED_FILE_CLASS';
  P_TABLE := 'RM_MAPPED_FILE_CLASS';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_FILE_CONFIGURATION';
  P_TABLE := 'RM_FILE_CONFIGURATION';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_ROW_CONFIGURATION';
  P_TABLE := 'RM_ROW_CONFIGURATION';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_FIELD_CONFIGURATION';
  P_TABLE := 'RM_FIELD_CONFIGURATION';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_SERVICE_PARAM_SYNC';
  P_TABLE := 'RM_SERVICE_PARAM_SYNC';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_COUNTRY';
  P_TABLE := 'RM_COUNTRY';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_JOB_CLASS';
  P_TABLE := 'RM_JOB_CLASS';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_JOB';
  P_TABLE := 'RM_JOB';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_JOB';
  P_TABLE := 'RM_JOB';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_CLOSING_REASON_TYPE';
  P_TABLE := 'RM_CLOSING_REASON_TYPE';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_MC_CONTRACT_TYPE';
  P_TABLE := 'RM_MC_CONTRACT_TYPE';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

DECLARE
  L_VALUE NUMBER;
  MAX_VALUE NUMBER;
  P_TABLE VARCHAR2(100);
  P_SEQ   VARCHAR2(100);
BEGIN
  P_SEQ := 'SEQ_SYSTEM_PARAMETER';
  P_TABLE := 'RM_SYSTEM_PARAMETER';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'select max(id) from '|| P_TABLE INTO MAX_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by ' || (MAX_VALUE - L_VALUE) || ' minvalue 0';
  EXECUTE immediate 'select ' || P_SEQ || '.nextval from dual' INTO L_VALUE;
  EXECUTE immediate 'alter sequence ' || P_SEQ || ' increment by 1 minvalue 0';
END;
/

