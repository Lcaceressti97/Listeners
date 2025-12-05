package hn.com.tigo.core.pdfbox;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.commons.codec.binary.Base64;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;


public class PdfBoxTest {

	public static void main(String[] args) throws Exception {

		Color azulCeleste = Color.getHSBColor(0.59f, 0.80f, 0.60f);
		// CLASS CLOSE
		final Base64 base64 = new Base64();
		PDDocument document = new PDDocument();
		PDPage page = new PDPage(PDRectangle.A4);
		document.addPage(page);
		PDPageContentStream contentStream = new PDPageContentStream(document, page);
		System.out.println("y = " + page.getMediaBox().getHeight());
		System.out.println("x = " + page.getMediaBox().getWidth());
		// CLASS
		StructureText structureText = new StructureText(contentStream, page);

		//tabla sin bordes
		Tables tablaPdf = new Tables();
		float[] pointColumnWidths = { 100f, 100f};
		
		float fontSize = 16f; 
		float x = 32f;
		float y = 600f;
		int cols = 2;
		int rows = 2;
		
		ArrayList<ArrayList<Paragraph>> tablaParagraph = new ArrayList<>();//tabla
		ArrayList<Paragraph> col1 = new ArrayList<>();//col1
		Paragraph paragraph = new Paragraph();
		paragraph.setParagraph("RTN", PDType1Font.HELVETICA_BOLD, fontSize, azulCeleste, "RIGHT");
		col1.add(paragraph);
		
		Paragraph paragraph0 = new Paragraph();
		paragraph0.setParagraph("RTN", PDType1Font.HELVETICA_BOLD, fontSize, azulCeleste, "RIGHT");
		col1.add(paragraph0);
		tablaParagraph.add(col1);
		
		ArrayList<Paragraph> col2 = new ArrayList<>();//col2
		Paragraph paragraph1 = new Paragraph();
		paragraph1.setParagraph("DATOS DEL CLIENTES", PDType1Font.TIMES_BOLD, fontSize, azulCeleste, "RIGHT");
		col2.add(paragraph1);
		
		Paragraph paragraph3 = new Paragraph();
		paragraph3.setParagraph("", PDType1Font.TIMES_BOLD, fontSize, azulCeleste, "RIGHT");
		col2.add(paragraph3);
		
		tablaParagraph.add(col2);
		
//		tablaPdf.tableBorder(structureText, tablaParagraph, 200f,
//				pointColumnWidths, 10f, x,  y, cols, rows, Color.BLUE, contentStream, PDType1Font.HELVETICA);
//		tableBorder(StructureText structureText, ArrayList<ArrayList<Paragraph>> matriz, float tablewidth,
//				float[] colwidth, float fontsize, float x, float y, int cols, int rows, Color tigo,
//				PDPageContentStream contentStream , PDType1Font font, boolean colorMixed, String aling) {

		try {
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			contentStream.close();
			document.save("C:/Users/kimbe/Desktop/PJ/testPdfBox.pdf");
			System.out.println("pdf generado");
			//String base = base64.encodeToString(byteArrayOutputStream.toByteArray());
			document.close();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Erro al generar pdf"+ e.getMessage(), e);
		} finally {

			if (document != null) {
				document.close();
			}
		}
	}
	
	public void sinBorde() throws Exception {
		// CLASS CLOSE
				final Base64 base64 = new Base64();
				PDDocument document = new PDDocument();
				PDPage page = new PDPage(PDRectangle.A4);
				document.addPage(page);
				PDPageContentStream contentStream = new PDPageContentStream(document, page);
				System.out.println("y = " + page.getMediaBox().getHeight());
				System.out.println("x = " + page.getMediaBox().getWidth());
				// CLASS
				StructureText structureText = new StructureText(contentStream, page);

				//tabla sin bordes
				Tables tablaPdf = new Tables();
				float[] pointColumnWidths = { 100f, 300f};
				
				float fontSize = 8f; 
				float x = 16f;
				float y = 600f;
				int cols = 2;
				int rows = 2;
				ArrayList<ArrayList<Paragraph>> tablaParagraph = new ArrayList<>();//tabla
				ArrayList<Paragraph> col1 = new ArrayList<>();//col1
				Paragraph paragraph = new Paragraph();
				paragraph.setParagraph("RTN", PDType1Font.HELVETICA_BOLD, fontSize, Color.BLUE, "");
				col1.add(paragraph);
				
				Paragraph paragraph0 = new Paragraph();
				paragraph0.setParagraph("RTN", PDType1Font.HELVETICA_BOLD, fontSize, Color.BLUE, "");
				col1.add(paragraph0);
				tablaParagraph.add(col1);
				
				ArrayList<Paragraph> col2 = new ArrayList<>();//col2
				Paragraph paragraph1 = new Paragraph();
				paragraph1.setParagraph("08019005000223NIHN", PDType1Font.HELVETICA_BOLD, fontSize, Color.BLUE, "");
				col2.add(paragraph1);
				
				Paragraph paragraph3 = new Paragraph();
				paragraph3.setParagraph("08019005000223NIHN", PDType1Font.HELVETICA_BOLD, fontSize, Color.BLUE, "");
				col2.add(paragraph3);
				
				tablaParagraph.add(col2);
				
				tablaPdf.tableNoBorder1(contentStream, structureText, tablaParagraph, pointColumnWidths, 
				 x,  y, cols, rows, 15f);
				
				try {
					ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
					contentStream.close();
					document.save("C:/Users/kimbe/Desktop/PJ/testPdfBox.pdf");
					System.out.println("pdf generado");
					//String base = base64.encodeToString(byteArrayOutputStream.toByteArray());
					document.close();
				} catch (Exception e) {
					e.printStackTrace();
					throw new Exception("Erro al generar pdf"+ e.getMessage(), e);
				} finally {

					if (document != null) {
						document.close();
					}
				}
		
	}

}
