package hn.com.tigo.printInvoice.create;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.printInvoice.dto.DeptoMuniDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistFileDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistPrintDTO;
import hn.com.tigo.printInvoice.manager.PrintInvoiceManager;
import hn.com.tigo.printInvoice.utils.ObjectsList;

public class CreateListNormalSP {
	
	HashMap<String, String> params= null;
	
	public CreateListNormalSP(final HashMap<String, String> params) {
		this.params=params;
	}

	public String createListNormalSP(final String cycle,final List<ListenerDistPrintDTO> lista,final String localidad, final String companyCategory) {
		Date objDate = new Date();
		String strDateFormat = "dd/MM/YY";
		String strHourFormat = "hh:mm:ss";
		SimpleDateFormat objSDF1 = new SimpleDateFormat(strDateFormat);
		SimpleDateFormat objSDF2 = new SimpleDateFormat(strHourFormat);
		String initDoc="%!\r\n(acuse.jdt) STARTLM\r\n";
		String company=this.params.get("COMPANY_LIST_NO_DIR_NORMAL_PRINTINVOICE");
		if("2".equalsIgnoreCase(companyCategory)) {
			company=this.params.get("COMPANY2_LIST_NO_DIR_NORMAL_PRINTINVOICE");
		}
		String depto="FRANCISCO MORAZÁN";
		String muni="TEGUCIGALPA";	
		if("02".equalsIgnoreCase(localidad)) {
			depto="CORTES";
			muni="SAN PEDRO SULA";	
		}
		if("03".equalsIgnoreCase(localidad)) {
			depto="ATLÁNTIDA";
			muni="CEIBA";	
		}
		String fecha="Fec:"+objSDF1.format(objDate);
		String hora="Hora: "+objSDF2.format(objDate);
		String programa="CBS";
		String periodo=cycle.substring(4,6)+" "+cycle.substring(0,4)+" Ciclo: "+cycle.substring(6,8);
		String titulos="";

		titulos+="1 "+company+" Pagina: _PAG";//ObjectsList.spaceTwoColumns("1 "+company,"Pagina: _PAG");
		titulos+=ObjectsList.spaceTwoColumns("  "+depto,fecha);
		titulos+=ObjectsList.spaceTwoColumns("  "+muni,hora);
		titulos+=ObjectsList.spaceTwoColumnProgram("  Programa: "+programa,"Reporte de Impresion de Facturas");
		titulos+="  Periodo: "+periodo+"\r\n";
		titulos+="  -------------------------------------------------------------------------------------------------------------\r\n  Cliente                                                                        Facturas Impresas\r\n  -------------------------------------------------------------------------------------------------------------\r\n";
		int i=0;
		String pages="";
		int pagNum=1;
		pages+=titulos.replace("_PAG",String.format("%1$4s", pagNum));
		for (ListenerDistPrintDTO listenerDistPrintDTO : lista) {
			pages+="   "+ObjectsList.spaceThreeColumns(listenerDistPrintDTO.getAcctCode(), listenerDistPrintDTO.getName(), "1");
			i++;
			if(i==50) {
				pagNum++;
				pages+=titulos.replace("_PAG",String.format("%1$4s", pagNum))+"\r\n";
				i=0;
			}
		}
		pages+=" ---------------------------------------------Fin de Reporte---------------------------------------------------\r\n";
		return initDoc+pages;
	}
	
	public String createListEnBlanco(final String cycle,final List<ListenerDistPrintDTO> lista,final String localidad,final String companyCategory) {
		Date objDate = new Date();
		String strDateFormat = "dd/MM/YY";
		String strHourFormat = "hh:mm:ss";
		SimpleDateFormat objSDF1 = new SimpleDateFormat(strDateFormat);
		SimpleDateFormat objSDF2 = new SimpleDateFormat(strHourFormat);
		String initDoc="%!\r\n(reportep.jdt) STARTLM\r\n";
		String depto="FRANCISCO MORAZÁN";
		String muni="TEGUCIGALPA";	
		String company=this.params.get("COMPANY_LIST_NO_DIR_NORMAL_PRINTINVOICE");
		if("2".equalsIgnoreCase(companyCategory)) {
			company=this.params.get("COMPANY2_LIST_NO_DIR_NORMAL_PRINTINVOICE");
		}
		if("02".equalsIgnoreCase(localidad)) {
			depto="CORTES";
			muni="SAN PEDRO SULA";	
		}
		if("03".equalsIgnoreCase(localidad)) {
			depto="ATLÁNTIDA";
			muni="CEIBA";	
		}
		String fecha="Fecha: "+objSDF1.format(objDate);
		String hora="Hora: "+objSDF2.format(objDate);
		String titulos="1 "+company+" "+fecha + "\r\n Programa: CBS                                                                             "+hora+"\r\n";
		String periodo=cycle.substring(4,6)+" "+cycle.substring(0,4)+" Ciclo: "+cycle.substring(6,8);
		titulos+="                 Listado de Clientes Facturados No Impresos por Dirección en Blanco        Pagina: ____PAG\r\n                                          "+periodo+"\r\n  Localidad: "+depto+"\r\n";
		titulos+=" *--------------------------------------------------------------------------------------------------------*\r\n Cliente    Anexo      Teléfono Nombre                               Grupo              Código Postal Corr. ";
		int i=0;
		int j=0;
		String pages="";
		int pagNum=1;
		pages+=titulos.replace("____PAG",String.format("%1$7s", pagNum));
		for (ListenerDistPrintDTO listenerDistPrintDTO : lista) {
			String departamento="00";
			String municipio="00";
			if(listenerDistPrintDTO.getDepto()!=null) {
				departamento=listenerDistPrintDTO.getDepto();
			}
			if(listenerDistPrintDTO.getMuni()!=null) {
				municipio=listenerDistPrintDTO.getMuni();
			}
			pages+=" "+ObjectsList.spaceSevenColumns2(listenerDistPrintDTO.getAcctCode(), listenerDistPrintDTO.getAcctCode(), listenerDistPrintDTO.getTel(), listenerDistPrintDTO.getName(), "", departamento,municipio, String.format("%1$5s", listenerDistPrintDTO.getFileName().replace("SP","").replace(".DTA","").replace("-F", "")));
			
			i++;
			if(i==50) {
				pagNum++;
				pages+=titulos.replace("_PAG",String.format("%1$4s", pagNum))+"\r\n";
				i=0;
			}
			j++;
		}
		pages+=" 0           Total clientes:    "+String.format("%1$8s", j)+"      Total Anexos..:      \r\n";
		return initDoc+pages;
	}
	
	public String createAcuses(final String cycle,final List<ListenerDistPrintDTO> lista,final String localidad,PrintInvoiceManager manager,InvoiceUtils utils) throws Exception {
		String initDoc="%!\r\n(acuse.jdt) STARTLM\r\n";
		String titulos="1\r\n                                  Telefonia Celular S.A. (CELTEL)\r\n                                  COMPROBANTE DE ENTREGA\r\n+                                 ______________________\r\n";
		String finAcuse="0 Anexo(s):             1      Ruta:\r\n0 Factura(s) Entregadas:  Si [ ]\r\n0 Titular [ ] Familiar[ ] Empleado/Compañero[ ] Porch[ ]Bajo la Puerta[ ]Buzón[ ]\r\n0 Observaci¢n de Entrega: _______________________________________________________\r\n0 Factura(s) Entregadas:  No [ ]  Motivo Devolución:_____________________________\r\n0 Fec. Admisión Mensajero:____________ Fec. Ent. al Consumidor:____________\r\n0 Nombre Mensajero:________________________Observaciones:________________________\r\n0--------------------------------------------------------------------------------\r\n";
		String acuses="";
		String cycleNum=cycle.substring(6,8);
		int i=0;
		for (ListenerDistPrintDTO listenerDistPrintDTO : lista) {
			String address=listenerDistPrintDTO.getAddress();
			if(address.length()>54) {
				address=listenerDistPrintDTO.getAddress().substring(0, 54);
			}
			DeptoMuniDTO deptoMuni = manager.getDeptoMuni(listenerDistPrintDTO.getDepto(), listenerDistPrintDTO.getMuni());
			String nombreDepto = deptoMuni.getDepto();
			String nombreMuni = deptoMuni.getMuni();
			String acuse=titulos+"0 Cliente: "+listenerDistPrintDTO.getAcctCode()+" "+listenerDistPrintDTO.getName()+"\r\n";
			if(deptoMuni.getDepto()==null) {
				nombreDepto="";
			}
			if(deptoMuni.getMuni()==null) {
				nombreMuni="";
			}
			acuse+="  "+String.format("%1$-54s", "Grupo..:")+" "+"Corr."+String.format("%1$6s",listenerDistPrintDTO.getFileName().replace("SP","").replace(".DTA","").replace("-F", "")).replace(" ","0")+" Ciclo: "+cycleNum+"\r\n";
			acuse+="  "+String.format("%1$-37s", "Localidad: "+nombreDepto)+" SubLocalidad: "+nombreMuni+"\r\n";
			acuse+="  Dirección:"+String.format("%1$-63s", "")+"\r\n             "+address+"\r\n"+finAcuse;
			acuses+=acuse;
		}
		return initDoc+acuses;
	}
	
	public String createListAnexos(final String cycle,final List<ListenerDistPrintDTO> lista,final String localidad,PrintInvoiceManager manager,InvoiceUtils utils,final String companyCategory) throws Exception {
		Date objDate = new Date();
		String strDateFormat = "dd/MM/YY";
		String strHourFormat = "hh:mm:ss";
		SimpleDateFormat objSDF1 = new SimpleDateFormat(strDateFormat);
		SimpleDateFormat objSDF2 = new SimpleDateFormat(strHourFormat);
		String initDoc="%!\r\n(reportep.jdt) STARTLM\r\n";
		String depto="FRANCISCO MORAZÁN";
		String muni="TEGUCIGALPA";	
		if("02".equalsIgnoreCase(localidad)) {
			depto="CORTES";
			muni="SAN PEDRO SULA";	
		}
		if("03".equalsIgnoreCase(localidad)) {
			depto="ATLÁNTIDA";
			muni="CEIBA";	
		}
		String company=this.params.get("COMPANY_LIST_NO_DIR_NORMAL_PRINTINVOICE");
		if("2".equalsIgnoreCase(companyCategory)) {
			company=this.params.get("COMPANY2_LIST_NO_DIR_NORMAL_PRINTINVOICE");
		}
		String fecha="Fecha: "+objSDF1.format(objDate);
		String hora="Hora: "+String.format("%1$9s", objSDF2.format(objDate));
		String titulos= "1 "+company+" "+fecha +"\r\n"+ " Programa: CBS                                                                             "+hora+"\r\n";
		String periodo=cycle.substring(4,6)+" "+cycle.substring(0,4)+" Ciclo: "+cycle.substring(6,8);
		String cycleNum=cycle.substring(6,8);
		titulos+="                Listado de Clientes Facturados Detalle Cuentas Facturacion                 Pagina: ____PAG\r\n                                             "+periodo+"\r\n Localidad:"+depto+"\r\n";
		titulos+=" *--------------------------------------------------------------------------------------------------------*\r\n Cliente         Anexo Teléfono Nombre                              Grupo               Código Postal Corr.\r\n";
		int i=0;
		int j=0;
		String pages="";
		int pagNum=1;
		pages+=titulos.replace("____PAG",String.format("%1$7s", pagNum));
		for (ListenerDistPrintDTO listenerDistPrintDTO : lista) {
				i++;
				String departamento="00";
				String municipio="00";
				if(listenerDistPrintDTO.getDepto()!=null) {
					departamento=listenerDistPrintDTO.getDepto();
				}
				if(listenerDistPrintDTO.getMuni()!=null) {
					municipio=listenerDistPrintDTO.getMuni();
				}
				pages+=" "+ObjectsList.spaceSevenColumns(listenerDistPrintDTO.getAcctCode(), listenerDistPrintDTO.getAcctCode(), listenerDistPrintDTO.getTel(), listenerDistPrintDTO.getName(), "", departamento,municipio,String.format("%1$5s", listenerDistPrintDTO.getFileName().replace("SP","").replace(".DTA","").replace("-F", "")));
			
				i++;
				if(i==50) {
					pagNum++;
					pages+=titulos.replace("____PAG",String.format("%1$7s", pagNum))+"\r\n";
					i=0;
				}
				
			j++;	
		}
		
		pages+=" 0           Total clientes:    "+String.format("%1$8s", j)+"      Total Anexos..:    "+String.format("%1$8s", j)+"\r\n";
		return initDoc+pages;
	}
	
	public String createListResumenByClient(final String cycle,final List<ListenerDistPrintDTO> lista,final String localidad) throws Exception {
		Date objDate = new Date();
		String strDateFormat = "dd/MM/YY";
		String strHourFormat = "hh:mm:ss";
		SimpleDateFormat objSDF1 = new SimpleDateFormat(strDateFormat);
		SimpleDateFormat objSDF2 = new SimpleDateFormat(strHourFormat);
		String initDoc="%!\r\n(reportep.jdt) STARTLM\r\n";
		String depto="FRANCISCO MORAZÁN";
		String muni="TEGUCIGALPA";	
		if("02".equalsIgnoreCase(localidad)) {
			depto="CORTES";
			muni="SAN PEDRO SULA";	
		}
		if("03".equalsIgnoreCase(localidad)) {
			depto="ATLÁNTIDA";
			muni="CEIBA";	
		}
		String fecha="Fecha: "+objSDF1.format(objDate);
		String hora="Hora: "+String.format("%1$9s", objSDF2.format(objDate));
		String titulos=this.params.get("COMPANY_LIST_NO_DIR_NORMAL_PRINTINVOICE")+fecha+"\r\n Programa: CBS                                                                             "+hora+"\r\n";
		String periodo=cycle.substring(4,6)+" "+cycle.substring(0,4)+" Ciclo: "+cycle.substring(6,8);
		String cycleNum=cycle.substring(6,8);
		titulos+="                    Listado de Clientes Facturados Resumen por Cliente                     Pagina: ____PAG\r\n                                             "+periodo+"\r\n Localidad:"+depto+"\r\n";
		titulos+=" *--------------------------------------------------------------------------------------------------------*\r\n              Anexo Telefono Nombre\r\n+Cliente                                                         Usuario               Código Postal  Corr.\r\n";
		int i=0;
		int j=0;
		String pages="";
		int pagNum=1;
		String charInit=" ";
		pages+=titulos.replace("____PAG",String.format("%1$7s", pagNum));
		for (ListenerDistPrintDTO listenerDistPrintDTO : lista) {
				i++;
				String postal1="00";
       			String postal2="00";
				pages+=charInit+String.format("%1$-12s", listenerDistPrintDTO.getAcctCode())+"                                                                               "+postal1+" "+postal2+" "+cycleNum+"  "+String.format("%1$5s", listenerDistPrintDTO.getFileName().replace("SP","").replace(".DTA","").replace("-F", "")).replace(" ", "0")+"\r\n";
				pages+=ObjectsList.spaceThreeColumnsListResume(listenerDistPrintDTO.getName());
				if(i==50) {
					pagNum++;
					pages+=titulos.replace("____PAG",String.format("%1$7s", pagNum))+"\r\n";
					i=0;
				}
				j++;
				charInit = (j>0)?"0":" ";
			}
		
		pages+=" 0           Total clientes:    "+String.format("%1$8s", j)+"      Total Anexos..: "+String.format("%1$8s", j)+"\r\n";
		return initDoc+pages;
	}
}
