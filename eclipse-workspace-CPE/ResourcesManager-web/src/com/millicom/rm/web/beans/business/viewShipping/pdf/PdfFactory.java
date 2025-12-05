/*
 * Classname: PdfFactory
 * @version 3.4.1 5/10/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.viewShipping.pdf;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;

import org.apache.commons.io.output.ByteArrayOutputStream;
import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.enums.MaterialTypeCategory;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.entity.business.ShippingContractWarehouseMaterial;
import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.entity.business.ShippingTechnician;
import com.millicom.rm.entity.business.ShippingTechnicianMaterial;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.web.beans.business.viewShipping.AdminViewShippingImpl;


/**
 * A factory for creating Pdf objects.
 */
public class PdfFactory {
	
	/**
	 * Generate pdf.
	 *
	 * @param shippingProvider the shipping provider
	 * @param shippingProviderDetailList the shipping provider detail list
	 * @throws JRException the JR exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public static InputStream generatePdf(ShippingProvider shippingProvider, List<ShippingContractWarehouseMaterial> l, String userName) throws JRException, IOException{
		final Map<String, Object> parameters = buildPdfParameters(userName);
		
		DateFormat df = new SimpleDateFormat(MessagesProperties.getProperty("label_view_shipping_pdf_datetime_format"));
		parameters.put("GENERATE_DATE", df.format(new Date()));
		
		parameters.put("VALUE_SHIPPING_ID", String.valueOf(shippingProvider.getId()));
		
		df = new SimpleDateFormat(MessagesProperties.getProperty("label_view_shipping_pdf_date_format"));
		parameters.put("VALUE_SHIPPING_DATE", df.format(shippingProvider.getDateShipping()));
		parameters.put("VALUE_SHIPPING_PROVIDER", shippingProvider.getProviderContractor().getName());
		parameters.put("VALUE_SHIPPING_WAREHOUSE", shippingProvider.getWarehouseSupervisor().getName());
		parameters.put("VALUE_COMMENT", shippingProvider.getComment());
		
		List<WarehouseMaterialDto> dtos = new ArrayList<WarehouseMaterialDto>();
		
		for (ShippingContractWarehouseMaterial shippingContractWarehouseMaterial : l) {

			WarehouseMaterial wm = shippingContractWarehouseMaterial.getWarehouseMaterial();
			
			WarehouseMaterialDto dto = new WarehouseMaterialDto();
			dto.setCode(StringUtils.defaultString(wm.getCode()));
			dto.setAvailable(shippingContractWarehouseMaterial.getQuantity());
			
			MaterialTypeCategory materialTypeCategory = wm.getMaterialTypeCategory();
			dto.setMaterialTypeCategory(materialTypeCategory != null ? MessagesProperties.getProperty(materialTypeCategory.getMaterialTypeCategory()) : StringUtils.EMPTY);
			
			EnumMeasure measure = wm.getMeasure();
			dto.setMeasure(measure != null ?  MessagesProperties.getProperty(measure.getLabel()) : StringUtils.EMPTY);
			dto.setName(StringUtils.defaultString(wm.getName()));
			dto.setSerial(StringUtils.defaultString(wm.getSerial()));
			
			dtos.add(dto);
		}
		
		final JasperDesign jd = JRXmlLoader.load(AdminViewShippingImpl.class.getResourceAsStream("/report/shippingProvider.jrxml"));
		 
		final JasperReport report = JasperCompileManager.compileReport(jd);
 
		return exportToPdf(parameters, report, dtos);
		
	}

	
	/**
	 * Generate pdf.
	 *
	 * @param shippingTechnician the shipping technician
	 * @param shippingTechnicianDetailList the shipping technician detail list
	 * @throws JRException the JR exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public static InputStream generatePdf(ShippingTechnician shippingTechnician, 
			List<ShippingTechnicianMaterial> l , String userName) throws JRException, IOException{
		
		final Map<String, Object> parameters = buildPdfParameters(userName);
		
		DateFormat df = new SimpleDateFormat(MessagesProperties.getProperty("label_view_shipping_pdf_datetime_format"));
		parameters.put("GENERATE_DATE", df.format(new Date()));
		
		parameters.put("VALUE_SHIPPING_ID", String.valueOf(shippingTechnician.getId()));
		
		df = new SimpleDateFormat(MessagesProperties.getProperty("label_view_shipping_pdf_date_format"));
		parameters.put("VALUE_SHIPPING_DATE", df.format(shippingTechnician.getDateShipping()));
		parameters.put("VALUE_SHIPPING_PROVIDER", shippingTechnician.getTechnician().getProvider().getName());
		parameters.put("VALUE_SHIPPING_TECHNICIAN", shippingTechnician.getTechnician().getName());
		
		
		List<WarehouseMaterialDto> dtos = new ArrayList<WarehouseMaterialDto>();
		
		for (ShippingTechnicianMaterial shippingTechnicianMaterial : l) {
			
			WarehouseMaterial wm = shippingTechnicianMaterial.getWarehouseMaterial();
			
			WarehouseMaterialDto dto = new WarehouseMaterialDto();
			dto.setCode(StringUtils.defaultString(wm.getCode()));
			dto.setAvailable(shippingTechnicianMaterial.getShippingQuantity());
			
			MaterialTypeCategory materialTypeCategory = wm.getMaterialTypeCategory();
			dto.setMaterialTypeCategory(materialTypeCategory != null ? MessagesProperties.getProperty(materialTypeCategory.getMaterialTypeCategory()): StringUtils.EMPTY);
			
			EnumMeasure measure = wm.getMeasure();
			dto.setMeasure(measure != null ? MessagesProperties.getProperty(measure.getLabel()) : StringUtils.EMPTY);
			dto.setName(wm.getName());
			dto.setSerial(StringUtils.defaultString(wm.getSerial()));
			
			dtos.add(dto);
		}
 
		
		final JasperDesign jd = JRXmlLoader.load(AdminViewShippingImpl.class.getResourceAsStream("/report/shippingTechnical.jrxml"));
		 
		final JasperReport report = JasperCompileManager.compileReport(jd);
		return exportToPdf(parameters, report, dtos);
	}
	
	
	/**
	 * Export to pdf.
	 *
	 * @param parameters the parameters
	 * @param report the report
	 * @param dtos the dtos
	 * @throws JRException the JR exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	private static InputStream exportToPdf(final Map<String, Object> parameters, final JasperReport report,
			List<WarehouseMaterialDto> dtos) throws JRException, IOException {

		final JasperPrint print = JasperFillManager
				.fillReport(report, parameters, new JRBeanCollectionDataSource(dtos));

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		try {
			JasperExportManager.exportReportToPdfStream(print, out);

			return new ByteArrayInputStream(out.toByteArray());
		} finally {
			out.close();
		}
	}
	
	
	/**
	 * Builds the pdf parameters.
	 *
	 * @return the map
	 */
	private static Map<String, Object> buildPdfParameters(String userName) {
		final Map<String,Object> parameters = new HashMap<String,Object>();
		parameters.put("REPORT_TITLE", MessagesProperties.getProperty("label_view_shipping_pdf_title"));
		parameters.put("USER_NAME", MessagesProperties.getProperty("label_view_shipping_pdf_user_name", userName));
		parameters.put("LABEL_SHIPPING_ID", MessagesProperties.getProperty("label_view_shipping_pdf_shipping_id"));
		parameters.put("LABEL_SHIPPING_DATE", MessagesProperties.getProperty("label_view_shipping_pdf_shipping_date"));
		parameters.put("LABEL_PROVIDER", MessagesProperties.getProperty("label_view_shipping_pdf_provider"));
		parameters.put("LABEL_TECHNICIAN", MessagesProperties.getProperty("label_view_shipping_pdf_technician_name"));
		parameters.put("LABEL_PAGE_OF", MessagesProperties.getProperty("label_view_shipping_pdf_page_of"));
		parameters.put("LABEL_WAREHOUSE", MessagesProperties.getProperty("label_view_shipping_pdf_warehouse"));
		parameters.put("LABEL_COMMENT", MessagesProperties.getProperty("label_view_shipping_pdf_comment"));
		
		parameters.put("COLUMN_CODE", MessagesProperties.getProperty("label_view_shipping_pdf_column_code"));
		parameters.put("COLUMN_CATEGORY", MessagesProperties.getProperty("label_view_shipping_pdf_column_category"));
		parameters.put("COLUMN_NAME", MessagesProperties.getProperty("label_view_shipping_pdf_column_name"));
		parameters.put("COLUMN_SERIAL", MessagesProperties.getProperty("label_view_shipping_pdf_column_serial"));
		parameters.put("COLUMN_AVALAIBLE", MessagesProperties.getProperty("label_view_shipping_pdf_avalaible"));
		parameters.put("COLUMN_MEASURE", MessagesProperties.getProperty("label_view_shipping_pdf_measure"));
		return parameters;
	}

}
