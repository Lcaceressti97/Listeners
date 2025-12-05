/**
 * Class Cells.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import com.itextpdf.io.font.FontConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.layout.border.GrooveBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.property.TextAlignment;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;

public class Cells {

    /**
     * This is cell special for title of the table Plan
     */
    public Cell cellTitleTablePlan(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell title = new Cell();
        title.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeFullName).setBold());
        title.setBorder(null);
        title.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        title.setPaddingTop(InvoiceConstantListener.constMarginZero);
        title.setTextAlignment(TextAlignment.CENTER);

        return title;
    }

    /**
     * This is cell special for the table Detail
     */
    public Cell cellDetail(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCellDetail).setBold());
        titleDetail.setBorder(null);
        titleDetail.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        titleDetail.setPaddingTop(InvoiceConstantListener.constMarginZero);
        titleDetail.setTextAlignment(TextAlignment.LEFT);

        return titleDetail;
    }

    /**
     * The Cell General is name whit size and alignment
     */
    public Cell cellGeneralSevenLeft(String InfoString) {

        Paragraph titleParagraph = new Paragraph(InfoString);
        Cell data = new Cell();
        data.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        data.setBorder(null);
        data.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        data.setPaddingTop(InvoiceConstantListener.constMarginZero);
        data.setTextAlignment(TextAlignment.LEFT);

        return data;
    }

    public Cell cellGeneralSevenRight(String InfoString) {

        Paragraph titleParagraph = new Paragraph(InfoString);
        Cell data = new Cell();
        data.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        data.setBorder(null);
        data.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        data.setPaddingTop(InvoiceConstantListener.constMarginZero);
        data.setTextAlignment(TextAlignment.RIGHT);

        return data;
    }

    public Cell cellGeneralSevenCenter(String InfoString) {

        Paragraph titleParagraph = new Paragraph(InfoString);
        Cell data = new Cell();
        data.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        data.setBorder(null);
        data.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        data.setPaddingTop(InvoiceConstantListener.constMarginZero);
        data.setTextAlignment(TextAlignment.CENTER);

        return data;
    }

    public Cell cellGeneralEightLeft(String InfoString) {

        Paragraph titleParagraph = new Paragraph(InfoString);
        Cell data = new Cell();
        data.add(titleParagraph.setFontSize(InvoiceConstantListener.eighGeneral));
        data.setBorder(null);
        data.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        data.setPaddingTop(InvoiceConstantListener.constMarginZero);
        data.setTextAlignment(TextAlignment.LEFT);

        return data;
    }

    public Cell cellGeneralEightRight(String InfoString) {

        Paragraph titleParagraph = new Paragraph(InfoString);
        Cell data = new Cell();
        data.add(titleParagraph.setFontSize(InvoiceConstantListener.eighGeneral));
        data.setBorder(null);
        data.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        data.setPaddingTop(InvoiceConstantListener.constMarginZero);
        data.setTextAlignment(TextAlignment.RIGHT);

        return data;
    }

    /**
     * This is cell special for title of the table calls
     */
    public Cell cellTitleCalls(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.tenGeneral).setBold());
        titleDetail.setBorder(null);
        titleDetail.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        titleDetail.setPaddingTop(InvoiceConstantListener.constMarginZero);
        titleDetail.setTextAlignment(TextAlignment.LEFT);

        return titleDetail;
    }

    /**
     * This is cell special for title of the table calls
     */
    public Cell cellTitleCallsDuracion(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.tenGeneral).setBold());
        titleDetail.setBorder(null);
        titleDetail.setPaddingBottom(InvoiceConstantListener.constMarginZero);
        titleDetail.setPaddingTop(InvoiceConstantListener.constMarginZero);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
    
    public Cell cellTitleCallsUnified(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(new GrooveBorder(1));
        titleDetail.setWidth(37);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
    
    public Cell cellTitleCallsUnifiedNo(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(22);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
    
    public Cell cellTitleCallsUnifiedNoTel(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(47);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
    
    
    public Cell cellTitleCallsUnifiedTotPagar(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(43);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
    
    public Cell cellCallsUnified(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setBorder(null);
        titleDetail.setBorderBottom(new GrooveBorder(1));
        titleDetail.setBorderRight(new GrooveBorder(1));
        titleDetail.setWidth(35);
        titleDetail.setTextAlignment(TextAlignment.RIGHT);

        return titleDetail;
    }
    
    public Cell cellCallsUnifiedNo(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setBorder(null);
        titleDetail.setBorderLeft(new GrooveBorder(1));
        titleDetail.setBorderBottom(new GrooveBorder(1));
        titleDetail.setBorderRight(new GrooveBorder(1));
        titleDetail.setWidth(13);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
    
    
    public Cell cellCallsUnifiedNoTel(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setBorder(null);
        titleDetail.setBorderBottom(new GrooveBorder(1));
        titleDetail.setWidth(40);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
    
    public Cell cellCallsUnifiedTotPagar(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setBorder(null);
        titleDetail.setBorderRight(new GrooveBorder(1));
        titleDetail.setBorderBottom(new GrooveBorder(1));
        titleDetail.setWidth(37);
        titleDetail.setTextAlignment(TextAlignment.RIGHT);

        return titleDetail;
    }

    /**
     * This is cell special for the table calls
     */
    public Cell cellCalls(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setBorder(null);
        titleDetail.setTextAlignment(TextAlignment.LEFT);

        return titleDetail;
    }
    
    public Cell cellCallsRight(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setBorder(null);
        titleDetail.setTextAlignment(TextAlignment.RIGHT);

        return titleDetail;
    }

    /**
     * This is cell special for the table calls
     */
    public Cell cellCallsBold(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8));
        titleDetail.setBorder(null);
        titleDetail.setTextAlignment(TextAlignment.CENTER);
        titleDetail.setBold();
        return titleDetail;
    }

    public Cell cellCallsDuration(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(InvoiceConstantListener.sizeCostumerInformations));
        titleDetail.setBorder(null);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }


	public Cell cellTitleCallsUnifiedPlanServoz(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(37);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
	}

	public Cell cellTitleCallsUnifiedMenServ(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(47);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
	}

	public Cell cellTitleCallsUnifiedRifEncu(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(37);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
	}

	public Cell cellTitleCallsUnifiedPlanSerInter(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(38);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
	}

	public Cell cellTitleCallsUnifiedOtroServ(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(38);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
	}

	public Cell cellTitleCallsUnifiedOtroServSinImp(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(45);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
	}

	public Cell cellTitleCallsUnifiedRebDes(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(37);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
	}

	public Cell cellTitleCallsUnifiedImp(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(33);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
	}

	public Cell cellTitleCallsUnifiedCoutaEquip(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(43);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
	}

	public Cell cellTitleCallsUnifiedPlanOferPri(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(37);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
	}
	
	public Cell cellTitleCallsUnifiedDescrip(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(10);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
	
	public Cell cellTitleCallsUnifiedCant(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(30);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
	
	public Cell cellTitleCallsUnifiedVal(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(8).setBold());
        titleDetail.setBorder(null);
        titleDetail.setWidth(30);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
	
	public Cell cellCallsUnifiedDescrip(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(5));
        titleDetail.setBorder(new GrooveBorder(1));
        titleDetail.setWidth(10);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
	
	public Cell cellCallsUnifiedCant(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(6));
        titleDetail.setBorder(new GrooveBorder(1));
        titleDetail.setWidth(30);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
	
	public Cell cellCallsUnifiedVal(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        titleDetail.add(titleParagraph.setFontSize(6));
        titleDetail.setBorder(new GrooveBorder(1));
        titleDetail.setWidth(30);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }

	
	public Cell cellTitleCallsUnifiedHeader(String titleString) {

        Paragraph titleParagraph = new Paragraph(titleString);
        Cell titleDetail = new Cell();
        PdfFont font = PageContent.getPdfFont(FontConstants.HELVETICA_BOLD);
        titleDetail.add(titleParagraph.setFontSize(9).setFont(font));
        titleDetail.setBorder(null);
        titleDetail.setWidth(70);
        titleDetail.setTextAlignment(TextAlignment.CENTER);

        return titleDetail;
    }
}
