/**
 * Class CallTables.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import java.awt.Color;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

import javax.xml.bind.JAXBException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactoryConfigurationError;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;


import hn.com.tigo.core.invoice.pdf.structure.Calls;
import hn.com.tigo.core.invoice.pdf.structure.Roaming;
import hn.com.tigo.core.invoice.pdf.structure.RoamingNav;
import hn.com.tigo.core.invoice.pdf.structure.SumConsumeDetail;
import hn.com.tigo.core.invoice.pdf.structure.SumConsumeSpecific;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST.BILLINFO.BILLRUN.BILLSUMCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.core.pdfbox.Paragraph;
import hn.com.tigo.core.pdfbox.Shapes;
import hn.com.tigo.core.pdfbox.StructureText;
import hn.com.tigo.core.pdfbox.Tables;

public class CallTables {

	Cells cell = new Cells();
	public Color colorTigo = Color.getHSBColor(0.5867769f, 1f, 0.4745098f);
	/**
	 * The header page invoice calls detail
	 * 
	 * @param titleNumber
	 * @param number
	 * @param titleNumberInvoice
	 * @param NumberInvoice
	 * @return headerInvoiceCallsDetail type Table itext
	 */
	public void header(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleNumber, String number, String titleNumberInvoice, String numberInvoice) {
		
		StructureText structureText = new StructureText(contentStream, page);
		PDType1Font font = PDType1Font.TIMES_ROMAN;
		PDType1Font font2 = PDType1Font.TIMES_BOLD;
		float fontSize = 8f;
		
		///////////////////////////////////////cols1
		Paragraph paragraph = new Paragraph();
		paragraph.setParagraph( normalizedSpace(titleNumber), font2, fontSize, colorTigo, "LEFT");
		structureText.paragraphWrite(paragraph, 32, 780, 12);

		Paragraph paragraph1 = new Paragraph();
		paragraph1.setParagraph(normalizedSpace(titleNumberInvoice), font2, fontSize, colorTigo, "LEFT");
		structureText.paragraphWrite(paragraph1, 32, 770, 12);
		
		///////////////////////////////////////cols2
		Paragraph paragraph2 = new Paragraph();
		paragraph2.setParagraph(normalizedSpace(number), font, fontSize, colorTigo, "LEFT");
		structureText.paragraphWrite(paragraph2, 110, 780, 12);

		Paragraph paragraph3 = new Paragraph();
		paragraph3.setParagraph(normalizedSpace(numberInvoice), font, fontSize, colorTigo, "LEFT");
		structureText.paragraphWrite(paragraph3, 110, 770, 12);
		
	}

	/**
	 * This information the body invoice calls detail
	 * 
	 * @param call
	 * @return Table type Table itext
	 * @throws IOException 
	 */
	public void body(PDDocument document, PDPageContentStream contentStream, PDPage page, Calls call, float y) throws IOException {
		float[] pointColumnWidths = { 100F, 100F, 100F, 100F, 100F };
		float x = 50f;
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getDateCall()), x, y);
		x = x + pointColumnWidths[1];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getHourCall()), x, y);
		x = x + pointColumnWidths[2];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getDestinationCall()), x, y);
		x = x + pointColumnWidths[3];
		cell.cellCallsDuration(document, contentStream, page, normalizedSpace(call.getDurationCall()), x + 20f , y);
		x = x + pointColumnWidths[4];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getValeCall()), x + 40f, y);

	}
	
	public float bodyUnified( PDDocument document, PDPageContentStream contentStream, PDPage page, SumConsumeDetail call, float y) throws IOException {
		float[] pointColumnWidths = { 10F, 45F, 40F, 40F, 45F, 45F, 45F, 45F, 45F, 45F, 45F, 40F, 40F, 40F };
		StructureText structureText = new StructureText(contentStream, page);
		PDType1Font font2 = PDType1Font.TIMES_ROMAN;
		
		float fontSize = 7f;
		float x = pointColumnWidths[0];
		float yIni = y;
		float sangria = 15f;
		float sangria2 = 10f;
		Shapes shapes =new Shapes();
		shapes.lineHorizontal(contentStream, x, y - 5, 580f, y - 5, 0.5f, Color.LIGHT_GRAY);
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph = new Paragraph();
		paragraph.setParagraph( spaceEmpty(String.valueOf(normalizedSpace(call.getNumero())),3," "), font2, fontSize, colorTigo, "LEFTH");
		structureText.paragraphWrite(paragraph, x, yIni, pointColumnWidths[0]);
		x = x + pointColumnWidths[0];
		
		shapes.lineVertical(contentStream, x + 5, y + sangria2, x + 5, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph( spaceEmpty(normalizedSpace(call.getTelefono()),9," "), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[1], x, yIni);
		x= x + pointColumnWidths[1];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getPlanOferPrimar()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[2], x, yIni);
		x= x + pointColumnWidths[2];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getPlanServiVoz()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[3], x, yIni);
		x= x + pointColumnWidths[3];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getMensjServicios()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[4], x, yIni);
		x= x + pointColumnWidths[4];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getRifasEncue()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[5], x, yIni);
		x= x + pointColumnWidths[5];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getPlanServInter()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[6], x, yIni);
		x= x + pointColumnWidths[6];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getOtroCargosServ()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[7], x, yIni);
		x= x + pointColumnWidths[7];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getOtroCargoServSinImp()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[8], x, yIni);
		x= x + pointColumnWidths[8];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getRebajasDescuentos()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[9], x, yIni);
		x= x + pointColumnWidths[9];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getImpuestoRifasPremios()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[10], x, yIni);
		x= x + pointColumnWidths[10];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getImpuesto15()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[11], x, yIni);
		x= x + pointColumnWidths[11];
		
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getCuotaEquipo()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[12], x, yIni);
		x= x + pointColumnWidths[12];

		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		paragraph = new Paragraph();
		paragraph.setParagraph("$"+spaceEmpty(normalizedSpace(call.getTotalPagar()),9,""), font2, fontSize, colorTigo, "RIGHT");
		structureText.splitParagraphRight(paragraph, pointColumnWidths[13], x, yIni);
		x= x + pointColumnWidths[13];
		shapes.lineVertical(contentStream, x, y + sangria2, x, y-5, 0.5f, Color.LIGHT_GRAY);
		y = y - sangria;
		
		return y;
	}
	
	private String spaceEmpty(String value, final int cantDigit, String chart) {

		if (value.length() < cantDigit) {
			for (int i = value.length(); i < cantDigit; i++) {
				value = chart + value;
			}
		}
		return value;
	}
	
	
	public void bodyRoamingCalls(PDDocument document, PDPageContentStream contentStream, PDPage page, Roaming call, float y) throws IOException {
		float[] pointColumnWidths = { 65F, 65F, 35F, 100F, 65F, 65F, 65F, 65F };
		float x = 50;
		
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getNo()), x, y);
		x = x + pointColumnWidths[0];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getDate()), x, y);
		x = x + pointColumnWidths[1];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getHour()), x, y);
		x = x + pointColumnWidths[2] + 50;
		cell.cellCallsDuration(document, contentStream, page, normalizedSpace(call.getDuration()), x, y);
		x = x + pointColumnWidths[3];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getNumero()), x, y);
		x = x + pointColumnWidths[4];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getDestination()), x, y);
		x = x + pointColumnWidths[5];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getOperador()), x, y);
		x = x + pointColumnWidths[6];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getValue()), x, y);

//		bodyInformationInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
//		bodyInformationInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

	}
	
	public void bodyRoaming(PDDocument document, PDPageContentStream contentStream, PDPage page, Roaming call, float y) throws IOException {
		float[] pointColumnWidths = { 45F, 65F, 65F, 65F, 65F, 65F, 65F, 65F };
		float x = 50;
		
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getNo()), x, y);
		x = x + pointColumnWidths[0];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getDate()), x, y);
		x = x + pointColumnWidths[1];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getHour()), x, y);
		x = x + pointColumnWidths[2];
		cell.cellCallsDuration(document, contentStream, page, normalizedSpace(call.getDuration()), x, y);
		x = x + pointColumnWidths[3];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getNumero()), x, y);
		x = x + pointColumnWidths[4];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getDestination()), x, y);
		x = x + pointColumnWidths[5];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getOperador()), x, y);
		x = x + pointColumnWidths[6];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getValue()), x, y);

//		bodyInformationInvoiceCallsDetail.setWidth(InvoiceConstantListener.paramWidthBodyInvoiceCallsDetail);
//		bodyInformationInvoiceCallsDetail.setMarginLeft(InvoiceConstantListener.marginLeftBodyInvoiceCallsDetail);

	}
	
	public void bodyRoamingNav(PDDocument document, PDPageContentStream contentStream, PDPage page, RoamingNav call, float y) throws IOException {
		float[] pointColumnWidths = { 50F, 75F, 75F, 75F, 75F, 75F, 75F };
		float x = 50;
		//center este tenia celdas
		
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getNo()), x, y);
		x = x + pointColumnWidths[0];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getDate()), x, y);
		x = x + pointColumnWidths[1];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getHour()), x, y);
		x = x + pointColumnWidths[2];
		cell.cellCallsR(document, contentStream, page, normalizedSpace(call.getDuration()), x, y);
		x = x + pointColumnWidths[3];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getApn()), x, y);
		x = x + pointColumnWidths[4];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getOperador()), x, y);
		x = x + pointColumnWidths[5];
		cell.cellCalls(document, contentStream, page, normalizedSpace(call.getValue()), x, y);
		x = x + pointColumnWidths[6];

	}

	/**
	 * This information the body Total
	 * 
	 * @param title
	 * @param totalMinutes
	 * @param totalAmount
	 * @return Table with totalAmount
	 * @throws IOException 
	 */
	public void bodyTotal(PDDocument document, PDPageContentStream contentStream, PDPage page, final String title, final String totalMinutes, 
			final String totalAmount, float y) throws IOException {
		//float[] pointColumnWidths = { 100F, 40F, 158F, 100F, 100F };
		float x = 210f ;
		
		cell.cellCallsBold(document, contentStream, page, normalizedSpace(title), x, y);
		x = 370f;
		cell.cellCallsDuration(document, contentStream, page, normalizedSpace(totalMinutes), x, y);
		x = 465f;
		cell.cellCallsR(document, contentStream, page, normalizedSpace(totalAmount), x, y);

	} 

	/**
	 * This title the body invoqice calls detail
	 * 
	 * @param call
	 * @return Table type Table itext
	 */
	public void bodyTitle( PDDocument document, PDPageContentStream contentStream, PDPage page) {
		float[] pointColumnWidths = { 100F, 100F, 100F, 100F, 100F };
		float x = 50;
		float y = 735f;
		// title table
		cell.cellTitleCalls(document, contentStream, page, "Fecha", x, y);
		x = x + pointColumnWidths[1];
		cell.cellTitleCalls(document, contentStream, page, "Hora", x, y);
		x = x + pointColumnWidths[2];
		cell.cellTitleCalls(document, contentStream, page, "Destino", x, y);
		x = x + pointColumnWidths[3] + 50f;
		cell.cellTitleCallsDuracion(document, contentStream, page, "Duración", x, y, 0f);
		x = x + pointColumnWidths[4];
		cell.cellTitleCalls(document, contentStream, page, "Valor", x, y);

	}
	
	public void bodyTitleUnified(PDDocument document, PDPageContentStream contentStream, PDPage page) {
		StructureText structureText = new StructureText(contentStream, page);
		Shapes shapes =new Shapes();
		float[] pointColumnWidths = { 10F, 45F, 40F, 40F, 45F, 45F, 45F, 45F, 45F, 45F, 45F, 40F, 40F, 40F };
		PDType1Font font = PDType1Font.HELVETICA;
		PDType1Font font2 = PDType1Font.TIMES_BOLD;
		Tables tablaPdf = new Tables();
		ArrayList<ArrayList<Paragraph>> tablaParagraph = new ArrayList<>();// tabla
		int rows = 0;
		float fontSize = 8f;
		float y = 700f;
		// title table
		float x = pointColumnWidths[0];
		/////////////////////////////////////col1
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		ArrayList<Paragraph> col1 = new ArrayList<>();
		Paragraph paragraph = new Paragraph();
		paragraph.setParagraph(" No", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph, 10f, y, 10f);
		col1.add(paragraph);
		x = x + pointColumnWidths[0];
		
		/////////////////////////////////////col2
		shapes.lineVertical(contentStream, x +5, y + 10, x+5, 675f, 0.5f, Color.LIGHT_GRAY);
		ArrayList<Paragraph> col2 = new ArrayList<>();
		Paragraph paragraph2 = new Paragraph();
		paragraph2.setParagraph("No.", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph2, x, y, pointColumnWidths[1]);
		
		paragraph2.setParagraph("Telefono", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph2, x, y -10 , pointColumnWidths[1]);
		col2.add(paragraph2);
		x= x + pointColumnWidths[1];
		/////////////////////////////////////col3
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph3 = new Paragraph();
		paragraph3.setParagraph("Planes", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph3, x, y, pointColumnWidths[2]);
		paragraph3.setParagraph("de Voz", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph3, x, y-10, pointColumnWidths[2]);
		x= x + pointColumnWidths[2];
		/////////////////////////////////////col4
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph4 = new Paragraph();
		paragraph4.setParagraph("Paquetes ", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph4, x, y, pointColumnWidths[3]);
		
		paragraph4.setParagraph("Adic. de", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph4, x, y-10, pointColumnWidths[3]);
		
		paragraph4.setParagraph("Voz", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph4, x, y-20, pointColumnWidths[3]);
		x = x + pointColumnWidths[3];
		
		/////////////////////////////////////col5
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph5 = new Paragraph();
		paragraph5.setParagraph("Mensaj", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph5, x, y, pointColumnWidths[4]);
		
		paragraph5.setParagraph("y", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph5, x, y-10, pointColumnWidths[4]);
		
		paragraph5.setParagraph("Serv.", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph5, x, y-20, pointColumnWidths[4]);
		
		x = x + pointColumnWidths[4];
		
		/////////////////////////////////////col6
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph6 = new Paragraph();
		paragraph6.setParagraph("Rifas", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph6, x, y, pointColumnWidths[5]);
		
		paragraph6.setParagraph("y", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph6, x, y-10, pointColumnWidths[5]);
		
		paragraph6.setParagraph("Encuestas", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph6, x, y-20, pointColumnWidths[5]);
		x = x + pointColumnWidths[5];
		
		/////////////////////////////////////col7
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph7 = new Paragraph();
		paragraph7.setParagraph("Paquetes", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph7, x, y, pointColumnWidths[6]);
		
		paragraph7.setParagraph("Adic. de", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph7, x, y-10, pointColumnWidths[6]);
		
		paragraph7.setParagraph("Internet", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph7, x, y-20, pointColumnWidths[6]);
		x = x + pointColumnWidths[6];
		
		/////////////////////////////////////col8
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph8 = new Paragraph();
		paragraph8.setParagraph("Otros", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph8, x, y, pointColumnWidths[7]);
		
		paragraph8.setParagraph("Cargos y", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph8, x, y-10, pointColumnWidths[7]);
		
		paragraph8.setParagraph("Servicios", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph8, x, y-20, pointColumnWidths[7]);
		x = x + pointColumnWidths[7];
		
		/////////////////////////////////////col9
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph9 = new Paragraph();
		paragraph9.setParagraph("Cargos y", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph9, x, y, pointColumnWidths[8]);
		
		paragraph9.setParagraph("Servicios", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph9, x, y-10, pointColumnWidths[8]);
		
		paragraph9.setParagraph("Exentos", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph9, x, y-20, pointColumnWidths[8]);
		x = x + pointColumnWidths[8];
		
		/////////////////////////////////////col10
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph10 = new Paragraph();
		paragraph10.setParagraph("Rebajas", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph10, x, y, pointColumnWidths[9]);
		
		paragraph10.setParagraph("y", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph10, x, y-10, pointColumnWidths[9]);
		
		paragraph10.setParagraph("Desc.", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph10, x, y-20, pointColumnWidths[9]);
		x = x + pointColumnWidths[9];
		
		/////////////////////////////////////col11
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph11 = new Paragraph();
		paragraph11.setParagraph("5% Rifas", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph11, x, y, pointColumnWidths[10]);
		
		paragraph11.setParagraph("y", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph11, x, y-10, pointColumnWidths[10]);
		
		paragraph11.setParagraph("Premios", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph11, x, y-20, pointColumnWidths[10]);
		x = x + pointColumnWidths[10];
		
		/////////////////////////////////////col12
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph12 = new Paragraph();
		paragraph12.setParagraph("Impuesto", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph12, x, y, pointColumnWidths[11]);
		
		paragraph12.setParagraph("15%", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph12, x, y-10, pointColumnWidths[11]);
		x = x + pointColumnWidths[11];
		
		/////////////////////////////////////col13
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph13 = new Paragraph();
		paragraph13.setParagraph("Cuota", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph13, x, y, pointColumnWidths[12]);
		
		paragraph13.setParagraph("de", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph13, x, y-10, pointColumnWidths[12]);
		
		paragraph13.setParagraph("Equipo", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph13, x, y-20, pointColumnWidths[12]);
		x = x + pointColumnWidths[12];
		
		/////////////////////////////////////col14
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		Paragraph paragraph14 = new Paragraph();
		paragraph14.setParagraph("Total ", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph14, 540f, y, pointColumnWidths[13]);
		paragraph14.setParagraph("a", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph14, 540f, y-10, pointColumnWidths[13]);
		paragraph14.setParagraph("Pagar", font2, fontSize, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph14, 540f, y-20, pointColumnWidths[13]);
		x = x + pointColumnWidths[13];
		shapes.lineVertical(contentStream, x, y + 10, x, 675f, 0.5f, Color.LIGHT_GRAY);
		
		shapes.lineHorizontal(contentStream, 10f, 710f, 580f, 710f, 0.5f, Color.LIGHT_GRAY);
		shapes.lineHorizontal(contentStream, 10f, 675f, 580f, 675f, 0.5f, Color.LIGHT_GRAY);
	//	tablaPdf.tableFinal(structureText, contentStream, pointColumnWidths, tablaParagraph, 10, 713, 14, 1, 10f);
		
	}
	
	public void bodyTitleRoaming( PDDocument document, PDPageContentStream contentStream, PDPage page) {
		float[] pointColumnWidths = { 45F, 65F, 65F, 65F, 65F, 65F, 65F, 65F };
		float x = 50;
		// title table
		cell.cellTitleCalls(document, contentStream, page, "No.", x);
		x = x + pointColumnWidths[1];
		cell.cellTitleCalls(document, contentStream, page,  "Fecha", x);
		x = x + pointColumnWidths[2];
		cell.cellTitleCalls(document, contentStream, page, "Hora", x);
		x = x + pointColumnWidths[3];
		cell.cellTitleCallsDuracion(document, contentStream, page, "Duración" , x, 735f, x);
		x = x + pointColumnWidths[4];
		cell.cellTitleCalls(document, contentStream, page, "Número", x);
		x = x + pointColumnWidths[5];
		cell.cellTitleCalls(document, contentStream, page, "Destino", x);
		x = x + pointColumnWidths[6];
		cell.cellTitleCalls(document, contentStream, page, "Operador", x);
		x = x + pointColumnWidths[7];
		cell.cellTitleCalls(document, contentStream, page, "Valor", x);

	}
	
	public void bodyTitleRoamingMsj( PDDocument document, PDPageContentStream contentStream, PDPage page) {
		float[] pointColumnWidths = { 45F, 65F, 65F, 65F, 65F, 65F, 65F, 65F };
		float x = 50;
		//title table
		cell.cellTitleCalls(document, contentStream, page, "No.", x);
		x = x + pointColumnWidths[0];
		cell.cellTitleCalls(document, contentStream, page, "Fecha", x);
		x = x + pointColumnWidths[1];
		cell.cellTitleCalls(document, contentStream, page, "Hora", x);
		x = x + pointColumnWidths[2];
		cell.cellTitleCalls(document, contentStream, page, "Cantidad", x);
		x = x + pointColumnWidths[3];
		cell.cellTitleCalls(document, contentStream, page, "Número", x);
		x = x + pointColumnWidths[4];
		cell.cellTitleCalls(document, contentStream, page, "Destino", x);
		x = x + pointColumnWidths[5];
		cell.cellTitleCalls(document, contentStream, page, "Operador", x);
		x = x + pointColumnWidths[6];
		cell.cellTitleCalls(document, contentStream, page, "Valor", x);

	}

	public void bodyTitleRoamingApn(PDDocument document, PDPageContentStream contentStream, PDPage page) {
		float[] pointColumnWidths = { 50F, 75F, 75F, 75F, 75F, 75F, 75F };
	//	Table bodyTitleInvoiceCallsDetail = new Table(pointColumnWidths);
		float x = 50;
		cell.cellTitleCalls(document, contentStream, page, "No.", x);
		x = x + pointColumnWidths[0];
		cell.cellTitleCalls(document, contentStream, page, "Fecha", x);
		x = x + pointColumnWidths[1];
		cell.cellTitleCalls(document, contentStream, page, "Hora", x);
		x = x + pointColumnWidths[2];
		cell.cellTitleCalls(document, contentStream, page, "Duración KB", x);
		x = x + pointColumnWidths[3];
		cell.cellTitleCalls(document, contentStream, page, "APN", x);
		x = x + pointColumnWidths[4];
		cell.cellTitleCalls(document, contentStream, page, "Operador", x);
		x = x + pointColumnWidths[5];
		cell.cellTitleCalls(document, contentStream, page, "Valor", x);

	}
	
	/**
	 * This information total Minutes all plans
	 * 
	 * @param count
	 * @param title1
	 * @param monto1
	 * @param title2
	 * @param monto2
	 * @param title3
	 * @param monto3
	 * @return total Minutes all plans
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	public void totalMinutesPlanAll(PDDocument document, PDPageContentStream contentStream, PDPage page, 
			final int count, final String title1, final String monto1, final String title2,
			final String monto2, final String title3, final String monto3, float y ) throws IOException {
		float[] pointColumnWidths = { 50F, 40F, 30F, 30F, 50F, 40F };
		if (count == 1) {
			//totalMinutesPlanAll.setMarginTop(InvoiceConstantListener.marginTopBodyInvoiceCallsDetail);
		}

		cell.cellGeneralEightLeft(document, contentStream, page, normalizedSpace(title1), 46f, y - 30f, true);
		cell.cellGeneralEightRight(document, contentStream, page, normalizedSpace(monto1), 160f, y - 30f, false);
		
//		cell.cellGeneralEightLeft(document, contentStream, page, title2, 230f, y + 90f, true);
//		cell.cellGeneralEightRight(document, contentStream, page, monto2, 230f, y + 90f, true);

		cell.cellGeneralEightLeft(document, contentStream, page, normalizedSpace(title3), 380f, y - 30f, true);
		cell.cellGeneralEightRight(document, contentStream, page, normalizedSpace(monto3), 480f, y - 30f, false);

	}
	
	public float bodyUnifiedSummary(PDDocument document, PDPageContentStream contentStream, PDPage page,
			SumConsumeSpecific call, float width, float mLeft, float y) 
					throws TransformerConfigurationException, JAXBException, TransformerFactoryConfigurationError {
		StructureText structureText = new StructureText(contentStream, page);
		float[] pointColumnWidths = { width/2, width/4, width/4 };
		Shapes shapes =new Shapes();
		InvoiceUtils utils = new InvoiceUtils();
		
		String[] completeDecimal = String.valueOf(call.getCantidad()).split("\\.");
        String  cant = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 2 - completeDecimal[1].length());
        cant = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cant), 2));
        
        String[] completeDecimal2 = String.valueOf(call.getValor()).split("\\.");
        String  val = completeDecimal2[0] + "." + utils.spaceCero(completeDecimal2[1], 2 - completeDecimal2[1].length());
        val = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(val), 2));
		
        float x = mLeft;
        float yl = y - 5;
        ////////////////////col1
        Paragraph titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(call.getDescription()), PDType1Font.TIMES_ROMAN, 5f, colorTigo, "CENTER");
        structureText.paragraphWrite(titleParagraph, x, y, width/2);
        x = x + pointColumnWidths[0];
        shapes.lineHorizontal(contentStream, mLeft, yl, mLeft + width, yl, 0.4f, Color.LIGHT_GRAY);
        shapes.lineVertical(contentStream, mLeft, y + 8, mLeft, yl, 0.4f, Color.LIGHT_GRAY);
        shapes.lineVertical(contentStream, x, y + 7, x, yl, 0.4f, Color.LIGHT_GRAY);
        ////////////////////col2
        titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(cant), PDType1Font.TIMES_ROMAN, 5f, colorTigo, "CENTER");
        structureText.paragraphWrite(titleParagraph, x, y, width/4);
        x = x + pointColumnWidths[1];
        shapes.lineHorizontal(contentStream, mLeft, yl, mLeft + width, yl, 0.4f, Color.LIGHT_GRAY);
        shapes.lineVertical(contentStream, x, y + 7, x, yl, 0.4f, Color.LIGHT_GRAY);
        
        ////////////////////col3
        titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(val), PDType1Font.TIMES_ROMAN, 5f, colorTigo, "CENTER");
        structureText.paragraphWrite(titleParagraph, x, y, width/4);
        shapes.lineHorizontal(contentStream, mLeft, yl, mLeft + width, yl, 0.4f, Color.LIGHT_GRAY);
        shapes.lineVertical(contentStream, x, y + 7, x, yl, 0.4f, Color.LIGHT_GRAY);
        x = x + pointColumnWidths[2];
        shapes.lineVertical(contentStream, x, y + 7, x, yl, 0.4f, Color.LIGHT_GRAY);
		return y;
	}
	
	public void bodyTitleUnifiedSumm(PDDocument document, PDPageContentStream contentStream, PDPage page, float width, float mTop, float mLeft) throws FileNotFoundException, IOException {
		float[] pointColumnWidths = { width/2, width/4, width/4 };
		Shapes shapes = new Shapes();
		StructureText structureText = new StructureText(contentStream, page);
		//PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		
		PDType1Font font = PDType1Font.TIMES_BOLD ;
		float x = mLeft;
		float y = mTop;

		shapes.lineHorizontal(contentStream, x, y + 10, width + x, y + 10, 0.5f, Color.LIGHT_GRAY);
		shapes.lineHorizontal(contentStream, x, y - 5, width + x, y - 5, 0.5f, Color.LIGHT_GRAY);
		
		/////////////////////////////////////col1
		Paragraph paragraph = new Paragraph();
		paragraph.setParagraph("Descripcion", font, 8f, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph, mLeft, y, pointColumnWidths[0]);
		x = x + pointColumnWidths[0];
		
		paragraph.setParagraph("Cant", font, 8f, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph, x, y, pointColumnWidths[1]);
		x = x + pointColumnWidths[2];
		
		paragraph.setParagraph("Valor", font, 8f, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph, x, y, pointColumnWidths[1]);
		x = x + pointColumnWidths[2];
		
		shapes.lineVertical(contentStream, mLeft, y + 10, mLeft, y - 5, 0.5f, Color.LIGHT_GRAY);
		shapes.lineVertical(contentStream, mLeft + width, y + 10, mLeft + width, y - 5, 0.5f, Color.LIGHT_GRAY);
	}

	public void bodyTitleUnifiedSummHeader(PDDocument document, PDPageContentStream contentStream, PDPage page, String header, float width, float mTop, float mLeft) {
		cell.cellTitleCallsUnifiedHeader(contentStream, page, header,mLeft , mTop, width);
		
	}
	
	public String normalizedSpace(String cadena) {
		return cadena.trim().replace("\n", " ").replace("·", "-").replace("[\\p{Cntrl}]", "")
				.replace("Ã©", "é")
                .replace("Ã±", "ñ")
                .replace("Ã¡", "á")
                .replace("Ã³", "ó")
                .replace("Ãº", "ú")
                .replace("Ã¡", "á")
                .replace("Ã©", "é")
                .replace("Ã­", "í")
                .replace("Ã³", "ó")
                .replace("Ãº", "ú")
                .replace("Ã±", "ñ")
                .replace("Ã¼", "ü")
                .replace("ÃÁ", "Á")
                .replace("ÃÉ", "É")
                .replace("ÃÍ", "Í")
                .replace("ÃÓ", "Ó")
                .replace("ÃÚ", "Ú")
                .replace("ÃÑ", "Ñ")
                .replace("ÃÜ", "Ü");
	}
}
