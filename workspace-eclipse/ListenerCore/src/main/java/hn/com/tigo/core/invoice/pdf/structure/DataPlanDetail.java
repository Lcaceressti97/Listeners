/**
 * Class DataPlanDetail.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf.structure;

import hn.com.tigo.core.pdfbox.Paragraph;

public class DataPlanDetail {


	private Paragraph tituloDescripcion;
	private Paragraph quantityDescripcion;
	private Paragraph priceDescripcion;
	private Paragraph subTotalDescripcion;
	private Paragraph discountDescripcion;
	private Paragraph totalDescripcion;

//	public DataPlanDetail(final Description data) {
//		this.tituloDescripcion = new Paragraph(data.getDescriptionData());
//		this.quantityDescripcion = new Paragraph(data.getQuantityData());
//		this.priceDescripcion = new Paragraph(data.getPriceData());
//		this.subTotalDescripcion = new Paragraph(data.getSubTotalData());
//		this.discountDescripcion = new Paragraph(data.getDiscountData());
//		this.totalDescripcion = new Paragraph(data.getTotal());
//	}

	public DataPlanDetail() {
	}

	public Paragraph getTituloDescripcion() {
		return tituloDescripcion;
	}

	public void setTituloDescripcion(Paragraph tituloDescripcion) {
		this.tituloDescripcion = tituloDescripcion;
	}

	public Paragraph getQuantityDescripcion() {
		return quantityDescripcion;
	}

	public void setQuantityDescripcion(Paragraph quantityDescripcion) {
		this.quantityDescripcion = quantityDescripcion;
	}

	public Paragraph getPriceDescripcion() {
		return priceDescripcion;
	}

	public void setPriceDescripcion(Paragraph priceDescripcion) {
		this.priceDescripcion = priceDescripcion;
	}

	public Paragraph getSubTotalDescripcion() {
		return subTotalDescripcion;
	}

	public void setSubTotalDescripcion(Paragraph subTotalDescripcion) {
		this.subTotalDescripcion = subTotalDescripcion;
	}

	public Paragraph getDiscountDescripcion() {
		return discountDescripcion;
	}

	public void setDiscountDescripcion(Paragraph discountDescripcion) {
		this.discountDescripcion = discountDescripcion;
	}

	public Paragraph getTotalDescripcion() {
		return totalDescripcion;
	}

	public void setTotalDescripcion(Paragraph totalDescripcion) {
		this.totalDescripcion = totalDescripcion;
	}

}
