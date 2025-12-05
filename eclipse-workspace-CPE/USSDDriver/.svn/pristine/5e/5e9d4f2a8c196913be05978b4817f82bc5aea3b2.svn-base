package hn.com.tigo.josm.orchestrator.adapter.ussd;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.ussd.utils.USSDClientFlags;
import hn.com.tigo.josm.orchestrator.adapter.ussd.utils.USSDPushSimpleRequest;
import hn.com.tigo.josm.orchestrator.adapter.ussd.utils.UserMenu;
import hn.com.tigo.josm.orchestrator.adapter.ussd.utils.XMLWriter;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.http.ParseException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;


/**
 * The Class ScheduleDriver is a Driver Project which contains objects based on
 * Webservices objects and is used to create an object to invoke
 * http://192.168.159.17:7003/ScheduleTask/ScheduleTaskService?WSDL service. The
 * principal tasks used are executeAddSchedule
 * 
 * @author Edwin Zambrano
 * @version 1.0
 * @since 08/06/2015 
 */
public class USSDDriver {

	/**
	 * Attribute that determine the Id generated to identify each driver. It is
	 * a unique identifier generated at the moment the driver is being
	 * instantiated.
	 */
	private String _id;
	
	private String endPoint;


	/**
	 * Instantiates a new Schedule driver.
	 * 
	 * @param username
	 *            the username for Header property On SoapHeader in Http
	 *            request.
	 * @throws MalformedURLException 
	 */
	public USSDDriver(final String _endPoint)  {
		this._id = generateId();
		endPoint = _endPoint;
	}

	/**
	 * Execute process transaction by port executeAddSchedule.
	 * 
	 * @param _request
	 *            the ScheduleSimpleRequest
	 * @return the TaskResponseType
	 * @throws AdapterException 
	 * @throws IOException 
	 * @throws ParseException 
	 */
	public TaskResponseType USSDPush(final USSDPushSimpleRequest _request) throws AdapterException{
		TaskResponseType response = new TaskResponseType();
		ParameterArray arrayParam = new ParameterArray();
		try {
			String xmlString ="";
			if(_request.getFLAG().equalsIgnoreCase("1")){
				xmlString = xmlParse(_request);
			}else{
				xmlString = xmlNortification(_request);
			}
			CloseableHttpClient httpclient = HttpClients.createDefault();
			HttpPost httpPost = new HttpPost(endPoint);
			InputStream inputStream = new ByteArrayInputStream(xmlString.getBytes());
			InputStreamEntity inputStreamEntity = new InputStreamEntity(inputStream);
			inputStreamEntity.setContentType("text/xml");
			httpPost.setEntity(inputStreamEntity);
			CloseableHttpResponse rsp = httpclient.execute(httpPost);
			arrayParam = buildParameterArray("StatusCode ", String.valueOf(rsp.getStatusLine().getStatusCode()));
			response = createResponse(0, "Succes", arrayParam);			
		} catch (Exception e) {
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, e.getMessage());
		}
		return response;
	}
	
	
	private String xmlNortification(USSDPushSimpleRequest _request) {
		String tittle = _request.getTITLE();
		XMLWriter writer = new XMLWriter();
		UserMenu menu = new UserMenu();
		menu.setTitle(tittle);		
		writer.setUserMenu(menu);
		writer.setMessage(tittle);
		writer.setShortCode(_request.getSHORTCODE());
		writer.setMSISDN(_request.getSUBSCRIBER());
		writer.setClientFlag(USSDClientFlags.ShowNotification);
		return writer.generate_PUSHRequestXML();
	}

	private String xmlParse(USSDPushSimpleRequest _request) {
		String tittle = _request.getTITLE();
		XMLWriter writer = new XMLWriter();
		UserMenu menu = new UserMenu();
		menu.setTitle(tittle);
		for (String data : _request.getCORRELATIVO()) {
			String [] dataMenu = data.split(",");
			menu.add(dataMenu[0], dataMenu[1], dataMenu[2]);
		}
		writer.setUserMenu(menu);
		writer.setMessage(tittle);
		writer.setShortCode(_request.getSHORTCODE());
		writer.setMSISDN(_request.getSUBSCRIBER());
		writer.setClientFlag(USSDClientFlags.ShowMenu);
		return writer.generate_PUSHRequestXML();
	}
	

	/**
	 * get id unique. format yyyyMMddhhmmssSSS, is method used to create a unique id for every driver whit
	 * @return the string
	 */
	public String getId() {
		return _id;
	}

	/**
	 * Generate id unique. format yyyyMMddhhmmssSSS, is method used to create a unique id for every driver whit
	 * @return the string
	 */
	private String generateId() {
		final SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddhhmmssSSS");
		return sdf.format(new Date());
	}

	/**
	 * Builds the parameter array type ParameterType.
	 * 
	 * @param name the name
	 * @param value the value
	 * @return the parameter array
	 */
	private ParameterArray buildParameterArray(final String name, final String value) {
		final ParameterArray arrParame = new ParameterArray();
		final ParameterType para = new ParameterType();
		para.setName(name);
		para.setValue(value);
		arrParame.getParameter().add(para);
		return arrParame;
	}

	/**
	 * Creates the response.
	 * 
	 * @param responseCode  the response code
	 * @param responseDescription    the response description
	 * @param param the buildParameterArray
	 * @return the task response type
	 */
	private TaskResponseType createResponse(final int responseCode, final String responseDescription,final ParameterArray param) {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(responseCode);
		response.setResponseDescription(responseDescription);
		response.setParameters(param);
		return response;
	}

	public String getEndPoint() {
		return endPoint;
	}

	
	
}
