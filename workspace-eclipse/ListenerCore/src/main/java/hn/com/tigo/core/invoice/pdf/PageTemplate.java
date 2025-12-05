/**
 * Class PageTemplate.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.pdfbox.Paragraph;
import hn.com.tigo.core.pdfbox.Shapes;
import hn.com.tigo.core.pdfbox.StructureText;

import java.awt.Color;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import com.sun.javafx.font.FontConstants;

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
	//	PDPage pagenew = new PDPage(PDRectangle.A4); ahora la pagina se creara antes de llamar al metodo
	//	document.addPage(pagenew);
		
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
		
//		PDImageXObject imageFooterPage = PDImageXObject.createFromFile(InvoiceConstantListener.footer,document);
//		contentStream1.drawImage(imageFooterPage, 0, 0,590,128);
		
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
			titleHeaderTable.header(document, contentStream1, pagenew, "No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI);
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			titleHeaderTable.header(document, contentStream1, pagenew, "No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI);
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			titleHeaderTable.header(document, contentStream1, pagenew, "No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(), "No. Factura:  ", numberDEI);
		}else {
			titleHeaderTable.header(document, contentStream1, pagenew, "No. Cuenta:  ", objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE(), "No. Factura:  ", numberDEI);
		}
		titleHeaderTable.bodyTitle(document, contentStream1, pagenew);
		//contentStream1.close();
		return contentStream1;
	}
	
	public void secondPageUnified(PDDocument document, PDPageContentStream contentStream2, PDPage page2, final BILLINFO objBill, final String numberDEI, boolean active, boolean balance) throws IOException {
		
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
		String[] parts = objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO5().split("-");
		
		titleHeaderTable.header(document, contentStream2, page2, "Número Padre:", parts[1].toString().trim(), "No. Factura:  ", numberDEI);
	    if(active) {
		   titleHeaderTable.bodyTitleUnified(document, contentStream2, page2);
	    }
	}
	
	public void newPageAll(PDDocument document, PDPageContentStream contentStream, PDPage page, final BILLINFO objBill, final String numberDEI) throws FileNotFoundException, IOException {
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
		
		if("2".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTCATEGORY())) {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooterNav);
			resumenInfor.titleGeneric1(document, contentStream, page, "NAVEGA S.A. de C.V.", PDType1Font.TIMES_ROMAN, 6f, 0f, 46f, 110f, 16f, 18f);
			resumenInfor.titleGeneric1(document, contentStream, page, "|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", PDType1Font.TIMES_ROMAN, 6, 0, 46, 110, 80, 18);
			resumenInfor.titleGeneric1(document, contentStream, page, "Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6, 0, 46, 110, 16, 12);
		
		} else {
			//dataImgFooterPage = ImageDataFactory.create(InvoiceConstantListener.imagenFooter);
			resumenInfor.titleGeneric1(document, contentStream, page, "Telefónica Celular S.A. de C.V.", PDType1Font.TIMES_ROMAN, 6, 0, 46, 110, 16, 18);
			resumenInfor.titleGeneric1(document, contentStream, page, "| R.T.N 05029000001320 | Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa | Número Telefónico 2265-8446 | Número de atención al cliente desde", PDType1Font.TIMES_ROMAN, 6, 0, 46, 110, 102, 18);
			resumenInfor.titleGeneric1(document, contentStream, page, "tu celular *611|Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6, 0, 46, 110, 16, 12);
		}
		/**if(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty() || objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO() == null) {
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));
		}else {
			document.add(TitleHeaderTable.header("No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI));
		}*/
		if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().isEmpty()) {
			titleHeaderTable.header(document, contentStream, page,"No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI);
		}else if(!objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().isEmpty()) {
			titleHeaderTable.header(document, contentStream, page, "No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI);
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			titleHeaderTable.header(document, contentStream, page, "No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(), "No. Factura:  ", numberDEI);
		}else {
			titleHeaderTable.header(document, contentStream, page, "No. Cuenta:  ", objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE(), "No. Factura:  ", numberDEI);
		}
	}

	/**
	 * Is the page start the invoice
	 * 
	 * @param document
	 * @throws IOException 
	 */
	public void firstPage(PDDocument document, PDPageContentStream contentStream, PDPage page, final BILLINFO objBill) throws IOException {
		StructureText structureText = new StructureText(contentStream, page);
		//CustomFontCronos customFont = new  CustomFontCronos(document);
		
		PDType0Font prozaLibre = PDType0Font.load(document, new FileInputStream("./properties/InvoiceProcessListener/ProzaLibre-Bold.ttf"));
		//imagenes;
		
		PDImageXObject data = PDImageXObject.createFromFile("./properties/InvoiceProcessListener/tigo-logo.png",document);
		contentStream.drawImage(data,478, 759, 105, 73);
		
		Shapes.drawRoundedRectFill(contentStream, 3, 700, 455, 95, 20f, 1f, gris); 
		Shapes.drawRoundedRectFill(contentStream, 6, 600, 340, 73, 10f, 1f, gris);
		Shapes.drawRoundedRectFill(contentStream, 355, 600, 232, 73, 10f, 1f, turquesa); 

//		System.out.println(page.getMediaBox().getWidth());
//		System.out.println(page.getMediaBox().getHeight());

		Paragraph title = new Paragraph();
			//setParagraph0 ( String text, PDType0Font font, float size, Color colorFont, String aling)
		//title.setParagraph( "FACTURA", PDType1Font.TIMES_BOLD, 25f, Color.black, "LEFT");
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
	 * @author Kimberly Ardon
	 * @param document
	 * @throws IOException 
	 * @throws FileNotFoundException 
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
			
			title.setParagraph("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", PDType1Font.TIMES_ROMAN, 6f, Color.black, "LEFT");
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
	
	/**
	 * Is the page start the invoice
	 * 
	 * @param document
	 * @throws IOException 
	 */
//	public void firstPageResume(Document document) throws MalformedURLException {
//		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/pag1.gif");
//		Image image = new Image(data);
//		image.setFixedPosition(InvoiceConstantListener.constMarginZero, 0);
//		document.add(image.setAutoScale(true));
//	}
//	
//	public void secondPageResume(Document document, PdfDocument pdfDoc, final CallTables titleHeaderTable, final BILLLIST.BILLINFO request) throws MalformedURLException, ParseException {
//		pdfDoc.addNewPage();
//		AreaBreak pageChangeInitial = new AreaBreak();
//		document.add(pageChangeInitial);
//		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/pag2.gif");
//		Image image = new Image(data);
//		image.setFixedPosition(InvoiceConstantListener.constMarginZero, 0);
//		document.add(image.setAutoScale(true));
//		document.add(titleHeaderTable.titleResume(request));
//	}
//	
//	public void tercerPageResume(Document document, PdfDocument pdfDoc, final CallTables titleHeaderTable, final BILLLIST.BILLINFO request) throws MalformedURLException, ParseException {
//		pdfDoc.addNewPage();
//		AreaBreak pageChangeInitial = new AreaBreak();
//		document.add(pageChangeInitial);
//		ImageData data = ImageDataFactory.create("./properties/InvoiceProcessListener/pag3.gif");
//		Image image = new Image(data);
//		image.setFixedPosition(InvoiceConstantListener.constMarginZero, 0);
//		document.add(image.setAutoScale(true));
//		document.add(titleHeaderTable.titleResume(request));
//	}
	
	public PDPageContentStream newPageRoaming(PDDocument document, PDPage page1, final BILLINFO objBill, final String numberDEI, 
			final long type, final ResumenInformation resumenInformation) throws IOException {
		
//		PDPage page1 = new PDPage(PDRectangle.A4); ahora antes de llamar el metodo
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
			title.setParagraph( "NAVEGA S.A. de C.V.", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 22, 18);
			title.setParagraph("|R.T.N 08019000218669|Plaza Tigo, Colonia Los Almendros, al final del blv. Morazán, Tegucigalpa|Número Telefónico 2265-8446|Número de atención al cliente 2243-0000|", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 110, 22, 18);
			title.setParagraph("Ingresa a www.tigo.com.hn", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
			structureText.paragraphWrite(title, 16, 16, 12);
		
		} else {
			title.setParagraph( "Telefónica Celular S.A. de C.V.", PDType1Font.TIMES_ROMAN, 6f, colorTigo, "LEFT");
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
			titleHeaderTable.header(document, contentStream, page1, "No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI);
			//titleHeaderTable.header(document, contentStream, page1, "No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS().get(0).getPRIMARYIDENTIFIER(), "No. Factura:  ", numberDEI);
		}else if (!"".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3())){
			titleHeaderTable.header(document, contentStream, page1, "No. Telefono:  ", "(504)" + objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO3(), "No. Factura:  ", numberDEI);
		}else {
			titleHeaderTable.header(document, contentStream, page1, "No. Cuenta:  ", objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCTCODE(), "No. Factura:  ", numberDEI);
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
	
}
