/**
 * Message.java
 * hn.com.tigo.service.consumer.test
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

import java.util.HashMap;
import java.util.Map;

import hn.com.tigo.component.productfamilypagedresponse.ProductFamilyDetail;
import hn.com.tigo.component.productpageresponse.v1.ProductDetail;
import hn.com.tigo.josm.service.consumer.bean.ProductBean;
import hn.com.tigo.josm.service.consumer.ejb.DataTransferEJB;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductBpmVersionEJB;
import hn.com.tigo.josm.service.consumer.ejb.ProductEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductFamilyEjb;
import hn.com.tigo.josm.service.consumer.utils.RollManager;

import javax.ejb.embeddable.EJBContainer;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.view.facelets.FaceletContext;
import javax.naming.NamingException;

import static org.mockito.Matchers.anyString;

import org.mockito.Mockito;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.primefaces.context.ApplicationContext;
import org.primefaces.context.RequestContext;

/**
 * Product.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/05/2016 15:21:53
 *
 */
public final class Product {

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer ejbContainer;

    private ProductEjb productEjb;

    private ProductFamilyEjb pFEjb;

    /**
     * The EJB that consumes the services of the data transfer service
     */
    private DataTransferEJB dataTransferEjb;

    /**
     * The EJB that consumes the services of product bpm version
     */
    private ProductBpmVersionEJB PBVersionEjb;

    private ProductBean pBean;

    private static NexusServiceEjb nexus;

    private final String version;

    private ProductDetail pDetail;

    private ProductFamilyDetail pFDetail;
    
    private RollManager rollManager;

    /**
     *
     * @param container
     * @param version
     * @param nexus
     */
    public Product(final EJBContainer container, final String version, final NexusServiceEjb nexus) {
        Product.ejbContainer = container;
        this.version = version;
        Product.nexus = nexus;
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

        pDetail = new ProductDetail();
        pDetail.setIdProduct(961);
        pDetail.setNameProduct("test junit web");
        pDetail.setDescriptionProduct("---");
        pDetail.setIdProductFamily(2);

        pFDetail = new ProductFamilyDetail();
        pFDetail.setIdProductFamily(2);
        pFDetail.setNameProductFamily("Test Family");
        pFDetail.setDescriptionProductFamily("");

        success();
        fail();
    }

    public void success() {
        pBean = new ProductBean();

        
        
    	rollManager = new RollManager(); 
        pBean.setRollManager(rollManager);
        
        pBean.setProductEjb(productEjb);
        pBean.setpFamilyEjb(pFEjb);
        pBean.setNexusServiceEjb(nexus);
        pBean.setDataTransferEjb(dataTransferEjb);
        pBean.setpBVersionEjb(PBVersionEjb);

        pBean.setCurrentTransactionId("22");
        pBean.setCurrentUser("CPE_User");
        pBean.setProductFamilySelected(pFDetail);
        pBean.refreshProductBean(false, "search");

        pBean.setIdProduct(pDetail.getIdProduct());
        pBean.setName(pDetail.getNameProduct());
        pBean.setDescription(pDetail.getDescriptionProduct());

        pBean.setIsEdit(false);

        pBean.saveProduct();
        pBean.updateProductDetail(pDetail);

        pBean.loadOrderTypes(pDetail.getIdProductFamily());

        pBean.setIsEdit(true);
        pBean.saveProduct();

        pBean.setIdProductDelete(pDetail.getIdProduct());

        pBean.deleteProduct();

        pBean.setStaticProductFamilyObject(true, pFDetail);

        ProductDetail productDetail = new ProductDetail();
        productDetail.setIdProduct(1);
        productDetail.setNameProduct("BB 1 D\u00EDa");
        productDetail.setDescriptionProduct("BlackBerry 1 d\u00EDa");
        productDetail.setIdProductFamily(1);

        pBean.setSelectedOrderType("TRANSFER");
        pBean.setIdProductToExport(productDetail.getIdProduct());
        pBean.executeExport();

        ProductFamilyDetail p = new ProductFamilyDetail();
        p.setIdProductFamily(0);
        pBean.setProductFamilySelected(p);
        pBean.setSearchByFamily(false);
        pBean.setIsStaticProductFamily(false);
       
        pBean.refreshProductBean(false, "refresh");
        pBean.setStaticProductFamilyObject(true, null);

    }

    public void fail() {
        pBean = new ProductBean();

    	rollManager = new RollManager(); 
        pBean.setRollManager(rollManager);
        
        pBean.setProductEjb(productEjb);
        pBean.setpFamilyEjb(pFEjb);
        pBean.setNexusServiceEjb(nexus);
        pBean.setDataTransferEjb(dataTransferEjb);
        pBean.setpBVersionEjb(PBVersionEjb);

        pBean.init();
        pBean.setStaticProductFamilyObject(false, null);

        pBean.setIsEdit(false);
        pBean.setProductFamilySelected(pFDetail);

        pBean.saveProduct();

        pBean.setProductFamilySelected(pFDetail);
        pBean.setIsEdit(true);
        pBean.saveProduct();
        pBean.loadOrderTypes(pDetail.getIdProductFamily());
        pBean.deleteProduct();

    }

    public void init() {
        try {
            productEjb = (ProductEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductEjb!hn.com.tigo.josm.service.consumer.ejb.ProductEjb");
            pFEjb = (ProductFamilyEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductFamilyEjb!hn.com.tigo.josm.service.consumer.ejb.ProductFamilyEjb");
            dataTransferEjb = (DataTransferEJB) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/DataTransferEJB!hn.com.tigo.josm.service.consumer.ejb.DataTransferEJB");
            PBVersionEjb = (ProductBpmVersionEJB) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductBpmVersionEJB!hn.com.tigo.josm.service.consumer.ejb.ProductBpmVersionEJB");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

}
