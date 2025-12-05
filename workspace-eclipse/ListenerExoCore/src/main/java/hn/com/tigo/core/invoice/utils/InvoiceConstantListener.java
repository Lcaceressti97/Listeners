package hn.com.tigo.core.invoice.utils;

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
	public static final String NAME_LISTENER = "InvoiceProcessListener ";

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
	public static final String ERROR_JSON_CONVERT = "Error con la conversion del json";
	public static final String NO_FILES = "No hay directorios para procesar en estos momentos";
	public static final String STATUS = "Process";
	public static final String NO_EXISTS_DIRECTORY = "No existe directorios en esta hora";
	public static final String NO_FOUND_DIRECTORY = "No existe el directorio";
	public static final String LOCAL_DIRECTORY = "./properties/InvoiceProcessListener/";
	public static final String INVALID_FILE = "<-Archivo invalido-> ";
	public static final String END_WITH = ".XML";
	public static final String PATH_NO_FOUND = "No hay archivos en la ruta";
	public static final String PROCESSING_FILE = "Procesando archivo==>";
	public static final String PROCESS_ERROR = "Error en el proceso";
	public static final String PATH_NO_VALID = "Path no valid ";
	public static final String _00 = "0.00";
	public static final String F_00 = "00";
	public static final String _0 = "0";
	public static final String PLECA = "/";
	public static final String CARPETA_VALIDA = "Procesando carpeta valida: ";
	public static final String XML_MIN = ".xml";
	public static final String ARCHIVO_VALIDO = "Procesando archivo valido: ";
	public static final String FTP_INVALIDO = "FTP XMl Invalid";
	public static final String ARCHIVO_INVALIDO = "Archivo no valido";
	public static final String ERROR_PROCESS = "Error en proceso: ";
	public static final String EXCHANGE_RATE_NULL = "Exchange Rate is NULL";
	public static final String VALUE_CERO = "New Charge is 0.00";
	public static final String NEW_CHARGE_AND_ACCOUNT_TOTAL_EQUALS_SPECIAL_CHARGES = "New Charge and Account Total equals Special Rental";
	public static final String DATE_FORMAT_VOUCHER = "yyyy-MM-dd";
	public static final String INVOICE_SUCCESS = "Invoice Success.";
	public static final String ARCHIVO_NO_VALIDO = "No es un archivo valido";
	public static final String ERROR_NO_DEI_NULL = "Error Get Voucher: {\"xml:lang\":\"en\",\"content\":\"No se obtuvo el numero DEI\"}";
	public static final String PROCESS_EXTRACT_XML_COMPLETE = "Se completo el proceso de extracción de archivos del SFTP\nInvoice Bill Run Exonerados Cycle: ";
	public static final String PROCESS_PDF_COMPLETE = "Se completo el proceso de generación de PDF\nInvoice Bill Run Exonerados Cycle: ";
	public static final String TITLE_INVOICE_PROCESS = "Invoice Process ";
	public static final String TITLE_EMAIL_INVOICE_BILL_RUN = "Invoice BillRun Exonerados Cycle: ";
	public static final String SIMPLE_DATE_FORMAT_NOTIFICATION = "yyyyMMdd";
	public static final String ERROR_PROCESS_NOTIFICATION = "Error en proceso de envio de correo: ";
	public static final String NOT_CLOSE_DATABASE = "Could not close the database";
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
	public static final int marginLeftCostumerInformations = 130;
	public static final int marginTopCostumerInformations = -2;
	public static final int sizeFullName = 9;
	public static final int sizeFullName2 = 15;
	public static final int sizeNotes = 8;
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
	public static final int marginLeftTotalTitle = 18;
	public static final int marginTotalMinutesPlan = 155;
	public static final int marginTopTotalTitle = 238;
	public static final int paramXplanTotalSubDescription = 35;
	public static final int paramYplanTotalSubDescription = 260;
	public static final int paramWidthplanTotalSubDescription = 500;
	public static final String mensageLoggerFirtPage = "procesando la pagina informacion general de factura";
	public static final String mensageLoggerCallsProcess = "procesando la pagina informacion general de factura";
	public static final String imagenFooter = "./properties/InvoiceProcessListener/97594203F201908-001.gif";
	public static final String imagenFooterNav = "./properties/InvoiceProcessListener/nav.gif";
	public static final String imagenHeader = "./properties/InvoiceProcessListener/original.gif";
	public static final String imagenHeaderCuenta = "./properties/InvoiceProcessListener/numer_cuenta.gif";
	public static final String footer = "./properties/InvoiceProcessListener/Footer.gif";

	/** Attribute that determine a Constant of SCHEMA. */
	public static final String SCHEMA = "INVOICE_CONFIG";

	/** Attribute that determine a Constant of HIBERNATE_LAZY_INITIALIZER. */
	public static final String HIBERNATE_LAZY_INITIALIZER = "hibernateLazyInitializer";

	/** Attribute that determine a Constant of HANDLER. */
	public static final String HANDLER = "handler";
}