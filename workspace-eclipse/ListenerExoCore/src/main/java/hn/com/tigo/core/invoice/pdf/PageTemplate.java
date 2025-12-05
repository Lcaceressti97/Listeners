/**
 * Class PageTemplate.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST;
import hn.com.tigo.core.pdfbox.Paragraph;
import hn.com.tigo.core.pdfbox.Shapes;
import hn.com.tigo.core.pdfbox.StructureText;

import java.awt.Color;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.text.ParseException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

public class PageTemplate {
	public Color colorTigo = Color.getHSBColor(0.5867769f, 1f, 0.4745098f);
	public Color gris = Color.getHSBColor(0.0f, 0.0f, 0.9411765f);
	public Color turquesa = Color.getHSBColor(0.53594774f, 1.0f, 1.0f);
	CallTables titleHeaderTable = new CallTables();
	
	public PageTemplate() {
		
	}
	
	/**
	 * Is the format the page of calls details
	 * 
	 * @param document
	 * @param pdfDoc
	 * @throws IOException 
	 */
	public PDPageContentStream newPage(PDDocument document, PDPage pagenew, final BILLINFO objBill, final String numberDEI) throws IOException {
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		document.addPage(pagenew);
		PDPageContentStream contentStream1 = new PDPageContentStream(document, pagenew);
		StructureText structureText = new StructureText(contentStream1, pagenew);
		PDImageXObject data = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/tigo-logo.png",document);//ini notes
		contentStream1.drawImage(data,478, 759, 105, 73);
		
		Paragraph title = new Paragraph();
		title.setParagraph0("FACTURA", prozaLibre, 23f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 0, 16, 803);
		
		Shapes.drawRoundedRectFill(contentStream1, 25, 730, 550 , 17, 5f, 1f, gris);
		Shapes.lineHorizontal(contentStream1, 8f, 34, 590f, 34, 0.5f, colorTigo);
		
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			title.setParagraph( "NAVEGA S.A. de C.V.", PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			title.setParagraph("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			title.setParagraph("Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
		
		} else {
			title.setParagraph( "Telefónica Celular S.A. de C.V.", PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			
			title.setParagraph("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			
			title.setParagraph("tu celular *611|Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
	
		}
		
		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			titleHeaderTable.header(document, contentStream1, pagenew, "No. Telefono:  ", "(504)" + normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER()), "No. Factura:  ", numberDEI);
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			titleHeaderTable.header(document, contentStream1, pagenew, "No. Telefono:  ", "(504)" + normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER()), "No. Factura:  ", numberDEI);
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			titleHeaderTable.header(document, contentStream1, pagenew, "No. Telefono:  ", "(504)" + normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3()), "No. Factura:  ", numberDEI);
		}else {
			titleHeaderTable.header(document, contentStream1, pagenew, "No. Cuenta:  ", normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE()), "No. Factura:  ", numberDEI);
		}
		titleHeaderTable.bodyTitle(document, contentStream1, pagenew);
		return contentStream1;
	}
	
	public void secondPageUnified(PDDocument document, PDPageContentStream contentStream2, PDPage page2, final BILLINFO objBill, final String numberDEI, boolean active, boolean balance) throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream2, page2);
		PDType1Font font = PDType1Font.TIMES_ROMAN;
		PDType1Font font2 = PDType1Font.TIMES_BOLD;
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		Shapes shapes = new Shapes();
		PDImageXObject data = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/tigo-logo.png",document);
		contentStream2.drawImage(data,478, 759, 105, 73);
		
		Paragraph title = new  Paragraph();
		
		if(balance) {
			title.setParagraph0( "ESTADO DE CUENTA MENSUAL", prozaLibre, 23f, colorTigo, "LEFT");
		} else {
			title.setParagraph0("FACTURA", prozaLibre, 23f, colorTigo, "LEFT");
		}
		structureText.paragraphWrite0(title, 100, 16, 803);
		
		Shapes.drawRoundedRectFill(contentStream2, 20, 719, 555, 25, 7f, 1f, gris); 
		
		Paragraph paragraph = new  Paragraph();
		paragraph = new Paragraph();
		paragraph.setParagraph0("DETALLE CONSUMO RESUMEN", prozaLibre, 15f, colorTigo, "LEFT");
		structureText.paragraphWrite0(paragraph, 100, 180, 725);
		
		shapes.lineHorizontal(contentStream2, 5f, 40f, 590f, 40f, 0.5f, colorTigo);
		
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooterNav);
			paragraph = new Paragraph();
			paragraph.setParagraph("NAVEGA S.A. de C.V.", font2, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(paragraph, 16, 18, 200);
			
			paragraph = new Paragraph();
			paragraph.setParagraph("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", font, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(paragraph, 110, 22, 18);
			
			paragraph = new Paragraph();
			paragraph.setParagraph("Ingresa a www.tigo.com.hn", font, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(paragraph, 16, 16, 12);
		} else {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooter);
			paragraph = new Paragraph();
			paragraph.setParagraph("Telefónica Celular S.A. de C.V.", font2, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(paragraph, 16, 22, 18);
			
			paragraph = new Paragraph();
			paragraph.setParagraph("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", font, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(paragraph, 110, 22, 18);
			
			paragraph = new Paragraph();
			paragraph.setParagraph("tu celular *611|Ingresa a www.tigo.com.hn", font, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(paragraph, 16, 16, 12);
			
		}
		String[] parts = normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5()).split("-");
		
		titleHeaderTable.header(document, contentStream2, page2, "Número Padre:", normalizedSpace(parts[1].toString()), "No. Factura:  ", numberDEI);
	    if(active) {
	    	 titleHeaderTable.bodyTitleUnified(document, contentStream2, page2);
	    }
	}
	
	public void newPageAll(PDDocument document, PDPageContentStream contentStream, PDPage page, 
			final BILLINFO objBill, final String numberDEI) throws IOException {
		Shapes shapes = new Shapes();
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		
		PDPage page1 = new PDPage(PDRectangle.A4);
		document.addPage(page1);
		
		PDImageXObject data = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/tigo-logo.png",document);
		contentStream.drawImage(data,478, 759, 105, 73);
		
		Paragraph title = new Paragraph();
		title.setParagraph0("FACTURA", prozaLibre, 23f, colorTigo, "LEFT");

		shapes.lineHorizontal(contentStream, 5f, 40f, 590f, 40f, 0.5f, colorTigo);
		ResumenInformation resumenInfor = new ResumenInformation();
		
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			title.setParagraph( "NAVEGA S.A. de C.V.", PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			title.setParagraph("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			title.setParagraph("Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
		
		} else {
			title.setParagraph( "Telefónica Celular S.A. de C.V.", PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			
			title.setParagraph("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			
			title.setParagraph("tu celular *611|Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
	
		}
		
		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			titleHeaderTable.header(document, contentStream, page,"No. Telefono:  ", "(504)" + normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER()), "No. Factura:  ", numberDEI);
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			titleHeaderTable.header(document, contentStream, page, "No. Telefono:  ", "(504)" + normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER()), "No. Factura:  ", numberDEI);
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			titleHeaderTable.header(document, contentStream, page, "No. Telefono:  ", "(504)" + normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3()), "No. Factura:  ", numberDEI);
		}else {
			titleHeaderTable.header(document, contentStream, page, "No. Cuenta:  ", normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE()), "No. Factura:  ", numberDEI);
		}
	}

	/**
	 * Is the page start the invoice
	 * 
	 * @param document
	 * @throws IOException 
	 * @throws FileNotFoundException  
	 */
	public void firstPage(PDDocument document, PDPageContentStream contentStream, PDPage page, 
			final BILLINFO objBill) throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		
		PDImageXObject data = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/tigo-logo.png",document);
		contentStream.drawImage(data,478, 759, 105, 73);
		
		Shapes.drawRoundedRectFill(contentStream, 3, 700, 455, 95, 20f, 1f, gris); 
		Shapes.drawRoundedRectFill(contentStream, 6, 600, 340, 73, 10f, 1f, gris);
		Shapes.drawRoundedRectFill(contentStream, 355, 600, 232, 73, 10f, 1f, turquesa); 
		
		Paragraph title = new Paragraph();
		title.setParagraph0( "FACTURA", prozaLibre, 21f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 100, 16, 803);
		
		PDImageXObject imageFooterPage = PDImageXObject.createFromFile(InvoiceConstantListener.footer,document);
		contentStream.drawImage(imageFooterPage, 0, 0,590,128);
		
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			title.setParagraph( "NAVEGA S.A. de C.V.", PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			title.setParagraph("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			title.setParagraph("Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
		
		} else {
			title.setParagraph( "Telefónica Celular S.A. de C.V.", PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			
			title.setParagraph("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			
			title.setParagraph("tu celular *611|Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
	
		}
		
		title.setParagraph( "Representantelegal@tigo.com.hn|Nomenclatura: E=Exento Ex=Exonerado G=Gravable", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 16, 10, 6);
		title.setParagraph("Fecha Limite de Emisión:", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 16, 4, 0);
		title.setParagraph("|Rango de Documentos Fiscales Autorizados", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
		structureText.paragraphWrite(title, 134, 4, 0);
		
	}
	
	/**
	 * The page show the balance
	 * @author kimberly Ardon
	 * @param document
	 */
	public void pageAccountStatus(PDDocument document, PDPageContentStream contentStream, PDPage page, final BILLINFO objBill, int img, int esc, int parr) throws FileNotFoundException, IOException {
		StructureText structureText = new StructureText(contentStream, page);
		//CustomFontCronos customFont = new  CustomFontCronos(document);
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		//imagenes;
		
		PDImageXObject data = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/tigo-logo.png",document);
		contentStream.drawImage(data,478, 759, 105, 73);
		
		Shapes.drawRoundedRectFill(contentStream, 3, 700, 455, 95, 20f, 1f, gris); 
		Shapes.drawRoundedRectFill(contentStream, 6, 567, 480, 104, 10f, 1f, gris);
		Shapes.drawRoundedRectFill(contentStream, 490, 567, 100, 104, 10f, 1f, turquesa); 
		
		Shapes.drawRoundedRectFill(contentStream, 3, 390, 250, 150, 10f, 1f, gris); 
		Shapes.drawRoundedRectFill(contentStream, 256, 390, 110, 150, 10f, 1f, gris);
		Shapes.drawRoundedRectFill(contentStream, 368, 390, 110, 150, 10f, 1f, gris); 
		Shapes.drawRoundedRectFill(contentStream, 480, 390, 110, 150, 10f, 1f, gris);
		Shapes.drawRoundedRectFill(contentStream, 256, 390, 335, 21, 0f, 1f, Color.LIGHT_GRAY);
		
		Shapes.drawRoundedRectFill(contentStream, 3, img, 475, esc, 10f, 1f, gris); 
		Shapes.drawRoundedRectFill(contentStream, 480, img, 110, esc, 10f, 1f, gris);
		Shapes.drawRoundedRectFill(contentStream, 256, img, 335, 21, 0f, 1f, Color.LIGHT_GRAY);

		//iconPage
		PDImageXObject pageIcon = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/paginaIcon.png",document);
		contentStream.drawImage(pageIcon, 12, 500, 20, 30);
		
		//ImageData dataTelicon;
		PDImageXObject dataTelicon = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/iconoTel.png",document);
		contentStream.drawImage(dataTelicon, 16, 460, 12, 20);

		//ImageData page2Icon;
		PDImageXObject page2Icon = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/pagina2Icon.png",document);
		contentStream.drawImage(page2Icon, 12, 415, 20, 28);
		
		//iconoSync
		PDImageXObject dataSync = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/iconoSync.png",document);
		contentStream.drawImage(dataSync, 12, 340, 20, 20);
		
		//iconoTelefono
		PDImageXObject imagenTel = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/iconoTel.png",document);
		contentStream.drawImage(imagenTel, 16, 290, 12, 20);
		
		PDImageXObject imageFooterPag = PDImageXObject.createFromFile(InvoiceConstantListener.footer,document);
		contentStream.drawImage(imageFooterPag, 0, 0,590,128);
		
		Paragraph title = new Paragraph();
		title.setParagraph0( "ESTADO DE CUENTA MENSUAL", prozaLibre, 21f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title, 100, 16, 803);
	
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			title.setParagraph( "NAVEGA S.A. de C.V.", PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			
			title.setParagraph("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			
			title.setParagraph("Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
		
		} else {
			title.setParagraph( "Telefónica Celular S.A. de C.V.", PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			
			title.setParagraph("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			
			title.setParagraph("tu celular *611|Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
	
		}
		
	}

	public PDPageContentStream newPageRoaming(PDDocument document, PDPage page1,  final BILLINFO objBill, final String numberDEI, final long type, final ResumenInformation resumenInformation) throws IOException {
		PDPageContentStream contentStream = new PDPageContentStream(document, page1);
		document.addPage(page1);
		contentStream = new PDPageContentStream(document, page1);
		StructureText structureText = new StructureText(contentStream, page1);
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		PDImageXObject data = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/tigo-logo.png",document);
		contentStream.drawImage(data,478, 759, 105, 73);
		
		Paragraph title2 = new Paragraph();
		title2.setParagraph0("FACTURA", prozaLibre, 23f, colorTigo, "LEFT");
		structureText.paragraphWrite0(title2, 0, 16, 803);
		
		Shapes.drawRoundedRectFill(contentStream, 25, 730, 550 , 17, 5f, 1f, gris);
		
		Shapes.lineHorizontal(contentStream, 8f, 34, 590f, 34, 0.5f, colorTigo);
		
		ResumenInformation resumenInfor = new ResumenInformation();
		Paragraph title = new Paragraph();
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			title.setParagraph( "NAVEGA S.A. de C.V.", PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			title.setParagraph("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			title.setParagraph("Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
		
		} else {
			title.setParagraph( "Telefónica Celular S.A. de C.V.", PDType1Font.TIMES_BOLD, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			
			title.setParagraph("| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			
			title.setParagraph("tu celular *611|Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
		}	
		
		if(type == 0) {
			resumenInformation.titleRoaming(document, contentStream, page1, "DETALLE CONSUMO LLAMADAS ROAMING");
		}else if( type==1) {
			resumenInformation.titleRoaming(document, contentStream, page1, "DETALLE CONSUMO MENSAJES ROAMING");
		}else {
			resumenInformation.titleRoaming(document, contentStream, page1, "DETALLE CONSUMO NAVEGACION ROAMING");
		}

		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			titleHeaderTable.header(document, contentStream, page1, "No. Telefono:  ", "(504)" + normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER()), "No. Factura:  ", numberDEI);
			//titleHeaderTable.header(document, contentStream, page1, "No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI);
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			titleHeaderTable.header(document, contentStream, page1, "No. Telefono:  ", "(504)" + normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3()), "No. Factura:  ", numberDEI);
		}else {
			titleHeaderTable.header(document, contentStream, page1, "No. Cuenta:  ", normalizedSpace(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE()), "No. Factura:  ", numberDEI);
		}
		if(type ==0) {
			titleHeaderTable.bodyTitleRoaming(document, contentStream, page1);
		}else if( type==1) {
			titleHeaderTable.bodyTitleRoamingMsj(document, contentStream, page1);
		}else {
			titleHeaderTable.bodyTitleRoamingApn(document, contentStream, page1);
		}
		return contentStream;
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
