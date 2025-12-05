/**
 * Class DataInvoice.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf.structure;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;

public class DataInvoice {
	
	private String paydayLimit;
	private String dateOfIssue;
	private String billNumber;
	private String billedPeriod;
	private String cyclePeriod;
	private String cycleLimit;
	private String cai;

	public DataInvoice(final BILLINFO objBill, final String numberDEI, final String cai, 
			final HashMap<String, String> params) throws ParseException {
		Locale locale = new Locale ( "es" , "ES" );
		SimpleDateFormat  df = new SimpleDateFormat("dd 'de' MMMM 'de' yyyy", locale);
		SimpleDateFormat  dfp = new SimpleDateFormat("dd-MM-yyyy", locale);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
		Calendar dateEmi = Calendar.getInstance();
		dateEmi.setTime(sdf.parse(normalizedSpace(objBill.getBILLRUN().get(0).getBILLPROP().getINVOICEDATE())));
		dateEmi.set(Calendar.DAY_OF_MONTH, Integer.valueOf(params.get("DAY_OF_ISSUE")));
		Calendar dateDue = Calendar.getInstance();
		dateDue.setTime(sdf.parse(normalizedSpace(objBill.getBILLRUN().get(0).getBILLPROP().getDUEDATE())));
		dateDue.add(Calendar.DAY_OF_MONTH, -1);
		this.paydayLimit = df.format(dateDue.getTime());
		this.dateOfIssue = df.format(dateEmi.getTime());
		this.billNumber = numberDEI;
		Date periodInit = sdf.parse(objBill.getBILLRUN().get(0).getBILLPROP().getFROMDATE());
		Date periodEnd = sdf.parse(objBill.getBILLRUN().get(0).getBILLPROP().getTODATE());
                Calendar periodEndC = Calendar.getInstance();
                periodEndC.setTime(periodEnd);
                periodEndC.add(Calendar.DAY_OF_MONTH, -1);
		this.billedPeriod = "Del " + dfp.format(periodInit) + " al " + dfp.format(periodEndC.getTime());
		this.cai = cai;
		
		Date cycleInit = sdf.parse(normalizedSpace(objBill.getBILLRUN().get(0).getBILLCYCLEINFO().getBILLCYCLEBEGIN()));
		Date cycledEnd = sdf.parse(normalizedSpace(objBill.getBILLRUN().get(0).getBILLCYCLEINFO().getBILLCYCLEEND()));
		Calendar cycleEndC = Calendar.getInstance();
					cycleEndC.setTime(cycledEnd);
					cycleEndC.add(Calendar.DAY_OF_MONTH, -1);
		this.cyclePeriod = "Del " + dfp.format(cycleInit) + " al " + dfp.format(cycleEndC.getTime());
		Calendar dateCycleDue = Calendar.getInstance();
		dateCycleDue.setTime(sdf.parse(objBill.getBILLRUN().get(0).getBILLCYCLEINFO().getDUEDATE()));
		dateCycleDue.add(Calendar.DAY_OF_MONTH, -1);
		this.cycleLimit = df.format(dateCycleDue.getTime());
	}

	public String getPaydayLimit() {
		return paydayLimit;
	}

	public void setPaydayLimit(String paydayLimit) {
		this.paydayLimit = paydayLimit;
	}

	public String getDateOfIssue() {
		return dateOfIssue;
	}

	public void setDateOfIssue(String dateOfIssue) {
		this.dateOfIssue = dateOfIssue;
	}

	public String getBillNumber() {
		return billNumber;
	}

	public void setBillNumber(String billNumber) {
		this.billNumber = billNumber;
	}

	public String getBilledPeriod() {
		return billedPeriod;
	}

	public void setBilledPeriod(String billedPeriod) {
		this.billedPeriod = billedPeriod;
	}

	public String getCai() {
		return cai;
	}

	public void setCai(String cai) {
		this.cai = cai;
	}

	public String getCyclePeriod() {
		return cyclePeriod;
	}

	public void setCyclePeriod(String cyclePeriod) {
		this.cyclePeriod = cyclePeriod;
	}

	public String getCycleLimit() {
		return cycleLimit;
	}

	public void setCycleLimit(String cycleLimit) {
		this.cycleLimit = cycleLimit;
	}
	
	public static String normalizedSpace(String cadena) {
		return cadena.trim().replace("\n", " ").replace("·", "-").replaceAll("[\\p{Cntrl}]", "");
	}
	
}
