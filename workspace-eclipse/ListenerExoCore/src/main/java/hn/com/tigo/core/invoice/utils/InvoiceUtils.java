package hn.com.tigo.core.invoice.utils;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerFactoryConfigurationError;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.json.JSONObject;
import org.json.XML;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import hn.com.tigo.core.exo.invoice.dto.InvoiceLogProcessDTO;
import hn.com.tigo.core.exo.invoice.dto.ListenerDistFileExoneradosDTO;
import hn.com.tigo.core.exo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.core.exo.invoice.dto.LogInvoiceProcessDTO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.resume.BILLLIST;

import java.text.DecimalFormat;

public class InvoiceUtils {

	private final JAXBContext jaxbContext;

	private final JAXBContext jaxbContextResume;

	private final DocumentBuilderFactory factory;

	private final Transformer transformer;

	public SimpleDateFormat dfcbs = new SimpleDateFormat("yyyyMMdd hh:mm:ss");
	public SimpleDateFormat dfcbsFecha = new SimpleDateFormat("dd/MM/yyyy");
	public SimpleDateFormat dfcbsHora = new SimpleDateFormat("HH:mm:ss");

	public InvoiceUtils()
			throws JAXBException, TransformerConfigurationException, TransformerFactoryConfigurationError {
		jaxbContext = JAXBContext.newInstance(BILLINFO.class);
		jaxbContextResume = JAXBContext.newInstance(BILLLIST.BILLINFO.class);
		factory = DocumentBuilderFactory.newInstance();
		transformer = TransformerFactory.newInstance().newTransformer();
	}

	/**
	 *
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public BILLINFO getResult(final String response) throws Exception {
		BILLINFO result = null;
		StringReader sr = null;
		try {
			Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
			sr = new StringReader(response);
			result = (BILLINFO) jaxbUnmarshaller.unmarshal(sr);
		} catch (JAXBException e) {
			throw new Exception("Error al parsear el archivo" + e);
		} finally {
			if (sr != null) {
				sr.close();
			}
		}
		return result;
	}

	/**
	 *
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public BILLLIST.BILLINFO getResultResume(final String response) throws Exception {
		BILLLIST.BILLINFO result = null;
		StringReader sr = null;
		try {
			Unmarshaller jaxbUnmarshaller = jaxbContextResume.createUnmarshaller();
			sr = new StringReader(response);
			result = (BILLLIST.BILLINFO) jaxbUnmarshaller.unmarshal(sr);
		} catch (JAXBException e) {
			throw new Exception("Error al parsear el archivo" + e);
		} finally {
			if (sr != null) {
				sr.close();
			}
		}
		return result;
	}

	/**
	 * Gets the JSON response from a string.
	 *
	 * @param response the message response
	 * @return a {@link JSONObject} instance
	 * @throws Exception
	 */
	public JSONObject getJsonResponse(final String response) throws Exception {
		JSONObject xmlJSONObj = null;
		try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
				response.getBytes(StandardCharsets.UTF_8))) {
			final DocumentBuilder builder = factory.newDocumentBuilder();
			final Document document = builder.parse(byteArrayInputStream);
			xmlJSONObj = XML.toJSONObject(toString(document), true);
		} catch (IOException | ParserConfigurationException | SAXException e) {
			throw new Exception("Error al convertir el archivo" + e);
		}
		return xmlJSONObj;
	}

	/**
	 * Convert a document to {@link String} object.
	 *
	 * @param doc the document to convert
	 * @return the string result
	 * @throws IOException
	 * @throws TransformerException
	 */
	private String toString(final Document doc) throws TransformerException, IOException {
		String output = null;
		final StringWriter writer = new StringWriter();
		transformer.transform(new DOMSource(doc), new StreamResult(writer));
		transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
		transformer.setOutputProperty(OutputKeys.METHOD, "xml");
		transformer.setOutputProperty(OutputKeys.INDENT, "yes");
		transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
		output = writer.getBuffer().toString();
		writer.close();
		return output;
	}

	/**
	 *
	 * @param inputStream
	 * @param pathDir
	 * @return xml content
	 */
	public String readerXml(final InputStream inputStream, final boolean pathDir) {
		String xmlStr = " ";
		if (pathDir) {
			Scanner sc = new Scanner(inputStream);
			xmlStr = sc.useDelimiter("\\Z").next();
			sc.close();
		}
		return xmlStr;
	}

	/**
	 *
	 * @param monto
	 * @return
	 */
	public String formatAmount(Double monto) {
		return String.format("%.2f", monto);
	}

	public String formatAmountFour(Double monto) {
		return String.format("%.4f", monto);
	}

	/**
	 *
	 * @param amount
	 * @param cantDecimal
	 * @return
	 */
	public double roundOutDecimal(double amount, int cantDecimal) {
		double parteEntera, result;
		result = amount;
		parteEntera = Math.floor(result);
		result = (result - parteEntera) * Math.pow(10, cantDecimal);
		result = Math.round(result);
		result = (result / Math.pow(10, cantDecimal)) + parteEntera;
		return result;
	}

	/**
	 * Convierte el n�mero que recibe como argumento a su representaci�n escrita
	 * con letra.
	 *
	 * @param monto Una cadena de texto que contiene los d�gitos de un n�mero.
	 * @return Una cadena de texto que contiene la representaci�n con letra de la
	 *         parte entera del n�mero que se recibi� como argumento.
	 */
	public String cantidadConLetra(String monto) {
		StringBuilder result = new StringBuilder();
		BigDecimal totalBigDecimal = new BigDecimal(monto).setScale(2, BigDecimal.ROUND_DOWN);
		long parteEntera = totalBigDecimal.toBigInteger().longValue();
		int triUnidades = (int) ((parteEntera % 1000));
		int triMiles = (int) ((parteEntera / 1000) % 1000);
		int triMillones = (int) ((parteEntera / 1000000) % 1000);
		int triMilMillones = (int) ((parteEntera / 1000000000) % 1000);

		if (parteEntera == 0) {
			result.append("Cero ");
			return result.toString();
		}

		if (triMilMillones > 0) {
			result.append(triTexto(triMilMillones).toString() + "Mil ");
		}
		if (triMillones > 0) {
			result.append(triTexto(triMillones).toString());
		}

		if (triMilMillones == 0 && triMillones == 1) {
			result.append("Mill�n ");
		} else if (triMilMillones > 0 || triMillones > 0) {
			result.append("Millones ");
		}

		if (triMiles > 0) {
			result.append(triTexto(triMiles).toString() + "Mil ");
		}
		if (triUnidades > 0) {
			result.append(triTexto(triUnidades).toString());
		}

		return result.toString();
	}

	/**
	 * Convierte una cantidad de tres cifras a su representaci�n escrita con
	 * letra.
	 *
	 * @param n La cantidad a convertir.
	 * @return Una cadena de texto que contiene la representaci�n con letra del
	 *         n�mero que se recibi� como argumento.
	 */
	private StringBuilder triTexto(int n) {
		StringBuilder result = new StringBuilder();
		int centenas = n / 100;
		int decenas = (n % 100) / 10;
		int unidades = (n % 10);
		switch (centenas) {
		case 0:
			break;
		case 1:
			if (decenas == 0 && unidades == 0) {
				result.append("Cien ");
				return result;
			} else {
				result.append("Ciento ");
			}
			break;
		case 2:
			result.append("Doscientos ");
			break;
		case 3:
			result.append("Trescientos ");
			break;
		case 4:
			result.append("Cuatrocientos ");
			break;
		case 5:
			result.append("Quinientos ");
			break;
		case 6:
			result.append("Seiscientos ");
			break;
		case 7:
			result.append("Setecientos ");
			break;
		case 8:
			result.append("Ochocientos ");
			break;
		case 9:
			result.append("Novecientos ");
			break;
		}
		switch (decenas) {
		case 0:
			break;
		case 1:
			if (unidades == 0) {
				result.append("Diez ");
				return result;
			} else if (unidades == 1) {
				result.append("Once ");
				return result;
			} else if (unidades == 2) {
				result.append("Doce ");
				return result;
			} else if (unidades == 3) {
				result.append("Trece ");
				return result;
			} else if (unidades == 4) {
				result.append("Catorce ");
				return result;
			} else if (unidades == 5) {
				result.append("Quince ");
				return result;
			} else {
				result.append("Dieci");
			}
			break;
		case 2:
			if (unidades == 0) {
				result.append("Veinte ");
				return result;
			} else {
				result.append("Veinti");
			}
			break;
		case 3:
			result.append("Treinta ");
			break;
		case 4:
			result.append("Cuarenta ");
			break;
		case 5:
			result.append("Cincuenta ");
			break;
		case 6:
			result.append("Sesenta ");
			break;
		case 7:
			result.append("Setenta ");
			break;
		case 8:
			result.append("Ochenta ");
			break;
		case 9:
			result.append("Noventa ");
			break;
		}
		if (decenas > 2 && unidades > 0) {
			result.append("y ");
		}
		switch (unidades) {
		case 0:
			break;
		case 1:
			result.append("Un ");
			break;
		case 2:
			result.append("Dos ");
			break;
		case 3:
			result.append("Tres ");
			break;
		case 4:
			result.append("Cuatro ");
			break;
		case 5:
			result.append("Cinco ");
			break;
		case 6:
			result.append("Seis ");
			break;
		case 7:
			result.append("Siete ");
			break;
		case 8:
			result.append("Ocho ");
			break;
		case 9:
			result.append("Nueve ");
			break;
		}
		return result;
	}

	public LogInvoiceProcessDTO constructLogInvoiceProcess(final String idInvoice, final String status,
			final String message, final String path) {
		LogInvoiceProcessDTO dto = new LogInvoiceProcessDTO();
		dto.setIdInvoice(idInvoice);
		dto.setCreated(Calendar.getInstance().getTime());
		dto.setStatus(status);
		dto.setMessage(message);
		dto.setPath(path);
		return dto;
	}

	public ListenerDistFileExoneradosDTO contructDistDTOUpdate(ListenerDistFileExoneradosDTO dtoProcess, Calendar startProcess,
			Calendar endProcess, String error, long status, final String notifyJson, final String idReference, final Date dateAdd) {
			ListenerDistFileExoneradosDTO dto = new ListenerDistFileExoneradosDTO();
			dto.setId(dtoProcess.getId());
			dto.setIdDist(dtoProcess.getId());
			dto.setDateInit(startProcess.getTime());
			dto.setDateEnd(endProcess.getTime());
			dto.setCreatedDate(dtoProcess.getCreatedDate());
			dto.setFileName(dtoProcess.getFileName());
			dto.setProcessDate(dtoProcess.getProcessDate());
			dto.setStatus(status);
			dto.setError(error);
			dto.setIdDist(dtoProcess.getIdDist());
			dto.setNotifyJson(notifyJson);
			dto.setIdReference(idReference);
			dto.setDateAdd(dateAdd);
			return dto;
		}

	public ListenerDistFileExoneradosDTO contructDistDTO(ListenerProcessFileExoDTO dirPath, String fileName, int idDist,
			String xml, String custCode, String invoiceId, String primaryIdentity, final long unified, final String host,
			final String routeId, final String accountCategory, final String accountInfo1, final String accountInfo2, final String accountInfo3, 
			final String accountInfo4, final String accountInfo5, final String subsCount) {
		ListenerDistFileExoneradosDTO dto = new ListenerDistFileExoneradosDTO();
		dto.setIdProcessFile(dirPath.getId());
		dto.setIdDist(dirPath.getId());
		dto.setCreatedDate(dirPath.getCreatedDate());
		dto.setFileName(host + "-" + fileName);
		dto.setProcessDate(dirPath.getProcessDate());
		dto.setStatus(0L);
		dto.setIdDist(idDist);
		dto.setXml(xml);
		dto.setCustCode(custCode);
		dto.setInvoiceId(invoiceId);
		dto.setPrimaryIdentity(primaryIdentity);
		dto.setUnified(unified);
		if(routeId.length() == 1) {
			dto.setRouteId("0" + routeId);
		}else if(routeId.length() == 2) {
			dto.setRouteId(routeId);
		}else if("101".equals(routeId)) {
			dto.setRouteId("01");
		}else if("201".equals(routeId)) {
			dto.setRouteId("02");
		}else if("301".equals(routeId)) {
			dto.setRouteId("03");
		}else {
			dto.setRouteId("01");
		}
		dto.setAccountCategory(accountCategory);
		dto.setAccountInfo1(accountInfo1);
		dto.setAccountInfo2(accountInfo2);
		dto.setAccountInfo3(accountInfo3);
		dto.setAccountInfo4(accountInfo4);
		dto.setAccountInfo5(accountInfo5);
		dto.setSubsCount(Long.parseLong(subsCount));
		return dto;
	}

	public ListenerProcessFileExoDTO contructDTO(ListenerProcessFileExoDTO dtoProcess, Calendar startProcess,
			Calendar endProcess, long status) {
		ListenerProcessFileExoDTO dto = new ListenerProcessFileExoDTO();
		dto.setId(dtoProcess.getId());
		dto.setCreatedDate(dtoProcess.getCreatedDate());
		dto.setDateEnd((endProcess == null) ? null : endProcess.getTime());
		dto.setDateInit(startProcess.getTime());
		dto.setPath(dtoProcess.getPath());
		dto.setProcessDate(dtoProcess.getProcessDate());
		dto.setStatus(status);
		dto.setCountFiles(dtoProcess.getCountFiles());
		return dto;
	}

	public String space(String value, int space) {
		String response = value;
		for (int i = 1; i <= space; i++)
			response = " " + response;
		return response;
	}

	public String spaceCero(String value, int space) {
		String response = value;
		for (int i = 1; i <= space; i++)
			response = String.valueOf(response) + "0";
		return response;
	}

	public String spaceCeroBefore(String value, int space) {
		String response = value;
		for (int i = 1; i <= space; i++)
			response = "0" + response;
		return response;
	}

	public InvoiceLogProcessDTO constructLog(String idInvoice, String status, String message, String path, final String XML) {
		InvoiceLogProcessDTO dto = new InvoiceLogProcessDTO();
		dto.setId_invoice(idInvoice);
		dto.setStatus(status);
		dto.setMessage(message);
		dto.setPath(path);
		dto.setXML(XML);
		return dto;
	}

	public String decimalformatAmount(Double value) {
		DecimalFormat df = new DecimalFormat("###,###.##");
		return df.format(value);
	}
}
