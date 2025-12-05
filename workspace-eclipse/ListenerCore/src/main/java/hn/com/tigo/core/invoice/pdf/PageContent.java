/**
 * Class PageContent.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import java.awt.Color;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.swing.text.StyleConstants.FontConstants;
import javax.xml.bind.JAXBException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import hn.com.tigo.core.invoice.pdf.structure.Calls;
import hn.com.tigo.core.invoice.pdf.structure.Customers;
import hn.com.tigo.core.invoice.pdf.structure.DataInvoice;
import hn.com.tigo.core.invoice.pdf.structure.Roaming;
import hn.com.tigo.core.invoice.pdf.structure.RoamingNav;
import hn.com.tigo.core.invoice.pdf.structure.SumConsumeDetail;
import hn.com.tigo.core.invoice.pdf.structure.SumConsumeSpecific;
import hn.com.tigo.core.invoice.pdf.structure.ValuePay;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.ARTRANS;
import hn.com.tigo.core.pdfbox.Paragraph;
import hn.com.tigo.core.pdfbox.Shapes;
import hn.com.tigo.core.pdfbox.StructureText;

public class PageContent {

	private final InvoiceUtils utils;
	public Color colorTigo = Color.getHSBColor(0.5867769f, 1f, 0.4745098f);
	public Color colorTurquoise = Color.getHSBColor(0.81f, 0.77f, 0.93f);
	
	public PageContent(final InvoiceUtils utils) {
		this.utils = utils;
	}

	/**
	 * The header page invoice calls detail 200012059077
	 * 
	 * @param value
	 * @param dateInvoiceInformation
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	public void firstPageContent(PDDocument document, PDPageContentStream contentStream, PDPage page, final ValuePay value, 
			final DataInvoice dateInvoiceInformation, final Customers customersInformation, final ResumenInformation coustumer,
			final PlanTableDetail detail, final BILLINFO objBill, final String deadLine, final String invoiceInit, final String invoiceEnd) throws FileNotFoundException, IOException {
		float newY = coustumer.fullName(document, contentStream, page, customersInformation.getFullName());
		newY = newY - 13;
		if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			coustumer.costumerInformations(document, contentStream, page, "Número de celular:", customersInformation.getCellPhoneNumber(), 16, newY);
		} else if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			coustumer.costumerInformations(document, contentStream, page, "Número de celular:", customersInformation.getCellPhoneNumber(), 16, newY);
		} else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())) {
			coustumer.costumerInformations(document, contentStream, page, "Número de celular:", customersInformation.getCellPhoneNumber(), 16, newY);
		} else {
			coustumer.costumerInformations(document, contentStream, page, "Número de cuenta:", customersInformation.getCellPhoneNumber(), 16, newY);
		}
		newY = newY-10;
		coustumer.costumerInformations(document, contentStream, page, "RTN/Número de Identidad:", customersInformation.getRtn(), 16, newY);
		newY = newY-10;

		coustumer.costumerInformations(document, contentStream, page, "Correo Electronico:", customersInformation.getEmail(), 16, newY);
		newY = newY-10;
		System.out.println(customersInformation.getAddres());
		coustumer.costumerInformations(document, contentStream, page, "Dirección:", customersInformation.getAddres(), 16, newY);
		
		coustumer.titleFactInfo(document, contentStream, page, "Datos de tu Factura y Fecha de pago:");
		coustumer.payDayLimit(document, contentStream, page, dateInvoiceInformation.getPaydayLimit());
		
		coustumer.dateOfIssue(document, contentStream, page, "Fecha de Emisión:", dateInvoiceInformation.getDateOfIssue());
		coustumer.InvoiceDataAndDate(document, contentStream, page, "N° de Factura:", dateInvoiceInformation.getBillNumber(), 16, 630);
		coustumer.InvoiceDataAndDate(document, contentStream, page, "Periodo Facturado:", dateInvoiceInformation.getBilledPeriod(), 16, 620);
		coustumer.InvoiceDataAndDate(document, contentStream, page, "CAI:", dateInvoiceInformation.getCai(), 16, 610);

		coustumer.titleValTot(document, contentStream, page, "Valor total a pagar:", 355f, 682f, 100f);
		 
		coustumer.payValue(document, contentStream, page, value.getValue(), 490, 652, 405); 
		coustumer.basicPlanCharge1(document, contentStream, page, "*Consumo del mes", value.getTotalUSD());
		coustumer.additionalChargesAndTaxes1(document, contentStream, page, "Impuestos", value.getTaxes());
		
		detail.planSubTotalDescription(document, contentStream, page, objBill, this.utils);
		detail.planTotalSubDescription(document, contentStream, page,
						"$" + utils.space(String.valueOf(utils.formatAmount(detail.getTotalPrecioSinIva())),
								17 - String
										.valueOf(utils.formatAmount(
												this.utils.roundOutDecimal(detail.getTotalPrecioSinIva(), 2)))
										.length()),
						"$                               0.00",
						"$ " + utils.formatAmount(
								this.utils.roundOutDecimal(detail.getTotalPrecioSinIva() - detail.getDescuento(), 2)),
						utils);
		detail.planTotalDescription(document, contentStream, page, objBill, this.utils, detail);
///////////////////////////////////////////////////test ini
		footerWriter(document, contentStream, page, coustumer,objBill);
//		coustumer.titleFooter(document, contentStream, page, "Datos del Adquiriente exonerado");
//		try {
//			if (!"E".equalsIgnoreCase(
//					objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
//				coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta:");
//				coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados:");
//				coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico:");
//			} else {
//				if ("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
//					if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
//						coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta:");
//						coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados:");
//						coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico: " + objBill.getBILLRUN()
//										.get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().replace("~", ""));
//					}
//				} else {
//					if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
//						if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1()
//								.split("~").length > 1) {
//							coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta: " + objBill.getBILLRUN().get(0)
//							.getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[0]);
//							coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados: "
//											+ objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP()
//													.getACCOUNTINFO1().split("~")[1]);
//							coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico:");
//						}
//					}
//				}
//			}
//		} catch (Exception e) {
//			coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta:");
//			coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados:");
//			coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico:");
//		}
//		
//		coustumer.titleAgricuGanader(document, contentStream, page, "Número identificativo del Registro de la Secretaria de Estado");
//		coustumer.titleAgricuGanader2(document, contentStream, page, "en el Despacho de Agricultura y Ganaderúa");
//		coustumer.titleTypeFact(document, contentStream, page, "Original: Cliente | Copia: Obligado Tributario Emisor");
//		coustumer.titleLegendUP(document, contentStream, page, "Puedes efectuar tus pagos en:");
//		coustumer.titleGeneric(document, contentStream, page, "micuenta.tigo.com.hn", prozaLibre, 6, 0, 0, 1, 400, 85);
//
//		coustumer.titleGeneric(document, contentStream, page, "También en los siguientes bancos:", prozaLibre, 7, 0, 0,1, 384, 63);
//
//		coustumer.titleGeneric(document, contentStream, page, "Ficohsa | Bac-Credomatic | Atlantida | Promerica | Banhcafe | Banpaís",
//		        prozaLibre, 7, 0.5867769f, 1f, 0.4745098f, 320, 45);
//		coustumer.titleGeneric(document, contentStream, page, "| Coop. Sagrada Familia | Davivienda | Banco de Occidente",
//		        prozaLibre, 7, 0.5867769f, 1f, 0.4745098f, 335, 38);
///////////////////////////////////////////////////test
		if ("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			coustumer.deadLineNav(document, contentStream, page, deadLine);
			coustumer.rangeIncoice(document, contentStream, page, "Del " + invoiceInit + " al " + invoiceEnd);
		} else {
			coustumer.deadLine(document, contentStream, page, deadLine);
			coustumer.rangeIncoice(document, contentStream, page, "Del " + invoiceInit + " al " + invoiceEnd);
		}
	}

	/**
	 * método encargado crear el contenido de la plantilla del balance
	 * 
	 * @param value
	 * @param dateInvoiceInformation
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	public void statusPageContent(PDDocument document, PDPageContentStream contentStream, PDPage page, final ValuePay value, 
			final DataInvoice dateInvoiceInformation, final Customers customersInformation, final ResumenInformation coustumer,
			final PlanTableDetail detail, final BILLINFO objBill, final String deadLine, final String invoiceInit,
			final String invoiceEnd, String ajusteTexto, int img, int esc, int parr, HashMap<String, Double> mapa) throws FileNotFoundException, IOException {

		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		PDType0Font prozaLibreL = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Regular.ttf"));
		//variables del balance
		DecimalFormat formato = new DecimalFormat("0.00");
		ArrayList<Double> cargos = new ArrayList<>();
		cargos = coustumer.getCargos(objBill);

		Double saldoAnterior = Double.parseDouble(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getPREVBALANCE());
		//Double pago1 = Double.parseDouble(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT());
		Double pago1 = 0.0;
		if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getARTRANS().isEmpty()) {
			for (ARTRANS map : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getARTRANS()) {
				if (map.getDESC().toLowerCase().contains("payment")) {
					pago1 += Double.parseDouble(map.getTRANSAMT());
				}
			}
		} else
			pago1 = 0.0; 
			
		//Double.parseDouble(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT());
		Double pago = Math.abs(pago1);// su pago gracias pendiente
		//Double cargosServicios = cargos.get(0);// los disp que no son C_SPEC_RENTAL
		Double cargosEquipo = cargos.get(2);// C_SPEC_RENTAL
		Double financiamiento = cargos.get(3);// C_SPEC_RENTAL
		
		//Variables del estado de cuenta mensual
		Double cargoMensual = cargos.get(4);// L[inea disp C_VOICE_PLAN_SERVICE 
		Double consumoAdic = cargos.get(5); // consumos adicionales
		Double incluidoVoz = cargos.get(6);// Incluido voz
		Double descuento = cargos.get(1);// descuento el que esta en la parte del centro
		Double cargosServicios = cargos.get(0) + descuento;// los disp que no son C_SPEC_RENTAL cargos y servicios
		Double cargosServiciosSinDesc = cargos.get(0);// los disp que no son C_SPEC_RENTAL
		//Double total2 = cargoMensual + consumoAdic + incluidoVoz + descuento;
		Double total2 = cargos.get(7) 
				+ cargos.get(8) 
				+ cargos.get(9) 
				+ cargos.get(10) 
				+ cargos.get(11) 
				+ cargos.get(12) 
				+ cargos.get(13) 
				+ descuento ;

		Double total3 = 0.00;
		String total3String = "";
		String signo = "";
		String ajusteTexto1 = "";
		Double totalTest = 0.00;

		for (String nombre : mapa.keySet()) {
			Double precio = mapa.get(nombre);
			total3 += precio;
			signo += "$" + "\n";
			int indiceSigno = nombre.indexOf('*');
			ajusteTexto1 += nombre.substring(indiceSigno + 1) + "\n";
			total3String += formato.format(mapa.get(nombre)) + "\n";
			totalTest += (mapa.get(nombre)) < 0.00 ? mapa.get(nombre) : 0.00;
		}

		//pago = Math.abs(pago - totalTest + descuento);// su pago gracias, ARCREDIT - ajustes(creditos y debitos) + losNegativosDISPCategory 
		//Double ajuste = cargos.get(1) + total3;///////////////////////////////////////////////////////////////////////////////////
		Double ajuste = total3;
		Double totalPagar1 = saldoAnterior + pago1 + cargosServicios + cargosEquipo + financiamiento + ajuste;
		
		// Header
		float yi = coustumer.fullName2(document, contentStream, page, customersInformation.name(objBill)) - 14f;

		String subscriber[] = customersInformation.getSubscriber(objBill).split(",");
		coustumer.costumerInformationsBalance(document, contentStream, page, subscriber[0], subscriber[1], 16, yi);
		yi = yi - 10f;
		coustumer.InvoiceDataAndDate(document, contentStream, page, "Fecha de corte:", dateInvoiceInformation.getCyclePeriod(), 16, yi);
		coustumer.notes(document, contentStream, page, "*No representa documento fiscal", 320, 713);

		// balance
		coustumer.titleFactInfo(document, contentStream, page, "BALANCE");
		coustumer.subtitlePayDayLimit(document, contentStream, page, dateInvoiceInformation.getCycleLimit());

		// saldo anterior
		coustumer.descriptionBalance(document, contentStream, page, "Saldo", 15, 650, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "Anterior", 15, 638, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "$ " + formato.format(saldoAnterior), 15, 580, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "-", 70, 580, 18, 18, "b", 2);
		
		// su pago
		coustumer.descriptionBalance(document, contentStream, page, "Su pago", 85, 650, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "Gracias", 85, 638, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "$ " + formato.format(pago), 85, 580, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.titleFactInfo2(document, contentStream, page, "+", 140, 580, 13, false);
		
		// cargos y servicios
		coustumer.descriptionBalance(document, contentStream, page, "Cargos y", 160, 650, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "Servicios", 160, 638, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "$ " + formato.format(cargosServicios), 160, 580, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.titleFactInfo2(document, contentStream, page, "+", 220, 580, 13, false);
		
		// cargos por equipo
		coustumer.descriptionBalance(document, contentStream, page, "Cuota", 238, 650, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "Equipo", 238, 638, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "$ " + formato.format(cargosEquipo), 241, 580, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.titleFactInfo2(document, contentStream, page, "+", 300, 580, 13, false);
		
		// financiamientos
		coustumer.descriptionBalance(document, contentStream, page, "Cuota", 295, 650, 100, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "Financiamientos", 295, 638, 100, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "$ " + formato.format(financiamiento), 310, 580, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		
		if (ajuste > 0) {
			coustumer.titleFactInfo2(document, contentStream, page, "+", 390, 578, 13, false);
		} else {
			coustumer.descriptionBalance(document, contentStream, page, "-", 390, 578, 18, 18, "b", 2);
		}
		//coustumer.titleFactInfo2(document, contentStream, page, "-",420,580,13,false);
		
		// Ajustes
		coustumer.descriptionBalance(document, contentStream, page, "Equipo y Ajustes", 392, 650, 100, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "Administrativos", 392, 638, 100, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "$ " + formato.format(Math.abs(ajuste)), 424, 580, 50, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.titleFactInfo2(document, contentStream, page, "=", 505, 580, 13, false);
		
		// Total a pagar
		coustumer.descriptionBalance(document, contentStream, page, "Total a", 520, 650, 40, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "Pagar", 520, 638, 40, InvoiceConstantListener.tenGeneral, "b", 2);
		coustumer.descriptionBalance(document, contentStream, page, "$ " + formato.format(totalPagar1).replaceAll("\\n", ""), 520, 580, 50, InvoiceConstantListener.tenGeneral, "b", 2);

		// header
		coustumer.titleFactInfo2(document, contentStream, page, "Cargos y Servicios Tigo", 36, 510, 11, false);
		coustumer.titleFactInfo2(document, contentStream, page, "Importe con ISV", 267, 510, 11, false);
		coustumer.titleFactInfo2(document, contentStream, page, "Descuento", 393, 510, 11, false);
		coustumer.titleFactInfo2(document, contentStream, page, "Total", 518, 510, 11, false);
		
		// cargoMensual
		// document.add(coustumer.descriptionBalance(subscriber[0].contains("uenta")?"Cuenta
		int y = 490;
		if(cargos.get(7) != 0) {
			coustumer.descriptionBalance(document, contentStream, page, "Paquete y plan de servicio de voz", 36, y, 400, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, "$", 280, y, 50, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(7)), 280, y, 50, 8, "w", 1);
			coustumer.descriptionBalance(document, contentStream, page, "$", 503, y, 40, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(7)), 507, y, 40, 8, "w", 1);
			y = y - 12;
		}
		
		if(cargos.get(8) != 0) {
			coustumer.descriptionBalance(document, contentStream, page, "Paquete de mensajería y servicio", 36, y, 400, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, "$", 280, y, 50, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(8)), 280, y, 50, 8, "w", 1);
			coustumer.descriptionBalance(document, contentStream, page, "$", 503, y, 40, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(8)), 507, y, 40, 8, "w", 1);
			y = y - 12;
		}
		
		if(cargos.get(9) != 0) {
			coustumer.descriptionBalance(document, contentStream, page, "Mensajitos recibidos rifas y encuestas", 36, y, 400, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, "$", 280, y, 50, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(9)), 280, y, 50, 8, "w", 1);
			coustumer.descriptionBalance(document, contentStream, page, "$", 503, y, 40, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(9)), 507, y, 40, 8, "w", 1);
			y = y - 12;
		}
		
		if(cargos.get(10) != 0) {
			coustumer.descriptionBalance(document, contentStream, page, "Otros cargos y servicios utilizados", 36, y, 400, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, "$", 280, y, 50, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(10)), 280, y, 50, 8, "w", 1);
			coustumer.descriptionBalance(document, contentStream, page, "$", 503, y, 40, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(10)), 507, y, 40, 8, "w", 1);
			y = y - 12;
		}

		if(cargos.get(11) != 0) {
			coustumer.descriptionBalance(document, contentStream, page, "Consumo otros cargos y servicios sin impuesto", 36, y, 400, 8, "w", 0);
//			document.add(coustumer.descriptionBalance("$", 390, y, 50, 8, "w", 0));
//			document.add(coustumer.descriptionBalance(formato.format(cargos.get(11)), 390, y, 50, 8, "w", 1));
			coustumer.descriptionBalance(document, contentStream, page, "$", 503, y, 50, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(11)), 507, y, 40, 8, "w", 1);
			y = y - 12;
		}
		
		if(cargos.get(12) != 0) {
			coustumer.descriptionBalance(document, contentStream, page, "Paquete y plan de Internet", 36, y, 400, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, "$", 280, y, 50, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(12)), 280, y, 50, 8, "w", 1);
			coustumer.descriptionBalance(document, contentStream, page, "$", 503, y, 50, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(12)), 507, y, 40, 8, "w", 1);
			y = y - 12;
		}
		
		if(cargos.get(13) != 0) {
			coustumer.descriptionBalance(document, contentStream, page, "Cuotas de equipo y financiamientos", 36, y, 400, 8,"w", 0);
//			document.add(coustumer.descriptionBalance("$", 280, y, 50, 8, "w", 0));
//			document.add(coustumer.descriptionBalance(formato.format(cargos.get(13)), 280, y, 50, 8, "w", 1));
			coustumer.descriptionBalance(document, contentStream, page, "$", 503, y, 50, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(cargos.get(13)), 507, y, 40, 8, "w", 1);
			y = y - 12;
		}

		if(descuento != 0) {
			coustumer.descriptionBalance(document, contentStream, page, "Rebajas y descuentos", 36, y, 400, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, "$", 390, y, 50, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(descuento), 390, y, 50, 8, "w", 1);
			coustumer.descriptionBalance(document, contentStream, page, "$", 503, y, 50, 8, "w", 0);
			coustumer.descriptionBalance(document, contentStream, page, formato.format(descuento), 507, y, 40, 8, "w", 1);
			y = y - 12;
		}
		
//		document.add(coustumer.descriptionBalance("Cuotas de Equipo y Financiamientos", 36, 406, 400, 8,
//				"w", 0));
//		document.add(coustumer.descriptionBalance("$", 280, 394, 50, 8, "w", 0));
//		document.add(coustumer.descriptionBalance(formato.format(cargos.get(13)), 280, 394, 50, 8, "w", 1));
//		document.add(coustumer.descriptionBalance("$", 503, 394, 50, 8, "w", 0));
//		document.add(coustumer.descriptionBalance(formato.format(cargos.get(13)), 507, 394, 40, 8, "w", 1));
		
		// total
		coustumer.titleFactInfo2(document, contentStream, page, "Total cargos y servicios Tigo", 342, 397, 11, true);
		coustumer.titleFactInfo3(document, contentStream, page, "$ " + formato.format(total2), 518, 397, 11, true);

		// AJUSTES
		// headers
		coustumer.titleFactInfo2(document, contentStream, page, "Equipo y Ajustes Administrativos", 36, 340, 11, false);
		coustumer.titleFactInfo2(document, contentStream, page, "Total", 518, 340, 11, false);
		// cuenta
//		document.add(coustumer.descriptionBalance(
//				"Cuenta " + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE(), 36, 350 -40, 400,
//				8, "w", 0));
//		document.add(coustumer.descriptionBalance("$ " , 503, 350, 40, 8, "w", 0));
//		document.add(coustumer.descriptionBalance(formato.format(valorCuenta), 507, 350, 40, 8, "w", 1));
		// ajustes
		coustumer.descriptionBalance(document, contentStream, page, ajusteTexto1, 36, parr + 5, 430, 8, "w", 0);
		coustumer.descriptionBalance(document, contentStream, page, signo, 503, parr + 5, 50, 8, "w", 0);
		coustumer.descriptionBalance(document, contentStream, page, total3String, 507, parr + 5, 40, 8, "w", 1);
		// total3
		coustumer.titleFactInfo2(document, contentStream, page, "Total ajustes", 350, img + 5, 11, true);
		coustumer.titleFactInfo3(document, contentStream, page, "$ " + formato.format((total3)), 518, img + 5, 11, true);
		// document.add(coustumer.descriptionBalance("$ " + formato.format(total3), 518,
		// img + 1, 12, 8, "b", 1));
		// nota 2
		coustumer.descriptionBalance(document, contentStream, page, "Todos los totales del estado de cuenta incluyen IVA, para mayor detalle consulta tu factura.",
					300,img - 10, 430, 7, "w", 0);

		coustumer.titleLegendUP(document, contentStream, page, "Puedes efectuar tus pagos en:");
		coustumer.titleGeneric0(document, contentStream, page, "micuenta.tigo.com.hn", prozaLibre, 6f, 0, 0, 1, 408, 85);

		coustumer.titleGeneric0(document, contentStream, page, "También en los siguientes bancos:", prozaLibre, 6.5f, 0, 0,1, 384, 63);
		coustumer.titleGeneric0(document, contentStream, page, "Ficohsa | Bac-Credomatic | Atlantida | Promerica | Banhcafe | Banpaís",
				prozaLibreL, 7, 0.5867769f, 1f, 0.4745098f, 340, 45);
		coustumer.titleGeneric0(document, contentStream, page, "| Coop. Sagrada Familia | Davivienda | Banco de Occidente",
				prozaLibreL, 7, 0.5867769f, 1f, 0.4745098f, 360, 38);

	}

//	content.firstPageContentUnified(document, contentStream, page, value, dateInvoiceInformation, customersInformation, document, coustumer,
//			detail, objBill, deadLine, invoiceInit, invoiceEnd)
	
	public void firstPageContentUnified(PDDocument document, PDPageContentStream contentStream, PDPage page, final ValuePay value, final DataInvoice dateInvoiceInformation,
			final Customers customersInformation, final ResumenInformation coustumer,
			final PlanTableDetail detail, final BILLINFO objBill, final String deadLine, final String invoiceInit,
			final String invoiceEnd) throws FileNotFoundException, IOException {
		
		float newY = coustumer.fullName(document, contentStream, page, customersInformation.getFullName());
		newY = newY - 13;
		String[] parts = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().split("-");
		coustumer.costumerInformations(document, contentStream, page, "Número Padre:", parts[1].toString().trim(), 16, newY);
		newY = newY - 10;
		coustumer.costumerInformations(document, contentStream, page, "RTN/Número de Identidad:", customersInformation.getRtn(), 16, newY);
		newY = newY - 10;
		coustumer.costumerInformations(document, contentStream, page, "Correo Electrónico:", customersInformation.getEmail(), 16, newY);
		newY = newY - 10;
		coustumer.costumerInformations(document, contentStream, page, "Dirección:", customersInformation.getAddres(), 16, newY);

		try {
			coustumer.titleFactInfo(document, contentStream, page, "Datos de tu Factura y Fecha de pago:");
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		coustumer.payDayLimit(document, contentStream, page, dateInvoiceInformation.getPaydayLimit());
		coustumer.dateOfIssue(document, contentStream, page, "Fecha de Emisión:", dateInvoiceInformation.getDateOfIssue());
		coustumer.InvoiceDataAndDate(document, contentStream, page, "N° de Factura:", dateInvoiceInformation.getBillNumber(), 16, 630);
		coustumer.InvoiceDataAndDate(document, contentStream, page, "Periodo Facturado:", dateInvoiceInformation.getBilledPeriod(), 16, 620);
		coustumer.InvoiceDataAndDate(document, contentStream, page, "CAI:", dateInvoiceInformation.getCai(), 16, 610);
		coustumer.titleValTot0(document, contentStream, page, "Total a pagar:", 420, 658f, 420f);
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		
		coustumer.titleGeneric0(document, contentStream, page, value.getValue(), prozaLibre, 10.2f, 0.5867769f, 1.0f, 0.4745098f, 435, 638);
		
		coustumer.titleGeneric0(document, contentStream, page, "Cantidad Lineas: " + String.valueOf(
				(Long.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getSUBSCOUNT()) - 1)),
				prozaLibre, 10f, 0.5867769f, 1.0f, 0.4745098f, 410f, 621);
		coustumer.titleGeneric0(document, contentStream, page, "Más detalle a continuación", prozaLibre, 10, 0.5867769f, 1.0f, 0.4745098f, 400, 606);
		
		detail.planSubTotalDescripUnified(document, contentStream, page, objBill, this.utils);
		detail.planTotalSubDescriptionUni(document, contentStream, page, "$" + utils.space(String.valueOf(utils.formatAmount(detail.getTotalPrecioSinIva())),17 - String
				.valueOf(utils.formatAmount(this.utils.roundOutDecimal(detail.getTotalPrecioSinIva(), 2))).length()),
		"$                               0.00",
		"$ " + utils.formatAmount(this.utils.roundOutDecimal(detail.getTotalPrecioSinIva() - detail.getDescuento(), 2)),utils);
		
		detail.planTotalDescriptionUnified(document, contentStream, page, objBill, this.utils, detail);
		footerWriter(document, contentStream, page, coustumer,objBill);
//		try {
//			coustumer.titleFooter(document, contentStream, page, "Datos del Adquiriente exonerado");
//		} catch (IOException e1) {
//			// TODO Auto-generated catch block
//			e1.printStackTrace();
//		}
//		
		
////////////////////////////////////////////////////////////**
//		try {
//			if (!"E".equalsIgnoreCase(
//					objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
//				coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta:");
//				coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados:");
//				coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico:");
//			} else {
//				if ("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
//					if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
//						coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta:");
//						coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados:");
//						coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico: " + objBill.getBILLRUN()
//										.get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().replace("~", ""));
//					}
//				} else {
//					if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
//						if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1()
//								.split("~").length > 1) {
//							coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta: " + objBill.getBILLRUN().get(0)
//											.getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[0]);
//							coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados: "
//											+ objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP()
//													.getACCOUNTINFO1().split("~")[1]);
//							coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico:");
//						}
//					}
//				}
//			}
//		} catch (Exception e) {
//			coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta:");
//			coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados:");
//			coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico:");
//		}
//		
//		coustumer.titleAgricuGanader(document, contentStream, page, "Número identificativo del Registro de la Secretaria de Estado");
//		coustumer.titleAgricuGanader2(document, contentStream, page, "en el Despacho de Agricultura y Ganadería");
//		coustumer.titleTypeFact(document, contentStream, page, "Original: Cliente | Copia: Obligado Tributario Emisor");
//		coustumer.titleLegendUP(document, contentStream, page, "Puedes efectuar tus pagos en:");
//		coustumer.titleGeneric(document, contentStream, page, "micuenta.tigo.com.hn", prozaLibre, 6, 0, 0, 1, 400, 85);
//
//		coustumer.titleGeneric(document, contentStream, page, "También en los siguientes bancos:", prozaLibre, 7, 0, 0,1, 384, 63);
//		
//		coustumer.titleGeneric(document, contentStream, page, "Ficohsa | Bac-Credomatic | Atlantida | Promerica | Banhcafe | Banpaís",
//				prozaLibre, 7, 0.5867769f, 1f, 0.4745098f, 320, 45);
//		coustumer.titleGeneric(document, contentStream, page, "| Coop. Sagrada Familia | Davivienda | Banco de Occidente",
//				prozaLibre, 7, 0.5867769f, 1f, 0.4745098f, 335, 38);
//////////////////////////////////////////////////////**
		if ("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			coustumer.deadLineNav(document, contentStream, page, deadLine);
			coustumer.rangeIncoice(document, contentStream, page, "Del " + invoiceInit + " al " + invoiceEnd);
		} else {
			coustumer.deadLine(document, contentStream, page, deadLine);
			coustumer.rangeIncoice(document, contentStream, page, "Del " + invoiceInit + " al " + invoiceEnd);
		}
	}

	public float callPageContent(PDDocument document, PDPageContentStream contentStream, PDPage page1, final List<Calls> calls, final CallTables titleHeaderTable,
			final PageTemplate pageTemplate, final String totalFinal0,
			final String totalFinal1, final String totalFinal2, final BILLINFO objBill, final String numberDEI, float y)
			throws IOException {
		int registrationCounter = 0;
		//float y = 720f;
		//document.addPage(page1);
		for (Calls call : calls) {
			if (registrationCounter == InvoiceConstantListener.maximumRegistrationPage) {
			//if (registrationCounter == 37 || y < 100 ) {
				contentStream.close();
				y = 720f;
				page1 = new PDPage(PDRectangle.A4);
				//document.addPage(page1);
				contentStream = pageTemplate.newPage(document, page1, objBill, numberDEI);
				registrationCounter = 0;

			}
			titleHeaderTable.body(document, contentStream, page1, call, y);
			y = y - 14f ;
			registrationCounter++;
		}
		//newPage?
		titleHeaderTable.bodyTotal(document, contentStream, page1, totalFinal0, totalFinal1, totalFinal2, y);
//		 if(newPage) {
//			 contentStream.close();
//		 }
		contentStream.close();
		return y;
	}

	public void callPageContentUnified(PDDocument document, PDPageContentStream contentStream, PDPage page1, final List<SumConsumeDetail> summary,
			final CallTables titleHeaderTable, final PageTemplate pageTemplate, final BILLINFO objBill, final String numberDEI) throws IOException {
		Shapes shapes = new Shapes();
		int registrationCounter = 0;
		String totalPOP = "0.00", totalPSV = "0.00", totalMS = "0.00", totalRE = "0.00", totalPSI = "0.00",
			   totalOCS = "0.00", totalOCSSinIva = "0.00", totalRDO = "0.00", totalImpRP = "0.00", 
			   totalIva = "0.00", totalCE = "0.00", totalTP = "0.00";
		SumConsumeDetail totales;
		float y = 665;
		float yIni = 665;
		for (SumConsumeDetail call : summary) {
			if (registrationCounter == 37) {
				
				PDPage page2 = new PDPage(PDRectangle.A4);
				document.addPage(page2);
				contentStream.close();
				contentStream = new PDPageContentStream(document, page2);
				pageTemplate.secondPageUnified(document, contentStream, page2, objBill, numberDEI, true, false);
				registrationCounter = 0;
				y = 665;
				y = titleHeaderTable.bodyUnified(document, contentStream, page2, call , y);
				
			} else {
				y = titleHeaderTable.bodyUnified(document, contentStream, page1, call, y);
			}
			
			totalPOP = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalPOP), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getPlanOferPrimar()), 2));
			totalPSV = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalPSV), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getPlanServiVoz()), 2));
			totalMS = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalMS), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getMensjServicios()), 2));
			totalRE = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalRE), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getRifasEncue()), 2));
			totalPSI = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalPSI), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getPlanServInter()), 2));
			totalOCS = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalOCS), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getOtroCargosServ()), 2));
			totalOCSSinIva = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalOCSSinIva), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getOtroCargoServSinImp()), 2));
			totalRDO = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalRDO), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getRebajasDescuentos()), 2));
			totalImpRP = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalImpRP), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getImpuestoRifasPremios()), 2));
			totalIva = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalIva), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getImpuesto15()), 2));
			totalCE = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalCE), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getCuotaEquipo()), 2));
			totalTP = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(totalTP), 2)
					+ utils.roundOutDecimal(Double.valueOf(call.getTotalPagar()), 2));
			registrationCounter++;
		}
		
		totales = new SumConsumeDetail();
		totales.setNumero(" ");
		totales.setTelefono("TOTALES");
		totales.setPlanOferPrimar(totalPOP);
		totales.setPlanServiVoz(totalPSV);
		totales.setMensjServicios(totalMS);
		totales.setRifasEncue(totalRE);
		totales.setPlanServInter(totalPSI);
		totales.setOtroCargosServ(totalOCS);
		totales.setOtroCargoServSinImp(totalOCSSinIva);
		totales.setRebajasDescuentos(totalRDO);
		totales.setImpuestoRifasPremios(totalImpRP);
		totales.setImpuesto15(totalIva);
		totales.setCuotaEquipo(totalCE);
		totales.setTotalPagar(totalTP);
		y = titleHeaderTable.bodyUnified(document, contentStream, page1, totales, y);
		contentStream.close();
		
	}

	public void callPageContentRoamingCalls(PDDocument document, PDPageContentStream contentStream, PDPage page1, final List<Roaming> calls, 
			final CallTables titleHeaderTable, final PageTemplate pageTemplate, final String totalFinal0,
			final String totalFinal1, final String totalFinal2, final BILLINFO objBill, final String numberDEI,
			final long type, final ResumenInformation resumenInformation) throws IOException {
		int registrationCounter = 0;
		float y = 720f;
		for (Roaming call : calls) {
			if (registrationCounter == 48) {
				contentStream.close();
				page1 = new PDPage(PDRectangle.A4);
				y = 720f;
				contentStream = pageTemplate.newPageRoaming(document, page1, objBill, numberDEI, type, resumenInformation);
				registrationCounter = 0;
			}
			titleHeaderTable.bodyRoamingCalls(document, contentStream, page1, call, y);
			y = y - 14 ;
			registrationCounter++;
		}
		contentStream.close();
	}
	
	public void callPageContentRoaming(PDDocument document, PDPageContentStream contentStream, PDPage page1, final List<Roaming> calls, 
			final CallTables titleHeaderTable, final PageTemplate pageTemplate, final String totalFinal0,
			final String totalFinal1, final String totalFinal2, final BILLINFO objBill, final String numberDEI,
			final long type, final ResumenInformation resumenInformation) throws IOException {
		int registrationCounter = 0;
		float y = 720f;
		for (Roaming call : calls) {
			if (registrationCounter == 48) {
				contentStream.close();
				page1 = new PDPage(PDRectangle.A4);
				y = 720f;
				contentStream = pageTemplate.newPageRoaming(document, page1, objBill, numberDEI, type, resumenInformation);
				registrationCounter = 0;
			}
			titleHeaderTable.bodyRoaming(document, contentStream, page1, call, y);
			y = y - 14 ;
			registrationCounter++;
		}
		contentStream.close();
	}

	public void callPageContentRoamingNav(PDDocument document, PDPageContentStream contentStream, PDPage page1, final List<RoamingNav> calls, 
			final CallTables titleHeaderTable, final PageTemplate pageTemplate, final String totalFinal0,
			final String totalFinal1, final String totalFinal2, final BILLINFO objBill, final String numberDEI,
			final long type, final ResumenInformation resumenInformation) throws IOException {
		int registrationCounter = 0;
		float y = 720f;
		for (RoamingNav call : calls) {
			if (registrationCounter == 48) {
				contentStream.close();
				page1 = new PDPage(PDRectangle.A4);
				y = 720f;
				contentStream = pageTemplate.newPageRoaming(document, page1, objBill, numberDEI, type, resumenInformation);
				registrationCounter = 0;
			}
			titleHeaderTable.bodyRoamingNav(document, contentStream, page1, call, y );
			y = y - 14 ;
			registrationCounter++ ;
			
		}
		contentStream.close();
	}

	public void callFinalPageContent(PDDocument document, PDPageContentStream contentStream, PDPage page, final CallTables titleHeaderTable, 
			final PageTemplate pageTemplate, final BILLINFO objBill, final String numberDEI, 
			final String monto1,
			final String monto2, final String monto3, final String tiempo1, final String tiempo2,
			final String tiempo3, float y)
			throws IOException {
			
			titleHeaderTable.totalMinutesPlanAll(document, contentStream, page, 0, "Total Minutos", tiempo1, " ", " ", "Valor Total Minutos", monto1, y);
			
	}

	public void callPageContentUnifiedSummary( PDDocument document, PDPageContentStream contentStream, PDPage page3,
			final List<SumConsumeSpecific> primarOferList, final List<SumConsumeSpecific> serviVozferList, final List<SumConsumeSpecific> mensajServList,
			final List<SumConsumeSpecific> planInternetList, final List<SumConsumeSpecific> rifaEncuestaList,
			final List<SumConsumeSpecific> otrosCargosExentosList,
			final List<SumConsumeSpecific> otrosCargosServiciosList,
			final List<SumConsumeSpecific> rebajasDescuentosList, final CallTables titleHeaderTable)
			throws TransformerConfigurationException, JAXBException,
			TransformerFactoryConfigurationError, FileNotFoundException, IOException {
		
		
		CallTables TitleHeaderTable = new CallTables();
		float y =  670f;
		if (primarOferList.size() > 0) {
			TitleHeaderTable.bodyTitleUnifiedSummHeader(document, contentStream, page3,"DETALLE DE PLANES DE VOZ", 100, y, 80);
			y = y - 14f;
			
			TitleHeaderTable.bodyTitleUnifiedSumm(document, contentStream, page3, 280, y, 15);
			y = y - 12;
			for (SumConsumeSpecific call : primarOferList) {
				y = titleHeaderTable.bodyUnifiedSummary(document, contentStream, page3, call, 280f, 15f, y ) - 12;
			 
			}
		}
		
		if (rifaEncuestaList.size() > 0) { 
			y = y - 30;
			TitleHeaderTable.bodyTitleUnifiedSummHeader(document, contentStream, page3, "DETALLE DE PARTICIPACION EN RIFAS Y PREMIOS", 100, y, 40);
			y = y - 14;
			TitleHeaderTable.bodyTitleUnifiedSumm(document, contentStream, page3, 280, y, 15);
			y = y - 12;
			for (SumConsumeSpecific call : rifaEncuestaList) {
				y = titleHeaderTable.bodyUnifiedSummary(document, contentStream, page3, call, 280f, 15f, y) - 12;
			}
		}
		
		if (planInternetList.size() > 0) {
			y = y - 30;
			TitleHeaderTable.bodyTitleUnifiedSummHeader(document, contentStream, page3, "DETALLE DE PAQUETES ADICIONALES DE INTERNET", 100, y, 40);
			y = y - 14;
			TitleHeaderTable.bodyTitleUnifiedSumm(document, contentStream, page3, 280, y, 15);
			y = y - 12;
			for (SumConsumeSpecific call : planInternetList) {
				y = titleHeaderTable.bodyUnifiedSummary(document, contentStream, page3, call, 280f, 15f, y) - 12;
			}
		}

		float height = -200;
		if (primarOferList.size() > 1) {
			int size = (primarOferList.size() - 1);
			height = height - (20 * size);
			height = height + (6 * size) - 2;
		}

		if (rifaEncuestaList.size() > 1) {
			int size = (rifaEncuestaList.size() - 1);
			height = height - (20 * size);
			height = height + (6 * size) - 2;
		}

		if (planInternetList.size() > 1) {
			int size = (planInternetList.size() - 1);
			height = height - (20 * size);
			height = height + (6 * size) - 2;
		}

		// height = (height==-220)?height+6:height;
		//reiniciar el y y mover el x
		y =  670f;
		float width = 270;
		float x = 315;
		
		if (serviVozferList.size() > 0) {
			TitleHeaderTable.bodyTitleUnifiedSummHeader(document, contentStream, page3, 
					"DETALLE PAQUETES ADICIONALES DE VOZ", width, y, x);
			y = y - 14f;
			TitleHeaderTable.bodyTitleUnifiedSumm(document, contentStream, page3, width, y, x);
			y = y - 12;
			for (SumConsumeSpecific call : serviVozferList) {
				y = titleHeaderTable.bodyUnifiedSummary(document, contentStream, page3, call, width, x,  y) - 12;
			}
		}
		
		if (mensajServList.size() > 0) { 
			y = y - 30;
			TitleHeaderTable.bodyTitleUnifiedSummHeader(document, contentStream, page3, 
					"DETALLE DE MENSAJERIA Y SERVICIOS", width, y, x);
			y = y - 14f;
			TitleHeaderTable.bodyTitleUnifiedSumm(document, contentStream, page3, width, y, x);
			y = y - 12;
			for (SumConsumeSpecific call : mensajServList) {
				y = titleHeaderTable.bodyUnifiedSummary(document, contentStream, page3, call, width, x,  y) - 12;
			}
		}
		
		if (otrosCargosExentosList.size() > 0) { 
			y = y - 30;
			TitleHeaderTable.bodyTitleUnifiedSummHeader(document, contentStream, page3,"DETALLE DE CARGOS Y SERVICIOS EXENTOS", width, y, x);
			y = y - 14f;
			TitleHeaderTable.bodyTitleUnifiedSumm(document, contentStream, page3, width, y, x);
			y = y - 12;
			for (SumConsumeSpecific call : otrosCargosExentosList) {
				y = titleHeaderTable.bodyUnifiedSummary(document, contentStream, page3,call, width, x,  y) - 12;
			}
		}
		
		if (otrosCargosServiciosList.size() > 0) { 
			y = y - 30;
			TitleHeaderTable.bodyTitleUnifiedSummHeader(document, contentStream, page3, "DETALLE OTROS CARGOS Y SERVICIOS", width, y, x);
			y = y - 14f;
			TitleHeaderTable.bodyTitleUnifiedSumm(document, contentStream, page3, width, y, x);
			y = y - 12;
			for (SumConsumeSpecific call : otrosCargosServiciosList) {
				y = titleHeaderTable.bodyUnifiedSummary(document, contentStream, page3, call, width, x,  y) - 12;
			}
		}
		
		if (rebajasDescuentosList.size() > 0) { 
			y = y - 30;
			TitleHeaderTable.bodyTitleUnifiedSummHeader(document, contentStream, page3,"DETALLE DE REBAJAS Y DESCUENTOS", width, y, x);
			y = y - 14f;
			TitleHeaderTable.bodyTitleUnifiedSumm(document, contentStream, page3, width, y, x);
			y = y - 12;
			for (SumConsumeSpecific call : rebajasDescuentosList) {
				y = titleHeaderTable.bodyUnifiedSummary(document, contentStream, page3,call, width, x,  y) - 12;
			}
		}
		
	}

	public void footerWriter(PDDocument document, PDPageContentStream contentStream, PDPage page,
			final ResumenInformation coustumer, final BILLINFO objBill) throws FileNotFoundException, IOException {
		
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		PDType0Font prozaLibreL = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Regular.ttf"));
		try {
			coustumer.titleFooter(document, contentStream, page, "Datos del Adquiriente exonerado");
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		try {
			if (!"E".equalsIgnoreCase(
					objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
				coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta:");
				coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados:");
				coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico:");
			} else {
				if ("Cliente individual".equalsIgnoreCase(objBill.getBILLRUN().get(0).getCUSTOMINFO().getCUSTTYPE())) {
					if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
						coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta:");
						coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados:");
						coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico: " + objBill.getBILLRUN()
										.get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().replace("~", ""));
					}
				} else {
					if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1() != null) {
						if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1()
								.split("~").length > 1) {
							coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta: " + objBill.getBILLRUN().get(0)
											.getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO1().split("~")[0]);
							coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados: "
											+ objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP()
													.getACCOUNTINFO1().split("~")[1]);
							coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico:");
						}
					}
				}
			}
		} catch (Exception e) {
			coustumer.titleCarnetDiplo(document, contentStream, page, "Número correlativo de la orden de compra exenta:");
			coustumer.titlecorreExentaIncoiceNav(document, contentStream, page, "Número correlativo de la constancia de registro de exonerados:");
			coustumer.titlecorreExentaIncoice(document, contentStream, page, "Número carnet Diplomatico:");
		}
		coustumer.titleAgricuGanader(document, contentStream, page, "Número identificativo del Registro de la Secretaria de Estado");
		coustumer.titleAgricuGanader2(document, contentStream, page, "en el Despacho de Agricultura y Ganadería");
		
		
		coustumer.titleTypeFact(document, contentStream, page, "Original: Cliente | Copia: Obligado Tributario Emisor");
		coustumer.titleLegendUP(document, contentStream, page, "Puedes efectuar tus pagos en:");
		coustumer.titleGeneric0(document, contentStream, page, "micuenta.tigo.com.hn", prozaLibre, 6, 0, 0, 1, 408, 85);

		coustumer.titleGeneric0(document, contentStream, page, "También en los siguientes bancos:", prozaLibre, 6.5f, 0, 0,1, 384, 63);
		
		coustumer.titleGeneric0(document, contentStream, page, "Ficohsa | Bac-Credomatic | Atlantida | Promerica | Banhcafe | Banpaís",
				prozaLibreL, 7f, 0.5867769f, 1f, 0.4745098f, 340f, 45f);
		
		coustumer.titleGeneric0(document, contentStream, page, "| Coop. Sagrada Familia | Davivienda | Banco de Occidente",
				prozaLibreL, 7f, 0.5867769f, 1f, 0.4745098f, 360f, 38f);
	}
}
