/**
 * Class PdfInvoice.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.xml.bind.JAXBException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.commons.codec.binary.Base64;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPageTree;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import hn.com.tigo.core.invoice.model.DetailInvoiceItemsResponseModel;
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
import hn.com.tigo.core.invoice.dto.InvoiceConfigCycleDTO;
import hn.com.tigo.core.invoice.manager.InvoiceManager;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.DETAILCHARGE.CDRDISPLAYCATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.SUBSBILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.SUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
//import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.ARTRANS;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class PdfInvoice {

	final static Logger logger = LoggerFactory.getLogger(PdfInvoice.class);

	private final InvoiceUtils utils;

	public PdfInvoice(final InvoiceUtils utils) {
		this.utils = utils;
	}

	public String pdf(final long idDi, final BILLINFO objBill, final String numberDEI, final String cai,
			final String deadLine, final String invoiceInit, final String invoiceEnd) throws Exception {

		String encodedFile = "";
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		final Base64 base64 = new Base64();
		List<Calls> minIcluPlan = new ArrayList<Calls>(), freeInternationalCall = new ArrayList<Calls>(),
				minAdicionalesTigo = new ArrayList<Calls>(), minTigoFijoAdicional = new ArrayList<Calls>(),
				minAdicionalOtrosOperadores = new ArrayList<Calls>(), minNumerosAsterisco = new ArrayList<Calls>(),
				minDestinosInternacionales = new ArrayList<Calls>(),
				minDestinosInternacionalesIncluPlan = new ArrayList<Calls>(), minTigoFijo = new ArrayList<Calls>(),
				minTigoFijoOtrosOperadores = new ArrayList<Calls>();

		Double montoMinIcluPlan = 0.0, montoFreeInternationalCall = 0.0, montoMinAdicionalesTigo = 0.0,
				montoMinTigoFijoAdicional = 0.0, montoMinAdicionalOtrosOperadores = 0.0, montoMinNumerosAsterisco = 0.0,
				montoMinDestinosInternacionales = 0.0, montoMinDestinosInternacionalesIncluPlan = 0.0,
				montoMinTigoFijo = 0.0, montoMinTigoFijoOtrosOperadores = 0.0;

		long tiempoMinIcluPlan = 0, tiempoFreeInternationalCall = 0, tiempoMinAdicionalesTigo = 0,
				tiempoMinTigoFijoAdicional = 0, tiempoMinAdicionalOtrosOperadores = 0, tiempoMinNumerosAsterisco = 0,
				tiempoMinDestinosInternacionales = 0, tiempoMinDestinosInternacionalesIncluPlan = 0,
				tiempoMinTigoFijo = 0, tiempoMinTigoFijoOtrosOperadores = 0;

		List<Roaming> llamadasRoaming = new ArrayList<Roaming>(), mensajesRoaming = new ArrayList<Roaming>();
		List<RoamingNav> navRoaming = new ArrayList<RoamingNav>();

		Double montoLlamadasRoaming = 0.0, montoMensajesRoaming = 0.0, montoNavRoaming = 0.0;

		long tiempoLlamadasRoaming = 0, tiempoMensajesRoaming = 0, tiempoNavRoaming = 0;

		// CLASS CLOSE
//		final ByteArrayOutputStream out = new ByteArrayOutputStream();
//		final PdfWriter writer = new PdfWriter(out);
//		final PdfDocument pdfDoc = new PdfDocument(writer);
//		Document document = null;
		// PDFBOX
		PDDocument document = new PDDocument();
		PDPage page1 = new PDPage(PDRectangle.A4);
		document.addPage(page1);
		PDPageContentStream contentStream = new PDPageContentStream(document, page1);

		// CLASS INVOICE
		final PageTemplate pageTemplate = new PageTemplate();
		final ResumenInformation coustumer = new ResumenInformation();
		final Customers customersInformation = new Customers(objBill);
		final DataInvoice dateInvoiceInformation = new DataInvoice(objBill, numberDEI, cai);
		final ValuePay value = new ValuePay(objBill, this.utils);
		final PlanTableDetail detail = new PlanTableDetail();
		final CallTables titleHeaderTable = new CallTables();
		final PageContent content = new PageContent(this.utils);

		try {
			if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5()
					.contains("Unificada")) {
				encodedFile = unificadaFact(document, contentStream, page1, idDi, objBill, pageTemplate, content, value,
						dateInvoiceInformation, customersInformation, coustumer, detail, deadLine, invoiceInit,
						invoiceEnd, base64, numberDEI);
			} else {
				if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
					for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY calls : objBill
							.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getDETAILCHARGE()
							.getCDRDISPLAYCATEGORY()) {

						if ("Minutos Incluidos en Plan".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minIcluPlan.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinIcluPlan = Double.valueOf(utils.formatAmount(
										utils.roundOutDecimal(montoMinIcluPlan + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinIcluPlan = tiempoMinIcluPlan + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Free International Call".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								freeInternationalCall.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoFreeInternationalCall = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(
										montoFreeInternationalCall + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoFreeInternationalCall = tiempoFreeInternationalCall
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Adicionales a Tigo".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minAdicionalesTigo.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinAdicionalesTigo = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(
										montoMinAdicionalesTigo + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinAdicionalesTigo = tiempoMinAdicionalesTigo + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Min.Tigo-Fijo Adicional".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minTigoFijoAdicional.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinTigoFijoAdicional = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(
										montoMinTigoFijoAdicional + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinTigoFijoAdicional = tiempoMinTigoFijoAdicional
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Adicionales Otros Operadores".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minAdicionalOtrosOperadores.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinAdicionalOtrosOperadores = Double
										.valueOf(utils.formatAmount(utils.roundOutDecimal(
												montoMinAdicionalOtrosOperadores + Double.valueOf(cdrs.getCHGAMT()),
												2)));
								tiempoMinAdicionalOtrosOperadores = tiempoMinAdicionalOtrosOperadores
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos a Números Asterisco".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minNumerosAsterisco.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinNumerosAsterisco = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(
										montoMinNumerosAsterisco + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinNumerosAsterisco = tiempoMinNumerosAsterisco + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Destinos Internacionales".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minDestinosInternacionales.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinDestinosInternacionales = Double
										.valueOf(utils.formatAmount(utils.roundOutDecimal(
												montoMinDestinosInternacionales + Double.valueOf(cdrs.getCHGAMT()),
												2)));
								tiempoMinDestinosInternacionales = tiempoMinDestinosInternacionales
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Internacionales Incluidos en Plan"
								.equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minDestinosInternacionalesIncluPlan.add(new Calls(
										this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS),
										msisdn, duracion, " $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinDestinosInternacionalesIncluPlan = Double.valueOf(utils
										.formatAmount(utils.roundOutDecimal(montoMinDestinosInternacionalesIncluPlan
												+ Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinDestinosInternacionalesIncluPlan = tiempoMinDestinosInternacionalesIncluPlan
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Adicionales Tigo-Fijo".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minTigoFijo.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinTigoFijo = Double.valueOf(utils.formatAmount(
										utils.roundOutDecimal(montoMinTigoFijo + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinTigoFijo = tiempoMinTigoFijo + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Adicionales Otros Operadores Fijos"
								.equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minTigoFijoOtrosOperadores.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinTigoFijoOtrosOperadores = Double
										.valueOf(utils.formatAmount(utils.roundOutDecimal(
												montoMinTigoFijoOtrosOperadores + Double.valueOf(cdrs.getCHGAMT()),
												2)));
								tiempoMinTigoFijoOtrosOperadores = tiempoMinTigoFijoOtrosOperadores
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						int contadorRoamingCall = 1, contadorRoamingMessage = 1, contadorRoamingNav = 1;
						if ("Minutos llamadas entrantes".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								llamadasRoaming.add(new Roaming(String.valueOf(contadorRoamingCall),
										this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS),
										duracion,
										objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0)
												.getPRIMARYIDENTIFIER(),
										objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0)
												.getPRIMARYIDENTIFIER(),
										cdrs.getROAMINGOPERATOR(), utils.formatAmountFour(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 4))));
								contadorRoamingCall = contadorRoamingCall + 1;
								montoLlamadasRoaming = Double.valueOf(utils.formatAmountFour(utils
										.roundOutDecimal(montoLlamadasRoaming + Double.valueOf(cdrs.getCHGAMT()), 4)));
								tiempoLlamadasRoaming = tiempoLlamadasRoaming + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos llamadas Salientes".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								llamadasRoaming.add(new Roaming(String.valueOf(contadorRoamingCall),
										this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS),
										duracion,
										objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0)
												.getPRIMARYIDENTIFIER(),
										msisdn, cdrs.getROAMINGOPERATOR(), utils.formatAmountFour(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 4))));
								contadorRoamingCall = contadorRoamingCall + 1;
								montoLlamadasRoaming = Double.valueOf(utils.formatAmountFour(utils
										.roundOutDecimal(montoLlamadasRoaming + Double.valueOf(cdrs.getCHGAMT()), 4)));
								tiempoLlamadasRoaming = tiempoLlamadasRoaming + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Mensajes Salientes".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								String msisdn = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								mensajesRoaming.add(new Roaming(String.valueOf(contadorRoamingMessage),
										this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS),
										cdrs.getVOLUME() + ".00",
										objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0)
												.getPRIMARYIDENTIFIER(),
										msisdn, cdrs.getROAMINGOPERATOR(), utils.formatAmountFour(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 4))));
								contadorRoamingMessage = contadorRoamingMessage + 1;
								montoMensajesRoaming = Double.valueOf(utils.formatAmountFour(utils
										.roundOutDecimal(montoMensajesRoaming + Double.valueOf(cdrs.getCHGAMT()), 4)));
								tiempoMensajesRoaming = tiempoMensajesRoaming + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Navegación – GPRS".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.DETAILCHARGE.CDRDISPLAYCATEGORY.CDRINFO cdrs : calls
									.getCDRINFO()) {
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());

								navRoaming.add(new RoamingNav(String.valueOf(contadorRoamingNav),
										this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS),
										cdrs.getVOLUME() + ".0000", "internet.tigo.hn", cdrs.getROAMINGOPERATOR(),
										utils.formatAmountFour(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 4))));
								contadorRoamingNav = contadorRoamingNav + 1;
								montoNavRoaming = Double.valueOf(utils.formatAmountFour(
										utils.roundOutDecimal(montoNavRoaming + Double.valueOf(cdrs.getCHGAMT()), 4)));
								tiempoNavRoaming = tiempoNavRoaming + Long.valueOf(cdrs.getVOLUME());
							}
						}
					}
				} else if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
					for (CDRDISPLAYCATEGORY calls : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO()
							.get(0).getDETAILCHARGE().getCDRDISPLAYCATEGORY()) {
						if ("Minutos Incluidos en Plan".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								minIcluPlan.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinIcluPlan = Double.valueOf(utils.formatAmount(
										utils.roundOutDecimal(montoMinIcluPlan + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinIcluPlan = tiempoMinIcluPlan + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Free International Call".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								freeInternationalCall.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoFreeInternationalCall = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(
										montoFreeInternationalCall + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoFreeInternationalCall = tiempoFreeInternationalCall
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Adicionales a Tigo".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								minAdicionalesTigo.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinAdicionalesTigo = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(
										montoMinAdicionalesTigo + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinAdicionalesTigo = tiempoMinAdicionalesTigo + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Min.Tigo-Fijo Adicional".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minTigoFijoAdicional.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinTigoFijoAdicional = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(
										montoMinTigoFijoAdicional + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinTigoFijoAdicional = tiempoMinTigoFijoAdicional
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Adicionales Otros Operadores".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minAdicionalOtrosOperadores.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinAdicionalOtrosOperadores = Double
										.valueOf(utils.formatAmount(utils.roundOutDecimal(
												montoMinAdicionalOtrosOperadores + Double.valueOf(cdrs.getCHGAMT()),
												2)));
								tiempoMinAdicionalOtrosOperadores = tiempoMinAdicionalOtrosOperadores
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos a Números Asterisco".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minNumerosAsterisco.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinNumerosAsterisco = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(
										montoMinNumerosAsterisco + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinNumerosAsterisco = tiempoMinNumerosAsterisco + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Destinos Internacionales".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minDestinosInternacionales.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinDestinosInternacionales = Double
										.valueOf(utils.formatAmount(utils.roundOutDecimal(
												montoMinDestinosInternacionales + Double.valueOf(cdrs.getCHGAMT()),
												2)));
								tiempoMinDestinosInternacionales = tiempoMinDestinosInternacionales
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Internacionales Incluidos en Plan"
								.equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minDestinosInternacionalesIncluPlan.add(new Calls(
										this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS),
										msisdn, duracion, " $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinDestinosInternacionalesIncluPlan = Double.valueOf(utils
										.formatAmount(utils.roundOutDecimal(montoMinDestinosInternacionalesIncluPlan
												+ Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinDestinosInternacionalesIncluPlan = tiempoMinDestinosInternacionalesIncluPlan
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Adicionales Tigo-Fijo".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minTigoFijo.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinTigoFijo = Double.valueOf(utils.formatAmount(
										utils.roundOutDecimal(montoMinTigoFijo + Double.valueOf(cdrs.getCHGAMT()), 2)));
								tiempoMinTigoFijo = tiempoMinTigoFijo + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos Adicionales Otros Operadores Fijos"
								.equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								// duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 -
								// tiempoSeparado[0].length()) + ":" +
								// utils.spaceCero(String.valueOf(tiempoMinutos), 2 -
								// Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								minTigoFijoOtrosOperadores.add(new Calls(this.utils.dfcbsFecha.format(fechaCBS),
										this.utils.dfcbsHora.format(fechaCBS), msisdn, duracion,
										" $          " + utils.formatAmount(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 2))));
								montoMinTigoFijoOtrosOperadores = Double
										.valueOf(utils.formatAmount(utils.roundOutDecimal(
												montoMinTigoFijoOtrosOperadores + Double.valueOf(cdrs.getCHGAMT()),
												2)));
								tiempoMinTigoFijoOtrosOperadores = tiempoMinTigoFijoOtrosOperadores
										+ Long.valueOf(cdrs.getVOLUME());
							}
						}
						int contadorRoamingCall = 1, contadorRoamingMessage = 1, contadorRoamingNav = 1;
						if ("Minutos llamadas entrantes".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								llamadasRoaming.add(new Roaming(String.valueOf(contadorRoamingCall),
										this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS),
										duracion,
										objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0)
												.getPRIMARYIDENTIFIER(),
										objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0)
												.getPRIMARYIDENTIFIER(),
										cdrs.getROAMINGOPERATOR(), utils.formatAmountFour(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 4))));
								contadorRoamingCall = contadorRoamingCall + 1;
								montoLlamadasRoaming = Double.valueOf(utils.formatAmountFour(utils
										.roundOutDecimal(montoLlamadasRoaming + Double.valueOf(cdrs.getCHGAMT()), 4)));
								tiempoLlamadasRoaming = tiempoLlamadasRoaming + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Minutos llamadas Salientes".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								String duracion = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								String tiempoBase = String
										.valueOf(this.utils.formatAmount(Double.valueOf(cdrs.getVOLUME()) / 60))
										.replace(".", ":");
								String[] tiempoSeparado = tiempoBase.split(":");
								long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
								tiempoMinutos = Long.valueOf(cdrs.getVOLUME()) - tiempoMinutos;
								if (tiempoMinutos < 10) {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":0" + tiempoMinutos;
								} else {
									duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length())
											+ ":" + utils.spaceCero(String.valueOf(tiempoMinutos),
													2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
								}
								llamadasRoaming.add(new Roaming(String.valueOf(contadorRoamingCall),
										this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS),
										duracion,
										objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0)
												.getPRIMARYIDENTIFIER(),
										msisdn, cdrs.getROAMINGOPERATOR(), utils.formatAmountFour(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 4))));
								contadorRoamingCall = contadorRoamingCall + 1;
								montoLlamadasRoaming = Double.valueOf(utils.formatAmountFour(utils
										.roundOutDecimal(montoLlamadasRoaming + Double.valueOf(cdrs.getCHGAMT()), 4)));
								tiempoLlamadasRoaming = tiempoLlamadasRoaming + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Mensajes Salientes".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								String msisdn = "";
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());
								msisdn = cdrs.getOTHERNUM();

								mensajesRoaming.add(new Roaming(String.valueOf(contadorRoamingMessage),
										this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS),
										cdrs.getVOLUME() + ".00",
										objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0)
												.getPRIMARYIDENTIFIER(),
										msisdn, cdrs.getROAMINGOPERATOR(), utils.formatAmountFour(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 4))));
								contadorRoamingMessage = contadorRoamingMessage + 1;
								montoMensajesRoaming = Double.valueOf(utils.formatAmountFour(utils
										.roundOutDecimal(montoMensajesRoaming + Double.valueOf(cdrs.getCHGAMT()), 4)));
								tiempoMensajesRoaming = tiempoMensajesRoaming + Long.valueOf(cdrs.getVOLUME());
							}
						}
						if ("Navegación – GPRS".equalsIgnoreCase(calls.getCDRDISPLAYCATEGORY())) {
							for (CDRINFO cdrs : calls.getCDRINFO()) {
								Date fechaCBS = this.utils.dfcbs.parse(cdrs.getSTARTTIME());

								navRoaming.add(new RoamingNav(String.valueOf(contadorRoamingNav),
										this.utils.dfcbsFecha.format(fechaCBS), this.utils.dfcbsHora.format(fechaCBS),
										cdrs.getVOLUME() + ".0000", "internet.tigo.hn", cdrs.getROAMINGOPERATOR(),
										utils.formatAmountFour(
												utils.roundOutDecimal(Double.valueOf(cdrs.getCHGAMT()), 4))));
								contadorRoamingNav = contadorRoamingNav + 1;
								montoNavRoaming = Double.valueOf(utils.formatAmountFour(
										utils.roundOutDecimal(montoNavRoaming + Double.valueOf(cdrs.getCHGAMT()), 4)));
								tiempoNavRoaming = tiempoNavRoaming + Long.valueOf(cdrs.getVOLUME());
							}
						}
					}
				}

				logger.info(Calendar.getInstance().getTime() + "- Id:" + idDi + " - "
						+ InvoiceConstantListener.mensageLoggerFirtPage);

				pageTemplate.firstPage(document, contentStream, page1, objBill);
				content.firstPageContent(document, contentStream, page1, value, dateInvoiceInformation,
						customersInformation, coustumer, detail, objBill, deadLine, invoiceInit, invoiceEnd);
				contentStream.close();

				String duracion = "";
				String tiempoBase = "";
				String[] tiempoSeparado;
				boolean newPage = false;
				long tiempoMinutos = 0;
				float y = 720f;

				if (!minIcluPlan.isEmpty()) {
					tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinIcluPlan) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoMinIcluPlan - tiempoMinutos;
					
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}

					if (!newPage) {
						PDPage pagenew = new PDPage(PDRectangle.A4);
						contentStream = pageTemplate.newPage(document, pagenew, objBill, numberDEI);
						newPage = true;
						contentStream.close();
						y = 720f;

					} else {
						y = y - 12f;
					}
					montoMinIcluPlan = utils.roundOutDecimal(montoMinIcluPlan, 2);
					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1),
							PDPageContentStream.AppendMode.APPEND, true);
					y = content.callPageContent(document, contentStream,
							document.getPage(document.getNumberOfPages() - 1), minIcluPlan, titleHeaderTable,
							pageTemplate, "TOTAL Minutos Incluidos en Plan", duracion,
							"$          " + String.valueOf(this.utils.formatAmount(montoMinIcluPlan)), objBill,
							numberDEI, y);

				}

				////////////////////////////////////////////////////////////////////
				if (!freeInternationalCall.isEmpty()) {
					tiempoBase = String
							.valueOf(this.utils.formatAmount(Double.valueOf(tiempoFreeInternationalCall) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoFreeInternationalCall - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					if (!newPage) {
						PDPage pagenew = new PDPage(PDRectangle.A4);
	
						contentStream = pageTemplate.newPage(document, pagenew, objBill, numberDEI);
						newPage = true;
						contentStream.close();
						y = 720f;
					} else {
						y = y - 12f;
					}
					montoFreeInternationalCall = utils.roundOutDecimal(montoFreeInternationalCall, 2);
					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1),
							PDPageContentStream.AppendMode.APPEND, true);

					y = content.callPageContent(document, contentStream,
							document.getPage(document.getNumberOfPages() - 1), freeInternationalCall, titleHeaderTable,
							pageTemplate, "TOTAL Free International Call ", duracion,
							"$          " + String.valueOf(this.utils.formatAmount(montoFreeInternationalCall)),
							objBill, numberDEI, y);
				}

				////////////////////////////////////////////////////////////////////
				if (!minAdicionalesTigo.isEmpty()) {
					tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinAdicionalesTigo) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoMinAdicionalesTigo - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					if (!newPage) {
						System.out.println("new 2");
						PDPage pagenew = new PDPage(PDRectangle.A4);
	
						contentStream = pageTemplate.newPage(document, pagenew, objBill, numberDEI);
						newPage = true;
						contentStream.close();
						y = 720f;
					} else {
						y = y - 12f;
					}
					montoMinAdicionalesTigo = utils.roundOutDecimal(montoMinAdicionalesTigo, 2);
					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1),
							PDPageContentStream.AppendMode.APPEND, true);

					y = content.callPageContent(document, contentStream,
							document.getPage(document.getNumberOfPages() - 1), minAdicionalesTigo, titleHeaderTable,
							pageTemplate, "TOTAL Minutos Adicionales a Tigo ", duracion,
							"$          " + String.valueOf(this.utils.formatAmount(montoMinAdicionalesTigo)), objBill,
							numberDEI, y);
				}

				////////////////////////////////////////////////////////////////////
				if (!minTigoFijoAdicional.isEmpty()) {
					tiempoBase = String
							.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinTigoFijoAdicional) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoMinTigoFijoAdicional - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					if (!newPage) {
						PDPage pagenew = new PDPage(PDRectangle.A4);
						
						contentStream = pageTemplate.newPage(document, pagenew, objBill, numberDEI);
						contentStream.close();
						newPage = true;
						y = 720f;
					} else {
						y = y - 12f;
					}
					montoMinTigoFijoAdicional = utils.roundOutDecimal(montoMinTigoFijoAdicional, 2);
					//nuevo
					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1), PDPageContentStream.AppendMode.APPEND, true);
					y = content.callPageContent(document, contentStream, document.getPage(document.getNumberOfPages()-1), minTigoFijoAdicional, titleHeaderTable,
							pageTemplate, "TOTAL Min.Tigo-Fijo Adicional ", duracion,
							"$          " + String.valueOf(this.utils.formatAmount(montoMinTigoFijoAdicional)), objBill,
							numberDEI, y);
				}
				////////////////////////////////////////////////////////////////////
				if (!minAdicionalOtrosOperadores.isEmpty()) {
					
					System.out.println("Otros Operadores");
					tiempoBase = String
							.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinAdicionalOtrosOperadores) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoMinAdicionalOtrosOperadores - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					
					if (!newPage) {
					//if (y < 100) {
						PDPage pagenew = new PDPage(PDRectangle.A4);

						contentStream = pageTemplate.newPage(document, pagenew, objBill, numberDEI);
						contentStream.close();
						newPage = true;
						y = 720f;
					} else {
						y = y - 12f;
					}
					
					montoMinAdicionalOtrosOperadores = utils.roundOutDecimal(montoMinAdicionalOtrosOperadores, 2);

					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1), PDPageContentStream.AppendMode.APPEND, true);
					y = content.callPageContent(document, contentStream, document.getPage(document.getNumberOfPages()-1) , minAdicionalOtrosOperadores,
							titleHeaderTable, pageTemplate, "TOTAL Minutos Adicionales Otros Operadores", duracion,
							"$          " + String.valueOf(this.utils.formatAmount(montoMinAdicionalOtrosOperadores)),
							objBill, numberDEI, y);
				}

				////////////////////////////////////////////////////////////////////
				if (!minNumerosAsterisco.isEmpty()) {
					tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinNumerosAsterisco) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoMinNumerosAsterisco - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					if (!newPage) {
						PDPage pagenew = new PDPage(PDRectangle.A4);

						contentStream = pageTemplate.newPage(document, pagenew, objBill, numberDEI);
						contentStream.close();
						newPage = true;
						y = 720f;
					} else {
						y = y - 12f;
					}
					
					montoMinNumerosAsterisco = utils.roundOutDecimal(montoMinNumerosAsterisco, 2);
					//nuevo
					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1), PDPageContentStream.AppendMode.APPEND, true);
					y = content.callPageContent(document, contentStream, document.getPage(document.getNumberOfPages()-1), minNumerosAsterisco, titleHeaderTable,
							pageTemplate, "TOTAL Minutos a Números Asterisco ", duracion,
							"$          " + String.valueOf(this.utils.formatAmount(montoMinNumerosAsterisco)), objBill,
							numberDEI, y);
				}
				
				////////////////////////////////////////////////////////////////////
				if (!minDestinosInternacionales.isEmpty()) {
					tiempoBase = String
							.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinDestinosInternacionales) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoMinDestinosInternacionales - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					if (!newPage) {
						PDPage pagenew = new PDPage(PDRectangle.A4);
						contentStream = pageTemplate.newPage(document, pagenew, objBill, numberDEI);
						contentStream.close();
						newPage = true;
						y = 720f;
					} else {
						y = y - 12f;
					}
					montoMinDestinosInternacionales = utils.roundOutDecimal(montoMinDestinosInternacionales, 2);
					//nuevo
					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1), PDPageContentStream.AppendMode.APPEND, true);
					y = content.callPageContent(document, contentStream, document.getPage(document.getNumberOfPages()-1), minDestinosInternacionales,
							titleHeaderTable, pageTemplate, "TOTAL Minutos Destinos Internacionales ", duracion,
							"$          " + String.valueOf(this.utils.formatAmount(montoMinDestinosInternacionales)),
							objBill, numberDEI, y);
				}
				
				////////////////////////////////////////////////////////////////////
				if (!minDestinosInternacionalesIncluPlan.isEmpty()) {
					tiempoBase = String
							.valueOf(this.utils
									.formatAmount(Double.valueOf(tiempoMinDestinosInternacionalesIncluPlan) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoMinDestinosInternacionalesIncluPlan - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					if (!newPage) {
						PDPage pagenew = new PDPage(PDRectangle.A4);
	
						contentStream = pageTemplate.newPage(document, pagenew, objBill, numberDEI);
						contentStream.close();
						newPage = true;
						y = 720f;
					} else {
						y = y - 12f;
					}
					montoMinDestinosInternacionalesIncluPlan = utils
							.roundOutDecimal(montoMinDestinosInternacionalesIncluPlan, 2);
					//nuevo
					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1), PDPageContentStream.AppendMode.APPEND, true);
					y = content.callPageContent(document, contentStream, document.getPage(document.getNumberOfPages()-1), minDestinosInternacionalesIncluPlan,
							titleHeaderTable, pageTemplate, "TOTAL Minutos Internacionales Incluidos en Plan ",
							duracion,
							"$          "
									+ String.valueOf(this.utils.formatAmount(montoMinDestinosInternacionalesIncluPlan)),
							objBill, numberDEI, y);
				}

				////////////////////////////////////////////////////////////////////
				if (!minTigoFijo.isEmpty()) {
					tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinTigoFijo) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoMinTigoFijo - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					if (!newPage) {
						PDPage pagenew = new PDPage(PDRectangle.A4);
						contentStream = pageTemplate.newPage(document, pagenew, objBill, numberDEI);
						contentStream.close();
						newPage = true;
						y = 720f;
					} else {
						y = y - 12f;
					}
					montoMinTigoFijo = utils.roundOutDecimal(montoMinTigoFijo, 2);
					//nuevo
					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1), PDPageContentStream.AppendMode.APPEND, true);
					y = content.callPageContent(document, contentStream, document.getPage(document.getNumberOfPages()-1), minTigoFijo, titleHeaderTable,
							pageTemplate, "TOTAL Minutos Adicionales Tigo-Fijo ", duracion,
							"$          " + String.valueOf(this.utils.formatAmount(montoMinTigoFijo)), objBill,
							numberDEI, y);
				}

				////////////////////////////////////////////////////////////////////
				if (!minTigoFijoOtrosOperadores.isEmpty()) {
					tiempoBase = String
							.valueOf(this.utils.formatAmount(Double.valueOf(tiempoMinTigoFijoOtrosOperadores) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoMinTigoFijoOtrosOperadores - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					if (!newPage) {
						PDPage pagenew = new PDPage(PDRectangle.A4);

						contentStream = pageTemplate.newPage(document, pagenew, objBill, numberDEI);
						contentStream.close();
						newPage = true;
						y = 720f;
					} else {
						y = y - 12f;
					}
					montoMinTigoFijoOtrosOperadores = utils.roundOutDecimal(montoMinTigoFijoOtrosOperadores, 2);
					//nuevo
					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1), PDPageContentStream.AppendMode.APPEND, true);
					y = content.callPageContent(document, contentStream, document.getPage(document.getNumberOfPages() - 1), minTigoFijoOtrosOperadores,
							titleHeaderTable, pageTemplate, "TOTAL Minutos Adicionales Otros Operadores Fijos ",
							duracion,
							"$          " + String.valueOf(this.utils.formatAmount(montoMinTigoFijoOtrosOperadores)),
							objBill, numberDEI, y);
				}

				////////////////////////////////////////////////////////////////////
				if (!minIcluPlan.isEmpty() || !freeInternationalCall.isEmpty() || !minAdicionalesTigo.isEmpty()
						|| !minTigoFijoAdicional.isEmpty() || !minAdicionalOtrosOperadores.isEmpty()
						|| !minNumerosAsterisco.isEmpty() || !minDestinosInternacionales.isEmpty()
						|| !minDestinosInternacionalesIncluPlan.isEmpty() || !minTigoFijo.isEmpty()
						|| !minTigoFijoOtrosOperadores.isEmpty()) {
					// Final Page
					// PageTemplate.newPageAll(document, pdfDoc, objBill, numberDEI);
					long time = tiempoMinIcluPlan + tiempoFreeInternationalCall + tiempoMinAdicionalesTigo
							+ tiempoMinTigoFijoAdicional + tiempoMinAdicionalOtrosOperadores + tiempoMinNumerosAsterisco
							+ tiempoMinDestinosInternacionales + tiempoMinDestinosInternacionalesIncluPlan
							+ tiempoMinTigoFijo + tiempoMinTigoFijoOtrosOperadores;
					tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(time) / 60)).replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = time - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					contentStream.close();
					contentStream = new PDPageContentStream(document, document.getPage(document.getNumberOfPages() - 1),
							PDPageContentStream.AppendMode.APPEND, true);
					
					content.callFinalPageContent(document, contentStream, document.getPage(document.getNumberOfPages() - 1), titleHeaderTable, pageTemplate, objBill, numberDEI,
							"$        " + utils.formatAmount(montoMinIcluPlan + montoFreeInternationalCall
									+ montoMinAdicionalesTigo + montoMinTigoFijoAdicional
									+ montoMinAdicionalOtrosOperadores + montoMinNumerosAsterisco
									+ montoMinDestinosInternacionales + montoMinDestinosInternacionalesIncluPlan
									+ montoMinTigoFijo + montoMinTigoFijoOtrosOperadores),
							"$  0.0",
							"$        " + utils.formatAmount(montoMinIcluPlan + montoFreeInternationalCall
									+ montoMinAdicionalesTigo + montoMinTigoFijoAdicional
									+ montoMinAdicionalOtrosOperadores + montoMinNumerosAsterisco
									+ montoMinDestinosInternacionales + montoMinDestinosInternacionalesIncluPlan
									+ montoMinTigoFijo + montoMinTigoFijoOtrosOperadores),
							duracion, "0:0", duracion, y);
					contentStream.close();
				}
				
//////////////////////////////////////Roaming				
				if (!llamadasRoaming.isEmpty()) {
					tiempoBase = String.valueOf(this.utils.formatAmount(Double.valueOf(tiempoLlamadasRoaming) / 60))
							.replace(".", ":");
					tiempoSeparado = tiempoBase.split(":");
					tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
					tiempoMinutos = tiempoLlamadasRoaming - tiempoMinutos;
					if (tiempoMinutos < 10) {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":0"
								+ tiempoMinutos;
					} else {
						duracion = utils.spaceCeroBefore(tiempoSeparado[0], 2 - tiempoSeparado[0].length()) + ":"
								+ utils.spaceCero(String.valueOf(tiempoMinutos),
										2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
					}
					PDPage pageR = new PDPage(PDRectangle.A4);
					PDPageContentStream contentStreamMR = pageTemplate.newPageRoaming(document, pageR, objBill,
							numberDEI, 0, new ResumenInformation());
					montoLlamadasRoaming = utils.roundOutDecimal(montoLlamadasRoaming, 4);
					llamadasRoaming.add(new Roaming(" ", " ", " Total Min.", duracion, " ", " ", "Total Valor",
							String.valueOf(utils.formatAmountFour(montoLlamadasRoaming))));
					content.callPageContentRoamingCalls(document, contentStreamMR, pageR, llamadasRoaming,
							titleHeaderTable, pageTemplate, "TOTAL", duracion, "SALDO TOTAL", objBill, numberDEI, 0,
							new ResumenInformation());
				}

				if (!mensajesRoaming.isEmpty()) {
					PDPage pageMR = new PDPage(PDRectangle.A4);
					PDPageContentStream contentStreamMR = pageTemplate.newPageRoaming(document, pageMR, objBill,
							numberDEI, 1, new ResumenInformation());
					montoMensajesRoaming = utils.roundOutDecimal(montoMensajesRoaming, 4);
					mensajesRoaming.add(
							new Roaming(" ", " ", " Total Msj.", String.valueOf(tiempoMensajesRoaming) + ".00", " ",
									" ", "Total Valor", String.valueOf(utils.formatAmountFour(montoMensajesRoaming))));
					content.callPageContentRoaming(document, contentStreamMR, pageMR, mensajesRoaming, titleHeaderTable,
							pageTemplate, "TOTAL", String.valueOf(tiempoMensajesRoaming), "SALDO TOTAL", objBill,
							numberDEI, 1, new ResumenInformation());
				}

				if (!navRoaming.isEmpty()) {
					PDPage pageNR = new PDPage(PDRectangle.A4);
					PDPageContentStream contentStreamNR = pageTemplate.newPageRoaming(document, pageNR, objBill,
							numberDEI, 2, new ResumenInformation());
					montoNavRoaming = utils.roundOutDecimal(montoNavRoaming, 4);
					navRoaming.add(new RoamingNav(" ", " ", " Total Nav.", String.valueOf(tiempoNavRoaming) + ".0000",
							" ", "Total Valor", String.valueOf(utils.formatAmountFour(montoNavRoaming))));
					content.callPageContentRoamingNav(document, contentStreamNR, pageNR, navRoaming, titleHeaderTable,
							pageTemplate, "TOTAL", String.valueOf(tiempoNavRoaming) + ".0000", "SALDO TOTAL", objBill,
							numberDEI, 2, new ResumenInformation());
					
				}
				contentStream.close();
				
				
				// balance no unificado
				//if (1 != 1) {
				if(cycleBalance(objBill.getBILLRUN().get(0).getBILLCYCLEINFO().getBILLCYCLEID().substring(6),"")) {
					HashMap<String, Double> mapa = new HashMap<>();
					String ajusteTexto = "";
					int index = 1;
					Double temp = 0.0;
					// estos son los ajustes
					if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getARTRANS().isEmpty()) {
						// int index = 1;
						for (ARTRANS map : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getARTRANS()) {
							if (!map.getDESC().toLowerCase().contains("payment")) {
								temp = mapa.get(map.getTRANSTYPE() + "-" + map.getDESC().trim()) == null ? 0.0
										: mapa.get(map.getTRANSTYPE() + "-" + map.getDESC().trim());
								mapa.put((index + "*" + map.getTRANSTYPE() + "-" + map.getDESC().trim())
										.replaceAll("\\n", ""), Double.parseDouble(map.getTRANSAMT()));
//								mapa.put((map.getTRANSTYPE() + "-" + map.getDESC().trim()).replaceAll("\\n", ""),
//										Double.parseDouble(map.getTRANSAMT()) + temp);
								index++;
							}
						}
					}
					HashMap<String, Double> mapa2 = new HashMap<>();
					mapa2 = mapa;
					boolean test = false;

					while (test == false) {
						boolean salio = false;
						mapa = mapa2;
						for (String map : mapa.keySet()) {
							Double precio = mapa.get(map);

							for (String map2 : mapa.keySet()) {
								if (precio == -mapa.get(map2)) {
									mapa2.remove(map2);
									mapa2.remove(map);
									salio = true;
									break;
								}
							}
							if (salio == true) {
								break;
							}
						}
						if (salio == false) {
							test = true;
						}
					}

					temp = 0.0;
					HashMap<String, Double> mapa3 = new HashMap<>();
					for (String map2 : mapa.keySet()) {
						int indiceSigno = map2.indexOf('*');
						temp = mapa3.get(map2.substring(indiceSigno + 1)) == null ? 0.00
								: +mapa3.get(map2.substring(indiceSigno + 1));

						mapa3.put(map2.substring(indiceSigno + 1), temp + mapa.get(map2));
					}
					mapa = mapa3;

//estos son los descuentos
//					for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY map : objBill
//							.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
//						for(hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM map2 : map
//								.getCATEGORYCHARGESUMM()  ) {
//							if (Double.parseDouble(map2.getCHGFEEWTAX()) < 0) {
//								mapa.put((index + "*" + map2.getDESC().trim()).replaceAll("\\n", ""),
//										Double.parseDouble(map2.getCHGFEEWTAX()));
//								index++;
//							}
//						}
//					}
					PDPage page4 = new PDPage(PDRectangle.A4);
					document.addPage(page4);
					PDPageContentStream contentStream2 = new PDPageContentStream(document, page4);
					for (String texto : mapa.keySet()) {
						String ajuste = texto;
						ajusteTexto += ajuste + "\n";
					}

					int cant = mapa.size() + 1;
					int img = 278 - cant * 8; // restar
					int esc = 90 + cant * 8;// sumar
					int parr = 300 - cant * 8;
					pageTemplate.pageAccountStatus(document, contentStream2, page4, objBill, img, esc, parr);

					content.statusPageContent(document, contentStream2, page4, value, dateInvoiceInformation,
							customersInformation, coustumer, detail, objBill, deadLine, invoiceInit, invoiceEnd,
							ajusteTexto, img, esc, parr, mapa);

					pageTemplate.pageAccountStatus(document, contentStream, page4, objBill, img, esc, parr);

					content.statusPageContent(document, contentStream, page4, value, dateInvoiceInformation,
							customersInformation, coustumer, detail, objBill, deadLine, invoiceInit, invoiceEnd,
							ajusteTexto, img, esc, parr, mapa);
					contentStream2.close();

				}

				contentStream.close();
				document.save(byteArrayOutputStream);
				String base = base64.encodeToString(byteArrayOutputStream.toByteArray());

				encodedFile = "data:application/pdf;base64," + base;
				document.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Error al Generar Base 64: " + e.getMessage(), e);
		} finally {
			System.out.println("termino el pdf");
		}
		return encodedFile;
	}

	public String unificadaFact(PDDocument document, PDPageContentStream contentStream, PDPage page, long idDi,
			BILLINFO objBill, PageTemplate pageTemplate, PageContent content, ValuePay value,
			DataInvoice dateInvoiceInformation, Customers customersInformation, ResumenInformation coustumer,
			PlanTableDetail detail, String deadLine, String invoiceInit, String invoiceEnd, Base64 base64,
			final String numberDEI)
			throws TransformerConfigurationException, JAXBException, TransformerFactoryConfigurationError, IOException {
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		logger.info(Calendar.getInstance().getTime() + "- Id:" + idDi + " - "
				+ "procesando la pagina informacion general de factura");
		// la pag ya esta creada es la page 1
		// pdfDoc.addNewPage();
		// document = new Document(pdfDoc);
//		document.setMargins(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constDocumentMarginTop,
//				InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constDocumentMarginDown);
		String encodedFile = "";
		pageTemplate.firstPage(document, contentStream, page, objBill);
		content.firstPageContentUnified(document, contentStream, page, value, dateInvoiceInformation,
				customersInformation, coustumer, detail, objBill, deadLine, invoiceInit, invoiceEnd);

		PDPage page1 = new PDPage(PDRectangle.A4);
		document.addPage(page1);
		contentStream.close();
		contentStream = new PDPageContentStream(document, page1);
		pageTemplate.secondPageUnified(document, contentStream, page1, objBill, numberDEI, true, false);

		final CallTables titleHeaderTable = new CallTables();
		List<SumConsumeDetail> summaryList = new ArrayList<SumConsumeDetail>();
		int countSubsInfo = 1;
		List<SumConsumeSpecific> primarOferList = new ArrayList<SumConsumeSpecific>();
		List<SumConsumeSpecific> serviVozferList = new ArrayList<SumConsumeSpecific>();
		List<SumConsumeSpecific> mensajServList = new ArrayList<SumConsumeSpecific>();
		List<SumConsumeSpecific> planInternetList = new ArrayList<SumConsumeSpecific>();
		List<SumConsumeSpecific> rifaEncuestaList = new ArrayList<SumConsumeSpecific>();

		List<SumConsumeSpecific> otrosCargosExentosList = new ArrayList<SumConsumeSpecific>();
		List<SumConsumeSpecific> otrosCargosServiciosList = new ArrayList<SumConsumeSpecific>();
		List<SumConsumeSpecific> rebajasDescuentosList = new ArrayList<SumConsumeSpecific>();
//		Double totalCuotaEquip = 0.00;
//		String total = "0.00";

		if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			for (SUBSINFO subs : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO()) {
				SumConsumeDetail summary = new SumConsumeDetail();
				summary.setNumero(String.valueOf(countSubsInfo));
				summary.setTelefono(subs.getPRIMARYIDENTIFIER());
				summary.setPlanOferPrimar("0.00");
				summary.setPlanServiVoz("0.00");
				summary.setMensjServicios("0.00");
				summary.setRifasEncue("0.00");
				summary.setPlanServInter("0.00");
				summary.setOtroCargosServ("0.00");
				summary.setOtroCargoServSinImp("0.00");
				summary.setRebajasDescuentos("0.00");
				summary.setImpuestoRifasPremios("0.00");
				summary.setImpuesto15("0.00");
				summary.setCuotaEquipo("0.00");
				summary.setTotalPagar("0.00");

				Double totalPagar = 0.00;
				Double totalIva = 0.00;

				for (DISPFEECATEGORY dispCategory : subs.getSUBSBILLEDCHARGESUMM().getDISPFEECATEGORY()) {

					Double rebajaDescuen = 0.00;

					try {

						if (dispCategory.getDISPFEECATEGORY().contains("C_VOICE_PLAN_SERVICE")) {
							Double totalplanOferPrim = 0.00;
							Double totalplanServiVoz = 0.00;
							for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {

								if (catChargeSumm.getDISPFEEITEMGROUP().equalsIgnoreCase("C_PRIMARY_VOICE")) {
									if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
										totalplanOferPrim = totalplanOferPrim
												+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
										totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
												- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));
										// obtainDataSummary(primarOferList, catChargeSumm);
									}
									if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
										rebajaDescuen = rebajaDescuen
												+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
										// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
									}
								} else {
									if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
										totalplanServiVoz = totalplanServiVoz
												+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
										totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
												- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

										// obtainDataSummary(serviVozferList, catChargeSumm);
									}
									if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
										rebajaDescuen = rebajaDescuen
												+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
										// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
									}
								}
							}

							if (totalplanOferPrim > 0) {
								summary.setPlanOferPrimar(
										utils.formatAmount(utils.roundOutDecimal(totalplanOferPrim, 2)));
								totalPagar = totalPagar + totalplanOferPrim;
							}
							if (totalplanServiVoz > 0) {
								summary.setPlanServiVoz(
										utils.formatAmount(utils.roundOutDecimal(totalplanServiVoz, 2)));
								totalPagar = totalPagar + totalplanServiVoz;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_SMS_SERVICES")) {
							Double totalMensajServ = 0.00;
							for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalMensajServ = totalMensajServ
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
									totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
											- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

									// obtainDataSummary(mensajServList, catChargeSumm);
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
									// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
								}
							}

							if (totalMensajServ > 0) {
								summary.setMensjServicios(
										utils.formatAmount(utils.roundOutDecimal(totalMensajServ, 2)));
								totalPagar = totalPagar + totalMensajServ;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_RAFFLES")) {

							Double totalRifEncue = 0.00;
							Double totalImpRifEncue = 0.00;
							for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalRifEncue = totalRifEncue + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
									totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
											- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

									// obtainDataSummary(rifaEncuestaList, catChargeSumm);
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
									// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
								}
							}

							if (totalRifEncue > 0) {
								totalImpRifEncue = totalRifEncue * 0.05;
								// obtainDataSummaryRifasEncuestas(rifaEncuestaList, 1.0, "5% Rifas y Premios",
								// totalImpRifEncue);

								summary.setRifasEncue(utils.formatAmount(utils.roundOutDecimal(totalRifEncue, 2)));
								// summary.setImpuestoRifasPremios(utils.formatAmount(utils.roundOutDecimal(totalImpRifEncue,
								// 2)));
								totalPagar = totalPagar + totalRifEncue;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_OTHER_SERVICES")) {

							Double totalOtroCargServ = 0.00;
							for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalOtroCargServ = totalOtroCargServ
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
									totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
											- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

									// obtainDataSummary(otrosCargosServiciosList, catChargeSumm);
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
									// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
								}
							}

							if (totalOtroCargServ > 0) {
								summary.setOtroCargosServ(
										utils.formatAmount(utils.roundOutDecimal(totalOtroCargServ, 2)));
								totalPagar = totalPagar + totalOtroCargServ;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_OTHER_CHARGES")) {

							Double totalOtroCargServSinImp = 0.00;
							for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalOtroCargServSinImp = totalOtroCargServSinImp
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
									totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
											- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

									// obtainDataSummary(otrosCargosExentosList, catChargeSumm);
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
									// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
								}
							}
							if (totalOtroCargServSinImp > 0) {
								summary.setOtroCargoServSinImp(
										utils.formatAmount(utils.roundOutDecimal(totalOtroCargServSinImp, 2)));
								totalPagar = totalPagar + totalOtroCargServSinImp;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_INT_PLANS_SERVICES")) {

							Double totalPlanServInter = 0.00;
							for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalPlanServInter = totalPlanServInter
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
									totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
											- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

									// obtainDataSummary(planInternetList, catChargeSumm);
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
									// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
								}
							}

							if (totalPlanServInter > 0) {
								summary.setPlanServInter(
										utils.formatAmount(utils.roundOutDecimal(totalPlanServInter, 2)));
								totalPagar = totalPagar + totalPlanServInter;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")) {

							Double totalCuotaEquip = 0.00;
							for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalCuotaEquip = totalCuotaEquip
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
								}
							}

							if (totalCuotaEquip > 0) {
								summary.setCuotaEquipo(utils.formatAmount(utils.roundOutDecimal(totalCuotaEquip, 2)));
								totalPagar = totalPagar + totalCuotaEquip;
							}
						}

						if (rebajaDescuen > 0) {
							String[] completeDecimal = String.valueOf(rebajaDescuen).split("\\.");
							String total = completeDecimal[0] + "."
									+ utils.spaceCero(completeDecimal[1], 2 - completeDecimal[1].length());
							total = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(total), 2));
							summary.setRebajasDescuentos(total);
						}

					} catch (Exception ex) {
						logger.info(ex.getLocalizedMessage());
						ex.printStackTrace();
					}
				}

				if (totalPagar > 0) {
					String[] completeDecimal2 = String.valueOf(totalIva).split("\\.");
					String total2 = completeDecimal2[0] + "."
							+ utils.spaceCero(completeDecimal2[1], 2 - completeDecimal2[1].length());
					total2 = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(total2), 2));
					summary.setImpuesto15(total2);

					totalPagar = totalPagar + Double.parseDouble(total2)
							- Double.valueOf(summary.getRebajasDescuentos());
					String[] completeDecimal = String.valueOf(totalPagar).split("\\.");
					String total = completeDecimal[0] + "."
							+ utils.spaceCero(completeDecimal[1], 2 - completeDecimal[1].length());
					total = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(total), 2));
					summary.setTotalPagar(total);
				}
				summaryList.add(summary);
				countSubsInfo++;
			}
		}
		if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			for (CROSSPAYSUBS subs : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS()) {

				SumConsumeDetail summary = new SumConsumeDetail();
				summary.setNumero(String.valueOf(countSubsInfo));
				summary.setTelefono(subs.getPRIMARYIDENTIFIER());
				summary.setPlanOferPrimar("0.00");
				summary.setPlanServiVoz("0.00");
				summary.setMensjServicios("0.00");
				summary.setRifasEncue("0.00");
				summary.setPlanServInter("0.00");
				summary.setOtroCargosServ("0.00");
				summary.setOtroCargoServSinImp("0.00");
				summary.setRebajasDescuentos("0.00");
				summary.setImpuestoRifasPremios("0.00");
				summary.setImpuesto15("0.00");
				summary.setCuotaEquipo("0.00");
				summary.setTotalPagar("0.00");

				Double totalPagar = 0.00;
				Double totalIva = 0.00;

				for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY dispCategory : subs
						.getCROSSPAYSUBSBILLEDCHARGESUMM().getDISPFEECATEGORY()) {

					Double rebajaDescuen = 0.00;

					try {
						if (dispCategory.getDISPFEECATEGORY().contains("C_VOICE_PLAN_SERVICE")) {
							Double totalplanOferPrim = 0.00;
							Double totalplanServiVoz = 0.00;
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catChargeSumm : dispCategory
									.getCATEGORYCHARGESUMM()) {

								if (catChargeSumm.getDISPFEEITEMGROUP().equalsIgnoreCase("C_PRIMARY_VOICE")) {
									if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
										totalplanOferPrim = totalplanOferPrim
												+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
										totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
												- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

										// obtainDataSummary(primarOferList, catChargeSumm);
									}
									if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
										rebajaDescuen = rebajaDescuen
												+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
										// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
									}
								} else {
									if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
										totalplanServiVoz = totalplanServiVoz
												+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
										totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
												- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

										// obtainDataSummary(serviVozferList, catChargeSumm);
									}
									if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
										rebajaDescuen = rebajaDescuen
												+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
										// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
									}
								}
							}

							if (totalplanOferPrim > 0) {
								summary.setPlanOferPrimar(
										utils.formatAmount(utils.roundOutDecimal(totalplanOferPrim, 2)));
								totalPagar = totalPagar + totalplanOferPrim;
							}
							if (totalplanServiVoz > 0) {
								summary.setPlanServiVoz(
										utils.formatAmount(utils.roundOutDecimal(totalplanServiVoz, 2)));
								totalPagar = totalPagar + totalplanServiVoz;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_SMS_SERVICES")) {
							Double totalMensajServ = 0.00;
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catChargeSumm : dispCategory
									.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalMensajServ = totalMensajServ
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
									totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
											- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

									// obtainDataSummary(mensajServList, catChargeSumm);
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
									// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
								}
							}

							if (totalMensajServ > 0) {
								summary.setMensjServicios(
										utils.formatAmount(utils.roundOutDecimal(totalMensajServ, 2)));
								totalPagar = totalPagar + totalMensajServ;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_RAFFLES")) {

							Double totalRifEncue = 0.00;
							Double totalImpRifEncue = 0.00;
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catChargeSumm : dispCategory
									.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalRifEncue = totalRifEncue + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
									totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
											- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

									// obtainDataSummary(rifaEncuestaList, catChargeSumm);
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
									// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
								}
							}

							if (totalRifEncue > 0) {

								totalImpRifEncue = totalRifEncue * 0.05;
								// obtainDataSummaryRifasEncuestas(rifaEncuestaList, 1.0, "5% Rifas y Premios",
								// totalImpRifEncue);

								summary.setRifasEncue(utils.formatAmount(utils.roundOutDecimal(totalRifEncue, 2)));
								// summary.setImpuestoRifasPremios(utils.formatAmount(utils.roundOutDecimal(totalImpRifEncue,
								// 2)));
								totalPagar = totalPagar + totalRifEncue;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_OTHER_SERVICES")) {

							Double totalOtroCargServ = 0.00;
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catChargeSumm : dispCategory
									.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalOtroCargServ = totalOtroCargServ
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
									totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
											- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

									// obtainDataSummary(otrosCargosServiciosList, catChargeSumm);
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
									// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
								}
							}

							if (totalOtroCargServ > 0) {
								summary.setOtroCargosServ(
										utils.formatAmount(utils.roundOutDecimal(totalOtroCargServ, 2)));
								totalPagar = totalPagar + totalOtroCargServ;
							}

						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_OTHER_CHARGES")) {

							Double totalOtroCargServSinImp = 0.00;
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catChargeSumm : dispCategory
									.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalOtroCargServSinImp = totalOtroCargServSinImp
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
									totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
											- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

									// obtainDataSummary(otrosCargosExentosList, catChargeSumm);
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
									// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
								}
							}

							if (totalOtroCargServSinImp > 0) {
								summary.setOtroCargoServSinImp(
										utils.formatAmount(utils.roundOutDecimal(totalOtroCargServSinImp, 2)));
								totalPagar = totalPagar + totalOtroCargServSinImp;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_INT_PLANS_SERVICES")) {

							Double totalPlanServInter = 0.00;
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catChargeSumm : dispCategory
									.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalPlanServInter = totalPlanServInter
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
									totalIva = totalIva + (Double.parseDouble(catChargeSumm.getCHGFEEWTAX())
											- Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));

									// obtainDataSummary(planInternetList, catChargeSumm);
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
									// obtainDataSummary(rebajasDescuentosList, catChargeSumm);
								}
							}

							if (totalPlanServInter > 0) {
								summary.setPlanServInter(
										utils.formatAmount(utils.roundOutDecimal(totalPlanServInter, 2)));
								totalPagar = totalPagar + totalPlanServInter;
							}
						}

						if (dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")) {
							Double totalCuotaEquip = 0.00;
							for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catChargeSumm : dispCategory
									.getCATEGORYCHARGESUMM()) {
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
									totalCuotaEquip = totalCuotaEquip
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
								}
								if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
									rebajaDescuen = rebajaDescuen
											+ Double.parseDouble(catChargeSumm.getCHGFEEWOTAX().replace("-", ""));
								}
							}

							if (totalCuotaEquip > 0) {
								summary.setCuotaEquipo(utils.formatAmount(utils.roundOutDecimal(totalCuotaEquip, 2)));
								totalPagar = totalPagar + totalCuotaEquip;
							}
						}

						if (rebajaDescuen > 0) {
							String[] completeDecimal = String.valueOf(rebajaDescuen).split("\\.");
							String total = completeDecimal[0] + "."
									+ utils.spaceCero(completeDecimal[1], 2 - completeDecimal[1].length());
							total = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(total), 2));
							summary.setRebajasDescuentos(total);
						}

					} catch (Exception ex) {
						logger.info(ex.getLocalizedMessage());
						ex.printStackTrace();
					}
				}

				if (totalPagar > 0) {

					String[] completeDecimal2 = String.valueOf(totalIva).split("\\.");
					String total2 = completeDecimal2[0] + "."
							+ utils.spaceCero(completeDecimal2[1], 2 - completeDecimal2[1].length());
					total2 = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(total2), 2));
					summary.setImpuesto15(total2);

					totalPagar = totalPagar + Double.parseDouble(total2)
							- Double.valueOf(summary.getRebajasDescuentos());
					String[] completeDecimal = String.valueOf(totalPagar).split("\\.");
					String total = completeDecimal[0] + "."
							+ utils.spaceCero(completeDecimal[1], 2 - completeDecimal[1].length());
					total = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(total), 2));
					summary.setTotalPagar(total);
				}

				summaryList.add(summary);
				countSubsInfo++;
			}
		}

		content.callPageContentUnified(document, contentStream, page1, summaryList, titleHeaderTable, pageTemplate,
				objBill, numberDEI);
		pageTemplate.secondPageUnified(document, contentStream, page1, objBill, numberDEI, false, true);

		for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY sumBill : objBill
				.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
			if ("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(sumBill.getDISPFEECATEGORY())) {
				for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catSum : sumBill
						.getCATEGORYCHARGESUMM()) {
					if ("C_PRIMARY_VOICE".equalsIgnoreCase(catSum.getDISPFEEITEMGROUP())) {
						if (Double.valueOf(catSum.getCHGFEEWOTAX()) > 0) {
							obtainDataSummaryNew(primarOferList, catSum);
						} else if (Double.valueOf(catSum.getCHGFEEWOTAX()) < 0) {
							obtainDataSummaryNew(rebajasDescuentosList, catSum);
						}
					} else {
						if (Double.valueOf(catSum.getCHGFEEWOTAX()) > 0) {
							obtainDataSummaryNew(serviVozferList, catSum);
						} else if (Double.valueOf(catSum.getCHGFEEWOTAX()) < 0) {
							obtainDataSummaryNew(rebajasDescuentosList, catSum);
						}
					}
				}
			}
			if ("C_SMS_SERVICES".equalsIgnoreCase(sumBill.getDISPFEECATEGORY())) {
				for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catSum : sumBill
						.getCATEGORYCHARGESUMM()) {
					if (Double.valueOf(catSum.getCHGFEEWOTAX()) > 0) {
						obtainDataSummaryNew(mensajServList, catSum);
					} else if (Double.valueOf(catSum.getCHGFEEWOTAX()) < 0) {
						obtainDataSummaryNew(rebajasDescuentosList, catSum);
					}
				}
			}
			if ("C_INT_PLANS_SERVICES".equalsIgnoreCase(sumBill.getDISPFEECATEGORY())) {
				for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catSum : sumBill
						.getCATEGORYCHARGESUMM()) {
					if (Double.valueOf(catSum.getCHGFEEWOTAX()) > 0) {
						obtainDataSummaryNew(planInternetList, catSum);
					} else if (Double.valueOf(catSum.getCHGFEEWOTAX()) < 0) {
						obtainDataSummaryNew(rebajasDescuentosList, catSum);
					}
				}
			}
			if ("C_OTHER_CHARGES".equalsIgnoreCase(sumBill.getDISPFEECATEGORY())) {
				for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catSum : sumBill
						.getCATEGORYCHARGESUMM()) {
					if (Double.valueOf(catSum.getCHGFEEWOTAX()) > 0) {
						obtainDataSummaryNew(otrosCargosExentosList, catSum);
					} else if (Double.valueOf(catSum.getCHGFEEWOTAX()) < 0) {
						obtainDataSummaryNew(rebajasDescuentosList, catSum);
					}
				}
			}
			if ("C_OTHER_SERVICES".equalsIgnoreCase(sumBill.getDISPFEECATEGORY())) {
				for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catSum : sumBill
						.getCATEGORYCHARGESUMM()) {
					if (Double.valueOf(catSum.getCHGFEEWOTAX()) > 0) {
						obtainDataSummaryNew(otrosCargosServiciosList, catSum);
					} else if (Double.valueOf(catSum.getCHGFEEWOTAX()) < 0) {
						obtainDataSummaryNew(rebajasDescuentosList, catSum);
					}
				}
			}
			if ("C_RAFFLES".equalsIgnoreCase(sumBill.getDISPFEECATEGORY())) {
				for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catSum : sumBill
						.getCATEGORYCHARGESUMM()) {
					if (Double.valueOf(catSum.getCHGFEEWOTAX()) > 0) {
						Double totalImpRifEncue = Double.valueOf(catSum.getCHGFEEWOTAX()) * 0.05;
						obtainDataSummaryRifasEncuestas(rifaEncuestaList, 1.0, "5% Rifas y Premios", totalImpRifEncue);
						obtainDataSummaryNew(rifaEncuestaList, catSum);
					} else if (Double.valueOf(catSum.getCHGFEEWOTAX()) < 0) {
						obtainDataSummaryNew(rebajasDescuentosList, catSum);
					}
				}
			}
		}
		setupDataSummary(primarOferList);
		setupDataSummary(serviVozferList);
		setupDataSummary(mensajServList);
		setupDataSummary(planInternetList);
		setupDataSummary(rifaEncuestaList);
		setupDataSummary(otrosCargosExentosList);
		setupDataSummary(otrosCargosServiciosList);
		setupDataSummary(rebajasDescuentosList);

		PDPage page3 = new PDPage(PDRectangle.A4);
		document.addPage(page3);
		contentStream = new PDPageContentStream(document, page3);
		pageTemplate.secondPageUnified(document, contentStream, page3, objBill, numberDEI, false, false);

		content.callPageContentUnifiedSummary(document, contentStream, page3, primarOferList, serviVozferList,
				mensajServList, planInternetList, rifaEncuestaList, otrosCargosExentosList, otrosCargosServiciosList,
				rebajasDescuentosList, titleHeaderTable);
		// balance unificada
		contentStream.close();
//		if (1 != 2) {
		if(cycleBalanceUnified(objBill.getBILLRUN().get(0).getBILLCYCLEINFO().getBILLCYCLEID().substring(6),"")) {
			HashMap<String, Double> mapa = new HashMap<>();
			String ajusteTexto = "";
			int index = 1;
			Double temp = 0.0;

			// esto son los ajustes
			if (!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getARTRANS().isEmpty()) {
				for (ARTRANS map : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getARTRANS()) {
					if (!map.getDESC().toLowerCase().contains("payment")) {
						temp = mapa.get(map.getTRANSTYPE() + "-" + map.getDESC().trim()) == null ? 0.0
								: mapa.get(map.getTRANSTYPE() + "-" + map.getDESC().trim());
						mapa.put((index + "*" + map.getTRANSTYPE() + "-" + map.getDESC().trim()).replaceAll("\\n", ""),
								Double.parseDouble(map.getTRANSAMT()));
					}
					index++;
				}
			}
			HashMap<String, Double> mapa2 = new HashMap<>();
			mapa2 = mapa;
			boolean test = false;

			while (test == false) {
				boolean salio = false;
				mapa = mapa2;
				for (String map : mapa.keySet()) {
					Double precio = mapa.get(map);

					for (String map2 : mapa.keySet()) {
						if (precio == -mapa.get(map2)) {
							mapa2.remove(map2);
							mapa2.remove(map);
							salio = true;
							break;
						}
					}
					if (salio == true) {
						break;
					}

				}
				if (salio == false) {
					test = true;
				}
			}

			temp = 0.0;
			HashMap<String, Double> mapa3 = new HashMap<>();
			for (String map2 : mapa.keySet()) {
				int indiceSigno = map2.indexOf('*');
				temp = mapa3.get(map2.substring(indiceSigno + 1)) == null ? 0.00
						: +mapa3.get(map2.substring(indiceSigno + 1));

				mapa3.put(map2.substring(indiceSigno + 1), temp + mapa.get(map2));
			}
			mapa = mapa3;
			// estos son los descuentos
//			for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY map : objBill
//					.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
//				for(hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM map2 : map
//						.getCATEGORYCHARGESUMM()  ) {
//					if (Double.parseDouble(map2.getCHGFEEWTAX()) < 0) {
//						mapa.put((index + "*" + map2.getDESC().trim()).replaceAll("\\n", ""),
//								Double.parseDouble(map2.getCHGFEEWTAX()));
//						index++;
//					}
//				}
//			}

			for (String texto : mapa.keySet()) {
				String ajuste = texto;
				ajusteTexto += ajuste + "\n";
			}

			int cant = mapa.size() + 1;
			int img = 278 - cant * 8; // restar
			int esc = 90 + cant * 8;// sumar
			int parr = 300 - cant * 8;

			PDPage page4 = new PDPage(PDRectangle.A4);
			document.addPage(page4);
			contentStream = new PDPageContentStream(document, page4);

			pageTemplate.pageAccountStatus(document, contentStream, page4, objBill, img, esc, parr);
			content.statusPageContent(document, contentStream, page4, value, dateInvoiceInformation,
					customersInformation, coustumer, detail, objBill, deadLine, invoiceInit, invoiceEnd, ajusteTexto,
					img, esc, parr, mapa);

		}
		contentStream.close();
		try {
			// document.save("C:/Users/kimbe/Desktop/PJ/pdfInvoiceBox.pdf");
			// System.out.println("pdf generado");

			contentStream.close();
			document.save(byteArrayOutputStream);
			String base = base64.encodeToString(byteArrayOutputStream.toByteArray());

			encodedFile = "data:application/pdf;base64," + base;
			// System.out.println("data:application/pdf;base64,"+encodedFile);
			document.close();

			document.close();
		} catch (IOException e) {

			e.printStackTrace();
		}

		// return "genertado";
		return encodedFile;
	}

	private void obtainDataSummaryNew(List<SumConsumeSpecific> list,
			hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catChargeSumm) {
		boolean flag = false;
		SumConsumeSpecific sumConsumeSpecific = new SumConsumeSpecific();
		if (list.isEmpty()) {
			sumConsumeSpecific.setDescription(catChargeSumm.getDESC());
			sumConsumeSpecific.setCantidad(Double.parseDouble(catChargeSumm.getQUANTITY()));
			sumConsumeSpecific.setValor(Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));
			list.add(sumConsumeSpecific);
		} else {
			for (int a = 0; a < list.size(); a++) {
				if (list.get(a).getDescription().equalsIgnoreCase(catChargeSumm.getDESC())) {
					Double cant = list.get(a).getCantidad() + Double.parseDouble(catChargeSumm.getQUANTITY());
					Double val = list.get(a).getValor() + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					list.get(a).setCantidad(cant);
					list.get(a).setValor(val);

					flag = true;
					break;
				}
			}
			if (!flag) {
				sumConsumeSpecific.setDescription(catChargeSumm.getDESC());
				sumConsumeSpecific.setCantidad(Double.parseDouble(catChargeSumm.getQUANTITY()));
				sumConsumeSpecific.setValor(Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));
				list.add(sumConsumeSpecific);
			}
		}
	}

	private void obtainDataSummaryRifasEncuestas(List<SumConsumeSpecific> list, final Double cantidad,
			final String descripcion, final Double valor) {
		boolean flag = false;
		SumConsumeSpecific sumConsumeSpecific = new SumConsumeSpecific();
		if (list.isEmpty()) {
			sumConsumeSpecific.setDescription(descripcion);
			sumConsumeSpecific.setCantidad(cantidad);
			sumConsumeSpecific.setValor(valor);
			list.add(sumConsumeSpecific);
		} else {
			for (int a = 0; a < list.size(); a++) {
				if (list.get(a).getDescription().equalsIgnoreCase(descripcion)) {
					Double cant = list.get(a).getCantidad() + cantidad;
					Double val = list.get(a).getValor() + valor;
					list.get(a).setCantidad(cant);
					list.get(a).setValor(val);

					flag = true;
					break;
				}
			}
			if (!flag) {
				sumConsumeSpecific.setDescription(descripcion);
				sumConsumeSpecific.setCantidad(cantidad);
				sumConsumeSpecific.setValor(valor);
				list.add(sumConsumeSpecific);
			}
		}
	}

	private void obtainDataSummary(List<SumConsumeSpecific> list,
			hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catChargeSumm) {
		boolean flag = false;
		SumConsumeSpecific sumConsumeSpecific = new SumConsumeSpecific();
		if (list.isEmpty()) {
			sumConsumeSpecific.setDescription(catChargeSumm.getDESC());
			sumConsumeSpecific.setCantidad(Double.parseDouble(catChargeSumm.getQUANTITY()));
			sumConsumeSpecific.setValor(Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));
			list.add(sumConsumeSpecific);
		} else {
			for (int a = 0; a < list.size(); a++) {
				if (list.get(a).getDescription().equalsIgnoreCase(catChargeSumm.getDESC())) {
					Double cant = list.get(a).getCantidad() + Double.parseDouble(catChargeSumm.getQUANTITY());
					Double val = list.get(a).getValor() + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					list.get(a).setCantidad(cant);
					list.get(a).setValor(val);

					flag = true;
					break;
				}
			}
			if (!flag) {
				sumConsumeSpecific.setDescription(catChargeSumm.getDESC());
				sumConsumeSpecific.setCantidad(Double.parseDouble(catChargeSumm.getQUANTITY()));
				sumConsumeSpecific.setValor(Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));
				list.add(sumConsumeSpecific);
			}
		}
	}

	private void obtainDataSummary(List<SumConsumeSpecific> list, CATEGORYCHARGESUMM catChargeSumm) {
		boolean flag = false;
		SumConsumeSpecific sumConsumeSpecific = new SumConsumeSpecific();
		if (list.isEmpty()) {
			sumConsumeSpecific.setDescription(catChargeSumm.getDESC());
			sumConsumeSpecific.setCantidad(Double.parseDouble(catChargeSumm.getQUANTITY()));
			sumConsumeSpecific.setValor(Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));
			list.add(sumConsumeSpecific);
		} else {
			for (int a = 0; a < list.size(); a++) {
				if (list.get(a).getDescription().equalsIgnoreCase(catChargeSumm.getDESC())) {
					Double cant = list.get(a).getCantidad() + Double.parseDouble(catChargeSumm.getQUANTITY());
					Double val = list.get(a).getValor() + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					list.get(a).setCantidad(cant);
					list.get(a).setValor(val);

					flag = true;
					break;
				}
			}
			if (!flag) {
				sumConsumeSpecific.setDescription(catChargeSumm.getDESC());
				sumConsumeSpecific.setCantidad(Double.parseDouble(catChargeSumm.getQUANTITY()));
				sumConsumeSpecific.setValor(Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()));
				list.add(sumConsumeSpecific);
			}
		}
	}

	private void setupDataSummary(List<SumConsumeSpecific> list) {

		Double cant = 0.00;
		Double val = 0.00;
		for (int a = 0; a < list.size(); a++) {

			cant = cant + list.get(a).getCantidad();
			val = val + list.get(a).getValor();
		}
		SumConsumeSpecific summary = new SumConsumeSpecific();
		summary.setDescription("Total");
		summary.setCantidad(cant);
		summary.setValor(val);

		list.add(summary);
	}

//	public List<DetailInvoiceItemsResponseModel> getItems(BILLINFO objBill) throws JsonProcessingException {
	public List<DetailInvoiceItemsResponseModel> getItems(BILLINFO objBill) {
		List<DetailInvoiceItemsResponseModel> items = new ArrayList<>();
		for (BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY category : objBill.getBILLRUN().get(0)
				.getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
			for (BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM categorychargesumm : category
					.getCATEGORYCHARGESUMM()) {
				DetailInvoiceItemsResponseModel item = new DetailInvoiceItemsResponseModel();
				item.setChgfeewotax(categorychargesumm.getCHGFEEWOTAX());
				item.setChgfeewtax(categorychargesumm.getCHGFEEWTAX());
				item.setDesc(categorychargesumm.getDESC());
				items.add(item);
			}
		}
		return items;
	}

	// rebeca
	private boolean cycleBalance(String cycle, String subscriberType) {
		ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
		InvoiceManager manager = null;
		Boolean response = false;
		try {
			manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
			InvoiceConfigCycleDTO dto = manager.getConfigStatusByCycle(cycle);
			response = dto.getActive_status_account() == 1 ? true : false;

		} catch (PersistenceException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return response;
	}

	private boolean cycleBalanceUnified(String cycle, String subscriberType) {
		ServiceSessionEJBLocal<InvoiceManager> serviceSession = ServiceSessionEJB.getInstance();
		InvoiceManager manager = null;
		Boolean response = false;
		try {
			manager = (InvoiceManager) serviceSession.getSessionDataSource(InvoiceManager.class, "Invoice");
			InvoiceConfigCycleDTO dto = manager.getConfigStatusByCycle(cycle);
			response = dto.getActive_status_account_unifed() == 1 ? true : false;

		} catch (PersistenceException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return response;
	}

}
