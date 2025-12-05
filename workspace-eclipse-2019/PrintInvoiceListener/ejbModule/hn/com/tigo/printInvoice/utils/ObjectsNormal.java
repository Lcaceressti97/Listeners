package hn.com.tigo.printInvoice.utils;

import java.util.List;

import hn.com.tigo.printInvoice.create.SumConsumeDetail;
import hn.com.tigo.printInvoice.create.SumConsumeSpecific;

public class ObjectsNormal {

    public static String spaceLlamadas(String st1, String st2, String st3, String st4, String st5, String st6,
            String st7) {
        String nLine = "";
        st5 = String.format("%1$7s", st5);
        st3 = String.format("%1$-16s", st3);
        st7 = String.format("%1$5s", st7).replace(" ", "0");
        // 14 Jan CBSC 50495742672 09:35:25 00001:04 N 0.000
        nLine += " " + st1 + " " + st2 + " " + st3 + " " + st4 + " " + st5 + " " + st6 + "   " + st7 + "0";
        return nLine;
    }

    public String[] getPagesCalls(List<String> allMinutos, final String subs, final String invoiceNo) {
        String[] arrayReturn = new String[2];
        String pub = "1\r\n";
        pub += "          F1F\r\n";
        String llamadasGlobal = "";
        int pag_num = 0;
        if (allMinutos.size() > 0) {
            int paginasCompletas = (int) allMinutos.size() / 135;
            if (paginasCompletas < 1) {
                pag_num++;
                String subsInvoiceNo = "1  &F\r\n";
                subsInvoiceNo += "   (504)" + subs + "\r\n";
                subsInvoiceNo += "   " + invoiceNo + "\r\n";

                int lineas = (allMinutos.size() >= 45) ? 45 : allMinutos.size();
                String[] llamadasColumnas1 = new String[lineas];
                int cont = 0;
                int limitFIn = allMinutos.size();
                int init = 0;
                for (int ii = init; ii < limitFIn; ii++) {
                    String row = llamadasColumnas1[cont];
                    if (row != null) {
                        llamadasColumnas1[cont] = row + " " + allMinutos.get(ii);
                    } else {
                        llamadasColumnas1[cont] = " " + allMinutos.get(ii);
                    }
                    cont++;
                    if (cont == 45) {
                        cont = 0;
                    }
                }
                llamadasGlobal += subsInvoiceNo;
                for (int i = 0; i < llamadasColumnas1.length; i++) {
                    llamadasGlobal += llamadasColumnas1[i] + "\r\n";
                }
            } else {

                String subsMultipes = "1  &F\r\n";
                subsMultipes += "   (504)" + subs + "\r\n";
                subsMultipes += "   " + invoiceNo + "\r\n";

                int init = 0;
                int limitFIn = 0;
                int cont = 0;
                for (int i = 0; i < paginasCompletas; i++) {
                    pag_num++;
                    String[] llamadasColumnas2 = new String[45];
                    init = i * 135;
                    limitFIn = init + 135;
                    for (int k = init; k < limitFIn; k++) {
                        String row = llamadasColumnas2[cont];
                        if (row != null) {
                            llamadasColumnas2[cont] = row + " " + allMinutos.get(k);
                        } else {
                            llamadasColumnas2[cont] = " " + allMinutos.get(k);
                        }
                        cont++;
                        if (cont == 45) {
                            cont = 0;
                        }
                    }
                    cont = 0;
                    llamadasGlobal += subsMultipes;
                    for (int kk = 0; kk < llamadasColumnas2.length; kk++) {
                        llamadasGlobal += llamadasColumnas2[kk] + "\r\n";
                    }
                }
                int restoRegistros = allMinutos.size() - (paginasCompletas * 135);
                int initReg = paginasCompletas * 135;
                int finRegistrosPagina = allMinutos.size();
                int cont2 = 0;
                if (restoRegistros > 0) {
                    pag_num++;
                    int lineas = (restoRegistros >= 45) ? 45 : restoRegistros;
                    String[] llamadasColumnas3 = new String[lineas];
                    for (int h = initReg; h < finRegistrosPagina; h++) {
                        String row = llamadasColumnas3[cont2];
                        if (row != null) {
                            llamadasColumnas3[cont2] = row + " " + allMinutos.get(h);
                        } else {
                            llamadasColumnas3[cont2] = " " + allMinutos.get(h);
                        }
                        cont2++;
                        if (cont2 == 45) {
                            cont2 = 0;
                        }
                    }
                    llamadasGlobal += subsMultipes;
                    for (int kk = 0; kk < llamadasColumnas3.length; kk++) {
                        llamadasGlobal += llamadasColumnas3[kk] + "\r\n";
                    }
                }
            }

        }
        arrayReturn[0] = pub + llamadasGlobal;
        arrayReturn[1] = String.valueOf(pag_num);
        return arrayReturn;
    }

    public String[] getPagesResumeUnified(final List<SumConsumeDetail> summary, final String subs,
            final String invoiceNo, final List<SumConsumeSpecific> primarOferList,
            final List<SumConsumeSpecific> serviVozferList, final List<SumConsumeSpecific> mensajServList,
            final List<SumConsumeSpecific> planInternetList, final List<SumConsumeSpecific> rifaEncuestaList,
            final List<SumConsumeSpecific> cargosServExentosList, final List<SumConsumeSpecific> otrosCargosServList,
            final List<SumConsumeSpecific> rebajasDescList, SumConsumeDetail summaryTotal) {

        String[] arrayReturn = new String[2];
        String pub = "1\r\n";
        pub += "          F1U\r\n";
        pub += "1  &U\r\n";
        pub += "   " + subs + "\r\n";
        pub += "   " + invoiceNo + "\r\n";

        int pag_num = 0;
        if (summary.size() > 0) {

            int registrationCounter = 0;
            for (SumConsumeDetail call : summary) {
                if (registrationCounter == 74) {

                    pag_num++;
                    pub += "1  &U\r\n";
                    pub += "   " + subs + "\r\n";
                    pub += "   " + invoiceNo + "\r\n";

                    registrationCounter = 0;
                }
                pub += spaceItemsUnified(String.valueOf(call.getNumero()), call.getTelefono(), call.getPlanOferPrimar(),
                        call.getPlanServiVoz(), call.getMensjServicios(), call.getRifasEncue(), call.getPlanServInter(),
                        call.getOtroCargosServ(), call.getOtroCargoServSinImp(), call.getRebajasDescuentos(), call.getImpuesto5(),
                        call.getImpuesto15(), call.getCuotaEquipo(), call.getTotalPagar());
                registrationCounter++;
            }
        }

        if (summaryTotal != null) {

            pub += spaceItemsUnified(" ", "TOTALES:", summaryTotal.getPlanOferPrimar(), summaryTotal.getPlanServiVoz(), summaryTotal.getMensjServicios(),
                    summaryTotal.getRifasEncue(), summaryTotal.getPlanServInter(), summaryTotal.getOtroCargosServ(), summaryTotal.getOtroCargoServSinImp(),
                    summaryTotal.getRebajasDescuentos(), summaryTotal.getImpuesto5(), summaryTotal.getImpuesto15(), summaryTotal.getCuotaEquipo(), summaryTotal.getTotalPagar());
        }

        if (primarOferList != null || serviVozferList != null || mensajServList != null || planInternetList != null
                || rifaEncuestaList != null || cargosServExentosList != null || otrosCargosServList != null || rebajasDescList != null) {

            pub += "1  @U\r\n";
            pub += "   " + subs + "\r\n";
            pub += "   " + invoiceNo + "\r\n";

            if (primarOferList != null && primarOferList.size() > 0) {
                pub += "0  Detalle de Planes de Voz\r\n";
                for (SumConsumeSpecific call : primarOferList) {

                    pub += getLineSummary(call);
                }
                pub += "\r\n";
            }
            if (rifaEncuestaList != null && rifaEncuestaList.size() > 0) {
                pub += "0  Detalle De Participacion en Rifas y Premios\r\n";
                for (SumConsumeSpecific call : rifaEncuestaList) {

                    pub += getLineSummary(call);
                }
                pub += "\r\n";
            }
            if (planInternetList != null && planInternetList.size() > 0) {
                pub += "0  Detalle de Paquetes Adicionales de Internet\r\n";
                for (SumConsumeSpecific call : planInternetList) {

                    pub += getLineSummary(call);
                }
                pub += "\r\n";
            }
            if (serviVozferList != null && serviVozferList.size() > 0) {
                pub += "0  Detalle Paquetes Adicionales de Voz\r\n";
                for (SumConsumeSpecific call : serviVozferList) {

                    pub += getLineSummary(call);
                }
                pub += "\r\n";
            }
            if (mensajServList != null && mensajServList.size() > 0) {
                pub += "0  Detalle de Mensajeria y Servicios\r\n";
                for (SumConsumeSpecific call : mensajServList) {

                    pub += getLineSummary(call);
                }
                pub += "\r\n";
            }
            if (cargosServExentosList != null && cargosServExentosList.size() > 0) {
                pub += "0  Detalle de Cargos y Servicios Exentos\r\n";
                for (SumConsumeSpecific call : cargosServExentosList) {

                    pub += getLineSummary(call);
                }
                pub += "\r\n";
            }
            if (otrosCargosServList != null && otrosCargosServList.size() > 0) {
                pub += "0  Detalle Otros Cargos y Servicios\r\n";
                for (SumConsumeSpecific call : otrosCargosServList) {

                    pub += getLineSummary(call);
                }
                pub += "\r\n";
            }
            if (rebajasDescList != null && rebajasDescList.size() > 0) {
                pub += "0  Detalle de Rebajas y Descuentos\r\n";
                for (SumConsumeSpecific call : rebajasDescList) {

                    pub += getLineSummary(call);
                }
                pub += "\r\n";
            }
        }
        arrayReturn[0] = pub;
        arrayReturn[1] = String.valueOf(pag_num);
        return arrayReturn;
    }

    private String getLineSummary(SumConsumeSpecific call) {

        String cant = redondearMonto(call.getCantidad());
        String val = redondearMonto(call.getValor());
        String description = call.getDescription();
        
        if (description.length() > 40) {
        	description = description.substring(0, 40);
        }
        
        return spaceItemsResumen("(" + cant + ")", description, val);
    }

    public String redondearMonto(Double call) {
        String[] completeDecimal = String.valueOf(call).split("\\.");
        String cant = completeDecimal[0] + "." + spaceCero(completeDecimal[1], 2 - completeDecimal[1].length());
        cant = formatAmount(roundOutDecimal(Double.valueOf(cant), 2));
        return cant;
    }

    public static String spaceItemsUnified(String st1, String st2, String st3, String st4, String st5, String st6,
            String st7, String st8, String st9, String st10, String st11, String st12, String st13, String st14) {
        String nLine = "";
        st1 = String.format("%1$3s", st1);
        st2 = String.format("%1$12s", st2);
        st3 = String.format("%1$12s", st3);
        st4 = String.format("%1$12s", st4);
        st5 = String.format("%1$12s", st5);
        st6 = String.format("%1$12s", st6);
        st7 = String.format("%1$12s", st7);
        st8 = String.format("%1$12s", st8);
        st9 = String.format("%1$12s", st9);
        st10 = String.format("%1$12s", st10);
        st11 = String.format("%1$12s", st11);
        st12 = String.format("%1$12s", st12);
        st13 = String.format("%1$12s", st13);
        st14 = String.format("%1$12s", st14);

        nLine += "   " + st1 + st2 + st3 + st4 + st5 + st6 + st7 + st8 + st9 + st10 + st11 + st12 + st13 + st14 + "\r\n";
        return nLine;
    }

    public static String spaceItemsResumen(String st1, String st2, String st3) {

        st1 = String.format("%1$14s", st1);
        st2 = String.format("%1$-40s", st2);
        st3 = String.format("%1$12s", st3);

        String nLine = "   " + st1 + " " + st2 + "  $" + st3 + "\r\n";
        return nLine;
    }

    public String spaceCero(String value, int space) {
        String response = value;
        for (int i = 1; i <= space; i++) {
            response = String.valueOf(response) + "0";
        }
        return response;
    }

    public String formatAmount(Double monto) {
        return String.format("%.2f", monto);
    }

    public double roundOutDecimal(double amount, int cantDecimal) {
        double parteEntera, result;
        result = amount;
        parteEntera = Math.floor(result);
        result = (result - parteEntera) * Math.pow(10, cantDecimal);
        result = Math.round(result);
        result = (result / Math.pow(10, cantDecimal)) + parteEntera;
        return result;
    }
}
