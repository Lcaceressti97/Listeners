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
		
	  	DELETE FROM SUBSCRIBER_PRODUCT 				   WHERE SUBSCRIBER_PRODUCT_ID = subscriber_product_id;
	 	COMMIT;
	
		DELETE FROM PRODUCT_INCOMPATIBILITY			   WHERE INCOMPATIBILITY_ID  =   incompatibility_id;
		COMMIT;

	 	DELETE FROM SUBSCRIBER_ACL 					   WHERE LIST_ID 				 =   subscriber_acl_id_1;
	 	DELETE FROM SUBSCRIBER_ACL 					   WHERE LIST_ID 				 =   subscriber_acl_id_2;
	 	DELETE FROM SUBSCRIBER_ACL 					   WHERE LIST_ID 				 =   subscriber_acl_id_3;
	 	COMMIT;
	 	
		DELETE FROM SUBSCRIBER 						   WHERE SUBSCRIBER_ID 				 =   subscriber_id_1;
		DELETE FROM SUBSCRIBER 						   WHERE SUBSCRIBER_ID 				 =   subscriber_id_2;
		DELETE FROM SUBSCRIBER 						   WHERE SUBSCRIBER_ID 				 =   subscriber_id_3;
		COMMIT;
	  
		DELETE FROM NETWORK_COMPATIBILITY    		   WHERE NETWORK_COMPATIBILTY_ID    =   network_compatibility_id_1;
		DELETE FROM NETWORK_COMPATIBILITY    		   WHERE NETWORK_COMPATIBILTY_ID    =   network_compatibility_id_2;
		COMMIT;
	
	  	DELETE FROM NETWORK    						   WHERE NETWORK_ID    				 =   network_id_1;
		COMMIT;
	  
		DELETE FROM PRODUCT   						   WHERE PRODUCT_ID    				 =   product_id_1;
		DELETE FROM PRODUCT    						   WHERE PRODUCT_ID    				 =   product_id_2;
		COMMIT;
	
END;