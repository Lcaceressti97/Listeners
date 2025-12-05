package hn.com.tigo.invoice.service;

import java.net.MalformedURLException;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.soap.SOAPException;

import com.tigo.electronicbilling.service.voucher.v1.schema.GetVoucherType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherResponseType;

import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;

public class DEIServiceProviderGetVoucher extends AbstractDriver<GetVoucherType> {
	protected HashMap<String, String> parametros;
	private HttpVoucher http;
	
	private String getVoucherResponse;

	public DEIServiceProviderGetVoucher(final String endPoint, final HashMap<String, String> parametros) throws MalformedURLException, SOAPException {
		super();
		this.parametros = parametros;
		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put("Content-Type", "application/soap+xml; charset=utf-8");
		httpProperties.put("Connection", "Keep-Alive");
		http = new HttpVoucher(endPoint+"?wsdl", httpProperties);
		this.setHttpVoucher(http);
	}
	
	public VoucherResponseType getVoucher(long idReference, final InvoiceUtils utils, final BILLINFO objBill) throws Exception {		
		try {
 			GetVoucherType body = new GetVoucherType();
 			if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
				body.setIDCompany(Integer.parseInt(parametros.get("DEI_ID_COMPANY_NAVEGA")));
			}else {
				body.setIDCompany(Integer.parseInt(parametros.get("DEI_ID_COMPANY")));
			}
			body.setIDReference(idReference);
			body.setIDSystem(Integer.parseInt(parametros.get("DEI_ID_SYSTEM")));
			String request = this.getRequest(body, GetVoucherType.class, "getVoucher",parametros.get("USER_DEI_SERVICE"),parametros.get("PASS_DEI_SERVICE"));
			request = request.replace("http://schemas.xmlsoap.org/soap/envelope/", "http://www.w3.org/2003/05/soap-envelope");
			String response = http.invoke(request, StandardCharsets.UTF_8, utils);
			if(response.contains("{\"xml:lang\":\"en\"")) {
				throw new Exception(response);
			}
			response = response.replace("http://www.w3.org/2003/05/soap-envelope", "http://schemas.xmlsoap.org/soap/envelope/");
			getVoucherResponse = response;
			VoucherResponseType responseService = this.getResult(response, VoucherResponseType.class);
			return responseService;
		}catch(Exception e) {
			throw new Exception("Error Get Voucher: " + e.getMessage(),e);
		}
			
	}
	
	@SuppressWarnings("static-access")
	public Calendar getCalendar(XMLGregorianCalendar xmlCalendar) throws ParseException{  
		SimpleDateFormat dateFormat = new SimpleDateFormat(parametros.get("DEI_AMOUNT_DT_FORMAT_CALENDAR"));
	    String fechaString = dateFormat.format(xmlCalendar.toGregorianCalendar().getInstance().getTime());
	    Date fechaDate = dateFormat.parse(fechaString);
	    Calendar calendar = Calendar.getInstance();  
	    calendar.setTime(fechaDate);
	    return calendar;  
	}  
	
	public XMLGregorianCalendar getGregoriam(Calendar calendar) throws DatatypeConfigurationException{
		DatatypeFactory dtf = DatatypeFactory.newInstance();
		XMLGregorianCalendar xgc = dtf.newXMLGregorianCalendar(); 
		Calendar cal = Calendar.getInstance();
		xgc.setYear(cal.get(Calendar.YEAR));
		xgc.setDay(cal.get(Calendar.DAY_OF_MONTH));
		xgc.setMonth(cal.get(Calendar.MONTH)+ 1);
		return xgc;
	}

	public final String getGetVoucherResponse() {
		return getVoucherResponse;
	}

	public final void setGetVoucherResponse(String getVoucherResponse) {
		this.getVoucherResponse = getVoucherResponse;
	}
	
	
}