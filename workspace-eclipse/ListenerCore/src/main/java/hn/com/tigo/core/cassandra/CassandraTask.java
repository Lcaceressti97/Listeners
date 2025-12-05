package hn.com.tigo.core.cassandra;

//import com.datastax.driver.core.ConsistencyLevel;
//import hn.com.tigo.core.invoice.model.LogProcess;

public class CassandraTask {

//	public void logProcess(final String file, final String month, final int day, final String company, final String empty, final int idProcess, final String xmlString,
//			final String directory, final String startprocess, final String endprocess, final String paths, final String status) {
//		final Object[] paramsLogProcessSuccess = { file,month, day, company, empty, idProcess, xmlString,directory,startprocess,endprocess,paths,status };
//		LogProcess successXml = new LogProcess(ConnectionFactory.getConnectionManager());
//		successXml.execute(Query.INSERT_LOG, ConsistencyLevel.ONE, paramsLogProcessSuccess);
//	}

//	public void invoice(final String company, final int cycle, final int idProcess,
//			final String xmlString, final String file, final String pdfInvoiceStringBase64, final JsonFileProcess objJson, final String jsonStr) {
//		final Object[] paramsInvoice = { Calendar.getInstance().getTime(), company, cycle, idProcess, xmlString, file,
//				pdfInvoiceStringBase64, objJson.getBILLINFO().getBILLRUN().getBILLCYCLEINFO().getBILLCYCLEID(), "BILL TYPE", objJson.getBILLINFO().getBILLRUN().getCUSTOMINFO().getCUSTCODE(), 
//				objJson.getBILLINFO().getBILLRUN().getCUSTOMINFO().getCUSTID(), objJson.getBILLINFO().getBILLRUN().getCUSTOMINFO().getCUSTTYPE(), "EMAIL",
//				"EXCHANGE RATE", objJson.getBILLINFO().getBILLRUN().getACCTINFO().getACCTPROP().getADDRESSTYPE().getSMSADDR(), jsonStr };
//		Invoices invoice = new Invoices(ConnectionFactory.getConnectionManager());
//		invoice.execute(Query.PREFACT_XML, ConsistencyLevel.ONE, paramsInvoice);
//	}

}
