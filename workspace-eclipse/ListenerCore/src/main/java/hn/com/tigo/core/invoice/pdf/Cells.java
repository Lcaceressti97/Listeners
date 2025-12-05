/**
 * Class Cells.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;



import java.awt.Color;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import hn.com.tigo.core.pdfbox.Paragraph;
import hn.com.tigo.core.pdfbox.StructureText;

public class Cells {
	
	public Color colorTigo = Color.getHSBColor(0.5867769f, 1f, 0.4745098f);
  
    public void cellGeneralEightLeft(PDDocument document, PDPageContentStream contentStream, PDPage page, 
    		String InfoString, float x, float y, boolean negrita) {
    	StructureText structureText = new StructureText(contentStream, page);
        Paragraph  titleParagraph = new Paragraph();
        if(negrita) {
        	titleParagraph.setParagraph(normalizedSpace(InfoString), PDType1Font.TIMES_BOLD, 8.5f, colorTigo, "LEFT");
        }
        else {
        	titleParagraph.setParagraph(normalizedSpace(InfoString), PDType1Font.TIMES_ROMAN, 8.5f, colorTigo, "LEFT");
        }
        
        structureText.paragraphWrite(titleParagraph, x, y, 50f);
        
    }

    public void cellGeneralEightRight(PDDocument document, PDPageContentStream contentStream, PDPage page,
    		String InfoString, float x, float y, boolean negrita) throws IOException {
        Paragraph titleParagraph = new Paragraph();
        StructureText structureText = new StructureText(contentStream, page);
        if(negrita) {
        	titleParagraph.setParagraph(normalizedSpace(InfoString), PDType1Font.TIMES_BOLD, 8.5f, colorTigo, "RIGHT");
        }
        else {
        	titleParagraph.setParagraph(normalizedSpace(InfoString), PDType1Font.TIMES_ROMAN, 8.5f, colorTigo, "RIGHT");
         }
            
        structureText.splitParagraphRight(titleParagraph, 50f, x, y);
       
    }

    /**
     * This is cell special for title of the table calls
     */
    public void cellTitleCalls(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString, float x, float y) {
    	
    	StructureText structureText = new StructureText(contentStream, page);
        Paragraph paragraph = new Paragraph();
        
        paragraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_BOLD, 11f, colorTigo, "CENTER");
		structureText.paragraphWrite(paragraph, x, y, 10f);

    }
    
    public void cellTitleCalls(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString, float x) {
    	
    	StructureText structureText = new StructureText(contentStream, page);
        Paragraph paragraph = new Paragraph();
        
        paragraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_BOLD, 11f, colorTigo, "LEFT");
		structureText.paragraphWrite(paragraph, x, 735f, 30f);

    }


   /**
     *      * This is cell special for title of the table calls
   */
    public void cellTitleCallsDuracion(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString, float x, float y) {
    	StructureText structureText = new StructureText(contentStream, page);
        Paragraph titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_BOLD, 11f, colorTigo, "CENTER");
		structureText.paragraphWrite(titleParagraph, 10f, y, 10f);

    }
    
    public void cellTitleCallsDuracion(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString, float x, float y, float with) {
    	StructureText structureText = new StructureText(contentStream, page);
        Paragraph titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_BOLD, 11f, colorTigo, "LEFH");
		structureText.paragraphWrite(titleParagraph, x, y, with);
		
    }
    
    public void cellCallsUnified(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString, float x, float y) {
    	StructureText structureText = new StructureText(contentStream, page);
        Paragraph titleParagraph = new Paragraph();
        
        titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_BOLD, 11f, colorTigo, "CENTER");
        structureText.paragraphWrite(titleParagraph, 10f, y, 10f);
       
    }
 
    /**
     * This is cell special for the table calls
     */
    
    public void cellCalls(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString, float x, float y) throws IOException {
    	StructureText structureText1 = new StructureText(contentStream, page);
        //LEF
        Paragraph titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_ROMAN, 8f, colorTigo, "LEFT");
		
    	structureText1.paragraphWrite(titleParagraph, x, y, 100f);
        
    }
    
    public void cellCallsR(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString, float x, float y) throws IOException {
    	StructureText structureText = new StructureText(contentStream, page);
        //LEF
        Paragraph titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_ROMAN, 8f, colorTigo, "RIGHT");
    	structureText.splitParagraphRight(titleParagraph, 65f, x, y);
    	
    } 
    
    public void cellCalls(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString) {
    	StructureText structureText = new StructureText(contentStream, page);
        //LEF
        Paragraph titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_BOLD, 8f, colorTigo, "CENTER");
    	structureText.paragraphWrite(titleParagraph, 32, 580f, 10f);
        
    }

    /**
     * This is cell special for the table calls
     */
    public void cellCallsBold(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString) {
    	StructureText structureText = new StructureText(contentStream, page);
    	Paragraph titleParagraph = new Paragraph();
    	titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_BOLD, 8f, colorTigo, "CENTER");
    	structureText.paragraphWrite(titleParagraph, 10f, 300f, 10f);

    }
    
    public void cellCallsBold(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString,
    		float x, float y) {
    	StructureText structureText = new StructureText(contentStream, page);
    	Paragraph titleParagraph = new Paragraph();
    	titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_BOLD, 8f, colorTigo, "CENTER");
    	structureText.paragraphWrite(titleParagraph, x, y, 10f);

    }
    
    public void cellCallsDuration(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString) {
    	StructureText structureText = new StructureText(contentStream, page);
        Paragraph titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_ROMAN, 7f, colorTigo, "RIGHT");
        structureText.paragraphWrite(titleParagraph, 10.0F, 100.0F, 10.0F);

    }
    
    public void cellCallsDuration(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString, float x, float y) throws IOException {
    	StructureText structureText = new StructureText(contentStream, page);
        Paragraph titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_ROMAN, 7f, colorTigo, "RIGHT");
        structureText.splitParagraphRight(titleParagraph, 65f, x, y);

    }

	public void cellCallsUnifiedDescrip(PDDocument document, PDPageContentStream contentStream, PDPage page, String titleString) {
		StructureText structureText = new StructureText(contentStream, page);
        Paragraph titleParagraph = new Paragraph();
        titleParagraph.setParagraph(normalizedSpace(titleString), PDType1Font.TIMES_ROMAN, 5f, Color.BLACK, "CENTER");
        structureText.paragraphWrite(titleParagraph, 134F, 4F, 0F);
        
    }

	public void cellTitleCallsUnifiedHeader(PDPageContentStream contentStream, PDPage page, String titleString , float x, float y, float width) {
		StructureText structureText = new StructureText(contentStream, page);
        Paragraph titleParagraph = new Paragraph();
        PDType1Font font = PDType1Font.HELVETICA_BOLD;
        titleParagraph.setParagraph(normalizedSpace(titleString), font, 9f, colorTigo, "CENTER");
        structureText.paragraphWrite(titleParagraph, x, y, width);
       
    }
	
	public String normalizedSpace(String cadena) {
		return cadena.trim().replace("\n", " ").replace("·", "-").replace("·", "-").replace("[\\p{Cntrl}]", "")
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

	
