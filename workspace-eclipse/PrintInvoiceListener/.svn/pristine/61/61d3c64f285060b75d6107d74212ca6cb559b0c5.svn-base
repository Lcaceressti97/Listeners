package hn.com.tigo.printInvoice.create;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST.BILLINFO.BILLRUN.ACCTINFO;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.DeptoMuniDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistFileDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistPrintDTO;
import hn.com.tigo.printInvoice.dto.ListenerDistResumeXmlDTO;
import hn.com.tigo.printInvoice.manager.PrintInvoiceManager;
import hn.com.tigo.printInvoice.utils.ObjectsList;

public class CreateListResumeSP {
	
	public String createListResumeSP(final String cycle,final List<ListenerDistPrintDTO> lista,final String localidad,PrintInvoiceManager manager,InvoiceUtils utils, final long reprocess, final boolean isExo) throws PersistenceException {
		Date objDate = new Date();
		String strDateFormat = "dd/MM/YY";
		String strHourFormat = "hh:mm:ss";
		SimpleDateFormat objSDF1 = new SimpleDateFormat(strDateFormat);
		SimpleDateFormat objSDF2 = new SimpleDateFormat(strHourFormat);
		String initDoc="%!\r\n(acuse.jdt) STARTLM\r\n";
		String company="CELTEL, S.A.";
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
		String periodo=cycle.substring(4,6)+" "+cycle.substring(0,4)+" Ciclo: "+cycle.substring(6,8);// "04 2021 Ciclo: 25";
		String titulos="";

		titulos+=ObjectsList.spaceTwoColumns("1 "+company,"Pagina: _PAG");
		titulos+=ObjectsList.spaceTwoColumns("  "+depto,fecha);
		titulos+=ObjectsList.spaceTwoColumns("  "+muni,hora);
		titulos+=ObjectsList.spaceTwoColumnProgram("  Programa: "+programa,"Reporte de Impresion de Facturas");
		titulos+="  Periodo: "+periodo+"\r\n";
		titulos+="  -------------------------------------------------------------------------------------------------------------\r\n";
		titulos+="  Cliente                                                                        Facturas Impresas\r\n";
		titulos+="  -------------------------------------------------------------------------------------------------------------\r\n";
		int i=0;
		String pages="";
		int pagNum=1;
		pages+=titulos.replace("_PAG",String.format("%1$4s", pagNum));
		for (ListenerDistPrintDTO listenerDistPrintDTO : lista) {
			if(listenerDistPrintDTO.getAccounts()!=null) {
				int anexos=0;
				//String codDepar="00";
				//String codMuni="00";
				String[] accounts = listenerDistPrintDTO.getAccounts().split(",");
				for (String acct : accounts) {
					
					ListenerDistFileDTO distIndi = manager.getDistFileNormalByAcctCodeAndCycle(acct,cycle, reprocess,isExo);
					
					if(distIndi!=null) {
						anexos++;
					}
				}
				if(anexos>0) {
			
					pages+="   "+ObjectsList.spaceThreeColumns(listenerDistPrintDTO.getAcctCode(), listenerDistPrintDTO.getName(), ""+anexos);
					
					i++;
					if(i==50) {
						pagNum++;
						pages+=titulos.replace("_PAG",String.format("%1$4s", pagNum))+"\r\n";
						i=0;
					}
					
				}
			}	
		}
		pages+=" ---------------------------------------------Fin de Reporte---------------------------------------------------\r\n";
		return initDoc+pages;
	}
	
	public String createAcuses(final String cycle,final List<ListenerDistPrintDTO> lista,final String localidad,PrintInvoiceManager manager,InvoiceUtils utils, final long reprocess, final boolean isExo) throws PersistenceException {
		String initDoc="%!\r\n(acuse.jdt) STARTLM\r\n";
		String titulos="1\r\n                                  Telefonia Celular S.A. (CELTEL)\r\n                                  COMPROBANTE DE ENTREGA\r\n+                                 ______________________\r\n";
		String finAcuse="0 Anexo(s):        ANEXO_      Ruta:\r\n0 Factura(s) Entregadas:  Si [ ]\r\n0 Titular [ ] Familiar[ ] Empleado/Compañero[ ] Porch[ ]Bajo la Puerta[ ]Buzón[ ]\r\n0 Observación de Entrega: _______________________________________________________\r\n0 Factura(s) Entregadas:  No [ ]  Motivo Devolución:_____________________________\r\n0 Fec. Admisión Mensajero:____________ Fec. Ent. al Consumidor:____________\r\n0 Nombre Mensajero:________________________Observaciones:________________________\r\n0--------------------------------------------------------------------------------\r\n";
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
		String acuses="";
		String cycleNum=cycle.substring(6,8);
		
		int i=0;
		int j=0;
		String pages="";
		int pagNum=1;
		int correlativoAnterior=0;
		String nombreAnterior="";
		for (ListenerDistPrintDTO listenerDistPrintDTO : lista) {
			if(listenerDistPrintDTO.getAccounts()!=null) {
				int anexos=0;
				String[] accounts = listenerDistPrintDTO.getAccounts().split(",");
				for (String acct : accounts) {
					ListenerDistFileDTO distIndi = manager.getDistFileNormalByAcctCodeAndCycle(acct,cycle, reprocess,isExo);
					if(distIndi!=null) {
						anexos++;
					}
				}
				if(anexos>0) {
					String correlativo=String.valueOf(j+1);
					String nombre=listenerDistPrintDTO.getName();
					if(nombre.equalsIgnoreCase(nombreAnterior)) {
						correlativo=String.valueOf(correlativoAnterior);
					}else {
						correlativo= String.valueOf(correlativoAnterior-1);
					}
					String acuse=titulos+"0 Cliente: "+listenerDistPrintDTO.getAcctCode()+" "+listenerDistPrintDTO.getName()+"\r\n";
					acuse+="  "+String.format("%1$-54s", "Grupo..: "+String.format("%1$-45s",  (listenerDistPrintDTO.getAcctInfo3().length()>45)?listenerDistPrintDTO.getAcctInfo3().substring(0,45):listenerDistPrintDTO.getAcctInfo3()))+" "+"Corr."+String.format("%1$5s",correlativo.replace("-", "")).replace(" ","0")+" Ciclo: "+cycleNum+"\r\n";
					acuse+="  "+String.format("%1$-37s", "Localidad: "+depto)+" SubLocalidad: "+muni+"\r\n";
					acuse+="  Dirección:"+String.format("%1$-63s", "")+"\r\n             "+listenerDistPrintDTO.getAddress()+"\r\n"+finAcuse.replace("ANEXO_",String.format("%1$-6s", anexos));
					acuses+=acuse;
					correlativoAnterior=Integer.valueOf(correlativo);
					j++;
					nombreAnterior=listenerDistPrintDTO.getName();
					
				}
			}
		}
		return initDoc+acuses;
	}
	
	public String createListEnBlanco(final String cycle,final List<ListenerDistPrintDTO> lista,final String localidad,PrintInvoiceManager manager,final long reprocess,final boolean isExo) throws Exception {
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
		String hora="Hora: "+objSDF2.format(objDate);
		String titulos="1CELTEL, S.A.                                                                              "+fecha+"\r\n Programa: CBS                                                                             "+hora+"\r\n";
		String periodo=cycle.substring(4,6)+" "+cycle.substring(0,4)+" Ciclo: "+cycle.substring(6,8);
		titulos+="                    Listado de Clientes Facturados Detalle de Anexos                       Pagina: ____PAG\r\n                                          "+periodo+"\r\n  Localidad: "+depto+"\r\n";
		titulos+=" *--------------------------------------------------------------------------------------------------------*\r\n";
		titulos+="Cliente   Anexo    Teléfono Nombre                              Grupo               Código Postal Corr.";
		int i=0;
		int j=0;
		String pages="";
		int pagNum=1;
		int numRegistros=0;
		pages+=titulos.replace("____PAG",String.format("%1$7s", pagNum));
		for (ListenerDistPrintDTO listenerDistPrintDTO : lista) {
			if(listenerDistPrintDTO.getAccounts()!=null) {
				String[] accounts = listenerDistPrintDTO.getAccounts().split(",");
				for (String acct : accounts) {
					ListenerDistFileDTO distIndi = manager.getDistFileNormalByAcctCodeAndCycle(acct,cycle, reprocess,isExo);
					i++;
					pages+=" "+ObjectsList.spaceSevenColumns(acct, acct, distIndi.getPrimaryIdentity(), listenerDistPrintDTO.getName(), "", "00", "00", String.format("%1$5s", j));
				}

				if(i==50) {
					pagNum++;
					pages+=titulos.replace("_PAG",String.format("%1$4s", pagNum))+"\r\n";
					i=0;
				}
			}
			pages+=" 0           Total clientes:    "+i+"            Total Anexos..:    "+i+"\r\n";
		}
		return initDoc+pages;
	}
	
	public String createListAnexos(final String cycle,final List<ListenerDistPrintDTO> lista,final String localidad,PrintInvoiceManager manager,InvoiceUtils utils,final long reprocess,final boolean isExo) throws Exception {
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
		String titulos="1CELTEL, S.A.                                                                              "+fecha+"\r\n Programa: CBS                                                                             "+hora+"\r\n";
		String periodo=cycle.substring(4,6)+" "+cycle.substring(0,4)+" Ciclo: "+cycle.substring(6,8);
		String cycleNum=cycle.substring(6,8);
		titulos+="                    Listado de Clientes Facturados Detalle Cuenta Facturacion              Pagina: ____PAG\r\n                                             "+periodo+"\r\n Localidad:"+depto+"\r\n";
		titulos+=" *--------------------------------------------------------------------------------------------------------*\r\n";
		titulos+=" Cliente         Anexo Teléfono Nombre                              Grupo               Código Postal Corr.\r\n";
		int i=0;
		int j=0;
		int registros=0;
		String pages="";
		int pagNum=1;
		pages+=titulos.replace("____PAG",String.format("%1$7s", pagNum));
		int globalAnexos=0;
		String correlativoAnterior="";
		String nombreAnterior="";
		for (ListenerDistPrintDTO listenerDistPrintDTO : lista) {
			int anexos=0;
			if(listenerDistPrintDTO.getAccounts()!=null) {	
				String[] accounts = listenerDistPrintDTO.getAccounts().split(",");
				for (String acct : accounts) {
					ListenerDistFileDTO distIndi = manager.getDistFileNormalByAcctCodeAndCycle(acct,cycle, reprocess,isExo);
					if(distIndi!=null) {
						String correlativo=String.valueOf(registros+1);
						i++;
						anexos++;
						globalAnexos++;
						registros++;
						//ListenerDistResumeXmlDTO dtoHijo = manager.getXmlByCuentaAndCycle(distIndi.getAcctCode(),cycle);
						//BILLINFO objBillNormal = utils.getResultNormal(dtoHijo.getXml());
						//String nombreDepto=objBillNormal.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getADDR3();
						//String nombreMuni=objBillNormal.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getADDRESSTYPE().getZONE();
						// BUSCAR SUS CODIGOS Y TRAERLOS
						//DeptoMuniDTO deptoMuni = manager.getDeptoMuni(nombreDepto, nombreMuni);
						String codDepar="00";
						String codMuni="00";
						if(distIndi.getDepto()!=null) {
							codDepar=distIndi.getDepto();
						}
						if(distIndi.getMuni()!=null) {
							codMuni=distIndi.getMuni();
						}
						pages+=" "+ObjectsList.spaceSevenColumns(distIndi.getAcctCode(), distIndi.getAcctCode(), distIndi.getPrimaryIdentity(), listenerDistPrintDTO.getName(),String.format("%1$-19s",  (listenerDistPrintDTO.getAcctInfo3().length()>19)?listenerDistPrintDTO.getAcctInfo3().substring(0,19):listenerDistPrintDTO.getAcctInfo3()), codDepar, codMuni, String.format("%1$5s",correlativo ).replace(" ", "0"));
						if(i==50) {
							pagNum++;
							pages+=titulos.replace("____PAG",String.format("%1$7s", pagNum))+"\r\n";
							i=0;
						}
					}
				}
			}
			if(anexos>0) {
				j++;
			}
		}
		
		pages+=" 0           Total clientes:    "+String.format("%1$8s", j)+"      Total Anexos..: "+String.format("%1$8s", globalAnexos)+"\r\n";
		return initDoc+pages;
	}
	
	// Resumen por Cliente
	public String createListResumenByClient(final String cycle,final List<ListenerDistPrintDTO> lista,final String localidad,PrintInvoiceManager manager,InvoiceUtils utils, final long reprocess,final boolean isExo) throws Exception {
		Date objDate = new Date();
		String strDateFormat = "dd/MM/YY";
		String strHourFormat = "hh:mm:ss";
		SimpleDateFormat objSDF1 = new SimpleDateFormat(strDateFormat);
		SimpleDateFormat objSDF2 = new SimpleDateFormat(strHourFormat);
		String initDoc="%!\r\n(reportep.jdt) STARTLM\r\n";
		String depto="FRANCISCO MORAZÁN";
		//String muni="TEGUCIGALPA";	
		if("02".equalsIgnoreCase(localidad)) {
			depto="CORTES";
			//muni="SAN PEDRO SULA";	
		}
		if("03".equalsIgnoreCase(localidad)) {
			depto="ATLÁNTIDA";
			//muni="CEIBA";	
		}
		String fecha="Fecha: "+objSDF1.format(objDate);
		String hora="Hora: "+String.format("%1$9s", objSDF2.format(objDate)); // 15
		String titulos="1CELTEL, S.A.                                                                              "+fecha+"\r\n Programa: CBS                                                                             "+hora+"\r\n";
		String periodo=cycle.substring(4,6)+" "+cycle.substring(0,4)+" Ciclo: "+cycle.substring(6,8);
		String cycleNum=cycle.substring(6,8);
		titulos+="                    Listado de Clientes Facturados Resumen por Cliente                     Pagina: ____PAG\r\n                                             "+periodo+"\r\n Localidad:"+depto+"\r\n";
		titulos+=" *--------------------------------------------------------------------------------------------------------*\r\n";
		titulos+=" Cliente      Nombre                                       Anexos Grupo               Pag  Cód Postal Corr.\r\n";
		//+Cliente                                                         Usuario               Código Postal  Corr.
		int i=0;
		int j=0;
		String pages="";
		int pagNum=1;
		String charInit=" ";
		int globalPag=0;
		int globalAnexos=0;
		pages+=titulos.replace("____PAG",String.format("%1$7s", pagNum));
		int correlativoAnterior=0;
		String nombreAnterior="";
		for (ListenerDistPrintDTO listenerDistPrintDTO : lista) {
			if(listenerDistPrintDTO.getAccounts()!=null) {	
				int anexos=0;
				int numPages=0;
				String codDepar="00";
				String codMuni="00";
				/*if(deptoMuni.getDepto()!=null) {
					codDepar=deptoMuni.getDepto();
				}
				if(deptoMuni.getMuni()!=null) {
					codMuni=deptoMuni.getMuni();
				}*/
				//String nombreMuni=responseResume.getBILLRUN().get(0).getACCTINFO().get(0).getADDRESSTYPE().getZONE();
				String[] accounts = listenerDistPrintDTO.getAccounts().split(",");
				for (String acct : accounts) {
					ListenerDistFileDTO distIndi = manager.getDistFileNormalByAcctCodeAndCycle(acct,cycle, reprocess,isExo);
					if(distIndi!=null) {
						anexos++;
						globalAnexos++;
						numPages+=distIndi.getPagNum();
						globalPag+=distIndi.getPagNum();
					}
				}
				if(anexos>0) {
					i++;
					String correlativo=String.valueOf(j+1);
					String nombre=listenerDistPrintDTO.getName();
					if(nombre.equalsIgnoreCase(nombreAnterior)) {
						correlativo=String.valueOf(correlativoAnterior);
					}else {
						correlativo= String.valueOf(correlativoAnterior-1);
					}
					pages+=charInit+String.format("%1$-12s", listenerDistPrintDTO.getAcctCode())+" "+String.format("%1$-44s",(nombre.length()>44)?nombre.substring(0,44):nombre)+" "+String.format("%1$-6s", anexos)+" "+String.format("%1$-19s",  (listenerDistPrintDTO.getAcctInfo3().length()>19)?listenerDistPrintDTO.getAcctInfo3().substring(0,19):listenerDistPrintDTO.getAcctInfo3())+" "+String.format("%1$-4s", numPages)+"    "+codDepar+" "+codMuni+"  "+String.format("%1$5s",correlativo.replace("-", "") ).replace(" ", "0")+"\r\n";
					correlativoAnterior=Integer.valueOf(correlativo);
					if(i==50) {
						pagNum++;
						pages+=titulos.replace("____PAG",String.format("%1$7s", pagNum))+"\r\n";
						i=0;
					}
					j++;
					nombreAnterior=listenerDistPrintDTO.getName();
				}	
			}
		}
		pages+=" 0       Total clientes: "+String.format("%1$-6s", j)+"              Total Anexos: "+String.format("%1$-6s", globalAnexos)+"      Total Páginas: "+String.format("%1$-8s", globalPag)+"\r\n";
		return initDoc+pages;
	}
	
}
