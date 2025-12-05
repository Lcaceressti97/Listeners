package hn.com.tigo.triggerserverproxy;

public class Constants {
	
	public static final String urlColas = "t3://192.168.140.130:7004";
	
	public static final String connectionFactory = "CF-OCEP";
	
	public static final String queueName = "DQ_TT_Recargas";
	
	public  final static String socketUrl = "192.168.140.90";
	
	public  final static int socetPort = 8000;
	
	public static final String SMS = "C_FREE_SMS,C_FREE_SMS_2,C_FREE_SMS_3";	
	
	public static final String VOZ = "C_PROMO_MAS,C_PROMO_SEC,C_PROMO_SEC_2, C_PROMO_SEC_3, C_FREE_SEC";
	
	public static final int THREAD_SLEEP_TIMEOUT = 10000;
	
	public static final String ERRORREADQUEUE = "Error ocurred while attempting creation of queue session.";
	
	public static final String ERRORMSJFORMAT = "Discarding unrecognized element read from queue: {0}.";

	public static final String ERRORSOCKET = "Error Connection " +   queueName ;
	
	public static final String SUBACCOUNTEXPIRY = "SubAccountExpiry";
	
	public static final String EFFECTIVETIME = "EffectiveTime";		
	
	public static final String EXPIRATIONTIME = "Expiration Time";		
	
	public static final String FREERESOURCECODE = "freeResource Code";	
	
	public static final String SUBACCOUNTCODE = "subaccount Code";
	
	public static final String VOZVALUE = "VOZ";
	
	public static final String SMSVALUE = "SMS";
	
	public static final String DATOSVALUE = "DATOS";
	
	public static final String INSUFICIENTE = "Insuficiente";
	
	public static final String LOWFIVE = "LowFive";
	
	public static final String RECHARGEAMOUNT = "RechargeAmount";
	
	public static final String SUBACCOUNT_1_EXPIRYDATE = "subaccount_1_expiryDate";
	
	public static final String USERDEFINEDSTRING1 = "userdefinedstring1";
	
	public static final String SUBACCOUNT_2_EXPIRYDATE = "subaccount_2_expiryDate";
	
	public static final String T4 = "T4";
	
	public static final String RECHARGE = "Recharge";
	
	public static final String FINPAQUETE = "Fin paquete";
	
	public static final String ERRORJMS = "Error occured while attempting queue read.";
	
	public static final String C2S_DATETIME = "C2S_DATETIME";
	
	public static final String DATEFORMAR = "yyyyMMddhhmmss";
	
	public static final String FREERESOURCE_1_EXPIRYDATE = "FreeResource_1_ExpiryDate";
	
	public static final String SUCCESSCONNECTION = "Queue connection could not be established.";
	
	public static final String CANCELCONNECTION = "Initialization of connections was not successful, execution cancelled.";
	
	public static final String WRITESOCKET = "Communication to server seems down, attempting to reconnect...";	
	
	public static final String ERRORWRITESOCKET = "Error while attempting write to server. Additional info: {0}";
	
	public static final String QUEUEFINAL = "\n";


	

}
