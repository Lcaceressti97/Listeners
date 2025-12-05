package hn.com.tigo.printInvoice.utils;

/**
 * The Class InvoiceConstantListener.
 * 
 * @author Leonardo Vijil
 * @version
 */
public final class InvoiceConstantListener {	
	
	/** Attribute that determine the Constant DATASOURCE_CPE. */
	public static final String DATASOURCE_CPE = "Invoice";
	 
	/** Attribute that determine the Constant MESSAGE_ERROR_PROCESS. */
	public static final String MESSAGE_ERROR_PROCESS = " Error de procesamiento";
	
	/** Attribute that determine the Constant MESSAGE_ERROR_PERSISTENCE. */
	public static final String MESSAGE_ERROR_PERSISTENCE = " Error conexion";
	
	/** Attribute that determine the Constant NAME_LISTENER. */
	public static final String NAME_LISTENER = "InvoiceProcessResume ";
	
	/** Attribute that determine the Constant MESSAGE_REQUEST_PROCESS. */
	public static final String MESSAGE_REQUEST_PROCESS = "processed request";
	
	/** Attribute that determine the Constant RUN_INIT. */
	public static final String RUN_INIT = "ProcessQueueWorker.run()";
	
	/** Attribute that determine the Constant TERMINATE_EXCEPTION. */
	public static final String TERMINATE_EXCEPTION = "terminated. Exception: ";
	
	/** Attribute that determine the Constant CODE_EXITO. */
	public static final int CODE_EXITO = 0;
	
	/** Attribute that determine the Constant MESSAGE_SUCESS. */
	public static final String MESSAGE_SUCESS = "OPERATION SUCESS";
	
	/** Attribute that determine the Constant CODE_ERROR. */
	public static final int CODE_ERROR = 1;
	
	/** Attribute that determine the Constant MESSAGE_ERROR. */
	public static final String MESSAGE_ERROR = "ERROR TRANSACTION: ";
	
	/** Attribute that determine the Constant TITLE_COMMAND. */
	public static final String TITLE_COMMAND = "COMMAND";
	
	/** Attribute that determine the Constant TITLE_SLEEP. */
	public static final String TITLE_SLEEP = "TIME_SLEEP";
	
	/** Attribute that determine the Constant CODE_ERROR_INT. */
	public static final int CODE_ERROR_INT = 2;
	
	/** Attribute that determine the Constant ACL_ID. */
	public static final long ACL_ID = 22;
	
	/** Attribute that determine the Constant CODE_ERROR_INT. */
	public static final long STATE_DELETE = 0;
	
	/** Attribute that determine the Constant CODE_ERROR_INT. */
	public static final long STATE_EXIST = 1;
	
	/** Attribute that determine the Constant CODE_ERROR_INT. */
	public static final long STATE_NEW = 2;
	
	/** Attribute that determine the Constant MESSAGE_EXIST. */
	public static final String MESSAGE_EXIST = "Thread already ";
	
	/** Attribute that determine the Constant MESSAGE_EXIST. */
	public static boolean BOOLEAN_THREAD_ACTIVO = false;
	
	public static final String KEY_SPACE = "invoice";
	public static final String TABLE_FILESTOPROCESS = "filesToProcess";
	public static final String TABLE_LOGPROCESS = "logProcess";
	public static final String TABLE_INVOICE = "invoice";
	public static final String TABLE_CREDNTIALSFTP = "credentialsftp";
	public static final String ERROR_CONECTION_CASSANDRA = "Ocurrio un error con el servidor cassandra";
	public static final String ERROR_JSON_CONVERT="Error con la conversion del json";
	public static final String  NO_FILES="No hay directorios para procesar en estos momentos";
	public static final String  STATUS="Process";
	public static final String  NO_EXISTS_DIRECTORY="No existe directorios en esta hora";
	public static final String  NO_FOUND_DIRECTORY="No existe el directorio";
	public static final String  LOCAL_DIRECTORY="./properties/InvoiceProcessListener/";
	public static final String  INVALID_FILE="<-Archivo invalido-> ";
	public static final String  END_WITH =".XML";
	public static final String  PLECA ="/";
	public static final String  PATH_NO_FOUND="No hay archivos en la ruta";
	public static final String  PROCESSING_FILE="Procesando archivo==>";
	public static final String  PROCESS_ERROR="Error en el proceso";
	public static final String  INVOICE_SUCCESS="Invoice Resume Success.";
	public static final String  AMOUNT_ZERO="Value amount 0.00";
	public static final String  PENDING_STATUS="p";
	public static final String  UPDATE_STATUS="U";
	public static final String  FINAL_STATUS="F";
	public static final String 	ERROR_STATUS="E";
	public static final String  GROUP_PARAM="GRP";
	public static final String  GLOBAL_PARAM="G";
	public static final String  LOCALE1="es";
	public static final String  LOCALE2="ES";
	public static final String  SIMPLE_DATE_FORMAT_DATE="dd/MM/yyyy";
	public static final String  SIMPLE_DATE_FORMAT_DATEHOUR="yyyy-MM-dd hh:mm:s";
	public static final String  MASK_DECIMAL_FORMAT="###,###,##0.00";
	public static final String  PRIFIX_LOCATIONS="BS";
	public static final String  PATHS_XML_RESUMEN="BS1;BS2;BS3";
	public static final String  ERROR_XML_FILE="Error en proceso resumen: FTP XMl resumen invalid";
	public static final String  TITLE_EXTRACT_XML_SEND_EMAIL="Invoice BillRun Resumen Cycle: ";
	public static final String  BODY_EXTRACT_XML_SEND_EMAIL="Se completo el proceso de extracción de archivos del SFTP\nInvoice BillRun Resumen Cycle: ";
	public static final String  TITLE_PDF_SEND_EMAIL="Proforma Factura ";
	public static final String  TITLE_PDF_FILE_SEND_EMAIL="Proforma Factura file: ";
	public static final String  LABEL_CLIENT="BillClient";
	public static final String  EXTENSION_FILE_EMAIL=".pdf";
	public static final String  EXTENSION_PRINT_FILE=".DTA";
	public static final String  PRIFIX_NAMEFILE_PRINT="SP";
	public static final String  BODY_PDF_SEND_EMAIL="Se completo el proceso de creación Pdf\nInvoice BillRun Resumen Cycle: ";
	public static final String  FILE_GZIP_VALID="Procesando archivo gzip valido: ";
	public static final String  XML_VALID_RESUMEN="Procesando archivo valido resumen: ";
	public static final String  ERROR_PROCESS_RESUMEN="Error en proceso resumen ";
	public static final String  ERROR_PROCESS_NOTIFICATION="Error en proceso de envio de notificación correo resumen: ";
	public static final String  PDF_RESUME_SUCCESS="Pdf resumen generado, cliente: ";
	public static final String  AMMOUNT_ZERO="0.00";
	public static final String  MOVIL_INVOICING="MOVIL_INVOICING";
	public static final String  PRINT_INVOICING="PRINT_INVOICING";
	public static final String  FISICA="Solo Física";
	public static final String  ECOFACTURA="Solo Ecofactura";
	public static final String  ECOFACTURA_FISICA="Eco Factura y Factura física";
	public static final String  PREFIX_HN="504";
	public static final String  NUMBER_ONE="1";
	public static final String  NUMBER_TWO="2";
	public static final String  NUMBER_THREE="3";
	public static final String  _01="01";
	public static final String  _02="02";
	public static final String  _03="03";
	public static final String  T1="T1";
	public static final String  T2="T2";
	public static final String  T3="T3";
	public static final String  CELTEL="Celtel";
	public static final String  NAVEGA="Navega";
	public static final String  NOTIFICATION_SMS="S";
	public static final String  NOTIFICATION_EMAIL="E";
	public static final String  NOTIFICATION_PRINT="P";
	public static final String  THREAD_LIST_NAME="ListClientPrintResumeThread";
	public static final String  THREAD_NORMAL_NAME="PrintInvoiceListenerNormalThread";
	public static final String  THREAD_EXO_NAME="PrintInvoiceListenerExoneradosThread";
	public static final String  THREAD_RESUME_NAME="PrintInvoiceListenerResumenGrupoThread";
	public static final String  THREAD_RESUME="PrintInvoiceListenerResumenGrupoThread";
	public static final String  SIMPLE_DATE_FORMAT_NOTIFICATION="yyyyMMdd";
	public static final String  MIME_TYPE_PDF1="data:application/pdf;base64,";
	public static final String  MIME_TYPE_PDF2="data:application/pdf;base64";
	public static final String  METHOD_NOTIFICATION_SERVICE="POST";
	public static final String  NOTIFICATION_LABEL_ACEPT_SERVICE="Accept";
	public static final String  NOTIFICATION_APLICATION_JSON="application/json";
	public static final String  NOTIFICATION_LABEL_CONTENT_SERVICE="Content-Type";
	public static final String  ERROR_SERVICE_NOTIFICATION="Failed : HTTP Error code : ";
	public static final String  EXCEPTION_SERVICE_NOTIFICATION="Exception in NetClientGet:- ";
	public static final String  TITLE_EMAIL_NOTIFY_ECOFACTURA="Invoice Eco Factura";
	public static final String  TITLE_EMAIL_FILE_NOTIFY_ECOFACTURA="Invoice Eco Factura file: ";
	public static final String  BILLCLIENT_NOTIFY_ECOFACTURA="BillClient ";
	public static final String  END_CYCLE_EXONERADO="BillClient";
	public static final String  LIST_NORMAL="ListBillRunNormal";
	public static final String  LIST_RESUMEN="ListBillRunResume";
	public static final String  DTA_RESUMEN="DtaBillRunResume";
	public static final String  SUCCESS="Ecofactura BillrunNormal";
	public static final String  THREAD=" thread:";
	public static final String  FTP_ERROR="FTP ERROR: ";
	public static final String  ERROR="ERROR: ";
	public static final String  UNABLE_INITIALIZE="Unable to initialize ListClientPrintResumeThread: ";
	public static final String  WORKING_QUEUE="workingQueue ListClientPrintResumeThread correctly";
	public static final String  INITIALIZE_QUEUE="Iinitialize Queue ListClientPrintResumeThread Finalized.";
	public static final String  NO_PRINTING_REQUIRED="No printing required";
	public static final String  NO_DATA_ACCOUNT_BILL="No Data AccountBill";
	public static final String  NO_PRINTING_ADDRESS="No Printing Address";
	public static final String  PRINT_SUCCESS="Print Success";
	public static final String  ZERO_STRING="0";
	public static final String  NA="N/A";
	public static final String  INIT_DOC_DTA="$XLP ENV=CELTEL,END;\r\n";
	public static final String 	NOT_CLOSE_DATABASE="Could not close the database";
	public static final String  BILLTYPE_ONE="1";
	public static final String  COMPANY_ZERO="0";
	public static final String  COMPANY_TWO="2";
	public static final String  DTA_COMPLETE="Se completo el proceso de creación de DTA";
	public static final String  DTA_LOCATION="\nPara el territorio: ";
	public static final String  DTA_COMPANY=", Para la compañia: ";
	public static final String  DTA_COUNT="\nSe generaron: ";
	public static final String  DTA_SYSTEM=" Archivos\nSistema: ";
	public static final String  DTA_EMAIL_TITLE="Invoice Process DTA ";
	public static final String STATUS_BILL_NORMAL_04 = "04"; 
    public static final String STATUS_BILL_NORMAL_16= "16"; 
    public static final String STATUS_BILL_NORMAL_26 = "26"; 
	public static final int  TYPE_PROCESS_PRINT=1;
	public static final int  TYPE_PROCESS_PRINT_EXO=2;
	public static final int  STATUS_PROCESS_PRINT=0;
	public static final int constMarginZero = 0;
	public static final int constDocumentMarginTop = 1;
	public static final int constDocumentMarginDown = 5;
	public static final int maximumRegistrationPage = 40;
	public static final int paramXHeaderInvoiceCallsDetail = 30;
	public static final int paramYHeaderInvoiceCallsDetail = 780;
	public static final int paramWidthHeaderInvoiceCallsDetail = 160;
	public static final int paramWidthBodyInvoiceCallsDetail = 520;
	public static final int paramWidthBodyInvoiceCallsDetailTotal = 500;
	public static final int marginLeftBodyInvoiceCallsDetail = 46;
	public static final int marginTopBodyInvoiceCallsDetail = 95;
	public static final int marginRightPlanDescription = 600;
	public static final int marginWidthPlanDescription = 500;
	public static final int marginHeghPlanDescription = 200;
	public static final int planGeneralNumberV = 35;
	public static final int marginWidthPlanTotalDescription = 500;
	public static final int sizeCostumerInformations = 7;
	public static final int sizeNoDocumentInformation = 6;
	public static final int marginLeftCostumerInformations = 130;
	public static final int marginTopCostumerInformations = -2;
	public static final int sizeFullName = 9;
	public static final int marginLeftFullName = 155;
	public static final int marginTopFullName = 49;
	public static final int tenGeneral = 11;
	public static final int marginLeftPaydayLimit = 155;
	public static final int marginTopPaydayLimit = 54;
	public static final int eighGeneral = 8;
	public static final int marginLeftGeneralBillDataAndDate = 100;
	public static final int marginTopBillDataAndDate = -6;
	public static final int sizePayValue = 15;
	public static final int marginLeftPayValue = 486;
	public static final int marginTopPayValue = -65;
	public static final int paramYNewPageFooter = 710;
	public static final int paramXNewPageFooter = 2;
	public static final int paramYNewPageHeader = 750;
	public static final int sizeCellDetail = 14;
	public static final int marginLeftTotalTitle=18;
	public static final int marginTotalMinutesPlan=155;
	public static final int marginTopTotalTitle=238;
	public static final int paramXplanTotalSubDescription = 35;
	public static final int paramYplanTotalSubDescription = 260;
	public static final int paramWidthplanTotalSubDescription = 500;
	public static final String mensageLoggerFirtPage = "procesando la pagina informacion general de factura";
	public static final String mensageLoggerCallsProcess = "procesando la pagina informacion general de factura";
	public static final String imagenFooter="./properties/InvoiceProcessListener/97594203F201908-001.gif";
	public static final String imagenFooterNav="./properties/InvoiceProcessListener/nav.gif";
	public static final String imagenHeader="./properties/InvoiceProcessListener/original.gif";
	
	/** Attribute that determine a Constant of SCHEMA. */
	public static final String SCHEMA = "INVOICE_CONFIG";
	
	/** Attribute that determine a Constant of HIBERNATE_LAZY_INITIALIZER. */
	public static final String HIBERNATE_LAZY_INITIALIZER = "hibernateLazyInitializer";

	/** Attribute that determine a Constant of HANDLER. */
	public static final String HANDLER = "handler";
}