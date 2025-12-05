/**
 * Class PlanTableDetail.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf;

import hn.com.tigo.core.invoice.pdf.structure.Description;
import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
import hn.com.tigo.core.invoice.utils.InvoiceUtils;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.DETAILCHARGE;
import hn.com.tigo.core.pdfbox.Paragraph;
import hn.com.tigo.core.pdfbox.StructureText;
import hn.com.tigo.core.pdfbox.Tables;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;

import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class PlanTableDetail {

    private Double totalPrecioSinIva = 0.0;
    private Double exento = 0.0;
    private Double descuento = 0.0;
    private String totalAPagar;
    
    //Cuota equipo
    private Double cuota = 0.00;
    private String volumeInit;
    private String volumeEnd;
    private String code;
    private boolean cuotaEquipo = false;
    private int countCuotaEquipo=0;
    
    //Cuota Financiamiento
    private String cuotaFinanciamiento = "0.0";
    private String volumeInitFinanciamiento;
    private String volumeEndFinanciamiento;
    private String codeFinanciamiento;
    private boolean cuotaEquipoFinanciamiento = false;
    
    public Color colorTigo = Color.getHSBColor(0.5867769f, 1f, 0.4745098f);
    
    public void planSubTotalDescription(PDDocument document, PDPageContentStream contentStream, PDPage page, 
    		final BILLINFO objBill, final InvoiceUtils utils) throws IOException {
        List<Description> description = new ArrayList<Description>();
       
        PDType1Font font = PDType1Font.TIMES_ROMAN;
		PDType1Font font2 = PDType1Font.TIMES_BOLD;
		float titleSize = 14f;
		float title2Size = 9f;
		float fontSize = 7f;
        StructureText structureText = new StructureText(contentStream, page);
        
        ///////////////////////////////////////////////////////////////// col10
        float y = 568f;
		
		structureText.textoFinal("Descripción".trim(), font2, colorTigo, titleSize, 40f, y, "LEFT", 200f);
		y = y + 5f ;
		structureText.textoFinal("Cantidad".trim(), font2, colorTigo, title2Size, 230f, y, "LEFT", 50f);
		structureText.textoFinal("Precio(Unitario)".trim(), font2, colorTigo, title2Size, 273f, y, "LEFT", 100f);
		structureText.textoFinal("Sub-Total".trim(), font2, colorTigo, title2Size, 346f, y, "LEFT", 50f);
		structureText.textoFinal("Descuento y Rebajas".trim(), font2, colorTigo, title2Size, 402f, y, "LEFT", 50f);
		structureText.textoFinal("Otorgados".trim(), font2, colorTigo, title2Size, 423f, y-14, "LEFT", 50f);
		structureText.textoFinal("Total".trim(), font2, colorTigo, title2Size, 496f, y, "LEFT", 50f);
		y = y - 25;
		boolean exonerado = false;
        
        
        if("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
        	exonerado = true;
        }
        
        for (DISPFEECATEGORY objDif : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
            for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
            	if("0".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
            		obj.setCHGFEEWOTAX("0.00");
            	}
            	if("0".equalsIgnoreCase(obj.getCHGFEEWTAX())) {
            		obj.setCHGFEEWTAX("0.00");
            	}
            	if (obj.getDESC().contains("Cuota Equipo")) {
            		if(Double.valueOf(obj.getCHGFEEWTAX())>0.0 /*&& !cuotaEquipo*/) {
	            		//cuota = String.valueOf(Double.valueOf(obj.getCHGFEEWTAX()) + Double.valueOf(cuota));
            			cuota+=Double.valueOf(obj.getCHGFEEWTAX());
            			volumeInit = obj.getCYCLES();
	            		volumeEnd= obj.getTOTALCYCLES();
	            		code = obj.getDESC().trim();
	            		code = code.replace("replace", "(" + volumeInit + "/" + volumeEnd + ")");
	            		cuotaEquipo =  true;
	            		countCuotaEquipo++;
            		}
            	} else if (obj.getDESC().contains("Cuota Financiamiento")){
            		if(Double.valueOf(obj.getCHGFEEWTAX())>0.0 && !cuotaEquipoFinanciamiento) {
	            		cuotaFinanciamiento = String.valueOf(Double.valueOf(obj.getCHGFEEWTAX()) + Double.valueOf(cuotaFinanciamiento));
	            		volumeInitFinanciamiento = obj.getCYCLES();
	            		volumeEndFinanciamiento= obj.getTOTALCYCLES();
	            		codeFinanciamiento = obj.getDESC();
	            		codeFinanciamiento = codeFinanciamiento.replace("replace", "(" + volumeInitFinanciamiento + "/" + volumeEndFinanciamiento + ")");
	            		cuotaEquipoFinanciamiento =  true;
            		}
            	}else if(obj.getDESC().contains("Recargo por Mora")) {
            		description.add(new Description(obj.getDESC().toString(), "1", obj.getCHGFEEWOTAX() + "00", obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"(E)":"(E)"));
            		exento = exento + Double.valueOf(obj.getCHGFEEWOTAX());
            		this.totalPrecioSinIva = this.totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
            	}else if(obj.getDESC().contains("Cuota financiamiento arreglo de pago pendiente")) {
            		description.add(new Description(obj.getDESC().toString(), "1", obj.getCHGFEEWOTAX() + "00", obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"(E)":"(E)"));
            		exento = exento + Double.valueOf(obj.getCHGFEEWOTAX());
            		this.totalPrecioSinIva = this.totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
            	}else if(obj.getDISPFEEITEMGROUP().contains("C_GPRS_FREE")){
            		continue;
            	}else {
	                String priceUnit = "";
	                if (Double.valueOf(obj.getCHGFEEWOTAX()) > 0) {
	                	String cantidad = "";
	                    this.totalPrecioSinIva = this.totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
	                    if("".equalsIgnoreCase(obj.getDURATIONVOLUME())) {
	                    	if("B2B Licencias".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getACCOUNTINFO2())) {
	                    		if ("C_CORPORATE_SERVICES".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
	                    	
	                    			if(obj.getDESC().contains("_x")) {
		                    			cantidad = obj.getDESC().split("_x")[1];
		                    			obj.setDESC(obj.getDESC().split("_x")[0]);
		                    			cantidad = String.valueOf(Long.valueOf(cantidad) * Long.valueOf(obj.getQUANTITY()));
			                    		priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(cantidad), 4));
	                    			}else {
	                    				cantidad = obj.getQUANTITY();
			                    		priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(obj.getQUANTITY()), 4));
	                    			}
	                    		}else {
	                    			cantidad = obj.getQUANTITY();
		                    		priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(obj.getQUANTITY()), 4));
	                    		}
	                    	}else {
	                    		cantidad = obj.getQUANTITY();
	                    		priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(obj.getQUANTITY()), 4));
	                    	}
	                    }else {
	                    	cantidad = obj.getDURATIONVOLUME();
	                    	if(cantidad.contains("Seconds")) {
	                    		cantidad =cantidad.replace("Seconds", "");
	                    		cantidad = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cantidad)/60, 2));
	                    		
	                    		String tiempoBase = String.valueOf(cantidad);
	                            String [] tiempoSeparado = tiempoBase.split("\\.");
	                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
	                            tiempoMinutos = Long.valueOf(obj.getDURATIONVOLUME().replace("Seconds", "")) - tiempoMinutos;
	                            if (tiempoMinutos < 10) {
	                            	cantidad = tiempoSeparado[0] + ".0" + tiempoMinutos;
	                            } else {
	                            	cantidad = tiempoSeparado[0] + "." + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
	                            }
	                    	}else if (cantidad.contains("Items")) {
	                    		cantidad =cantidad.replace("Items", "");
	                    	}else {
	                    		cantidad = obj.getQUANTITY();
	                    	}
	                    	priceUnit = String.valueOf(utils.roundOutDecimal(Double.valueOf(obj.getCHGFEEWOTAX()) / Double.valueOf(cantidad), 4));
	                    }
	                    if (Double.valueOf(priceUnit) > 0) {
	                        String[] completeDecimal = priceUnit.split("\\.");
	                        priceUnit = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
	                        priceUnit = String.valueOf(utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4)));
	                    } else {
	                        priceUnit = "0.0000";
	                    }
	                    if ("C_OTHER_CHARGES".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
	                        exento = exento + Double.valueOf(obj.getCHGFEEWOTAX());
	                        description.add(new Description(normalizedSpace(obj.getDESC().toString()), cantidad, priceUnit, obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"(E)":"(E)"));
	                    }else{
	                        description.add(new Description(normalizedSpace(obj.getDESC().toString()), cantidad, priceUnit, obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"(Ex)":"(G)"));
	                    }
	                } else if (Double.valueOf(obj.getCHGFEEWOTAX()) < 0) {
	                    String[] completeDecimal = obj.getCHGFEEWOTAX().split("\\.");
	                    description.add(new Description("(-) " + normalizedSpace(obj.getDESC().toString()), normalizedSpace(obj.getQUANTITY()), completeDecimal[0].replace("-", "") + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length()), "0.00", obj.getCHGFEEWOTAX().replace("-", ""), obj.getCHGFEEWOTAX().replace("-", ""), exonerado?"(Ex)":"(E)"));
	                    descuento = descuento + Double.valueOf(obj.getCHGFEEWOTAX().replace("-", ""));
	                }
	                if ("C_INT_PLANS_SERVICES".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
	                	if("0".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                		obj.setCHGFEEWOTAX("0.00");
	                	}
	                    if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                        priceUnit = "0.0000";
	                        this.totalPrecioSinIva = this.totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
	                        description.add(new Description(normalizedSpace(obj.getDESC().toString()), normalizedSpace(obj.getQUANTITY()), priceUnit, obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"(Ex)":"(G)"));
	                    }
	                }
	               if ("C_SMS_SERVICES".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
	                	if("0".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                		obj.setCHGFEEWOTAX("0.00");
	                	}
	                	if("C_SUPP_SMS".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
	                		if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                			structureText.textoFinal(normalizedSpace(obj.getDESC().toString()), font, colorTigo, fontSize, 40f, y, "LEFT", 200f); 
		                        y  = y - 12;
		                    }
	                	}
	                }
	                
	                if ("C_VOICE_PLAN_SERVICE".equalsIgnoreCase(objDif.getDISPFEECATEGORY())) {
	                	if ("C_VOICE_FREE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
		                	if("0".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
		                		obj.setCHGFEEWOTAX("0.00");
		                	}
		                    if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
		                    	String cantidad = obj.getDURATIONVOLUME();
		                    	if(cantidad.contains("Seconds")) {
		                    		cantidad =cantidad.replace("Seconds", "");
		                    		cantidad = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(cantidad)/60, 2));
		                    		
		                    		String tiempoBase = String.valueOf(cantidad);
		                            String [] tiempoSeparado = tiempoBase.split("\\.");
		                            long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
		                            tiempoMinutos = Long.valueOf(obj.getDURATIONVOLUME().replace("Seconds", "")) - tiempoMinutos;
		                            if (tiempoMinutos < 10) {
		                            	cantidad = tiempoSeparado[0] + ".0" + tiempoMinutos;
		                            } else {
		                            	cantidad = tiempoSeparado[0] + "." + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
		                            }
		                    	}else if (cantidad.contains("Items")) {
		                    		cantidad =cantidad.replace("Items", "");
		                    	}else {
		                    		cantidad = obj.getQUANTITY();
		                    	}
		                        priceUnit = "0.0000";
		                        this.totalPrecioSinIva = this.totalPrecioSinIva + Double.valueOf(obj.getCHGFEEWOTAX());
		                        description.add(new Description(normalizedSpace(obj.getDESC().toString()), cantidad, priceUnit, obj.getCHGFEEWOTAX(), "0.00", obj.getCHGFEEWOTAX(), exonerado?"(Ex)":"(G)"));
		                    }
		                }
	                	if("C_PRIMARY_VOICE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
	                		if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                			structureText.textoFinal(normalizedSpace(obj.getDESC().toString()), font, colorTigo, fontSize, 40f, y, "LEFT", 200f); 
		                        y  = y - 12;

		                    }
	                	}else if("C_PRIMARY_OFFERING".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
	                		if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                			structureText.textoFinal(normalizedSpace(obj.getDESC().toString()), font, colorTigo, fontSize, 40f, y, "LEFT", 200f); 
		                        y  = y - 12;

		                    }
	                	}else if("C_SUPP_VOICE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
	                		if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
	                			structureText.textoFinal(normalizedSpace(obj.getDESC().toString()), font, colorTigo, fontSize, 40f, y, "LEFT", 200f); 
		                        y  = y - 12;

		                    }
	                	}
	                }
            	}
            }
        }
        
        Double tax = 0.0;
		Double taxRifas = 0.0;
		for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {
			if(taxObj.getCHARGECODE().contains("C_TAX_IVA")) {
				tax = tax + Double.valueOf(taxObj.getCHGFEEWOTAX());
			}
			if(taxObj.getCHARGECODE().contains("C_TAX_RAFFLE")) {
				taxRifas = taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX());
			}
		}
		if(taxRifas  > 0.0) {
			String priceUnit = String.valueOf(taxRifas);
			String[] completeDecimal = priceUnit.split("\\.");
            priceUnit = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
            priceUnit = utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4));
			description.add(new Description("5% Rifas y Premios ", "1", priceUnit, utils.formatAmount(utils.roundOutDecimal(taxRifas, 2)), "0.00", utils.formatAmount(utils.roundOutDecimal(taxRifas, 2)), exonerado?"(Ex)":"(G)"));
			this.totalPrecioSinIva = this.totalPrecioSinIva + Double.valueOf(utils.formatAmount(utils.roundOutDecimal(taxRifas, 2)));
		}
        for (Description cellDescription : description) {
        	String cant = cellDescription.getQuantityData();
        	if(cant.contains(".")) {
        		cant = cellDescription.getQuantityData();
        	}else {
        		cant = cellDescription.getQuantityData() + ".00";
        	}
        	
        	structureText.textoFinal(normalizedSpace(cellDescription.getDescriptionData()), font, colorTigo, fontSize, 40f, y, "LEFT", 300f);      	
    		structureText.splitTextRight(cant.trim(), font, fontSize, colorTigo, 35f, 235f, y);
    		
    		structureText.textoFinal("$" + utils.space(normalizedSpace(cellDescription.getPriceData()), 25 - cellDescription.getPriceData().length() - (cellDescription.getPriceData().split("\\.")[0].length() - 1))
    						, font, colorTigo, fontSize, 283f, y, "LEFT", 100f);
    		
    		structureText.textoFinal("$" + utils.space(normalizedSpace(cellDescription.getSubTotalData()), 18 - cellDescription.getSubTotalData().length() - (cellDescription.getSubTotalData().split("\\.")[0].length() - 1))
    					, font, colorTigo, fontSize, 347f, y, "LEFT", 50f);
    		
    		structureText.textoFinal("$" + utils.space(normalizedSpace(cellDescription.getDiscountData()), 35 - cellDescription.getDiscountData().length() - (cellDescription.getDiscountData().split("\\.")[0].length() - 1)), 
    					font, colorTigo, fontSize, 405f, y, "LEFT", 50f);
    		
    		structureText.textoFinal("$" + utils.space(normalizedSpace(cellDescription.getTotal()), 12 - cellDescription.getTotal().length() - (cellDescription.getTotal().split("\\.")[0].length() - 1)),
    				font, colorTigo, fontSize, 492f, y, "LEFT", 50f);
    		
    		structureText.textoFinal(normalizedSpace(cellDescription.getType()), font2, Color.black, fontSize, 530f, y, "LEFT", 50f);
    		y  = y- 12;
    		
        }

    }

    public void planTotalDescription(PDDocument document, PDPageContentStream contentStream, PDPage page, final BILLINFO objBill, final InvoiceUtils utils, final PlanTableDetail detail) throws IOException {
        Double iva = 0.0;
        Double taxRifas = 0.0;
        Double taxRifasTotal = 0.0;
        boolean exonerado = false;
        
        if("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
        	exonerado = true;
        }
        
        for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {
            if (taxObj.getCHARGECODE().contains("C_TAX_IVA")) {
                iva = utils.roundOutDecimal(iva + Double.valueOf(taxObj.getCHGFEEWOTAX()), 2);
            }
            if (taxObj.getCHARGECODE().contains("C_TAX_RAFFLE")) {
                taxRifas = utils.roundOutDecimal(taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX()), 2);
                taxRifasTotal = taxRifas;
            }
        }
        Double tasaCambio = Double.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE().isEmpty()?"0":objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE());
        taxRifasTotal = taxRifasTotal * tasaCambio;
        String valorNumeros = utils.formatAmount(utils.roundOutDecimal((((totalPrecioSinIva - descuento) + iva) * tasaCambio), 2));
        String separador = Pattern.quote(".");
        String[] numeroDecimal = valorNumeros.split(separador);
        valorNumeros = utils.cantidadConLetra(numeroDecimal[0]);
        
        PDType1Font font = PDType1Font.TIMES_ROMAN;
        PDType1Font font2 = PDType1Font.TIMES_BOLD;

        float separacion = 10f;
        float fontSize = 7f;
        float y = 265f;
        
        StructureText structureText = new StructureText(contentStream, page);
		structureText.textoFinal("Subtotal", font2, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(String.valueOf(utils.formatAmount(totalPrecioSinIva)), font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("(-) Descuentos y Rebajas Otorgados", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(utils.formatAmount(utils.roundOutDecimal(descuento,2)), font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Valores Exentos", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(utils.formatAmount(utils.roundOutDecimal(detail.exento,2)), font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Valores Exonerados", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(exonerado?String.valueOf(utils.formatAmount(totalPrecioSinIva-utils.roundOutDecimal(detail.exento,2))):"0.00", font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Valores Alicuota Tasa Cero", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight("0.00", font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Valores Gravables 15% ISV", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(exonerado?"0.00":String.valueOf(utils.formatAmount(utils.roundOutDecimal(totalPrecioSinIva - detail.exento - descuento,2))), font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Impuesto Sobre Venta 15% sobre Valores Gravables", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(utils.formatAmount(utils.roundOutDecimal(iva,2)), font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Impuesto Sobre Venta Sobre Valores Alicuota Tasa Cero", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight("0.00", font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Total Facturado del mes", font2, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(utils.formatAmount(utils.roundOutDecimal((totalPrecioSinIva - descuento) + iva,2)), font, fontSize, colorTigo, 50f, 250f, y);
		structureText.textoFinal("   Tasa de Cambio " + "L " + String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE()), font, colorTigo, fontSize, 300f, y, "LEFT", 200f);
		y = y - separacion;
        
		structureText.textoFinal("Total Facturado del mes en Lempiras", font2, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("L", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		
		String totalLpsMes = String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((((totalPrecioSinIva - descuento) + iva) * tasaCambio), 2)));
		if(totalLpsMes.split("\\.").length>1) {
		if(totalLpsMes.split("\\.")[1].length() == 1){
			totalLpsMes = totalLpsMes + "0";
			}
		}else {
			totalLpsMes = totalLpsMes + ".00";
		}
		
		structureText.splitTextRight(totalLpsMes, font, fontSize, colorTigo, 50f, 250f, y);
		structureText.textoFinal("   " + valorNumeros + " Lempiras con " + numeroDecimal[1] + "/100", font, colorTigo, fontSize, 300f, y, "LEFT", 200f);
		y = y - separacion;
		
        if(cuotaEquipo && cuotaEquipoFinanciamiento) {
        	if(countCuotaEquipo>1) {
        		structureText.textoFinal("Cuota Equipo", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
        		y = y - separacion;
        	}else {
        		structureText.textoFinal(code, font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
        		y = y - separacion;
        	}
        	//structureText.splitTextRight("L", font, fontSize, colorTigo, 50f, 250f, y);
        	structureText.textoFinal("L", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
        	structureText.splitTextRight(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((cuota * tasaCambio), 2))), font, fontSize, colorTigo, 60f, 250f, y);
        	/////
        	structureText.textoFinal(codeFinanciamiento, font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
        	structureText.splitTextRight("L", font, fontSize, colorTigo, 50f, 250f, y);
        	structureText.splitTextRight(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((Double.valueOf(cuotaFinanciamiento) * tasaCambio), 2))), font, fontSize, colorTigo, 60f, 250f, y);
        	/////
        	y = y - separacion;

    	}else if(cuotaEquipo) {
    		if(countCuotaEquipo>1) {
        		structureText.textoFinal("Cuota Equipo", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
        	}else {
        		structureText.textoFinal(code, font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
        	}
    		structureText.textoFinal("L", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
        	structureText.splitTextRight(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((cuota * tasaCambio), 2))), font, fontSize, colorTigo, 50f, 250f, y);
        	// este deberia estar ok structureText.splitTextRight("-", font, fontSize, colorTigo, 60f, 250f, y);
        	y = y - separacion;
        	
        } else if(cuotaEquipoFinanciamiento) {
        	structureText.textoFinal(codeFinanciamiento, font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
			structureText.textoFinal("L", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
			structureText.splitTextRight(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((Double.valueOf(cuotaFinanciamiento) * tasaCambio), 2))), font, fontSize, colorTigo, 50f, 250f, y);
			y = y - separacion;
	        //tablePlanDescription.addCell(cell.cellGeneralSevenLeft("-").setFontColor(Color.WHITE));
	        
        } else {
	        structureText.textoFinal(codeFinanciamiento, font, Color.WHITE, fontSize, 36f, y, "LEFT", 200f);
	        y = y - separacion;
        }
//        y = y - separacion;
        Double montoARCredit = 0.0;
        structureText.textoFinal("(-) Abonos del Periodo", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("L", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);

        Double abono = 0.0;
        if (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT()) < 0 && Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getBALANCEFWD()) < 0) {
	        if(Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getBALANCEFWD()) + (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE())) < 0) {
	        	abono = utils.roundOutDecimal(Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()) * tasaCambio, 2);
	            Double tt= totalPrecioSinIva - descuento;
	            tt = tt + iva;
	            tt = tt + cuota;
	            tt = tt + Double.valueOf(cuotaFinanciamiento);
	            tt = tt * tasaCambio;
	            if(abono >= tt) {
	            	abono = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(tt,2)));
	            }
	            String abonoStr = String.valueOf(utils.decimalformatAmount(abono));
	            if(abonoStr.split("\\.").length>1) {
	    			if(abonoStr.split("\\.")[1].length() == 1){
	    				abonoStr = abonoStr + "0";
	                }
	    		}else {
	    			abonoStr = abonoStr + ".00";
	    		}
	            structureText.splitTextRight(abonoStr, font, fontSize, colorTigo, 50f, 250f, y);
	            y = y - separacion;
	            montoARCredit= (Double.valueOf(String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())) * Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
				montoARCredit = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoARCredit,2)));
        	}else {
        		abono = 0.00;
        		structureText.splitTextRight("0.00", font, fontSize, colorTigo, 50f, 250f, y);
        		y = y - separacion;
        	}
        } else {
            abono = 0.00;
            structureText.splitTextRight("0.00", font, fontSize, colorTigo, 50f, 250f, y);
    		y = y - separacion;
        }
        
        Double monto= (Double.valueOf(String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE().isEmpty()?"0":objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())) 
        		* Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE().isEmpty()?"0":objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
        monto = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(monto,2)));
        
		this.totalAPagar = utils.decimalformatAmount(utils.roundOutDecimal(monto-montoARCredit, 2));
        if(this.totalAPagar.split("\\.").length>1) {
			if(this.totalAPagar.split("\\.")[1].length() == 1){
                this.totalAPagar = this.totalAPagar + "0";
            }
		}else {
			this.totalAPagar = this.totalAPagar + ".00";
		}
        if((monto-montoARCredit) < 0.0) {
        	this.totalAPagar =  "0.00";
        }
        
        structureText.textoFinal("Total a pagar del mes", font2, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("L", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(totalAPagar, font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
        int marginY = 0;
        if(cuotaEquipo && cuotaEquipoFinanciamiento) {
        	marginY = 130;
    	}else if(cuotaEquipo) {
    		marginY = 130;
        }else if(cuotaEquipoFinanciamiento) {
        	marginY = 130;
        }else {
        	marginY = 130;
        }

    }
    
    public void planTotalDescriptionUnified(PDDocument document, PDPageContentStream contentStream, PDPage page,
    		final BILLINFO objBill, final InvoiceUtils utils, final PlanTableDetail detail) throws IOException {
    	
        Double iva = 0.0;
        Double taxRifas = 0.0;
        Double taxRifasTotal = 0.0;
        
        StructureText structureText = new StructureText(contentStream, page);
        boolean exonerado = false;
        
        if("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
        	exonerado = true;
        }
        for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {
            if (taxObj.getCHARGECODE().contains("C_TAX_IVA")) {
                iva = utils.roundOutDecimal(iva + Double.valueOf(taxObj.getCHGFEEWOTAX()), 2);
            }
            if (taxObj.getCHARGECODE().contains("C_TAX_RAFFLE")) {
                taxRifas = utils.roundOutDecimal(taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX()), 2);
                taxRifasTotal = taxRifas;
            }
        }
        
        Double tasaCambio = Double.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE());
        taxRifasTotal = taxRifasTotal * tasaCambio;
        String valorNumeros = utils.formatAmount(utils.roundOutDecimal((((totalPrecioSinIva - descuento) + iva) * tasaCambio), 2));
        String separador = Pattern.quote(".");
        String[] numeroDecimal = valorNumeros.split(separador);
        valorNumeros = utils.cantidadConLetra(numeroDecimal[0]);
        
        PDType1Font font = PDType1Font.TIMES_ROMAN;
        PDType1Font font2 = PDType1Font.TIMES_BOLD;

        float separacion = 10f;
        float fontSize = 7f;
        float y = 251f;
        
		structureText.textoFinal("Subtotal", font2, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(String.valueOf(utils.formatAmount(totalPrecioSinIva)), font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("(-) Descuentos y Rebajas Otorgados", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(utils.formatAmount(utils.roundOutDecimal(descuento,2)), font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Valores Exentos", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(utils.formatAmount(utils.roundOutDecimal(detail.exento,2)), font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Valores Exonerados", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(exonerado?String.valueOf(utils.formatAmount(totalPrecioSinIva-utils.roundOutDecimal(detail.exento,2))):"0.00", font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Valores Alicuota Tasa Cero", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight("0.00", font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Valores Gravables 15% ISV", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(exonerado?"0.00":String.valueOf(utils.formatAmount(utils.roundOutDecimal(totalPrecioSinIva - detail.exento - descuento,2))), font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Impuesto Sobre Venta 15% sobre Valores Gravables", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(utils.formatAmount(utils.roundOutDecimal(iva,2)), font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Impuesto Sobre Venta Sobre Valores Alicuota Tasa Cero", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight("0.00", font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
		
		structureText.textoFinal("Total Facturado del mes", font2, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("$", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(utils.formatAmount(utils.roundOutDecimal((totalPrecioSinIva - descuento) + iva,2)), font, fontSize, colorTigo, 50f, 250f, y);
		structureText.textoFinal("   Tasa de Cambio " + "L " + String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE()), font, colorTigo, fontSize, 300f, y, "LEFT", 200f);
		y = y - separacion;
		
		structureText.textoFinal("Total Facturado del mes en Lempiras", font2, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("L", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		
		String totalLpsMes = String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((((totalPrecioSinIva - descuento) + iva) * tasaCambio), 2)));
		if(totalLpsMes.split("\\.").length>1) {
		if(totalLpsMes.split("\\.")[1].length() == 1){
			totalLpsMes = totalLpsMes + "0";
			}
		}else {
			totalLpsMes = totalLpsMes + ".00";
		}
		structureText.splitTextRight(totalLpsMes, font, fontSize, colorTigo, 50f, 250f, y);
		structureText.textoFinal("   " + valorNumeros + " Lempiras con " + numeroDecimal[1] + "/100", font, colorTigo, fontSize, 300f, y, "LEFT", 200f);
		y = y - separacion;
		
		if(cuotaEquipo) {
			structureText.textoFinal("Cuota Equipo (Cant "+countCuotaEquipo+")", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
			structureText.textoFinal("L", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
			structureText.splitTextRight(String.valueOf(utils.decimalformatAmount(utils.roundOutDecimal((cuota * tasaCambio), 2))), font, fontSize, colorTigo, 50f, 250f, y);
//			structureText.textoFinal("-", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
			y = y - separacion;
			
		} else {
			structureText.textoFinal("", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
			y = y - separacion;
		}
	//	y = y - separacion;
        Double montoARCredit = 0.0;
        structureText.textoFinal("(-) Abonos del Periodo", font, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("L", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		Double abono = 0.0;
        
		if (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getARCREDIT()) < 0 && Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getBALANCEFWD()) < 0) {
	        if(Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getPREVBILL().getBALANCEFWD()) + (Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE())) < 0) {
	        	abono = utils.roundOutDecimal(Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()) * tasaCambio, 2);
	            Double tt= totalPrecioSinIva - descuento;
	            tt = tt + iva;
	            tt = tt + cuota;
	            tt = tt * tasaCambio;
	            if(abono >= tt) {
	            	abono = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(tt,2)));
	            }
	            String abonoStr = String.valueOf(utils.decimalformatAmount(abono));
	            if(abonoStr.split("\\.").length>1) {
	    			if(abonoStr.split("\\.")[1].length() == 1){
	    				abonoStr = abonoStr + "0";
	                }
	    		} else {
	    			abonoStr = abonoStr + ".00";
	    		}
	            structureText.splitTextRight(abonoStr, font, fontSize, colorTigo, 50f, 250f, y);
	            y = y - separacion;
	            montoARCredit= (Double.valueOf(String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())) * Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
				montoARCredit = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(montoARCredit,2)));
        	} else {
        		abono = 0.00;
        		structureText.splitTextRight("0.00", font, fontSize, colorTigo, 50f, 250f, y);
        		y = y - separacion;
 
        	}
        } else {
            abono = 0.00;
            structureText.splitTextRight("0.00", font, fontSize, colorTigo, 50f, 250f, y);
    		y = y - separacion;

        }
	//	y = y - separacion;
		
        Double monto= (Double.valueOf(String.valueOf(objBill.getBILLRUN().get(0).getBILLPROP().getEXCHANGERATE())) * Double.valueOf(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCURBILL().getNEWCHARGE()));
        monto = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(monto,2)));
        
		this.totalAPagar = utils.decimalformatAmount(utils.roundOutDecimal(monto-montoARCredit, 2));
        if(this.totalAPagar.split("\\.").length>1) {
			if(this.totalAPagar.split("\\.")[1].length() == 1){
                this.totalAPagar = this.totalAPagar + "0";
            }
		}else {
			this.totalAPagar = this.totalAPagar + ".00";
		}
        if((monto-montoARCredit) < 0.0) {
        	this.totalAPagar =  "0.00";
        }

        structureText.textoFinal("Total a pagar del mes", font2, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal("L", font, colorTigo, fontSize, 230f, y, "LEFT", 200f);
		structureText.splitTextRight(totalAPagar, font, fontSize, colorTigo, 50f, 250f, y);
		y = y - separacion;
        
        int marginY = 0;
        if(cuotaEquipo && cuotaEquipoFinanciamiento) {
        	marginY = 130;
    	}else if(cuotaEquipo) {
    		marginY = 130;
        }else if(cuotaEquipoFinanciamiento) {
        	marginY = 130;
        }else {
        	marginY = 130;
        }
       
    }

    public void planTotalSubDescription(PDDocument document, PDPageContentStream contentStream, PDPage page, 
    		String subTotalSum, String discountSum, String totalSum, final InvoiceUtils utils) {

    	PDType1Font font2 = PDType1Font.TIMES_BOLD;

    	float fontSize = 8f;
    	float y = 274f;
        StructureText structureText = new StructureText(contentStream, page);
		
		structureText.textoFinal("Total", font2, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal(utils.space(subTotalSum, 18 - subTotalSum.length()), font2, colorTigo, fontSize, 320f, y, "LEFT", 200f);
		structureText.textoFinal(utils.space("$                                " + utils.formatAmount(descuento), 32 - ("$                                " + utils.formatAmount(descuento)).length()), 
				font2, colorTigo, fontSize, 380f, y, "LEFT", 200f);
		structureText.textoFinal(utils.space(totalSum, 8 - totalSum.length()), font2, colorTigo, fontSize, 500f, y, "LEFT", 200f);
		structureText.textoFinal("(T)", font2, Color.white, fontSize, 550f, y, "LEFT", 200f);
		y = y - 12;
		
		int marginY = 0;
        if(cuotaEquipo && cuotaEquipoFinanciamiento) {
        	marginY = 280;
    	}else if(cuotaEquipo) {
    		marginY = 270;
        }else if(cuotaEquipoFinanciamiento) {
        	marginY = 270;
        }else {
        	marginY = 260;
        }
    }
    
    public void planTotalSubDescriptionUni(PDDocument document, PDPageContentStream contentStream, PDPage page, 
    		String subTotalSum, String discountSum, String totalSum, final InvoiceUtils utils) {

    	PDType1Font font2 = PDType1Font.TIMES_BOLD;
    	float fontSize = 8f;
    	float y = 260f;
        StructureText structureText = new StructureText(contentStream, page);
		
		structureText.textoFinal("Total", font2, colorTigo, fontSize, 36f, y, "LEFT", 200f);
		structureText.textoFinal(utils.space(subTotalSum, 18 - subTotalSum.length()), font2, colorTigo, fontSize, 320f, y, "LEFT", 200f);
		structureText.textoFinal(utils.space("$                                " + utils.formatAmount(descuento), 32 - ("$                                " + utils.formatAmount(descuento)).length()), 
				font2, colorTigo, fontSize, 380f, y, "LEFT", 200f);
		structureText.textoFinal(utils.space(totalSum, 8 - totalSum.length()), font2, colorTigo, fontSize, 500f, y, "LEFT", 200f);
		structureText.textoFinal("(T)", font2, Color.white, fontSize, 550f, y, "LEFT", 200f);
		y = y - 12;
		
		int marginY = 0;
        if(cuotaEquipo && cuotaEquipoFinanciamiento) {
        	marginY = 280;
    	}else if(cuotaEquipo) {
    		marginY = 270;
        }else if(cuotaEquipoFinanciamiento) {
        	marginY = 270;
        }else {
        	marginY = 260;
        }
    }
    
    public void planSubTotalDescripUnified(PDDocument document, PDPageContentStream contentStream, PDPage page, final BILLINFO objBill, final InvoiceUtils utils) throws IOException {
        List<Description> description = new ArrayList<Description>();
        PDType1Font font = PDType1Font.TIMES_ROMAN;
		PDType1Font font2 = PDType1Font.TIMES_BOLD;
		float titleSize = 14f;
		float title2Size = 9f;
		float fontSize = 7f;
		float separacion = 12f;
        StructureText structureText = new StructureText(contentStream, page);
        
        ///////////////////////////////////////////////////////////////// col10
        float y = 568f;
		
		structureText.textoFinal("Descripción".trim(), font2, colorTigo, titleSize, 40f, y, "LEFT", 200f);
		y = y + 5f ;
		structureText.textoFinal("Cantidad".trim(), font2, colorTigo, title2Size, 230f, y, "LEFT", 50f);
		structureText.textoFinal("Precio(Unitario)".trim(), font2, colorTigo, title2Size, 273f, y, "LEFT", 100f);
		structureText.textoFinal("Sub-Total".trim(), font2, colorTigo, title2Size, 346f, y, "LEFT", 50f);
		structureText.textoFinal("Descuento y Rebajas".trim(), font2, colorTigo, title2Size, 402f, y, "LEFT", 50f);
		structureText.textoFinal("Otorgados".trim(), font2, colorTigo, title2Size, 423f, y-14, "LEFT", 50f);
		structureText.textoFinal("Total".trim(), font2, colorTigo, title2Size, 496f, y, "LEFT", 50f);
		y = y - 25;
		
        boolean exonerado = false;
        if("E".equalsIgnoreCase(objBill.getBILLRUN().get(0).getACCTINFO().get(0).getACCTPROP().getTAXPOLICYTYPE())) {
        	exonerado = true;
        }
        
        int cantDescuento = 0;  
        Double tax = 0.0;
        Double taxRifas = 0.0;
        
        for (DISPFEECATEGORY objDif : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
        	String cantidad= "0";
        	Double total = 0.00;
            for (CATEGORYCHARGESUMM obj : objDif.getCATEGORYCHARGESUMM()) {
            	if(obj.getDISPFEEITEMGROUP().contains("C_GPRS_FREE")){
            		continue;
        		}else {
        			if("0".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
                		obj.setCHGFEEWOTAX("0.00");
                	}
                	
                	if ("C_VOICE_FREE".equalsIgnoreCase(obj.getDISPFEEITEMGROUP())) {
                        if ("0.00".equalsIgnoreCase(obj.getCHGFEEWOTAX())) {
                        	String duraVolume = obj.getDURATIONVOLUME();
                        	if(duraVolume.contains("Seconds")) {
                        		duraVolume = duraVolume.replace("Seconds", "");
                        		duraVolume = utils.formatAmount(utils.roundOutDecimal(Double.valueOf(duraVolume)/60, 2));
                        		
                        		String tiempoBase = String.valueOf(duraVolume);
                                String [] tiempoSeparado = tiempoBase.split("\\.");
                                long tiempoMinutos = 60 * Long.valueOf(tiempoSeparado[0]);
                                tiempoMinutos = Long.valueOf(obj.getDURATIONVOLUME().replace("Seconds", "")) - tiempoMinutos;
                                if (tiempoMinutos < 10) {
                                	duraVolume = tiempoSeparado[0] + ".0" + tiempoMinutos;
                                } else {
                                	duraVolume = tiempoSeparado[0] + "." + utils.spaceCero(String.valueOf(tiempoMinutos), 2 - Integer.valueOf(String.valueOf(tiempoMinutos).length()));
                                }
                        	}else if (duraVolume.contains("Items")) {
                        		duraVolume = duraVolume.replace("Items", "");
                        	}else {
                        		duraVolume = obj.getQUANTITY();
                        	}           
                        	cantidad = duraVolume;
                        }
                    }
                	if(Double.valueOf(obj.getCHGFEEWOTAX()) > 0) {
                		total = total + Double.parseDouble(obj.getCHGFEEWOTAX());
                		cantidad = String.valueOf(Double.valueOf(cantidad) + Integer.parseInt(obj.getQUANTITY()));
                	}
                	
                	if(Double.valueOf(obj.getCHGFEEWOTAX()) < 0) {
                	  descuento = descuento + Double.valueOf(obj.getCHGFEEWOTAX().replace("-", ""));
                	  cantDescuento = cantDescuento + Integer.parseInt(obj.getQUANTITY());
                  	}
        		}	
            }

        	if(objDif.getDISPFEECATEGORY().contains("C_VOICE_PLAN_SERVICE")) {
        		if(total > 0.00) {
	        		//Double total = Double.parseDouble(objDif.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
	        		Double totalUnit = total/Double.valueOf(cantidad);
	        		String[] completeDecimal = String.valueOf(totalUnit).split("\\.");
	                String  priceUnit = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
	                priceUnit = utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4));
	                
	                this.totalPrecioSinIva = this.totalPrecioSinIva + total;
	        		description.add(new Description("Paquete y Plan de Servicio de Voz", String.valueOf("1.0"), utils.formatAmountFour(utils.roundOutDecimal(total,2)), utils.formatAmount(utils.roundOutDecimal(total,2)), "0.00", utils.formatAmount(utils.roundOutDecimal(total,2)), exonerado?"(Ex)":"(G)"));
        		
        		} else {
        			structureText.textoFinal("Paquete y Plan de Servicio de Voz".trim(), font, colorTigo, fontSize, 40f, y, "LEFT", 200f);
        			
        		}
        		y = y - separacion;
        	}
        	
        	if(objDif.getDISPFEECATEGORY().contains("C_SMS_SERVICES")) {
        		if(total > 0.00) {
	        		//Double total = Double.parseDouble(objDif.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
	        		Double totalUnit = total/Double.valueOf(cantidad);
	        		String[] completeDecimal = String.valueOf(totalUnit).split("\\.");
	                String  priceUnit = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
	                priceUnit = utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4));
	                
	                this.totalPrecioSinIva = this.totalPrecioSinIva + total;
	        		description.add(new Description("Paquete de mensajeria y servicio", String.valueOf("1.0"), utils.formatAmountFour(utils.roundOutDecimal(total,2)), utils.formatAmount(utils.roundOutDecimal(total,2)), "0.00", utils.formatAmount(utils.roundOutDecimal(total,2)), exonerado?"(Ex)":"(G)"));
        		}
        	}
        	
        	if(objDif.getDISPFEECATEGORY().contains("C_RAFFLES")) {
        		       		
          		for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {
          			if(taxObj.getCHARGECODE().contains("C_TAX_IVA")) {
          				tax = tax + Double.valueOf(taxObj.getCHGFEEWOTAX());
          			}
          			if(taxObj.getCHARGECODE().contains("C_TAX_RAFFLE")) {
          				taxRifas = taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX());
          			}
          		}
          		
          		Double totalRifas = Double.valueOf(utils.formatAmount(utils.roundOutDecimal(taxRifas, 2)));
          		//Double total = Double.parseDouble(objDif.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());		
         		if(taxRifas  > 0.0) {
         			total = total + totalRifas;
         			cantidad = cantidad +1;
         		}			
            		Double totalUnit = total/Double.valueOf(cantidad);
            		String[] completeDecimal = String.valueOf(totalUnit).split("\\.");
                    String  priceUnit = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
                    priceUnit = utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4));
         			
         			description.add(new Description("Mensajitos Recibidos Rifas y Encuestas", String.valueOf(cantidad), priceUnit, utils.formatAmount(utils.roundOutDecimal(total,2)), "0.00", utils.formatAmount(utils.roundOutDecimal(total,2)), exonerado?"(Ex)":"(G)"));
         			this.totalPrecioSinIva = this.totalPrecioSinIva + total;

        	}
        	
        	if(objDif.getDISPFEECATEGORY().contains("C_OTHER_SERVICES")) {
        		if(total > 0.00) {
	        		//total = Double.parseDouble(objDif.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
	        		Double totalUnit = total/Double.valueOf(cantidad);
	        		String[] completeDecimal = String.valueOf(totalUnit).split("\\.");
	                String  priceUnit = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
	                priceUnit = utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4));
	                
	                this.totalPrecioSinIva = this.totalPrecioSinIva + total;
	        		description.add(new Description("Otros cargos y servicios Utilizados", String.valueOf(cantidad), priceUnit, utils.formatAmount(utils.roundOutDecimal(total,2)), "0.00", utils.formatAmount(utils.roundOutDecimal(total,2)), exonerado?"(Ex)":"(G)"));
        		}
        	}
        	
        	if(objDif.getDISPFEECATEGORY().contains("C_OTHER_CHARGES")) {
        		if(total > 0.00) {
	        		//Double total = Double.parseDouble(objDif.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
	        		Double totalUnit = total/Double.valueOf(cantidad);
	        		String[] completeDecimal = String.valueOf(totalUnit).split("\\.");
	                String  priceUnit = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
	                priceUnit = utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4));
	                
	                this.totalPrecioSinIva = this.totalPrecioSinIva + total;
	                exento = exento + total;
	        		description.add(new Description("Consumo Otros Cargos y Servicios Sin Impuesto", String.valueOf(cantidad), priceUnit, utils.formatAmount(utils.roundOutDecimal(total,2)), "0.00", utils.formatAmount(utils.roundOutDecimal(total,2)), "(E)"));
        		}
        	}
        	
        	if(objDif.getDISPFEECATEGORY().contains("C_INT_PLANS_SERVICES")) {
        		if(total > 0.00) {
	        		//Double total = Double.parseDouble(objDif.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
	        		Double totalUnit = total/Double.valueOf(cantidad);
	        		String[] completeDecimal = String.valueOf(totalUnit).split("\\.");
	                String  priceUnit = completeDecimal[0] + "." + utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
	                priceUnit = utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4));
	                
	                this.totalPrecioSinIva = this.totalPrecioSinIva + total;
	        		description.add(new Description("Paquete y Plan de Internet", String.valueOf("1.0"), utils.formatAmountFour(utils.roundOutDecimal(total,2)), utils.formatAmount(utils.roundOutDecimal(total,2)), "0.00", utils.formatAmount(utils.roundOutDecimal(total,2)), exonerado?"(Ex)":"(G)"));
        		}
        	}
        	
        	if(objDif.getDISPFEECATEGORY().contains("C_SPEC_RENTAL")) {
        		cuota = Double.valueOf(objDif.getCATEGORYCHARGESUMMSUBTOTAL().getCHGFEESUBTOTAL());
        		cuotaEquipo =  true;
        		countCuotaEquipo = Double.valueOf(cantidad).intValue();
            }
        }
        String priceUnit = "0.0000";
		if (cantDescuento > 0) {
			Double totalUnit = descuento / cantDescuento;
			String[] completeDecimal = String.valueOf(totalUnit).split("\\.");
			priceUnit = completeDecimal[0] + "."
					+ utils.spaceCero(completeDecimal[1], 4 - completeDecimal[1].length());
			priceUnit = utils.formatAmountFour(utils.roundOutDecimal(Double.valueOf(priceUnit), 4));
		}
		if(descuento > 0) {
          description.add(new Description("Rebajas y Descuentos otorgados", String.valueOf(cantDescuento), priceUnit,  "0.00", utils.formatAmount(utils.roundOutDecimal(descuento,2)), utils.formatAmount(utils.roundOutDecimal(descuento,2)), exonerado?"(Ex)":"(E)"));
		}
        for (Description cellDescription : description) {
        	String cant = cellDescription.getQuantityData();
        	if(cant.contains(".")) {
        		cant = cellDescription.getQuantityData();
        	}else {
        		cant = cellDescription.getQuantityData() + ".00";
        	}
        	structureText.textoFinal(normalizedSpace(cellDescription.getDescriptionData()), font, colorTigo, fontSize, 40f, y, "LEFT", 200f);      	
    		structureText.splitTextRight(cant.trim(), font, fontSize, colorTigo, 35f, 235f, y);
    		
    		structureText.textoFinal("$" + utils.space(normalizedSpace(cellDescription.getPriceData()), 25 - cellDescription.getPriceData().length() - (cellDescription.getPriceData().split("\\.")[0].length() - 1))
    						, font, colorTigo, fontSize, 283f, y, "LEFT", 100f);
    		structureText.textoFinal("$" + utils.space(normalizedSpace(cellDescription.getSubTotalData()), 18 - cellDescription.getSubTotalData().length() - (cellDescription.getSubTotalData().split("\\.")[0].length() - 1))
    					, font, colorTigo, fontSize, 347f, y, "LEFT", 50f);
    		structureText.textoFinal("$" + utils.space(normalizedSpace(cellDescription.getDiscountData()), 35 - cellDescription.getDiscountData().length() - (cellDescription.getDiscountData().split("\\.")[0].length() - 1)), 
    					font, colorTigo, fontSize, 405f, y, "LEFT", 50f);
    		structureText.textoFinal("$" + utils.space(normalizedSpace(cellDescription.getTotal()), 12 - cellDescription.getTotal().length() - (cellDescription.getTotal().split("\\.")[0].length() - 1)),
    				font, colorTigo, fontSize, 492f, y, "LEFT", 50f);
    		structureText.textoFinal(normalizedSpace(cellDescription.getType()), font2, Color.black, fontSize, 530f, y, "LEFT", 50f);
    		y = y - separacion;

        }
    }

    /**
     * @return the totalPrecioSinIva
     */
    public final Double getTotalPrecioSinIva() {
        return totalPrecioSinIva;
    }

    /**
     * @param totalPrecioSinIva the totalPrecioSinIva to set
     */
    public final void setTotalPrecioSinIva(Double totalPrecioSinIva) {
        this.totalPrecioSinIva = totalPrecioSinIva;
    }

    public Double getDescuento() {
        return descuento;
    }

	/**
	 * @return the cuota
	 */
	public final Double getCuota() {
		return cuota;
	}

	/**
	 * @param cuota the cuota to set
	 */
	public final void setCuota(Double cuota) {
		this.cuota = cuota;
	}
	
	/**
	 * @return the volumeInit
	 */
	public final String getVolumeInit() {
		return volumeInit;
	}

	/**
	 * @param volumeInit the volumeInit to set
	 */
	public final void setVolumeInit(String volumeInit) {
		this.volumeInit = volumeInit;
	}

	/**
	 * @return the volumeEnd
	 */
	public final String getVolumeEnd() {
		return volumeEnd;
	}

	/**
	 * @param volumeEnd the volumeEnd to set
	 */
	public final void setVolumeEnd(String volumeEnd) {
		this.volumeEnd = volumeEnd;
	}

	/**
	 * @return the code
	 */
	public final String getCode() {
		return code;
	}

	/**
	 * @param code the code to set
	 */
	public final void setCode(String code) {
		this.code = code;
	}

	/**
	 * @return the totalAPagar
	 */
	public final String getTotalAPagar() {
		return totalAPagar;
	}

	/**
	 * @param totalAPagar the totalAPagar to set
	 */
	public final void setTotalAPagar(String totalAPagar) {
		this.totalAPagar = totalAPagar;
	}
	
	public String normalizedSpace(String cadena) {
		//EL ESPACIO VACIO NO ES UN ESPACIO VACIO RESPETAR EL REEMPLAZO
		return cadena.trim().replace("\n", "").replace("·", "-").replace(" ", " ").replace("�", " ").replace("​", "").replaceAll("[\\p{Cntrl}]", "");
	}
    
}
