-- --------------------------------------------
-- author: Juan Pablo Gomez
-- version 1.0
-- since 20/11/2014 08:40:20 2014
-- --------------------------------------------
DECLARE
	subscriber_id_1  NUMBER(12)  := 99569702;
	subscriber_id_2  NUMBER(12)  := 98338782;
	subscriber_id_3  NUMBER(12)  := 99360782;
	product_id_1 NUMBER(12) := 9001;
	product_id_2 NUMBER(12) := 9002;
	network_id_1 NUMBER(12)  :=123456789;
	network_compatibility_id_1 NUMBER(12) :=234567890;
	network_compatibility_id_2 NUMBER(12) :=234567891;
	incompatibility_id NUMBER(12) :=99999999;
	subscriber_acl_id_1 NUMBER(12) :=23213;
	subscriber_acl_id_2 NUMBER(12) :=23214;
	subscriber_acl_id_3 NUMBER(12) :=23215;
	subscriber_product_id NUMBER(12) := 444444444;
	
BEGIN	
-- Configuration of the table PRODUCT
	INSERT INTO PRODUCT (PRODUCT_ID, SHORT_CODE, NAME, DESCRIPTION, LIST_TYPE, ACTIVE)
		VALUES(product_id_1, '9001', 'PRODUCT BROKER TEST 1', 'TEST BROKER 1', 'W', '1');
	INSERT INTO PRODUCT (PRODUCT_ID, SHORT_CODE, NAME, DESCRIPTION, LIST_TYPE, ACTIVE)
		VALUES(product_id_2, '9002', 'PRODUCT TEST 2', 'TEST BROKER 2', 'W', '1');
	COMMIT;
	
	INSERT INTO NETWORK (NETWORK_ID, NETWORK_NAME, DESCRIPTION) VALUES (network_id_1, 'MOVIL TEST 1', 'MOVIL TEST 1');
	COMMIT;
	
	INSERT INTO NETWORK_COMPATIBILITY (NETWORK_COMPATIBILTY_ID,NETWORK_ID,PRODUCT_ID) VALUES (network_compatibility_id_1,network_id_1,product_id_1);
	INSERT INTO NETWORK_COMPATIBILITY (NETWORK_COMPATIBILTY_ID,NETWORK_ID,PRODUCT_ID) VALUES (network_compatibility_id_2,network_id_1,product_id_2);
	COMMIT;
	
	INSERT INTO SUBSCRIBER (SUBSCRIBER_ID, NETWORK_ID) VALUES (subscriber_id_1,network_id_1);
	INSERT INTO SUBSCRIBER (SUBSCRIBER_ID, NETWORK_ID) VALUES (subscriber_id_2,network_id_1);
	INSERT INTO SUBSCRIBER (SUBSCRIBER_ID, NETWORK_ID) VALUES (subscriber_id_3,network_id_1);
	COMMIT;
	
	INSERT INTO SUBSCRIBER_ACL  (LIST_ID,PRODUCT_ID,SUBSCRIBER_ID)  VALUES (subscriber_acl_id_1,product_id_1,subscriber_id_1);
	INSERT INTO SUBSCRIBER_ACL  (LIST_ID,PRODUCT_ID,SUBSCRIBER_ID)  VALUES (subscriber_acl_id_2,product_id_2,subscriber_id_2);
	INSERT INTO SUBSCRIBER_ACL  (LIST_ID,PRODUCT_ID,SUBSCRIBER_ID)  VALUES (subscriber_acl_id_3,product_id_2,subscriber_id_3);
	COMMIT;
	
	INSERT INTO PRODUCT_INCOMPATIBILITY (INCOMPATIBILITY_ID, PRODUCT_ID, NO_SUPPORT_PRODUCT) VALUES (incompatibility_id, product_id_1, product_id_2);
	COMMIT;
	
	INSERT INTO SUBSCRIBER_PRODUCT (SUBSCRIBER_PRODUCT_ID,SUBSCRIBER_ID,PRODUCT_ID,ACQUIRED_DATE,VALIDITY_DATE) VALUES (subscriber_product_id,subscriber_id_1,product_id_2,TO_DATE('05/11/13','DD/MM/RR'),TO_DATE('19/11/14','DD/MM/RR'));
	COMMIT;
END;