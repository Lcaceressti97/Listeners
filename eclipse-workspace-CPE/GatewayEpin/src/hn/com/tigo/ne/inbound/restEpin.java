package hn.com.tigo.ne.inbound;

import java.io.IOException;
import java.io.StringReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.bea.wlevs.ede.api.StreamSender;
import com.bea.wlevs.ede.api.StreamSource;

import hn.com.tigo.ocep.common.AttributeValuePair;
import hn.com.tigo.ocep.event.CBSOcepEvent;
import hn.com.tigo.ne.rest.SysLogController;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

@Path("/")
public class restEpin extends SysLogController implements StreamSource {
	protected static StreamSender _StreamSender;
	private static final Log LOGGER = LogFactory.getFactory().getInstance(restEpin.class);
	

	
	@POST
	@Path("/")
	@Consumes(MediaType.TEXT_XML)
	@Produces(MediaType.TEXT_PLAIN)
	public String gatewayEpin(String event) {
		
		LOGGER.info(event);
        int indexinit = event.indexOf("<COMMAND>");
        if(indexinit < 0)
        {
            LOGGER.error("Trama no enviada correctamente");
            return "fail";
        }
        event=event.substring(indexinit);
        try {
            Document doc = loadXMLFromString(event);
            LOGGER.info(event);
            CBSOcepEvent cbsevent = new CBSOcepEvent();
            LOGGER.info(cbsevent);
            cbsevent.setNotificationType("recharge");
            String  value = doc.getElementsByTagName("SUBSCRIBER_MSISDN").item(0).getTextContent();
            cbsevent.setSubscriberNumber(value);
            
            List<AttributeValuePair>  parametrosAdicionales = new ArrayList<AttributeValuePair>();
            //CommandEvent commandEvent = new CommandEvent();
            
            value = doc.getElementsByTagName("TXN_ID").item(0).getTextContent();
            AttributeValuePair attributte = new AttributeValuePair();
            attributte.setAttribute("TXN_ID");
            attributte.setValue(value);
            parametrosAdicionales.add(attributte);
            
            value = doc.getElementsByTagName("C2S_DATETIME").item(0).getTextContent();
            attributte = new AttributeValuePair();
                        attributte.setAttribute("C2S_DATETIME");
                        attributte.setValue(value);
                        parametrosAdicionales.add(attributte);
            String formatDateIN = "MMM dd hh:mm:ss yyyy";
            String formatDateOUT = "yyyyMMddhhmmss";
            value = value.replace("CST", "").replace("  ", " ").substring(4);
            value = transformDate(value, formatDateIN, formatDateOUT);
            attributte = new AttributeValuePair();
                        attributte.setAttribute("subaccount_1_expiryDate");
                        attributte.setValue(value);
                        parametrosAdicionales.add(attributte);
            
            
            value = doc.getElementsByTagName("SERVICE_TYPE").item(0).getTextContent();           
            attributte = new AttributeValuePair();
                        attributte.setAttribute("SERVICE_TYPE");
                        attributte.setValue(value);
                        parametrosAdicionales.add(attributte);
            
            value = doc.getElementsByTagName("REQUESTED_AMOUNT").item(0).getTextContent();
            attributte = new AttributeValuePair();
                        attributte.setAttribute("RechargeAmount");
                        attributte.setValue(value);
                        parametrosAdicionales.add(attributte);
            
            value = doc.getElementsByTagName("RETAILER_DOMAIN").item(0).getTextContent();
            attributte = new AttributeValuePair();
                        attributte.setAttribute("RETAILER_DOMAIN");
                        attributte.setValue(value);
                        parametrosAdicionales.add(attributte);
            
            value = doc.getElementsByTagName("RETAILER_HIERARCHY").item(0).getTextContent();
            attributte = new AttributeValuePair();
                        attributte.setAttribute("RETAILER_HIERARCHY");
                        attributte.setValue(value);
                        parametrosAdicionales.add(attributte);
                        
            value = doc.getElementsByTagName("RETAILER_ID").item(0).getTextContent();
            attributte = new AttributeValuePair();
                        attributte.setAttribute("RETAILER_ID");
                        attributte.setValue(value);
                        parametrosAdicionales.add(attributte);
            
            value = doc.getElementsByTagName("RETAILER_POST_BALANCE").item(0).getTextContent();
            attributte = new AttributeValuePair();
                        attributte.setAttribute("RETAILER_POST_BALANCE");
                        attributte.setValue(value);
                        parametrosAdicionales.add(attributte);
            
            value = doc.getElementsByTagName("RETAILER_PREV_BALANCE").item(0).getTextContent();
            attributte = new AttributeValuePair();
                        attributte.setAttribute("RETAILER_PREV_BALANCE");
                        attributte.setValue(value);
                        parametrosAdicionales.add(attributte);
            
            value = doc.getElementsByTagName("SENDER_MSISDN").item(0).getTextContent();
            attributte = new AttributeValuePair();
                        attributte.setAttribute("SENDER_MSISDN");
                        attributte.setValue(value);
                        parametrosAdicionales.add(attributte);
            cbsevent.setAdditionalsParams(parametrosAdicionales);
            LOGGER.info(cbsevent);
            //commandEvent.setSubscriber_msisdnm(value);
            //parametrosAdicionales = WSUtil.setParameterValue(parametrosAdicionales, "SENDER_MSISDN", value);
            _StreamSender.sendInsertEvent(cbsevent);
            
        } catch (ParserConfigurationException | IOException | SAXException e) {
            LOGGER.error(e.getMessage());
            return "Fail";
        } catch (ArrayIndexOutOfBoundsException ex) {
            LOGGER.error(ex.getMessage());
            return "Fail";
        }
        return "Ok";
	}

	public restEpin() {
		super();
	}

	@Override
	public void setEventSender(StreamSender streamSender) {
		_StreamSender = streamSender;
	}

	public static Document loadXMLFromString(String xml) throws SAXException,
			IOException, ParserConfigurationException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		InputSource is = new InputSource(new StringReader(xml));
		return builder.parse(is);
	}

	public String transformDate(String dateOrigin, String patternIN,
			String patternOUT) {
		SimpleDateFormat formatoDeFecha = new SimpleDateFormat(patternIN);
		String retorno = "";
		Date fecha = null;
		try {
			fecha = formatoDeFecha.parse(dateOrigin);
			formatoDeFecha = new SimpleDateFormat(patternOUT);
			retorno = formatoDeFecha.format(fecha);
		} catch (Exception ex) {
			LOGGER.warn(ex);
			return retorno;
		}
		return retorno;
	}
}
