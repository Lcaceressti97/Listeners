/**
 * Message.java
 * hn.com.tigo.service.consumer.test
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import hn.com.tigo.component.parampagedresponse.v1.ParamDetail;
import hn.com.tigo.component.productpageresponse.v1.ProductDetail;
import hn.com.tigo.component.productparampagedresponse.v1.ProductParamDetail;
import hn.com.tigo.josm.service.consumer.bean.ProductParamBean;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ParamEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductParamEjb;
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
 * ProductParam.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/05/2016 15:21:53
 *
 */
public final class ProductParam {

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer ejbContainer;

    private ParamEjb paramEjb;

    private ProductEjb productEjb;

    private ProductParamEjb pPEjb;

    private static NexusServiceEjb nexus;

    private ProductParamBean pParam;

    private final String version;

    private ProductParamDetail pPDetail;

    private ProductDetail pDetail;

    private ParamDetail prDetail;
    
    private RollManager rollManager;

    /**
     *
     * @param container
     * @param version
     * @param nexus
     */
    public ProductParam(EJBContainer container, String version, NexusServiceEjb nexus) {
        ProductParam.ejbContainer = container;
        this.version = version;
        ProductParam.nexus = nexus;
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

        pPDetail = new ProductParamDetail();
        pPDetail.setProductParam(980098);
        pPDetail.setIdParam(980098);
        pPDetail.setIdProduct(BigDecimal.valueOf(956));
        pPDetail.setIsAdditional("0");
        pPDetail.setOrderType("SELL");
        pPDetail.setValue(null);

        pDetail = new ProductDetail();
        pDetail.setIdProduct(3);

        prDetail = new ParamDetail();
        prDetail.setIdParam(1);

        success();
        fail();
    }

    public void success() {
        pParam = new ProductParamBean();
        pParam.setParamEjb(paramEjb);
        pParam.setProductEjb(productEjb);
        pParam.setpParamEjb(pPEjb);
        pParam.setNexusServiceEjb(nexus);

        pParam.setCurrentTransactionId("448a4facc3514b0790ae");
        pParam.setCurrentUser("gary.gonzalez");
        pParam.setCurrentIt("254");
        
        rollManager = new RollManager(); 
        
        pParam.setRollManager(rollManager);

        pParam.init();
        pParam.setStaticProductObject(false, null);
        
        ProductDetail product = new ProductDetail();
        product.setIdProduct(Long.valueOf("208020"));
		pParam.setProduct(product);
        pParam.refreshProductParam(true);

        pParam.setIdProductParam(pPDetail.getProductParam());
        pParam.setProduct(pDetail);
        pParam.setParamSelected(prDetail);
        pParam.setValuePP(pPDetail.getValue());
        pParam.setIsAdditional(pPDetail.getIsAdditional());

        pParam.saveProductParam();

        pParam.setIsEdit(true);

        pPDetail.setIsAdditional("1");
        pParam.updateProductParamDetail(pPDetail);

        pParam.saveProductParam();

        pParam.setIdProductParamDelete(pPDetail.getProductParam());
        pParam.deleteProductParam();

        pParam.setStaticProductObject(true, pDetail);

        pParam.showPanel();
        pParam.init();
        pParam.setStaticProductObject(true, null);
        
        product.setIdProduct(Long.valueOf("208020"));
		pParam.setProduct(product);
        pParam.refreshProductParam(false);

    }

    public void fail() {
        pParam = new ProductParamBean();
        pParam.setParamEjb(paramEjb);
        pParam.setProductEjb(productEjb);
        pParam.setpParamEjb(pPEjb);
        pParam.setNexusServiceEjb(nexus);

        rollManager = new RollManager();    
        
        pParam.setRollManager(rollManager);
        
        pParam.init();
        pParam.setStaticProductObject(false, null);

        ProductParamDetail ppd = new ProductParamDetail();
        ppd.setIdParam(0);

        ProductDetail pd = new ProductDetail();
        pd.setIdProduct(0);

        ParamDetail prd = new ParamDetail();
        prd.setIdParam(0);

        pParam.setIdProductParam(ppd.getProductParam());
        pParam.setProduct(pd);
        pParam.setParamSelected(prd);

        pParam.saveProductParam();

        pParam.setIsEdit(true);
        pParam.saveProductParam();

        ppd.setIdParam(-1);
        pd.setIdProduct(-1);
        prd.setIdParam(-1);
        pParam.setIdProductParam(ppd.getProductParam());
        pParam.setProduct(pd);
        pParam.setParamSelected(prd);
        pParam.saveProductParam();

        pParam.deleteProductParam();

    }

    public void init() {
        try {
            paramEjb = (ParamEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ParamEjb!hn.com.tigo.josm.service.consumer.ejb.ParamEjb");
            productEjb = (ProductEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductEjb!hn.com.tigo.josm.service.consumer.ejb.ProductEjb");
            pPEjb = (ProductParamEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductParamEjb!hn.com.tigo.josm.service.consumer.ejb.ProductParamEjb");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

}
