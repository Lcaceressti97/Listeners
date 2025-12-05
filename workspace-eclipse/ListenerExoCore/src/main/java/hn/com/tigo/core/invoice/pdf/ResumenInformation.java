/**
 * Class ResumenInformation.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import java.awt.Color;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.core.pdfbox.Paragraph;
import hn.com.tigo.core.pdfbox.StructureText;

public class ResumenInformation {
	public Color colorTigo = Color.getHSBColor(0.5867769f, 1f, 0.4745098f);
	public Color turquesa = Color.getHSBColor(0.55f, 0.75f, 0.94f);

	public ResumenInformation() {
	};

	/**
	 * @param nameString
	 * @return fullName type Paragraph itext for format the name of costumer
	 */
	public float fullName(PDDocument document, PDPageContentStream contentStream, PDPage page, String nameString)
			throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		
		Paragraph title = new Paragraph();
		title.setParagraph0("Nombre del Cliente:", prozaLibre, 11f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 400, 16f, 778);

		float y = 778f;
		if (nameString.length() <= 57) {
			title.setParagraph(normalizedSpace(nameString), PDType1Font.TIMES_BOLD, 9f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 134f, y, 16f);
		} else {
			int lT = nameString.length();
			String[] tokens = nameString.split(" ");
			String temp = "";
			String temp1 = "";
			for (String token : tokens) {
				temp += token + " ";
				if (temp.length() >= 57) {
					title.setParagraph(temp1, PDType1Font.TIMES_BOLD, 9f, colorTigo, "LEFT");
					structureText.paragraphWrite(title, 134f, y, 16f);
					y = y - 10;
					lT = lT - temp.length();
					temp = token + " ";
					temp1 = "";
					
				} else {
					temp1 += token + " ";
				}
			}
			if ((temp.length()) != 0) {
				title.setParagraph(temp, PDType1Font.TIMES_BOLD, 9f, colorTigo, "LEFT");
				structureText.paragraphWrite(title, 134f, y, 16f);
				// break;
			}
		}

		return y;
	}

	/**
	 * 
	 * @param costumerInformationsString
	 * @return costumerInformations type Paragraph itext for format the information
	 *         general of costumer
	 */
	public void costumerInformations(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String costumerTitleInfo, String costumerInformationsString, int x, float y)
			throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));

		Paragraph title = new Paragraph();
		;
		title.setParagraph0(costumerTitleInfo.trim().replace("\n", " "), prozaLibre, 7f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 100f, x, y);

		Paragraph title2 = new Paragraph();
		title2.setParagraph(costumerInformationsString.trim().replace("\n", " "), PDType1Font.TIMES_ROMAN, 7f, colorTigo, "LEFT");
		structureText.paragraphWrite(title2, x + 105f, y, 100f);

	}

	public void costumerInformationsBalance(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String costumerTitleInfo, String costumerInformationsString, int x, float y)
			throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		
		Paragraph title = new Paragraph();
		;
		title.setParagraph0(normalizedSpace(costumerTitleInfo), prozaLibre, 7f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 100f, x, y);

		Paragraph title2 = new Paragraph();
		title2.setParagraph(normalizedSpace(costumerInformationsString), PDType1Font.TIMES_ROMAN, 7f, colorTigo, "LEFT");
		structureText.paragraphWrite(title2, x + 80f, y, 100f);

	}

	/**
	 * 
	 * @param paydayLimitString
	 * @return paydayLimit type Paragraph itext for format the pay day limit the
	 *         invoice of costumer
	 */
	public void payDayLimit(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String payDayLimitString) throws FileNotFoundException, IOException {
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();
		title.setParagraph0("Fecha límite de pago:", prozaLibre, 12f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 400f, 16f, 656f);

		Paragraph title2 = new Paragraph();
		title2.setParagraph(normalizedSpace(payDayLimitString), PDType1Font.TIMES_BOLD, 10f, colorTigo, "LEFT");
		structureText.paragraphWrite(title2, 149f, 656f, 400f);

	}

	/**
	 * 
	 * @param dataAndDateString
	 * @return dataAndDate type Paragraph itext for format the data and date of page
	 *         the invoice
	 */
	public void InvoiceDataAndDate(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String dataAndDateTitle, String dataAndDateString, int x, float y)
			throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));

		Paragraph title = new Paragraph();
		title.setParagraph0(normalizedSpace(dataAndDateTitle), prozaLibre, 7f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 100f, x, y);

		Paragraph dataAndDate = new Paragraph();
		dataAndDate.setParagraph(normalizedSpace(dataAndDateString), PDType1Font.TIMES_ROMAN, 8f, colorTigo, "LEFT");
		structureText.paragraphWrite(dataAndDate, x + 80, y, 100f);

	}

	/**
	 * 
	 * @param dateString
	 * @return dateOfIssue type Paragraph itext for format the data of issue of page
	 *         the invoice
	 */
	public void dateOfIssue(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String dateOfIssueTitle, String dateOfIssueString) throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));

		Paragraph title = new Paragraph();
		title.setParagraph0(normalizedSpace(dateOfIssueTitle), prozaLibre, 7f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 400f, 16f, 640f);

		Paragraph dateOfIssue = new Paragraph();
		dateOfIssue.setParagraph(normalizedSpace(dateOfIssueString), PDType1Font.TIMES_ROMAN, 8f, colorTigo, "LEFT");
		structureText.paragraphWrite(dateOfIssue, 98, 640f, 400f);

	}

	/**
	 * 
	 * @param valueString
	 * @return value type Paragraph itext for format the pay value of invoice
	 */
	public Paragraph payValue(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueString,
			float x, float y, float width) throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		Paragraph value = new Paragraph();

		value.setParagraph(normalizedSpace(valueString), PDType1Font.TIMES_BOLD, 15f, colorTigo, "LEFT");
		structureText.paragraphWrite(value, x, y, width);

		return value;
	}

	public void titleValTot(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitle,
			float x, float y, float width) throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		Paragraph title = new Paragraph();
		title.setParagraph0(normalizedSpace(valueTitle), prozaLibre, 13f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, width, x, y);

	}

	/**
	 * 
	 * @param basicPlanChargeString
	 * @return basicPlanCharge type Paragraph itext for format the basic plan charge
	 *         of invoice
	 */
	public void basicPlanCharge(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String basicPlanChargeTitle, String basicPlanChargeString) throws FileNotFoundException, IOException {

		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/Norma Regular.ttf"));
		PDType0Font calibri = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/calibril.ttf"));

		Paragraph title = new Paragraph();
		title.setParagraph0(normalizedSpace(basicPlanChargeTitle), calibri, 11f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 400, 369, 635);

		title.setParagraph0("$", prozaLibre, 11f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 400, 490, 635);

		title.setParagraph0(normalizedSpace(basicPlanChargeString), calibri, 11f, colorTigo, "RIGHT");
		structureText.splitParagraphRight0(title, 100, 468, 635);
	}
	
	public void basicPlanCharge1(PDDocument document, PDPageContentStream contentStream, PDPage page, 
			String basicPlanChargeTitle, String basicPlanChargeString) throws FileNotFoundException, IOException {
		
		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();
		
		title.setParagraph(normalizedSpace(basicPlanChargeTitle), PDType1Font.TIMES_ROMAN, 11f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 368, 635, 400);
		
		title.setParagraph("$", PDType1Font.TIMES_ROMAN, 11f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 490, 635, 400);
		
		title.setParagraph(normalizedSpace(basicPlanChargeString), PDType1Font.TIMES_ROMAN, 11f, colorTigo, "RIGHT");
		structureText.splitParagraphRight(title, 100, 468, 635);
	}

	/**
	 * 
	 * @param additionalChargesAndTaxesString
	 * @return additionalChargesAndTaxes type Paragraph itext for format the
	 *         additional charges and taxes of invoice
	 */
	public void additionalChargesAndTaxes(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String additionalChargesAndTaxesTitle, String additionalChargesAndTaxesString)
			throws FileNotFoundException, IOException {

		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/Norma Regular.ttf"));

		Paragraph title = new Paragraph();
		title.setParagraph0(normalizedSpace(additionalChargesAndTaxesTitle), prozaLibre, 11f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 373, 369, 625);

		title.setParagraph0("$", prozaLibre, 11f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 400, 490, 625);

		title.setParagraph0(normalizedSpace(additionalChargesAndTaxesString), prozaLibre, 11f, colorTigo, "RIGHT");
		structureText.splitParagraphRight0(title, 100, 468, 625);

	}

	public void additionalChargesAndTaxes1(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String additionalChargesAndTaxesTitle, String additionalChargesAndTaxesString)
			throws FileNotFoundException, IOException {

		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(additionalChargesAndTaxesTitle), PDType1Font.TIMES_ROMAN, 11f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 368, 620, 373);

		title.setParagraph("$", PDType1Font.TIMES_ROMAN, 11f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 490, 620, 400);

		title.setParagraph(normalizedSpace(additionalChargesAndTaxesString), PDType1Font.TIMES_ROMAN, 11f, colorTigo, "RIGHT");
		structureText.splitParagraphRight(title, 100, 468, 620);

	}

	public void deadLine(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueString) {
		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(valueString), PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 90, 4, 350);

	}

	public void rangeIncoice(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueString) {

		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(valueString), PDType1Font.TIMES_BOLD, 6f, Color.getHSBColor(0.5867769f, 1f, 0.4745098f), "LEFT");
		structureText.paragraphWrite(title, 285, 4, 50);

	}

	public void deadLineNav(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueString) {

		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(valueString), PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 90, 4, 350);

	}
	
	public void titleRoaming(PDDocument document, PDPageContentStream contentStream, PDPage page, String nameString) {
		StructureText structureText = new StructureText(contentStream, page);
		Paragraph titleParagraph = new Paragraph();
		titleParagraph.setParagraph(normalizedSpace(nameString), PDType1Font.TIMES_BOLD, 9f, colorTigo, "CENTER");
		structureText.paragraphWrite(titleParagraph, 0f, 750f, 595f);

	}
	
	public void titleFactInfo(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitle)
			throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));

		Paragraph title = new Paragraph();
		title.setParagraph0(normalizedSpace(valueTitle), prozaLibre, 13f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 100f, 16f, 680f);

	}

	public void titleFooter(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitle)
			throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);

		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(valueTitle), PDType1Font.HELVETICA_BOLD, 8f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 16f, 105f, 200f);

	}

	public void titleCarnetDiplo(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitle)
			throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);

		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(valueTitle), PDType1Font.HELVETICA, 6f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 16f, 95f, 200f);

	}

	public void titlecorreExentaIncoiceNav(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitle) throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);

		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(valueTitle), PDType1Font.HELVETICA, 6f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 16f, 89f, 210f);

	}

	public void titlecorreExentaIncoice(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String valueTitle) throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(valueTitle), PDType1Font.HELVETICA, 6f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 16f, 83f, 200f);

	}

	public void titleAgricuGanader(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String valueTitle) throws FileNotFoundException, IOException {

		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(valueTitle), PDType1Font.HELVETICA, 6f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 16f, 77f, 200f);

	}

	public void titleAgricuGanader2(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String valueTitle) throws FileNotFoundException, IOException {

		StructureText structureText = new StructureText(contentStream, page);

		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(valueTitle), PDType1Font.HELVETICA, 6f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 16f, 71f, 200f);

	}

	public void titleTypeFact(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitle)
			throws FileNotFoundException, IOException {

		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibreL = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Regular.ttf"));

		Paragraph title = new Paragraph();
		title.setParagraph0(normalizedSpace(valueTitle), prozaLibreL, 7f, turquesa, "LEFT");
		structureText.paragraphWrite0(title, 100f, 16f, 40f);

	}

	public void titleLegendUP(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitle)
			throws FileNotFoundException, IOException {

		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();
		title.setParagraph(normalizedSpace(valueTitle), PDType1Font.HELVETICA_BOLD, 7f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 330f, 95f, 200f);
		
		title = new Paragraph();
		title.setParagraph("Mi Cuenta", PDType1Font.TIMES_ROMAN, 7f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 434f, 95f, 200f);


		title = new Paragraph();
		title.setParagraph("y", PDType1Font.HELVETICA, 7f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 518f, 95f, 200f);

	}

	public void titleGeneric0(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitle, 
			PDType0Font typeFont, float fontSize, float r, float g, float b, float x, float y) {
			Color color = Color.getHSBColor(r, g, b);
			StructureText structureText = new StructureText(contentStream, page);
			Paragraph title = new Paragraph();
			title.setParagraph0(normalizedSpace(valueTitle), typeFont, fontSize, color, "LEFT");
			structureText.paragraphWrite0(title, 500f, x, y);

	}
	
	public void titleGeneric(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitle,
			PDType0Font typeFont, float fontSize, float r, float g, float b, float x, float y) {
		Color color = Color.getHSBColor(r, g, b);
		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();
		title.setParagraph0(normalizedSpace(valueTitle), typeFont, fontSize, color, "LEFT");
		structureText.paragraphWrite0(title, 500f, x, y);

	}

	/**
	 * @author kimberly Ardon
	 * @param nameString
	 * @return fullName type Paragraph itext without label
	 */
	public float fullName2(PDDocument document, PDPageContentStream contentStream, PDPage page, String nameString)
			throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));

		float y = 778f;
		Paragraph fullName = new Paragraph();

		nameString = normalizedSpace(nameString);
		if (nameString.length() <= 57) {
			fullName.setParagraph0(normalizedSpace(nameString), prozaLibre, 13f, colorTigo, "LEFT");
			structureText.paragraphWrite0(fullName, 200f, 16f, y);
		} else {
			int lT = nameString.length();
			String[] tokens = nameString.split(" ");
			String temp = "";
			String temp1 = "";
			for (String token : tokens) {
				temp += token + " ";
				if (temp.length() >= 57) {
					fullName.setParagraph0(temp1, prozaLibre, 13f, colorTigo, "LEFT");
					structureText.paragraphWrite0(fullName, 200f, 16f, y);
					y = y - 14;
					temp = token + " ";
					temp1 = "";
					
				} else {
					temp1 += token + " ";
				}
			}
			
			if ((temp.length()) != 0) {
				fullName.setParagraph0(temp, prozaLibre, 13f, colorTigo, "LEFT");
				structureText.paragraphWrite0(fullName, 200f, 16f, y);
				// break;
			}
		}

		return y;
	}

	/**
	 * 
	 * @param description
	 * @return description of balance
	 */
	public void descriptionBalance(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String descriptionString, int x, int y, int width, int fontSize, String bold, int margingR)
			throws IOException {

		StructureText structureText = new StructureText(contentStream, page);
		PDType1Font font = PDType1Font.TIMES_ROMAN;

		if (bold.contentEquals("b")) {
			font = PDType1Font.TIMES_BOLD;
		}

		Paragraph comb = new Paragraph();
		if (margingR == 1) {
			comb.setParagraph(normalizedSpace(descriptionString), font, fontSize, colorTigo, "LEFT");
			structureText.splitParagraphRight(comb, width, x, y);
		} else if (margingR == 2) {
			comb.setParagraph(normalizedSpace(descriptionString), font, fontSize, colorTigo, "CENTER");
			structureText.paragraphWrite(comb, x, y, width);
		} else {
			comb.setParagraph(normalizedSpace(descriptionString), font, fontSize, colorTigo, "LEFT");
			structureText.paragraphWrite(comb, x, y, width);
		}

	}

	public ArrayList<Double> getCargos(final BILLINFO objBill) {
		ArrayList<Double> cargos = new ArrayList<>();
		Double cargosServicios = 0.00;
		Double rebajaDescuen = 0.00;
		Double totalCuotaEquip = 0.00;
		Double financiamiento = 0.00;
		Double cargoCuenta = 0.00; // linea
		Double consumosAdic = 0.00; // consumos add
		Double incluido = 0.00; // incluido voz, SMS y Datos,

		Double servicioVoz = 0.00;// 7
		Double mensajeria = 0.00;// 8
		Double rifas = 0.00;// 9
		Double otrosServicios = 0.00;// 10
		Double otrosCargos = 0.00; // sin isv 11
		Double planInternet = 0.00;// 12
		Double equipoFinanciamientos = 0.00;// 13

		Double servicioVozWOT = 0.00;// 14
		Double mensajeriaWOT = 0.00;// 15
		Double rifasWOT = 0.00;// 16
		Double otrosServiciosWOT = 0.00;// 17
		Double otrosCargosWOT = 0.00; // sin isv 18
		Double planInternetWOT = 0.00;// 19
		Double rebajaDescuenWOT = 0.00;// 20
		Double cargosServiciosWOT = 0.00;
		
		for (DISPFEECATEGORY dispCategory : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM()
				.getDISPFEECATEGORY()) {
			// Double totalCuotaEquip = 0.00;
			if (!dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")) {
				for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
						cargosServicios = cargosServicios + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						cargosServiciosWOT = cargosServiciosWOT + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					}
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
						rebajaDescuen = rebajaDescuen + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						rebajaDescuenWOT = rebajaDescuenWOT + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					}
				}
			}
			// Cuotas de Equipo y Financiamientos C_SPEC_RENTAL
			if (dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")) {
				// Double totalCuotaEquip = 0.00;
				for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
						if (catChargeSumm.getDESC().toLowerCase().contains("financiamiento")) {
							financiamiento = financiamiento + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
						} else {
							totalCuotaEquip = totalCuotaEquip + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
						}
					}
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) < 0) {
						rebajaDescuen = rebajaDescuen + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						rebajaDescuenWOT = rebajaDescuenWOT + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					}
				}
				equipoFinanciamientos = financiamiento + totalCuotaEquip;
			}
			// Paquete y Plan de Internet C_INT_PLANS_SERVICES
			if (dispCategory.getDISPFEECATEGORY().contains("C_INT_PLANS_SERVICES")) {
				for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
						planInternet = planInternet + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						planInternetWOT = planInternetWOT + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					}
				}
			}
			// Consumo Otros Cargos y Servicios Sin Impuesto
			if (dispCategory.getDISPFEECATEGORY().contains("C_OTHER_CHARGES")) {
				for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
						otrosCargos = otrosCargos + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						otrosCargosWOT = otrosCargosWOT + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					}
				}
			}
			// Otros cargos y servicios Utilizados
			if (dispCategory.getDISPFEECATEGORY().contains("C_OTHER_SERVICES")) {
				for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
					if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
						otrosServicios = otrosServicios + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
					}
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
						otrosServiciosWOT = otrosServiciosWOT + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					}
				}
			} else if (!dispCategory.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")
					&& !dispCategory.getDISPFEECATEGORY().contains("C_INT_PLANS_SERVICES")
					&& !dispCategory.getDISPFEECATEGORY().contains("C_OTHER_CHARGES")
					&& !dispCategory.getDISPFEECATEGORY().contains("C_OTHER_SERVICES")
					&& !dispCategory.getDISPFEECATEGORY().contains("C_RAFFLES")
					&& !dispCategory.getDISPFEECATEGORY().contains("C_SMS_SERVICES")
					&& !dispCategory.getDISPFEECATEGORY().contains("C_VOICE_PLAN_SERVICE")) {
				for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
						otrosServicios = otrosServicios + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
						otrosServiciosWOT = otrosServiciosWOT + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					}
				}
			}
			// Mensajitos Recibidos Rifas y Encuestas
			if (dispCategory.getDISPFEECATEGORY().contains("C_RAFFLES")) {
				for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
					if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
						rifas = rifas + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
					}
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
						rifasWOT = rifasWOT + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
						rifasWOT = rifasWOT
								+ Double.parseDouble(normalizedSpace(dispCategory.getCATEGORYBILLINGTAX().get(0).getTAXAMT()));
					}
				}

			}
			// Paquete de mensajeria y servicio
			if (dispCategory.getDISPFEECATEGORY().contains("C_SMS_SERVICES")) {
				for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
					if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
						mensajeria = mensajeria + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
					}
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
						mensajeriaWOT = mensajeriaWOT + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					}
				}
			}
			// Paquete y Plan de Servicio de Voz
			if (dispCategory.getDISPFEECATEGORY().contains("C_VOICE_PLAN_SERVICE")) {
				for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {
					if (Double.parseDouble(catChargeSumm.getCHGFEEWTAX()) > 0) {
						servicioVoz = servicioVoz + Double.parseDouble(catChargeSumm.getCHGFEEWTAX());
					}
					if (Double.parseDouble(catChargeSumm.getCHGFEEWOTAX()) > 0) {
						servicioVozWOT = servicioVozWOT + Double.parseDouble(catChargeSumm.getCHGFEEWOTAX());
					}
				}
			}
		}

		cargos.add(cargosServicios);// 0
		cargos.add(rebajaDescuen);// 1
		cargos.add(totalCuotaEquip);// 2
		cargos.add(financiamiento);// 3
		cargos.add(cargoCuenta);// 4
		cargos.add(consumosAdic);// 5
		cargos.add(incluido);// 6

		cargos.add(servicioVoz);// 7
		cargos.add(mensajeria);// 8
		cargos.add(rifas);// 9
		cargos.add(otrosServicios);// 10
		cargos.add(otrosCargos);// 11
		cargos.add(planInternet);// 12
		cargos.add(equipoFinanciamientos);// 13

		cargos.add(servicioVozWOT);// 14
		cargos.add(mensajeriaWOT);// 15
		cargos.add(rifasWOT);// 16
		cargos.add(otrosServiciosWOT);// 17
		cargos.add(otrosCargosWOT); // sin isv 18
		cargos.add(planInternetWOT);// 19
		cargos.add(rebajaDescuenWOT);// 20
		cargos.add(cargosServiciosWOT);// 21

		return cargos;
	}

	/**
	 * 
	 * @param costumerInformationsString
	 * @return costumerInformations type Paragraph notes in gray
	 */
	public void notes(PDDocument document, PDPageContentStream contentStream, PDPage page, String noteString,
			int marginLeft, float y) {
		StructureText structureText = new StructureText(contentStream, page);
		Paragraph notes = new Paragraph();
		notes.setParagraph(normalizedSpace(noteString), PDType1Font.TIMES_ROMAN, 8f, Color.GRAY, "LEFT");
		structureText.paragraphWrite(notes, marginLeft, y, 100f);

	}

	/**
	 * 
	 * @param paydayLimitString
	 * @return paydayLimit type Paragraph itext for format the pay day limit the
	 *         invoice of costumer
	 */
	public void subtitlePayDayLimit(PDDocument document, PDPageContentStream contentStream, PDPage page,
			String payDayLimitString) throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));

		Paragraph title = new Paragraph();
		title.setParagraph0("Fecha límite de pago:", prozaLibre, 13f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 100, 280, 679);

		title.setParagraph(normalizedSpace(payDayLimitString), PDType1Font.TIMES_BOLD, 12f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 448, 679, 100);

	}

	public void titleFactInfo2(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitile,
			int x, int y, int sizeFont, boolean white) throws FileNotFoundException, IOException {
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		StructureText structureText = new StructureText(contentStream, page);

		Paragraph title = new Paragraph();
		if (white) {
			title.setParagraph0(normalizedSpace(valueTitile), prozaLibre, sizeFont, Color.WHITE, "LEFT");
			structureText.paragraphWrite0(title, 100, x, y);
		} else {
			title.setParagraph0(normalizedSpace(valueTitile), prozaLibre, sizeFont, colorTigo, "LEFT");
			structureText.paragraphWrite0(title, 100, x, y);
		}

	}

	public void titleFactInfo3(PDDocument document, PDPageContentStream contentStream, PDPage page, String valueTitile,
			int x, int y, int sizeFont, boolean white) throws FileNotFoundException, IOException {
		PDType0Font prozaLibre = PDType0Font.load(document,
				new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		StructureText structureText = new StructureText(contentStream, page);
		Paragraph title = new Paragraph();

		if (white) {
			title.setParagraph0(normalizedSpace(valueTitile), prozaLibre, sizeFont, Color.WHITE, "LEFT");
			structureText.paragraphWrite0(title, 100, x, y);
		} else {
			title.setParagraph0(normalizedSpace(valueTitile), prozaLibre, sizeFont, colorTigo, "LEFT");
			structureText.paragraphWrite0(title, 100, x, y);
		}
	}

	public static String normalizedSpace(String cadena) {
		cadena = cadena==null?"":cadena;
		return cadena.trim().replace("\n", " ").replace("·", "-").replaceAll("[\\p{Cntrl}]", "")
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
