package hn.com.tigo.invoice.service;

import java.math.BigDecimal;
import java.math.BigInteger;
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

import com.tigo.electronicbilling.service.voucher.v1.schema.AmountType;
import com.tigo.electronicbilling.service.voucher.v1.schema.AmountsType;
import com.tigo.electronicbilling.service.voucher.v1.schema.FieldType;
import com.tigo.electronicbilling.service.voucher.v1.schema.FieldsType;
import com.tigo.electronicbilling.service.voucher.v1.schema.ItemAmountType;
import com.tigo.electronicbilling.service.voucher.v1.schema.ItemAmountsType;
import com.tigo.electronicbilling.service.voucher.v1.schema.ItemType;
import com.tigo.electronicbilling.service.voucher.v1.schema.ItemsType;
import com.tigo.electronicbilling.service.voucher.v1.schema.TaxPayerType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherResponseType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherSYSType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherType;
import com.tigo.electronicbilling.service.voucher.v1.schema.VoucherType.Voucher;

import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYBILLINGTAX;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;

public class DEIServiceProviderAddVoucher extends AbstractDriver<VoucherType> {
	protected HashMap<String, String> parametros;
	private HttpVoucher http;
	
	private String addVoucherResponse;
	
	private String addVoucherRequest = null;
	
	private String sbTotal= null;
	
	private String tax = null;
	
	private String tt = null;
	
	private String idRef = null;

	public DEIServiceProviderAddVoucher(final String endPoint, final HashMap<String, String> parametros) throws MalformedURLException, SOAPException {
		super();
		this.parametros = parametros;
		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put("Content-Type", "application/soap+xml; charset=utf-8");
		httpProperties.put("Connection", "Keep-Alive");
		http = new HttpVoucher(endPoint+"?wsdl", httpProperties);
		this.setHttpVoucher(http);
	}
	
	public VoucherResponseType addVoucher(final BILLINFO objBill, final int thread, final InvoiceUtils utils) throws Exception{
		try {
			addVoucherResponse = null;
			VoucherType body = new VoucherType();
			if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
				body.setIDCompany(Integer.parseInt(parametros.get("DEI_ID_COMPANY_NAVEGA")));
			}else {
				body.setIDCompany(Integer.parseInt(parametros.get("DEI_ID_COMPANY")));
			}
			body.setIDSystem(Integer.parseInt(parametros.get("DEI_ID_SYSTEM")));//
			SimpleDateFormat df =new SimpleDateFormat("MMddhhmmss");
			idRef = df.format(Calendar.getInstance().getTime()) + objBill.getBILLRUN().get(0).getBILLPROP().getINVOICENO();
			body.setIDReference(Long.valueOf(idRef));
			SimpleDateFormat formatPeriodo = new SimpleDateFormat(parametros.get("DEI_DT_FORMAT_PERIODO"));
			Date periodoDate = formatPeriodo.parse(parametros.get("DEI_DT_DATE_PERIODO"));//
			Calendar periodo = Calendar.getInstance();
			periodo.setTime(periodoDate);
			body.setPeriod(getGregoriam(periodo));
			Voucher voucher = new Voucher();
			VoucherSYSType valueVoucher = new VoucherSYSType();
			SimpleDateFormat dfVoucherDate = new SimpleDateFormat(parametros.get("DEI_DT_FORMAT_VOUCHER_DATE"));
			Calendar voucherDate = Calendar.getInstance();
			voucherDate.setTime(dfVoucherDate.parse(objBill.getBILLRUN().get(0).getBILLPROP().getTODATE()));
			voucherDate.add(Calendar.DAY_OF_YEAR, -1);
			valueVoucher.setVoucherDate(getGregoriam(voucherDate));
			if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
				valueVoucher.setIDPoint(BigInteger.valueOf(Long.parseLong(parametros.get("DEI_SERVICE_PUNTO_EMISION_NAVEGA"))));//Punto de emision cambio
			}else {
				valueVoucher.setIDPoint(BigInteger.valueOf(Long.parseLong(parametros.get("DEI_SERVICE_PUNTO_EMISION"))));//Punto de emision cambio
			}
			valueVoucher.setDocumentType(BigInteger.valueOf(Long.parseLong(parametros.get("DEI_DOCUMENT_TYPE"))));//
			valueVoucher.setAccountId(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTID());
			valueVoucher.setCustomerId(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE());
			valueVoucher.setBillingCycle(objBill.getBILLCYCLEINFO().getBILLCYCLEID());
			voucher.setOriginal(valueVoucher);
			TaxPayerType tax = new TaxPayerType();
			tax.setTaxPayerType(Integer.parseInt(parametros.get("DEI_TAX_PAYER_TYPE")));//

			if("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
				tax.setName(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTNAME().getFULLNAME());
				tax.setIDType(Integer.parseInt(parametros.get("DEI_TAX_ID_TYPE")));
				tax.setDocumentID(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE().replace("CCHN", "").replace("NIHN", "").replace("ASHN", ""));
			}else {
				tax.setName(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME());
				tax.setIDType(Integer.parseInt(parametros.get("DEI_TAX_ID_TYPE2")));//
				if("".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN()) || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN() == null) {
					String rtn = objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE();
					rtn = rtn.replace("CCHN", "");
					rtn = rtn.replace("NIHN", "");
					rtn = rtn.replace("ASHN", "");
					tax.setDocumentID(rtn);
				}else {
					tax.setDocumentID(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getPRINTRTN());
				}
			}
			body.setTaxPayer(tax);
			FieldsType referenceSystem = new FieldsType();
			FieldType system = new FieldType();			
			system.setIDField(Integer.parseInt(parametros.get("DEI_SYSTEM_ID_FIELD_46")));//
			system.setValue(objBill.getBILLRUN().get(0).getBILLPROP().getINVOICENO());//
			referenceSystem.getField().add(system);
			
			system = new FieldType();			
			system.setIDField(Integer.parseInt(parametros.get("DEI_SYSTEM_ID_FIELD")));//
			system.setValue(objBill.getBILLRUN().get(0).getBILLPROP().getINVOICEID());//
			referenceSystem.getField().add(system);
			
			
			body.setReferenceSystem(referenceSystem);
			
			ItemsType items = new ItemsType();
			ItemType item;
			Double total = 0.0;
			ItemAmountsType itemAmount = new ItemAmountsType();
			item = new ItemType();
			ItemAmountType addAmount = new ItemAmountType();
			item.setItemCode("Item Default");
			item.setDescription("Item Default");
			for (DISPFEECATEGORY objDif : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
				for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
					if(Double.valueOf(obj.getCHGFEEWOTAX()) > 0) {
						total = total + Double.valueOf(obj.getCHGFEEWOTAX());
					}else if(Double.valueOf(obj.getCHGFEEWOTAX()) < 0) {
						total = total - Double.valueOf(obj.getCHGFEEWOTAX().replace("-", ""));
					}
				}
				if("C_RAFFLES".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
					for (CATEGORYBILLINGTAX rifas : objDif.getCATEGORYBILLINGTAX()) {
						if("C_TAX_RAFFLE".equalsIgnoreCase(rifas.getTAXID())) {
							total = total + Double.valueOf(rifas.getTAXAMT());
						}
					}
				}
			}
			item.setQuantity(BigDecimal.valueOf(1));//
			addAmount.setIDCurrency(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_CURRENCY")));//
			addAmount.setUnitPrice(BigDecimal.valueOf(formatAmountDouble(redondearDecimales(total,2))));
			addAmount.setTotal(BigDecimal.valueOf(formatAmountDouble(redondearDecimales(total,2))));
			itemAmount.getItemAmount().add(addAmount);
			item.setItemsAmounts(itemAmount);
			items.getItem().add(item);
			
			body.setItems(items);
			Double subTotal = 0.0;
			for (ItemType itemSum : body.getItems().getItem()) {
				for (ItemAmountType itemAmt : itemSum.getItemsAmounts().getItemAmount()) {
					subTotal = subTotal + Double.valueOf(formatAmount(Double.valueOf(String.valueOf(itemAmt.getTotal()))));
				}
			}
			subTotal = formatAmountDouble(redondearDecimales(subTotal, 2));
			sbTotal = String.valueOf(subTotal);
			Double iva = Double.valueOf(formatAmount(redondearDecimales(Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()) - subTotal, 2)));
			tt = String.valueOf(formatAmount(redondearDecimales(subTotal + iva, 2)));
			
			AmountsType amounts = new AmountsType();
			AmountType amount = new AmountType();
			amount.setIDAmount(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_AMOUNT_1")));//
			amount.setIDCurrency(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_CURRENCY")));//
			amount.setAmount(BigDecimal.valueOf(subTotal));
			amount.setPercentage(BigDecimal.valueOf(Float.parseFloat(parametros.get("DEI_AMOUNT_PORCENTAGE_1"))));//
			amount.setTax(BigDecimal.valueOf(Float.parseFloat(parametros.get("DEI_AMOUNT_TAX_1"))));//
			amounts.getAmount().add(amount);

			amount = new AmountType();
			amount.setIDAmount(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_AMOUNT_3")));//
			amount.setIDCurrency(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_CURRENCY")));//
			amount.setAmount(BigDecimal.valueOf(subTotal));
			amount.setPercentage(BigDecimal.valueOf(Float.parseFloat(parametros.get("DEI_AMOUNT_PORCENTAGE_2"))));//
			amount.setTax(BigDecimal.valueOf(iva));
			amounts.getAmount().add(amount);
			this.tax = String.valueOf(iva);

			
			amount = new AmountType();
			amount.setIDAmount(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_AMOUNT_5")));//
			amount.setIDCurrency(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_CURRENCY")));//
			amount.setAmount(BigDecimal.valueOf(Double.valueOf(formatAmount(subTotal + iva))));
			amount.setPercentage(BigDecimal.valueOf(Float.parseFloat(parametros.get("DEI_AMOUNT_PORCENTAGE_3"))));//
			amount.setTax(BigDecimal.valueOf(Float.parseFloat(parametros.get("DEI_AMOUNT_TAX_2"))));//
			amounts.getAmount().add(amount);
			
			amount = new AmountType();
			amount.setIDAmount(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_AMOUNT_8")));//
			amount.setIDCurrency(Integer.parseInt(parametros.get("DEI_AMOUNT_ID_CURRENCY_LPS")));//
			amount.setAmount(BigDecimal.valueOf(Double.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())));
			amount.setPercentage(BigDecimal.valueOf(Float.parseFloat("0.0000")));//
			amount.setTax(BigDecimal.valueOf(Float.parseFloat("0.0000")));//
			amounts.getAmount().add(amount);
			
			body.setAmounts(amounts);
			body.setUser("CBS");
			body.setTerminal(String.valueOf(parametros.get("DEI_ID_COMPANY")));
			body.setVoucher(voucher);
			String request = this.getRequest(body, VoucherType.class, "addVoucher",parametros.get("USER_DEI_SERVICE"),parametros.get("PASS_DEI_SERVICE"));
			request = request.replace("http://schemas.xmlsoap.org/soap/envelope/", "http://www.w3.org/2003/05/soap-envelope");
			addVoucherRequest = request;
			String response = http.invoke(request, StandardCharsets.UTF_8, utils);
			addVoucherResponse = response;
			if(response.contains("{\"xml:lang\":\"en\"")) {
				throw new Exception(response);
			}
			response = response.replace("http://www.w3.org/2003/05/soap-envelope", "http://schemas.xmlsoap.org/soap/envelope/");
			VoucherResponseType responseService = this.getResult(response, VoucherResponseType.class);
			
			return responseService;
		}catch (Exception e) {
			throw new Exception("Error Add Voucher: " + e.getMessage() ,e);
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
		xgc.setYear(calendar.get(Calendar.YEAR));
		xgc.setDay(calendar.get(Calendar.DAY_OF_MONTH));
		xgc.setMonth(calendar.get(Calendar.MONTH)+ 1);
		return xgc;
	}
	
	public String formatAmount(Double monto) {
		return String.format("%.2f", monto);
	}
	
	public Double formatAmountDouble(Double monto) {
		return Double.valueOf(String.format("%.2f", monto));
	}
	
	public static double redondearDecimales(double valorInicial, int numeroDecimales) {
        double parteEntera, resultado;
        resultado = valorInicial;
        parteEntera = Math.floor(resultado);
        resultado=(resultado-parteEntera)*Math.pow(10, numeroDecimales);
        resultado=Math.round(resultado);
        resultado=(resultado/Math.pow(10, numeroDecimales))+parteEntera;
        return resultado;
    }

	/**
	 * @return the addVoucherResponse
	 */
	public final String getAddVoucherResponse() {
		return addVoucherResponse;
	}

	/**
	 * @param addVoucherResponse the addVoucherResponse to set
	 */
	public final void setAddVoucherResponse(String addVoucherResponse) {
		this.addVoucherResponse = addVoucherResponse;
	}

	/**
	 * @return the addVoucherRequest
	 */
	public final String getAddVoucherRequest() {
		return addVoucherRequest;
	}

	/**
	 * @param addVoucherRequest the addVoucherRequest to set
	 */
	public final void setAddVoucherRequest(String addVoucherRequest) {
		this.addVoucherRequest = addVoucherRequest;
	}

	/**
	 * @return the sbTotal
	 */
	public final String getSbTotal() {
		return sbTotal;
	}

	/**
	 * @param sbTotal the sbTotal to set
	 */
	public final void setSbTotal(String sbTotal) {
		this.sbTotal = sbTotal;
	}

	/**
	 * @return the tt
	 */
	public final String getTt() {
		return tt;
	}

	/**
	 * @param tt the tt to set
	 */
	public final void setTt(String tt) {
		this.tt = tt;
	}

	/**
	 * @return the tax
	 */
	public final String getTax() {
		return tax;
	}

	/**
	 * @param tax the tax to set
	 */
	public final void setTax(String tax) {
		this.tax = tax;
	}

	/**
	 * @return the idRef
	 */
	public final String getIdRef() {
		return idRef;
	}

	/**
	 * @param idRef the idRef to set
	 */
	public final void setIdRef(String idRef) {
		this.idRef = idRef;
	}
	
}