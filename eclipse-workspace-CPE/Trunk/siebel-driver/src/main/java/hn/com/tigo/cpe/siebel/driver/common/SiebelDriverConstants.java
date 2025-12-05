package hn.com.tigo.cpe.siebel.driver.common;

/**
 * The class SiebelDriverConstants, it's used for establish the constants of driver.
 *
 * @author David Diaz
 * @version 1.0
 * @since 11/05/2018 2:37 P.M.
 */
public final class SiebelDriverConstants {
	
	/**  Constant to define the key to get the code of a response. */
	public final static String CODE = "CODE";

	/**  Constant to define the key to get the status of a response. */
	public final static String  STATUS = "STATUS";

	/**  Constant to define the key to get the message of a response. */
	public final static String  MESSAGE = "MESSAGE";

	/**  Constant to define the response uti. */
	public final static String  UTI = "UTI";

	/**  Constant to define the ubication of xml to request. */
	public final static String REQUEST = "Request.xml";

	/**  Constant to define the object root of response. */
	public final static String ROOT_RESPONSE = "soap:Envelope";

	/**  Constant to define the object root of response body. */
	public final static String ROOT_RESPONSE_BODY = "soap:Body";

	/**  Constant to define the object root of response result data. */
	public final static String ROOT_RESULT_DATA = "v11:ResultData";

	/**  Constant to define the object root of response of status. */
	public final static String ROOT_STATUS = "Status";

	/**  Constant to define the object root of response of message. */
	public final static String ROOT_MESSAGE = "Message";

	/**  Constant to define the object root of response uti. */
	public final static String ROOT_UTI = "UTI";

	/**  Constant to define the object root of response code. */
	public final static String ROOT_CODE = "Code";

	/**  Constant to define the object root of response content. */
	public final static String ROOT_CONTENT = "content";
	
	/** Attribute that determine a Constant of GSCI_HEADER. */
	public final static String GSCI_HEADER = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\" xmlns:sch=\"http://tigo.hn/platform/CRM_VASS/v2/schema\" xmlns:sch1=\"http://tigo.com/commons/basicRequest/v1/schema\" xmlns:sch2=\"http://tigo.com/enterprise/resources/parameters/simple/v1/schema\"><soap:Header/>";

	/** Attribute that determine a Constant of GSCI_BODY. */
	public final static String GSCI_BODY = "<soap:Body><sch:ConsultarDatosSimCardRequest> <sch1:basicRequest> <externalApplicationID>%s</externalApplicationID><externalTransactionID>%s</externalTransactionID></sch1:basicRequest><simcard>%s</simcard></sch:ConsultarDatosSimCardRequest> </soap:Body></soap:Envelope>";

	/** Attribute that determine a Constant of GENERAL_RESPONSE. */
	public static final String GENERAL_RESPONSE = "gen:GeneralResponse";

    /** Attribute that determine a Constant of DETAILS_START_TAG. */
    public static final String DETAILS_START_TAG = "</gen:GeneralResponse>";
    
    /** Attribute that determine a Constant of DETAILS_END_TAG. */
    public static final String DETAILS_END_TAG = "</sch:SimCardInformation>";

	/** Attribute that determine a Constant of DETAILS. */
	public static final String DETAILS = "DETAILS";
	
	/** Attribute that determine a Constant of GPI_HEADER. */
	public final static String GPI_HEADER ="<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:ser=\"http://servicios.tigo.com.hn/\"><soapenv:Header/>";
	
	/** Attribute that determine a Constant of GPI_BODY. */
	public final static String GPI_BODY ="<soapenv:Body><ser:recuperacion><!--Optional:--><idapp>%s</idapp><!--Optional:--><identidad>%s</identidad></ser:recuperacion></soapenv:Body></soapenv:Envelope>";
	
	/** Attribute that determine a Constant of GENERAL_RESPONSE_GPI. */
	public static final String GENERAL_RESPONSE_GPI = "v3:GeneralResponse";
	
	/** Attribute that determine a Constant of GENERAL_RESPONSE_GS. */
	public static final String GENERAL_RESPONSE_GS = "GeneralResponse";
	
	/** Attribute that determine a Constant of GENERAL_RESPONSE_GPI_ENDTAG. */
	public static final String GENERAL_RESPONSE_GPI_ENDTAG = "/v3:GeneralResponse";

	/** Attribute that determine a Constant of INFORMATION. */
	public static final String INFORMATION = "INFORMATION";

	/** Attribute that determine a Constant of RETURN_START_TAG. */
	public static final String RETURN_START_TAG = "<ser:recuperacionResponse>";

	/** Attribute that determine a Constant of RETURN_END_TAG. */
	public static final String RETURN_END_TAG = "</ser:recuperacionResponse>";

	/** Attribute that determine a Constant of GS_HEADER. */
	public static final String GS_HEADER = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\" xmlns:sch=\"http://xmlns.tigo.com.hn/crmscoring/Scoring/V1/schema\" xmlns:sch1=\"http://tigo.com/commons/resources/additional/v1/schema\"><soap:Header><wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\"><wsse:UsernameToken><wsse:Username wsu:Id=\"unt_907818524\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">%s</wsse:Username><wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">%s</wsse:Password></wsse:UsernameToken></wsse:Security></soap:Header>";

	/** Attribute that determine a Constant of GS_BODY. */
	public static final Object GS_BODY = "<soap:Body><sch:GetScoring_Request><ID>%s</ID><idType>%s</idType><Reason>%s</Reason><!--Zero or more repetitions:--><sch1:additionals><!--1 or more repetitions:--><additional><name/><value xsi:nil=\"true\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"/></additional></sch1:additionals></sch:GetScoring_Request></soap:Body></soap:Envelope>";

	/** Attribute that determine a Constant of SCORING_START_TAG. */
	public static final String SCORING_START_TAG = "</GeneralResponse>";
	
	/** Attribute that determine a Constant of SCORING_END_TAG. */
	public static final String SCORING_END_TAG = "</sch:GetScoring_Response>";

	/** Attribute that determine a Constant of SCORING. */
	public static final String SCORING = "SCORING";

	/** Attribute that determine a Constant of CODE_START_TAG. */
	public static final String CODE_START_TAG = "<code>";

	/** Attribute that determine a Constant of CODE_END_TAG. */
	public static final String CODE_END_TAG = "</code>";

	/** Attribute that determine a Constant of MESSAGE_START_TAG. */
	public static final String MESSAGE_START_TAG = "<message>";

	/** Attribute that determine a Constant of MESSAGE_END_TAG. */
	public static final String MESSAGE_END_TAG = "</message>";

	/** Attribute that determine a Constant of STATUS_START_TAG. */
	public static final String STATUS_START_TAG = "<status>";

	/** Attribute that determine a Constant of STATUS_END_TAG. */
	public static final String STATUS_END_TAG = "</status>";

	/** Attribute that determine a Constant of UTI_START_TAG. */
	public static final String UTI_START_TAG = "<uti>";

	/** Attribute that determine a Constant of UTI_END_TAG. */
	public static final String UTI_END_TAG = "</uti>";

	/** Attribute that determine a Constant of CODE_GPI_START_TAG. */
	public static final String CODE_GPI_START_TAG = "<v3:code>";

	/** Attribute that determine a Constant of CODE_GPI_END_TAG. */
	public static final String CODE_GPI_END_TAG = "</v3:code>";

	/** Attribute that determine a Constant of MESSAGE_GPI_START_TAG. */
	public static final String MESSAGE_GPI_START_TAG = "<v3:description>";

	/** Attribute that determine a Constant of MESSAGE_GPI_END_TAG. */
	public static final String MESSAGE_GPI_END_TAG = "</v3:description>";

	/** Attribute that determine a Constant of STATUS_GPI_START_TAG. */
	public static final String STATUS_GPI_START_TAG = "<v3:status>";

	/** Attribute that determine a Constant of STATUS_GPI_END_TAG. */
	public static final String STATUS_GPI_END_TAG = "</v3:status>";

	/** Attribute that determine a Constant of UTI_GPI_START_TAG. */
	public static final String UTI_GPI_START_TAG = "<v3:correlationID>";

	/** Attribute that determine a Constant of UTI_GPI_END_TAG. */
	public static final String UTI_GPI_END_TAG = "</v3:correlationID>";
	
	/** Attribute that determine a Constant of AMQ_HEADER. */
	public static final String AMQ_HEADER = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\" xmlns:ass=\"http://www.siebel.com/Service/FS/Assets\" xmlns:quer=\"http://www.siebel.com/xml/Asset_Management_Complex_IO/Query\"><soap:Header/>";
	
	/** Attribute that determine a Constant of AMQ_BODY. */
	public static final String AMQ_BODY = "<soap:Body><ass:AssetManagementComplexQueryPage_Input><quer:ListOfAsset><quer:AssetMgmt-Asset-Header><quer:AccountLocation>%s</quer:AccountLocation><quer:AccountName>%s</quer:AccountName><quer:AssetNumber>%s</quer:AssetNumber><quer:BillingAccount>%s</quer:BillingAccount><quer:IntegrationId>%s</quer:IntegrationId><quer:Organization>%s</quer:Organization><quer:ProductName>%s</quer:ProductName><quer:ListOfAssetMgmt-Asset><quer:AssetMgmt-Asset searchspec=\"%s\"><quer:Id>%s</quer:Id><quer:AssetId>%s</quer:AssetId><quer:AssetNumber>%s</quer:AssetNumber><quer:BillingAccount>%s</quer:BillingAccount><quer:EffectiveEndDate>%s</quer:EffectiveEndDate><quer:InstallDate>%s</quer:InstallDate><quer:IntegrationId>%s</quer:IntegrationId><quer:Organization>%s</quer:Organization><quer:ParentAssetId>%s</quer:ParentAssetId><quer:ProdPromId>%s</quer:ProdPromId><quer:ProductId>%s</quer:ProductId><quer:ProductName>%s</quer:ProductName><quer:RootAssetId>%s</quer:RootAssetId><quer:SerialNumber>%s</quer:SerialNumber><quer:ServiceAccount>%s</quer:ServiceAccount><quer:Status>%s</quer:Status><quer:TGPromotionClass>%s</quer:TGPromotionClass><quer:TGProductClass>%s</quer:TGProductClass><quer:ListOfAssetMgmt-AssetXa><quer:AssetMgmt-AssetXa><quer:Id>%s</quer:Id><quer:DataType>%s</quer:DataType><quer:Description>%s</quer:Description><quer:DisplayName>%s</quer:DisplayName><quer:Hidden>%s</quer:Hidden><quer:Name2>%s</quer:Name2><quer:ReadOnly>%s</quer:ReadOnly><quer:Required>%s</quer:Required><quer:Value>%s</quer:Value></quer:AssetMgmt-AssetXa></quer:ListOfAssetMgmt-AssetXa><quer:AssetMgmt-Asset>%s</quer:AssetMgmt-Asset></quer:AssetMgmt-Asset></quer:ListOfAssetMgmt-Asset></quer:AssetMgmt-Asset-Header></quer:ListOfAsset><ass:LOVLanguageMode>%s</ass:LOVLanguageMode></ass:AssetManagementComplexQueryPage_Input></soap:Body></soap:Envelope>";

	/** Attribute that determine a Constant of ASSETMGMT_ASSET_HEADER. */
	public static final String ASSETMGMT_ASSET_HEADER = "<AssetMgmt-Asset-Header>";

	/** Attribute that determine a Constant of CODE_SUCCES. */
	public static final String CODE_SUCCES = "0";

	/** Attribute that determine a Constant of MESSAGE_SUCCESS. */
	public static final String MESSAGE_SUCCESS = "Service Completed";

	/** Attribute that determine a Constant of STATUS_SUCCES. */
	public static final String STATUS_SUCCES = "OK";

	/** Attribute that determine a Constant of ASSETMGMT_ASSET_HEADER_END. */
	public static final String ASSETMGMT_ASSET_HEADER_END = "</ns:AssetManagementComplexQueryPage_Output>";

	/** Attribute that determine a Constant of ASSETMGMT_ASSET_HEADER_START. */
	public static final String ASSETMGMT_ASSET_HEADER_START = "<ns:AssetManagementComplexQueryPage_Output xmlns:ns=\"http://www.siebel.com/Service/FS/Assets\">";

	/** Attribute that determine a Constant of CODE_FAIL. */
	public static final int CODE_FAIL = 500;

	/** Attribute that determine a Constant of MESSAGE_FAIL. */
	public static final String MESSAGE_FAIL_AMQ = "Error consultando el AssetSiebel";
	
	/** Attribute that determine a Constant of ASSETMGMT_UPDATE_HEADER_START. */
	public static final String ASSETMGMT_UPDATE_HEADER_START = "<ListOfAsset xmlns=\"http://www.siebel.com/xml/Asset_Management_Complex_IO/Id\">";
	
	/** Attribute that determine a Constant of MESSAGE_ERROR_START. */
	public static final String MESSAGE_ERROR_START = "<v1:Message>";
	
	/** Attribute that determine a Constant of MESSAGE_ERROR_END. */
	public static final String MESSAGE_ERROR_END = "</v1:Message>";
	
	/** Attribute that determine a Constant of CODE_ERROR_START. */
	public static final String CODE_ERROR_START = "<v1:Code>";
	
	/** Attribute that determine a Constant of CODE_ERROR_END. */
	public static final String CODE_ERROR_END = "</v1:Code>";

	/** Attribute that determine a Constant of AMU_HEADER. */
	public static final String AMU_HEADER = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\" xmlns:ass=\"http://www.siebel.com/Service/FS/Assets\" xmlns:quer=\"http://www.siebel.com/xml/Asset_Management_Complex_IO/Query\"><soap:Header/>";

	/** Attribute that determine a Constant of AMU_BODY. */
	public static final String AMU_BODY = " <soap:Body><ass:AssetManagementComplexUpdate_Input xmlns:data=\"http://www.siebel.com/xml/Asset_Management_Complex_IO/Data\"><data:ListOfAsset><data:AssetMgmt-Asset-Header><data:Id>%s</data:Id><data:AccountLocation>%s</data:AccountLocation> <data:ListOfAssetMgmt-Asset><data:AssetMgmt-Asset><data:Id>%s</data:Id><data:AssetMgmt-Asset><data:Id>%s</data:Id><data:ListOfAssetMgmt-AssetXa><data:AssetMgmt-AssetXa><data:Id>%s</data:Id><data:Value>%s</data:Value></data:AssetMgmt-AssetXa></data:ListOfAssetMgmt-AssetXa></data:AssetMgmt-Asset></data:AssetMgmt-Asset></data:ListOfAssetMgmt-Asset></data:AssetMgmt-Asset-Header></data:ListOfAsset><ass:LOVLanguageMode>%s</ass:LOVLanguageMode></ass:AssetManagementComplexUpdate_Input></soap:Body></soap:Envelope>";

	/** Attribute that determine a Constant of SERVICE_REQUEST. */
	public static final String SERVICE_REQUEST = "<serviceRequest>";

	/** Attribute that determine a Constant of SERVICE_REQUEST_END. */
	
	public static final String SERVICE_REQUEST_START= "<listOfTgupsertservicerequestrsio xmlns=\"http://www.siebel.com/xml/TGUpsertServiceRequestRsIO\">";

	/** Attribute that determine a Constant of SERVICE_REQUEST_END. */
	public static final String SERVICE_REQUEST_END = "</listOfTgupsertservicerequestrsio>";

	/** Attribute that determine a Constant of USR_HEADER. */
	public static final String USR_HEADER = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:cus=\"http://siebel.com/CustomUI\" xmlns:tgup=\"http://www.siebel.com/xml/TGUpsertServiceRequestRqIO\"><soapenv:Header/>";

	/** Attribute that determine a Constant of USR_BODY. */
	public static final String USR_BODY = "<soapenv:Body><cus:upsertServiceRequest_Input><tgup:listOfTgupsertservicerequestrqio xmlns:sch=\"http://fusionpartners.com/commons/eventnotification/v1/schema\"><tgup:serviceRequest><tgup:sRNumber>%s</tgup:sRNumber><tgup:primaryOrganization>%s</tgup:primaryOrganization><tgup:integrationId>%s</tgup:integrationId><tgup:account>%s</tgup:account><tgup:accountLocation>%s</tgup:accountLocation><tgup:status>%s</tgup:status><tgup:subStatus>%s</tgup:subStatus><tgup:area>%s</tgup:area><tgup:subArea>%s</tgup:subArea><tgup:iNSProduct>%s</tgup:iNSProduct><tgup:abstract>%s</tgup:abstract><tgup:description>%s</tgup:description></tgup:serviceRequest></tgup:listOfTgupsertservicerequestrqio></cus:upsertServiceRequest_Input> </soapenv:Body></soapenv:Envelope>";

	/** Attribute that determine a Constant of MESSAGE_FAIL_AMU. */
	public static final String MESSAGE_FAIL_AMU = "Error actualizando en Siebel";

	/** Attribute that determine a Constant of MESSAGE_FAIL_USR. */
	public static final String MESSAGE_FAIL_USR = "Error creando SRT en Siebel";

	/** Attribute that determine a Constant of CORRECT_JSON_STRUCTURE. */
	public static final String CORRECT_JSON_STRUCTURE = "The structure of the json is not valid";

	/** Attribute that determine a Constant of ASSETMGMT_ASSET_HEADER_END_UPDATE. */
	public static final String ASSETMGMT_ASSET_HEADER_END_UPDATE = "</ListOfAsset>";
	/**
	 * Instantiates a new siebel driver constants.
	 */
	private SiebelDriverConstants() {

	}

}
