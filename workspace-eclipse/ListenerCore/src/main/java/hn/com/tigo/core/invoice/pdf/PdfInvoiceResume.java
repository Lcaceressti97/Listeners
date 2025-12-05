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

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST;

public class PdfInvoiceResume {

    final static Logger logger = LoggerFactory.getLogger(PdfInvoiceResume.class);
    private final InvoiceUtils utils;

    public PdfInvoiceResume(final InvoiceUtils utils) {
        this.utils = utils;
    }

}
