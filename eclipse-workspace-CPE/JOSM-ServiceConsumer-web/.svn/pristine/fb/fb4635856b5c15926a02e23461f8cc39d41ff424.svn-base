/**
 * Message.java
 * hn.com.tigo.service.consumer.test
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import hn.com.tigo.component.policyinstancepageresponse.v1.PolicyInstanceDetail;
import hn.com.tigo.component.productpageresponse.v1.ProductDetail;
import hn.com.tigo.component.productpolicyinstacepagedresponse.v1.ProductPolicyInstaceDetail;
import hn.com.tigo.josm.service.consumer.bean.ProductPolicyInstanceBean;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyInstanceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductPolicyInstanceEjb;
import hn.com.tigo.josm.service.consumer.utils.RollManager;

import javax.ejb.embeddable.EJBContainer;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.naming.NamingException;

import com.tigo.josm.component.productpolicyinstancecomponent.v1.EnumAction;

import java.util.GregorianCalendar;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.faces.view.facelets.FaceletContext;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;

import static org.mockito.Matchers.anyString;

import org.mockito.Mockito;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.primefaces.context.ApplicationContext;
import org.primefaces.context.RequestContext;

/**
 * ProductPolicyInstance.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/05/2016 15:21:53
 *
 */
public final class ProductPolicyInstance {

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer ejbContainer;

    private ProductEjb productEjb;

    private PolicyInstanceEjb pInstanceEjb;

    private ProductPolicyInstanceEjb pPIEjb;

    private ProductPolicyInstanceBean pPInstance;

    private PolicyEjb policyEjb;

    private static NexusServiceEjb nexus;

    private final String version;

    private ProductPolicyInstaceDetail pPDetail;

    private ProductDetail pDetail;

    private PolicyInstanceDetail pIDetail;
    
    private RollManager rollManager;

    /**
     *
     * @param container
     * @param version
     * @param nexus
     */
    public ProductPolicyInstance(final EJBContainer container, final String version, final NexusServiceEjb nexus) {
        ProductPolicyInstance.ejbContainer = container;
        this.version = version;
        ProductPolicyInstance.nexus = nexus;
        this.init();
    }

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

        pPDetail = new ProductPolicyInstaceDetail();
        pPDetail.setIdProductPolicyInstance(201623);
        pPDetail.setIdProduct(1);
        pPDetail.setIdPolicyInstance(1);
        pPDetail.setOrderType("SELL");

        pDetail = new ProductDetail();
        pDetail.setIdProduct(956);

        pIDetail = new PolicyInstanceDetail();
        pIDetail.setIdPolicyInstance(1);

        success();
        fail();
    }

    public void success() {
        pPInstance = new ProductPolicyInstanceBean();
        pPInstance.setProductEjb(productEjb);
        pPInstance.setPolicyInstanceEjb(pInstanceEjb);
        pPInstance.setProductPolicyInstanceEjb(pPIEjb);
        pPInstance.setNexusServiceEjb(nexus);

        pPInstance.setCurrentTransactionId("448a4facc3514b0790ae");
        pPInstance.setCurrentUser("gary.gonzalez");
        pPInstance.setCurrentIt("254");
        
        
        rollManager = new RollManager();   
        
        pPInstance.setRollManager(rollManager);

        pPInstance.init();

        pPInstance.setStaticProductObject(false, null);

        pPInstance.setIdProductPolicyInstance(pPDetail.getIdProductPolicyInstance());
        pPInstance.setIdProduct(pPDetail.getIdProduct());
        pPInstance.setIdPolicyInstance(pPDetail.getIdPolicyInstance());
        pPInstance.setOrderType(EnumAction.SELL);
        pPInstance.setProduct(pDetail);
        pPInstance.setPolicyInstance(pIDetail);

        pPInstance.setIsEditable(false);

        pPInstance.insertProductPolicyInstance(String.valueOf(pPDetail.getIdProductPolicyInstance()),
                new Date(), new Date(), 0L, EnumAction.SELL);

        pPInstance.refreshProductPolicyInstanceBean("refresh");

        pPInstance.setIsEditable(true);

        pPInstance.setProduct(pDetail);
        pPInstance.setPolicyInstance(pIDetail);

        pPInstance.insertProductPolicyInstance(String.valueOf(pPDetail.getIdProductPolicyInstance()),
                new Date(), new Date(), 0L, EnumAction.SELL);

        pPInstance.refreshProductPolicyInstanceBean("refresh");

        pPInstance.setIdProductPolicyInstanceDelete(pPDetail.getIdProductPolicyInstance());

        pPInstance.updateProductPolicyInstance(pPDetail);

        pPInstance.deleteProductPolicyInstance();

        pPInstance.setStaticProductObject(true, pDetail);

        pPInstance.setStaticProductObject(true, null);
        try {
            pPInstance.convertGregorianToDate(DatatypeFactory.newInstance().newXMLGregorianCalendar(new GregorianCalendar()));
        } catch (DatatypeConfigurationException ex) {
            Logger.getLogger(ProductPolicyInstance.class.getName()).log(Level.SEVERE, null, ex);
        }
        pPInstance.showPanel();

    }

    public void fail() {
        pPInstance = new ProductPolicyInstanceBean();
        pPInstance.setProductEjb(productEjb);
        pPInstance.setPolicyInstanceEjb(pInstanceEjb);
        pPInstance.setProductPolicyInstanceEjb(pPIEjb);
        pPInstance.setNexusServiceEjb(nexus);

        
        rollManager = new RollManager();    
        
        pPInstance.setRollManager(rollManager);
        pPInstance.init();

        pPInstance.setProduct(pDetail);
        pPInstance.setPolicyInstance(pIDetail);

        pPInstance.setIsEditable(false);
        pPInstance.insertProductPolicyInstance(null, new Date(), new Date(), null, EnumAction.ACTIVATE);
        pPInstance.insertProductPolicyInstance(null, null, null, null, EnumAction.ACTIVATE);

        pPInstance.setIsEditable(true);
        pPInstance.setProduct(pDetail);
        pPInstance.setPolicyInstance(pIDetail);
        pPInstance.insertProductPolicyInstance(null, new Date(), new Date(), null, EnumAction.ACTIVATE);
        pPInstance.insertProductPolicyInstance(null, null, null, null, EnumAction.ACTIVATE);

        pPInstance.deleteProductPolicyInstance();

    }

    public void init() {
        try {
            productEjb = (ProductEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductEjb!hn.com.tigo.josm.service.consumer.ejb.ProductEjb");
            pInstanceEjb = (PolicyInstanceEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/PolicyInstanceEjb!hn.com.tigo.josm.service.consumer.ejb.PolicyInstanceEjb");
            pPIEjb = (ProductPolicyInstanceEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductPolicyInstanceEjb!hn.com.tigo.josm.service.consumer.ejb.ProductPolicyInstanceEjb");
            policyEjb = (PolicyEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/PolicyEjb!hn.com.tigo.josm.service.consumer.ejb.PolicyEjb");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

}
