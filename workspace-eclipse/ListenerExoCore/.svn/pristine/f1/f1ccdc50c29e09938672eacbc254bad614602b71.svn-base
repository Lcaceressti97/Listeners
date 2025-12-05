/**
 * Class PdfInvoice.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.ParseException;

import org.apache.commons.codec.binary.Base64;

import com.itextpdf.io.source.ByteArrayOutputStream;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST;

public class PdfInvoiceResume {

    final static Logger logger = LoggerFactory.getLogger(PdfInvoiceResume.class);

    private final InvoiceUtils utils;

    public PdfInvoiceResume(final InvoiceUtils utils) {
        this.utils = utils;
    }

    public String pdf(final BILLLIST.BILLINFO objBill) throws Exception {
    	String encodedFile = "";
        final Base64 base64 = new Base64();
        //CLASS CLOSE
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        final PdfWriter writer = new PdfWriter(out);
        final PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = null;
        //CLASS
        final PageTemplate pageTemplate = new PageTemplate();
        final CallTables titleHeaderTable = new CallTables();
        final ResumenInformation resumeInformation =new ResumenInformation();
        try {
            pdfDoc.addNewPage();
            document = new Document(pdfDoc);
            document.setMargins(InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constDocumentMarginTop,
                    InvoiceConstantListener.constMarginZero, InvoiceConstantListener.constDocumentMarginDown);
            pageTemplate.firstPageResume(document);
            callPageContent(titleHeaderTable, document, pdfDoc, pageTemplate, objBill, resumeInformation);
            pageTemplate.secondPageResume(document,pdfDoc,titleHeaderTable,objBill);
            pageTemplate.tercerPageResume(document,pdfDoc,titleHeaderTable,objBill);
            document.close();
            encodedFile = "data:application/pdf;base64," + base64.encodeToString(out.toByteArray());
        } catch (Exception e) {
            throw new Exception("Error al Generar Base 64: " + e.getMessage(), e);
        } finally {
            if (pdfDoc != null) {
                pdfDoc.close();
            }
            if (document != null) {
                document.close();
            }
            if (out != null) {
                out.close();
            }
            if (writer != null) {
                writer.close();
            }
        }
        return encodedFile;
    }
    
    public void callPageContent(final CallTables titleHeaderTable, Document document,
			final PdfDocument pdfDoc, final PageTemplate pageTemplate, final BILLLIST.BILLINFO request, final ResumenInformation resumeInformation) throws ParseException {
    	document.add(titleHeaderTable.titleResume(request));
    	document.add(resumeInformation.rtnResume(request.getBILLRUN().get(0).getCUSTOMINFO().getCUSTCODE()));
    	document.add(resumeInformation.nameClientResume(request.getBILLRUN().get(0).getCUSTOMINFO().getCUSTNAME().getFULLNAME()));
    	document.add(resumeInformation.nameClientResume("N/A"));
    	document.add(resumeInformation.nameClientResume("N/A"));
    	//document.add(titleHeaderTable.titleResumeClient(request));
	}
}
