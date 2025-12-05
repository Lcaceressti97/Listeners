package hn.com.tigo.printInvoice.create;

import java.text.ParseException;
import java.util.HashMap;
import java.util.List;

import hn.com.tigo.core.invoice.xml.jaxb.resume3.BILLLIST.BILLINFO.BILLRUN.ACCTINFO;
import hn.com.tigo.printInvoice.utils.ObjectsResume;

public class CreateResumeSp {
	public String createSp(String documentDta,final hn.com.tigo.core.invoice.xml.jaxb.resume3.BILLLIST.BILLINFO objInvoice,final HashMap<String, String> params,final boolean isExo) throws ParseException {
		String titleResume=ObjectsResume.getTitleResume(objInvoice,params);
		
		String nameCLient=objInvoice.getBILLRUN().get(0).getCUSTOMINFO().getCUSTNAME().getFULLNAME();
    	if(nameCLient.length()>45) {
    		nameCLient=nameCLient.substring(0, 45);
    	}
    	String address=objInvoice.getBILLRUN().get(0).getACCTPROP().get(0).getADDRESSTYPE().getADDR1();
    	if(address.length()>45) {
    		address=address.substring(0, 45);
    	}
    	String plans=ObjectsResume.getPlans(objInvoice);
    	String detailsPlans=ObjectsResume.getDetailsPlans(objInvoice,params,isExo);
    	List<ACCTINFO> subsObj = objInvoice.getBILLRUN().get(0).getACCTINFO();
    	String tableSubs="";
    	if(subsObj.size()<74){ 
    		tableSubs="1  &R\r\n   "+titleResume+"\r\n";
    		tableSubs+=ObjectsResume.getSubs(objInvoice,1,subsObj.size(),params);
	   	}else {
	   		// MOSTRAR ENTONCES LA PRIMERA PAGINA
	   		tableSubs="1  &R\r\n   "+titleResume+"\r\n";
	   		tableSubs+=ObjectsResume.getSubs(objInvoice,1,74,params);
	   		int paginasCompletas = (int) ((subsObj.size())-74)/74;
	   		if(paginasCompletas<1) {
	   			tableSubs+="1  &R\r\n   "+titleResume+"\r\n";
	   			tableSubs+=ObjectsResume.getSubs(objInvoice,75,subsObj.size(),params);
	   		}else {
	   			int restoRegistros = subsObj.size()-((paginasCompletas*74)+74);
	       		int contRegistros=74;
	       		int finRegistrosPagina=0;
	       		for (int i = 0; i < paginasCompletas; i++) {
	       			     tableSubs+="1  &R\r\n   "+titleResume+"\r\n";
	         			 finRegistrosPagina=contRegistros+74;
	         			 tableSubs+=ObjectsResume.getSubs(objInvoice,contRegistros+1,finRegistrosPagina,params);
	         			 contRegistros+=74;
	          		}
	       		if(restoRegistros>0) {
	       			   tableSubs+="1  &R\r\n   "+titleResume+"\r\n";
		       			// CUANTOS QUEDAN
		       			finRegistrosPagina+=restoRegistros;
		       			tableSubs+=ObjectsResume.getSubs(objInvoice,contRegistros+1,finRegistrosPagina,params);
		       		}
	   		}
	   	}
    	tableSubs+=ObjectsResume.getTotalSubs(objInvoice,params);
    	
    	// SI HAY TABLA CON MINUTOS Y PLANES INT Y VOZ
    	String dataPage3Min = ObjectsResume.getObjectPage3Minutos(objInvoice);
    	
    	String dataPage3Voz = ObjectsResume.getObjectPage3Voz(objInvoice);
    	
    	String dataPage3Int = ObjectsResume.getObjectPage3PlansInt(objInvoice);
        
        String minutosPlanes="1  @R\r\n   "+titleResume+"\r\n";
        
        
        if(dataPage3Min.length()>0) {
        	minutosPlanes+=dataPage3Min+"\r\n";
        }
        
        if(dataPage3Voz.length()>0) {
        	minutosPlanes+=dataPage3Voz+"\r\n \r\n";
        }
        
        if(dataPage3Int.length()>0) {
        	minutosPlanes+=dataPage3Int;
        }
        
		return String.format(documentDta,titleResume
				,nameCLient,address,"",plans,detailsPlans
				,tableSubs,minutosPlanes);
	}
}
