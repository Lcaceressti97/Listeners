/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.service.consumer.test;

import static org.mockito.Matchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.embeddable.EJBContainer;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.view.facelets.FaceletContext;
import javax.naming.NamingException;

import org.mockito.Mockito;
import org.primefaces.context.ApplicationContext;
import org.primefaces.context.RequestContext;

import hn.com.tigo.component.productbpmversionpagedresponse.v1.ProductBpmVersionDetail;
import hn.com.tigo.component.productfamilypagedresponse.ProductFamilyDetail;
import hn.com.tigo.josm.service.consumer.bean.BpmBean;
import hn.com.tigo.josm.service.consumer.ejb.BpmEjb;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductBpmVersionEJB;
import hn.com.tigo.josm.service.consumer.utils.RollManager;

/**
 * Bpmn.java.
 *
 * @author Gary González Zepeda
 * @version 1.0
 * @since 04/05/2016 15:21:53
 *
 */
public final class Bpmn {

	/**
	 * Attribute that determine the ejb container.
	 */
	private static EJBContainer ejbContainer;

	/**
	 * Attribute that defines the NexusServiceEjb.
	 */
	private static NexusServiceEjb nexus;

	/**
	 * Attribute that defines the maven version.
	 */
	private final String version;

	/**
	 * Attribute that defines the BPMN bean.
	 */
	private final BpmBean bpmBean;

	/**
	 * Attribute that defines ProductBpmVersionDetail.
	 */
	private ProductBpmVersionDetail productBpmVersionDetail;

	/**
	 * Defines the BpmEjb.
	 */
	private BpmEjb bpmEjb;

	/**
	 * The product bpm version ejb.
	 */
	private ProductBpmVersionEJB productBpmVersionEjb;

	/** The roll manager. */
	private RollManager rollManager;

	/**
	 * Instantiates a new bpmn.
	 *
	 * @param container
	 *            .
	 * @param version
	 *            .
	 * @param nexus
	 *            .
	 */
	public Bpmn(final EJBContainer container, final String version, final NexusServiceEjb nexus) {
		this.version = version;
		this.bpmBean = new BpmBean();
		Bpmn.ejbContainer = container;
		Bpmn.nexus = nexus;
		this.init();
	}

	/**
	 * Inits the.
	 */
	public void init() {
		try {
			bpmEjb = (BpmEjb) ejbContainer.getContext()
					.lookup("java:global/JOSM-ServiceConsumer-ejb" + version + "/BpmEjb!hn.com.tigo.josm.service.consumer.ejb.BpmEjb");
			productBpmVersionEjb = (ProductBpmVersionEJB) ejbContainer.getContext().lookup(
					"java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductBpmVersionEJB!hn.com.tigo.josm.service.consumer.ejb.ProductBpmVersionEJB");

		} catch (NamingException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Execute tests.
	 */
	public void executeTests() {
		FacesContext context = ContextMocker.mockFacesContext();
		FaceletContext faceletContext = FaceletContextMock.mockFaceletContext();
		Map<String, Object> session = new HashMap<>();
		Map<Object, Object> attribute = new HashMap<>();
		attribute.put(FaceletContext.FACELET_CONTEXT_KEY, faceletContext);
		ExternalContext ext = mock(ExternalContext.class);
		when(ext.getSessionMap()).thenReturn(session);
		when(context.getExternalContext()).thenReturn(ext);
		when(context.getAttributes()).thenReturn(attribute);
		when(faceletContext.getAttribute(anyString())).thenReturn("JOSM");

		ApplicationContext applicationContext = Mockito.mock(ApplicationContext.class);
		RequestContext requestContext = RequestContextMocker.mockRequestContext();
		when(requestContext.getApplicationContext()).thenReturn(applicationContext);

		success();
		fail();
	}

	/**
	 * Success.
	 */
	public void success() {

		bpmBean.setBpmEjb(bpmEjb);
		bpmBean.setCurrentTransactionId("448a4facc3514b0790ae");
		bpmBean.setCurrentUser("gary.gonzalez");
		bpmBean.setCurrentIt("254");
		bpmBean.getBpmEjb();
		bpmBean.setProductBpmVersionEjb(productBpmVersionEjb);
		bpmBean.getProductBpmVersionEjb();
		bpmBean.setNexusServiceEjb(nexus);
		bpmBean.getProductBpmVersionEjb();

		List<ProductBpmVersionDetail> list = new ArrayList<>();
		ProductFamilyDetail productFamilyDetail = new ProductFamilyDetail();
		productFamilyDetail.setIdProductFamily(157);
		productFamilyDetail.setNameProductFamily("Tets de CORE");
		productFamilyDetail.setDescriptionProductFamily("Pruebas de regresion");

		productBpmVersionDetail = new ProductBpmVersionDetail();
		productBpmVersionDetail.setIdProductBpmVersion(50106);
		productBpmVersionDetail.setIdBpmVersion(50106);
		productBpmVersionDetail.setIdProductFamily(productFamilyDetail.getIdProductFamily());
		productBpmVersionDetail.setBpmState("1");
		productBpmVersionDetail.setOrderType("LOAN");
		bpmBean.setBpmVersionDetail(productBpmVersionDetail);
		list.add(productBpmVersionDetail);

		rollManager = new RollManager();	
		bpmBean.setRollManager(rollManager);

		bpmBean.refreshBpmBean();
		bpmBean.compile(productBpmVersionDetail);
		bpmBean.setStaticProductFamilyObject(true, productFamilyDetail);
		bpmBean.getXml(productBpmVersionDetail);
		bpmBean.getOrderTypeMap();
		bpmBean.isSwitchState();
		bpmBean.openEditor(productBpmVersionDetail);
		bpmBean.openEditorInBlank();
		bpmBean.showPanel();
		bpmBean.getXmlBpmVersion();
		bpmBean.getBvdList();
		bpmBean.getBpmVersionDetail();
		bpmBean.getOrderType();
		bpmBean.setIsEditable(Boolean.TRUE);
		bpmBean.getIsEditable();
		bpmBean.getShowPMPanel();
		bpmBean.setBvdListFiltered(list);
		bpmBean.getBvdListFiltered();
		bpmBean.updateProductBpmnVersion(productBpmVersionDetail);
		bpmBean.setBpmnVersionIdSelected(Long.valueOf("10"));
		bpmBean.insertProductBpmnVersion();
	}

	/**
	 * Fail.
	 */
	public void fail() {

		bpmBean.setBpmEjb(bpmEjb);
		bpmBean.getBpmEjb();
		bpmBean.setProductBpmVersionEjb(productBpmVersionEjb);
		bpmBean.getProductBpmVersionEjb();
		bpmBean.setNexusServiceEjb(nexus);
		bpmBean.getProductBpmVersionEjb();

		bpmBean.setCurrentUser("CPE_User");

		List<ProductBpmVersionDetail> list = new ArrayList<>();
		ProductFamilyDetail productFamilyDetail = new ProductFamilyDetail();
		productFamilyDetail.setIdProductFamily(11);
		productFamilyDetail.setNameProductFamily("Tigo Money Recargas");
		productFamilyDetail.setDescriptionProductFamily("Recargas Prepago mediante MFS");

		productBpmVersionDetail = new ProductBpmVersionDetail();
		productBpmVersionDetail.setIdProductBpmVersion(7);
		productBpmVersionDetail.setIdBpmVersion(10);
		productBpmVersionDetail.setIdProductFamily(productFamilyDetail.getIdProductFamily());
		productBpmVersionDetail.setBpmState("0");
		productBpmVersionDetail.setOrderType("SELL");
		bpmBean.setBpmVersionDetail(productBpmVersionDetail);
		list.add(productBpmVersionDetail);

		bpmBean.init();
		bpmBean.setStaticProductFamilyObject(false, productFamilyDetail);
		bpmBean.setStaticProductFamilyObject(true, null);
		bpmBean.setIsEditable(Boolean.FALSE);
		bpmBean.updateProductBpmnVersion(productBpmVersionDetail);
		bpmBean.setBpmnVersionIdSelected(Long.valueOf("10"));
		bpmBean.insertProductBpmnVersion();
	}
}
