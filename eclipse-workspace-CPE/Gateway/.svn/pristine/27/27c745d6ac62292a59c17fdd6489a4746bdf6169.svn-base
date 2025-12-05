package hn.com.tigo.josm.gateway.test;

import java.io.StringWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.transform.stream.StreamResult;
import javax.xml.ws.BindingProvider;
import javax.xml.ws.Service;

import org.junit.Test;

import hn.com.tigo.josm.common.order.AdditionalParameters;
import hn.com.tigo.josm.common.order.OrderResponse;
import hn.com.tigo.josm.common.order.Parameter;
import hn.com.tigo.josm.common.order.SimpleOrderRequest;
import hn.com.tigo.josm.gateway.services.gateway.Order;

public class SimpleOrderTest extends AbstractTest{

	public SimpleOrderTest() throws Exception {
		super();		
	}
	
	@Test
	public void executeOrderTest(){
		try {
			final Service executeOrderService = Service.create(new URL(
					"http://localhost:7001/ExecuteOrder/ExecuteOrderService?wsdl"), new QName(
					"http://gateway.services.gateway.josm.tigo.com.hn/", "ExecuteOrderService"));
		

			final BindingProvider bindingProvider = (BindingProvider) executeOrderService.getPort(Order.class);
			bindingProvider.getRequestContext().put(BindingProvider.SOAPACTION_USE_PROPERTY, Boolean.TRUE);

			final Order order = executeOrderService.getPort(Order.class);
			final SimpleOrderRequest simpleOrderRequest = this.getSimpleOrderRequest();

			OrderResponse orderResponse = new OrderResponse();
			
			this.showXml(simpleOrderRequest);
			orderResponse = order.activateProduct(simpleOrderRequest);
			this.showXml(orderResponse);
			
			this.showXml(simpleOrderRequest);
			orderResponse = order.deactivateProduct(simpleOrderRequest);
			this.showXml(orderResponse);
			
			this.showXml(simpleOrderRequest);
			orderResponse = order.loanProduct(simpleOrderRequest);
			this.showXml(orderResponse);
			
			this.showXml(simpleOrderRequest);
			orderResponse = order.purchaseProduct(simpleOrderRequest);
			this.showXml(orderResponse);
			
			this.showXml(simpleOrderRequest);
			orderResponse = order.sellProduct(simpleOrderRequest);
			this.showXml(orderResponse);

			this.showXml(simpleOrderRequest);
			orderResponse = order.transferProduct(simpleOrderRequest);
			this.showXml(orderResponse);

		} catch (MalformedURLException e) {

			e.printStackTrace();
		}

	}
	
	
	public void showXml(Object message) {

		try {

			final StringWriter stringWriter = new StringWriter();
			final JAXBContext jaxbContext = JAXBContext.newInstance("hn.com.tigo.josm.common.order");
			final Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
			final StreamResult result = new StreamResult(stringWriter);
			jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

			if (message instanceof OrderResponse) {
				OrderResponse orderResponse = (OrderResponse) message;
				jaxbMarshaller.marshal(new JAXBElement<OrderResponse>(new QName(
						"http://tigo.com/josm/gateway/services/order/OrderResponse/V1", "OrderResponse"),
						OrderResponse.class, orderResponse), result);

			}

			if (message instanceof SimpleOrderRequest) {
				SimpleOrderRequest simpleOrderRequest = (SimpleOrderRequest) message;
				jaxbMarshaller.marshal(new JAXBElement<SimpleOrderRequest>(new QName(
						"http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "SimpleOrderRequest"),
						SimpleOrderRequest.class, simpleOrderRequest), result);
			}

			LOGGER.info("\n".concat(stringWriter.toString()));
		} catch (JAXBException e) {
			LOGGER.error(e.getMessage(), e);
		}

	}
	
	public SimpleOrderRequest getSimpleOrderRequest() {

		final SimpleOrderRequest simpleOrderRequest = new SimpleOrderRequest();
		final AdditionalParameters additionalParameters = new AdditionalParameters();

		simpleOrderRequest.setChannelId(1);
		simpleOrderRequest.setComment("Junit test Gateway");
		simpleOrderRequest.setExternalTransacionId("E".concat(UUID.randomUUID().toString()));
		simpleOrderRequest.setProductId(Long.valueOf("361"));
		simpleOrderRequest.setQuantity(1);
		simpleOrderRequest.setSubscriberId("97501274");
		
		additionalParameters.getParameter().add(setValueParameter("FROM", "TIGO"));
		additionalParameters.getParameter().add(setValueParameter("TO", "FYI"));
		additionalParameters.getParameter().add(setValueParameter("MESSAGE", "WELCOME"));

		simpleOrderRequest.setAdditionalParameters(additionalParameters);

		
		return simpleOrderRequest;

	}

}
