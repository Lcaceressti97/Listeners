package hn.com.tigo.josm.orchestrator.adapter.ussd.utils;


import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
public class testJva {
	
    private static final String URL = "http://192.168.109.58:8080/DialogicUssdPushService/USSDPushService";
    private static XMLWriter writer;
    private static UserMenu menu;

	   public static void main(String[] args) throws IOException{
		   String tittle = "USSDPUSH Prueba de Concepto(No habran cobros ni suscripciones reales). Selecciona la opcion a la que deseas suscribirte";
	        writer = new XMLWriter();
	        menu = new UserMenu();
	        menu.setTitle(tittle);
	        menu.add("1", "1", "Comida");
	        menu.add("2", "2", "Deporte");
	        menu.add("3", "3", "Musica");
	        menu.add("4", "4", "Salir");
	        writer.setUserMenu(menu);
	        writer.setMessage(tittle);
	        writer.setShortCode("369");
	        writer.setClientFlag(USSDClientFlags.ShowNotification);
	        try {
	                writer.setMSISDN("97192668");
	                String xmlString = writer.generate_PUSHRequestXML();
	                CloseableHttpClient httpclient = HttpClients.createDefault();
	                HttpPost httpPost = new HttpPost(URL);

	                InputStream inputStream = new ByteArrayInputStream(xmlString.getBytes());
	                InputStreamEntity inputStreamEntity = new InputStreamEntity(inputStream);
	                inputStreamEntity.setContentType("text/xml");
	                httpPost.setEntity(inputStreamEntity);
	                CloseableHttpResponse rsp = httpclient.execute(httpPost);
	                if (rsp.getStatusLine().getStatusCode() != 200) {
	                   // resumen_list.add("PUSH al " + word + " Fallido. Detalles: " + rsp.getStatusLine());
	                } else {
	                    //resumen_list.add("PUSH al " + word + " Enviado Correctamente.");
	                }
	           System.out.println(rsp.getStatusLine().getStatusCode());
	        } catch (Exception e) {
	            e.printStackTrace();
	            System.out.println(e.toString());
	        } 
	    }
	
}
