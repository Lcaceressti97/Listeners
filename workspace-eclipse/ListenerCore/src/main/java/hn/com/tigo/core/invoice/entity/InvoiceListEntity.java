package hn.com.tigo.core.invoice.entity;

import hn.com.tigo.core.invoice.dto.AccountBillDTO;
import hn.com.tigo.core.invoice.dto.InvoiceList;
import hn.com.tigo.core.invoice.model.AttributeValuePair;
import hn.com.tigo.core.invoice.model.NotifyMessageDTO;
import hn.com.tigo.core.invoice.model.NotifyModel;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import com.google.gson.Gson;

public class InvoiceListEntity extends EntityBase<InvoiceList> {
	private String _coreSelect;
	private String _coreInsert;
	public InvoiceListEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTCODE = ? AND ROWNUM < 7";
		_coreInsert = "INSERT INTO INVOICE_LIST(uuid,company,idprocess,invoicebase64,billingcycleid,billingtype,custcode,custid,custtype,emailaddr,exchangerate,smsaddr, invoiceid, billmedium, change,primaryidentity,prevbalance,BILLCYCLEBEGIN,BILLCYCLEEND,name,ADDRESS,SUBTOTAL,ACCTCODE,invoicedate,invoiceno,idvoucherservice,cai,tax, DEAD_LINE, DEI_NUMBER_START, DEI_NUMBER_STOP, idreference, ACCOUNT_INFO_1, ACCOUNT_INFO_2, ACCOUNT_INFO_3, ACCOUNT_INFO_4, ACCOUNT_INFO_5) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	}

	@Override
    protected final ArrayList<InvoiceList> fillList(ResultSet result) throws PersistenceException {
        InvoiceList dto;
        ArrayList<InvoiceList> lista = new ArrayList<InvoiceList>();
        try {
            while (result.next()) {
                dto = new InvoiceList();
                dto.setUuid(result.getString("uuid"));
                dto.setBillingcycleid(result.getString("billingcycleid"));
                dto.setBillingtype(result.getString("billingtype"));
                dto.setCompany(result.getString("name_company"));
                dto.setCustcode(result.getString("custcode"));
                dto.setCustid(result.getString("custid"));
                dto.setCusttype(result.getString("custtype"));
                dto.setEmailaddr(result.getString("emailaddr"));
                dto.setExchangerate(result.getString("exchangerate"));
                dto.setIdprocess(result.getLong("idprocess"));
                dto.setSmsaddr(result.getString("smsaddr"));
                dto.setInvoiceid(result.getString("invoiceid"));
                dto.setBillmedium(result.getString("billmedium"));
                dto.setCharge(result.getString("change"));
                dto.setCreated(result.getTimestamp("created"));
                dto.setPrimaryidentity(result.getString("primaryidentity"));
                dto.setPrevbalance(result.getString("prevbalance"));
                dto.setBillCycleBegin(result.getString("billcyclebegin"));
                dto.setBillCyleEnd(result.getString("billcycleend"));
                dto.setName(result.getString("name"));
                dto.setAddress(result.getString("address"));
                dto.setSubTotal(result.getString("subtotal"));
                dto.setAcctCode(result.getString("acctcode"));
                dto.setInvoiceDate(result.getString("invoicedate"));
                dto.setInvoiceNo(result.getString("invoiceno"));
                dto.setIdVoucherService(result.getString("idvoucherservice"));
                dto.setCai(result.getString("cai"));
                dto.setItems(result.getString("items"));
                dto.setTax(result.getString("tax"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

	
	public final String saveInvoice(final String voucherNo, final String cai, final String tax, final String invoiceId, final String company, final long idProcess, final String pdfInvoiceStringBase64, final BILLINFO objJson, final String responseVoucher, final String subTotal, final String cycle, final String deadLine, final String invoiceInit, final String invoiceEnd, final String idReference, final AccountBillDTO accountBill, final HashMap<String, String> params) throws PersistenceException, ParseException {
		Locale locale = new Locale ( "es" , "ES" );
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd HH:mm:ss"); 
		SimpleDateFormat  dfp = new SimpleDateFormat("dd/MM/yyyy", locale);
		NotifyModel notify = new NotifyModel();
		NotifyMessageDTO event = new NotifyMessageDTO();
		String cellPhoneNumber = "";
		boolean flag = false;
		
		if (!objJson.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			cellPhoneNumber = objJson.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0)
					.getPRIMARYIDENTIFIER();
			
			if (objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5() != null) {
				if (objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5()
						.contains("Unificada")) {
					String[] parts = objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5()
							.split("-");
					cellPhoneNumber = parts[1].toString().trim();
					flag = true;
				}
			}
		} else if (!objJson.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			cellPhoneNumber = objJson.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0)
					.getPRIMARYIDENTIFIER();
			
			if (objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5() != null) {
				if (objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5()
						.contains("Unificada")) {
					String[] parts = objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5()
							.split("-");
					cellPhoneNumber = parts[1].toString().trim();
					flag = true;
				}
			}
		}else if (!"".equalsIgnoreCase(objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			cellPhoneNumber = objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3();
		}else {
			cellPhoneNumber = objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE();
		}
		if ("B2B Corp SMS".equalsIgnoreCase(((BILLINFO.BILLRUN.ACCTINFO)((BILLINFO.BILLRUN)objJson.getBILLRUN().get(0)).getACCTINFO().get(0)).getACCTPROP().getACCOUNTINFO2())) {
			cellPhoneNumber = ((BILLINFO.BILLRUN.ACCTINFO)((BILLINFO.BILLRUN)objJson.getBILLRUN().get(0)).getACCTINFO().get(0)).getACCTPROP().getACCOUNTINFO3(); 
		}
		
		String uuid = UUID.randomUUID().toString();
		executeInsertStatement(_coreInsert, uuid, company, idProcess,
				pdfInvoiceStringBase64, objJson.getBILLRUN().get(0).getBILLCYCLEINFO().getBILLCYCLEID(), objJson.getBILLRUN().get(0).getBILLPROP().getBILLTYPE(), objJson.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE(), 
				objJson.getBILLRUN().get(0).getCUSTOMINFO().getCUSTID(), objJson.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE(), objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR(),
				objJson.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE(), objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getSMSADDR(), objJson.getBILLRUN().get(0).getBILLPROP().getINVOICEID(),
				objJson.getBILLRUN().get(0).getBILLPROP().getBILLMEDIUM(), objJson.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE(), cellPhoneNumber, 
				objJson.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getPREVBALANCE(),objJson.getBILLCYCLEINFO().getBILLCYCLEBEGIN(), objJson.getBILLCYCLEINFO().getBILLCYCLEEND(),(!"".equalsIgnoreCase(objJson.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME()) ?objJson.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME():objJson.getBILLRUN().get(0).getCUSTOMINFO().getCUSTNAME().getFULLNAME()),
				(!"".equalsIgnoreCase(objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getFULLADD())?objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getFULLADD():"n/a"), subTotal, objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE(), objJson.getBILLRUN().get(0).getBILLPROP().getINVOICEDATE(), objJson.getBILLRUN().get(0).getBILLPROP().getINVOICENO(),
				voucherNo, cai, tax, deadLine, invoiceInit, invoiceEnd, idReference, 
				objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1()!= null?objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1():"",
				objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2()!= null?objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2():"",
				objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3()!= null?objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3():"",
				objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO4()!= null?objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO4():"",
				objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5()!= null?objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5():"");
		
		
		if (flag) {	
			cellPhoneNumber = objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getSMSADDR();
		}
		notify.setMsisdn(cellPhoneNumber);
		notify.setEventCode("POS-BC-M1");
		notify.setEventName("BILLING AND COLLECTION INVOICE");
		notify.setNameClient((!"".equalsIgnoreCase(objJson.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME()) ?objJson.getBILLRUN().get(0).getCUSTOMINFO().getCOMPANYNAME():objJson.getBILLRUN().get(0).getCUSTOMINFO().getCUSTNAME().getFULLNAME()));
		if("1".equalsIgnoreCase(params.get("PROCESS_BRAZE"))) {
			if(accountBill == null) {
				notify.setEmailClient(objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR());
			}else {
				try {
					if(accountBill.getBillmedium().equalsIgnoreCase("Solo Física")) {
						notify.setEmailClient(objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR());
					}else {
						if(accountBill.getEmail() != null) {
							String[] emails = accountBill.getEmail().split(";");
							for (int i = 0; i < emails.length; i++) {
								if(i == 0) {
									notify.setEmailClient(emails[i]);
								}else if(i == 1) {
									notify.setEmail2(emails[i]);
								}else if(i == 2) {
									notify.setEmail3(emails[i]);
								}else if(i == 3) {
									notify.setEmail4(emails[i]);
								}else if(i == 4) {
									notify.setEmail5(emails[i]);
								}
							}
						}
						
					}
				}catch(Exception e) {
					notify.setEmailClient(objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR());
				}
			}
		}else{
			notify.setEmailClient(objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getEMAILADDR());
		}
		
		notify.setNroInvoice(voucherNo);
		notify.setCai(cai);
		notify.setMonth(objJson.getBILLRUN().get(0).getBILLCYCLEINFO().getBILLCYCLEID().substring(4,6));
		notify.setCycle(objJson.getBILLRUN().get(0).getBILLCYCLEINFO().getBILLCYCLEID().substring(6));
		notify.setIssueDate(objJson.getBILLCYCLEINFO().getBILLCYCLEEND());
		notify.setLimitPaymentDay(objJson.getBILLCYCLEINFO().getDUEDATE());
		Date periodInit = sdf.parse(objJson.getBILLCYCLEINFO().getBILLCYCLEBEGIN());
		Date periodEnd = sdf.parse(objJson.getBILLCYCLEINFO().getBILLCYCLEEND());
        Calendar periodEndC = Calendar.getInstance();
        periodEndC.setTime(periodEnd);
        periodEndC.add(Calendar.DAY_OF_MONTH, -1);
		notify.setPeriodBilling(dfp.format(periodInit) + "-" + dfp.format(periodEndC.getTime()));
		notify.setSubTotal(subTotal);
		notify.setIva(tax);
		notify.setDirClient((!"".equalsIgnoreCase(objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getFULLADD())?objJson.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getFULLADD():"n/a"));
		notify.setRtn(objJson.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE());
		notify.setExchangeRate(objJson.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE());
		event.setEventType("MOVIL_INVOICING");
		event.setChannelId("INVOICING");
		event.setOrderType("NOTIFY");
		event.setProductId(0);
		event.setSubscriberId(cellPhoneNumber);
		event.setDate(dfp.format(Calendar.getInstance().getTime()));
		event.setTransactionId(uuid);
		List<AttributeValuePair> additionalsParams = new ArrayList<AttributeValuePair>();
		AttributeValuePair param = new AttributeValuePair();
		param.setAttribute("EVENT");
		param.setValue(new Gson().toJson(constructEvent(event, notify)));
		additionalsParams.add(param);
		event.setAdditionalsParams(additionalsParams);
		event.setCycle(cycle);
		return new Gson().toJson(event);
	}
	
	public final void saveInvoiceResume(final String voucherNo, final String cai, final String tax, final String invoiceId, final String company, final long idProcess, final String pdfInvoiceStringBase64, final BILLLIST.BILLINFO objJson, final String responseVoucher, final String subTotal, final String cycle) throws PersistenceException, ParseException {
		String cellPhoneNumber = "99999999";
		String uuid = UUID.randomUUID().toString();
		executeInsertStatement(_coreInsert, uuid, company, idProcess,
				pdfInvoiceStringBase64, objJson.getBILLRUN().get(0).getBILLCYCLEINFO().getBILLCYCLEID(), objJson.getBILLRUN().get(0).getBILLPROP().getBILLTYPE(), objJson.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE(), 
				objJson.getBILLRUN().get(0).getCUSTOMINFO().getCUSTID(), objJson.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE(), "No Aplica EMAIL",
				"0.0", cellPhoneNumber, objJson.getBILLRUN().get(0).getBILLPROP().getINVOICEID(),
				objJson.getBILLRUN().get(0).getBILLPROP().getBILLMEDIUM(), objJson.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getCHARGE(), cellPhoneNumber, 
				"0.0",objJson.getBILLCYCLEINFO().getBILLCYCLEBEGIN(), objJson.getBILLCYCLEINFO().getBILLCYCLEEND(),"NOMBRE DE LA EMPRESA",
				"DIRECCION CLIENTE", subTotal, "ACCTCODE", objJson.getBILLRUN().get(0).getBILLPROP().getINVOICEDATE(), "INVOICENO",
				voucherNo, cai, tax);
	}
	
	private NotifyMessageDTO constructEvent(final NotifyMessageDTO eventP, final NotifyModel notify) {
		NotifyMessageDTO event = new NotifyMessageDTO();
		event = eventP;
		List<AttributeValuePair> additionalsParams = new ArrayList<AttributeValuePair>();
		AttributeValuePair param = new AttributeValuePair();
		param.setAttribute("EVENT");
		param.setValue(new Gson().toJson(notify));
		additionalsParams.add(param);
		event.setAdditionalsParams(additionalsParams);
		return event;
	}

	public final List<InvoiceList> getInvoiceCustCode(final String custCode) throws PersistenceException {
        return executeSelectStatement(_coreSelect, custCode);
    }

}