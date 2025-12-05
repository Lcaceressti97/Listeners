/**
 * Message.java
 * hn.com.tigo.service.consumer.test
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

import static org.mockito.Mockito.mock;

import java.util.HashMap;
import java.util.Map;

import hn.com.tigo.component.messagebundlepageresponse.v1.MessageBundleDetail;
import hn.com.tigo.component.productmessagepageresponse.v1.ProductMessageDetail;
import hn.com.tigo.component.productpageresponse.v1.ProductDetail;
import hn.com.tigo.josm.service.consumer.bean.ProductMessageBean;
import hn.com.tigo.josm.service.consumer.ejb.MessageBundleEjb;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductEjb;
import hn.com.tigo.josm.service.consumer.ejb.ProductMessageEjb;
import hn.com.tigo.josm.service.consumer.utils.RollManager;

import javax.ejb.embeddable.EJBContainer;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.view.facelets.FaceletContext;
import javax.naming.NamingException;

import static org.mockito.Matchers.anyString;

import org.mockito.Mockito;

import static org.mockito.Mockito.when;

import org.primefaces.context.ApplicationContext;
import org.primefaces.context.RequestContext;

/**
 * Message.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/05/2016 15:21:53
 *
 */
public final class ProductMessage {

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer ejbContainer;

    private MessageBundleEjb messageEjb;

    private ProductMessageEjb pMessageEjb;

    private ProductEjb productEjb;

    private ProductMessageBean productMessage;
    
    private RollManager rollManager;

    private static NexusServiceEjb nexus;

    private final String version;

    private ProductMessageDetail pMDetail;

    private MessageBundleDetail mDetail;

    private ProductDetail pDetail;

    /**
     *
     * @param container
     * @param version
     * @param nexus
     */
    public ProductMessage(final EJBContainer container, final String version, final NexusServiceEjb nexus) {
        ProductMessage.ejbContainer = container;
        this.version = version;
        ProductMessage.nexus = nexus;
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
        when(faceletContext.getAttribute(anyString())).thenReturn("JOSM_EXT");

        ApplicationContext applicationContext = Mockito.mock(ApplicationContext.class);
        RequestContext requestContext = RequestContextMocker.mockRequestContext();
        when(requestContext.getApplicationContext()).thenReturn(applicationContext);

        pMDetail = new ProductMessageDetail();
        pMDetail.setIdProductMessage(98989898);
        pMDetail.setIdMessage(980098);
        pMDetail.setIdProduct(956);
        pMDetail.setStartErrorCode(100);
        pMDetail.setEndErrorCode(150);

        pDetail = new ProductDetail();
        pDetail.setIdProduct(956);

        mDetail = new MessageBundleDetail();
        mDetail.setIdMessage(980098);

        success();
        fail();
    }

    public void success() {

        productMessage = new ProductMessageBean();
        productMessage.setMessageEjb(messageEjb);
        productMessage.setProductEjb(productEjb);
        productMessage.setProductMessageEjb(pMessageEjb);
        productMessage.setNexusServiceEjb(nexus);        
        
        productMessage.setCurrentTransactionId("448a4facc3514b0790ae");
        productMessage.setCurrentUser("gary.gonzalez");
        productMessage.setCurrentIt("254");
        
        rollManager = new RollManager(); 
        productMessage.setRollManager(rollManager);
        

        productMessage.init();

        productMessage.setIdProductMessage(pMDetail.getIdProductMessage());
        productMessage.setIdProduct(String.valueOf(pMDetail.getIdProduct()));
        productMessage.setProduct(pDetail);
        productMessage.setMessage(mDetail);
        productMessage.setInitialError(pMDetail.getStartErrorCode());
        productMessage.setFinalError(pMDetail.getEndErrorCode());
        productMessage.setShowPMPanel(true);
        productMessage.setStaticProductObject(false, null);

        productMessage.showPanel();

        productMessage.saveProductMessage();

        pMDetail.setStartErrorCode(14);
        productMessage.setProduct(pDetail);
        productMessage.setMessage(mDetail);

        productMessage.updateProductMessageDetails(pMDetail);

        productMessage.saveProductMessage();

        productMessage.setIdProductMessageDelete(pMDetail.getIdProductMessage());

        productMessage.deleteProductMessage();

        productMessage.init();

        productMessage.setStaticProductObject(true, pDetail);

    }

    public void fail() {
        productMessage = new ProductMessageBean();
        productMessage.setMessageEjb(messageEjb);
        productMessage.setProductEjb(productEjb);
        productMessage.setProductMessageEjb(pMessageEjb);
        productMessage.setNexusServiceEjb(nexus);
        
        
        rollManager = new RollManager();
        productMessage.setRollManager(rollManager);

        productMessage.init();
        productMessage.setStaticProductObject(false, null);

        ProductDetail pd = new ProductDetail();
        pd.setIdProduct(0);
        productMessage.setProduct(pd);

        MessageBundleDetail mbd = new MessageBundleDetail();
        mbd.setIdMessage(0);
        productMessage.setMessage(mbd);

        productMessage.saveProductMessage();

        productMessage.setProduct(pd);
        productMessage.setMessage(mbd);
        productMessage.setEdition(true);
        productMessage.saveProductMessage();

        productMessage.saveProductMessage();

        pd.setIdProduct(-1);
        mbd.setIdMessage(-1);
        productMessage.setProduct(pd);
        productMessage.setMessage(mbd);
        productMessage.setEdition(true);
        productMessage.saveProductMessage();

        productMessage.deleteProductMessage();

    }

    public void init() {
        try {
            messageEjb = (MessageBundleEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/MessageBundleEjb!hn.com.tigo.josm.service.consumer.ejb.MessageBundleEjb");
            pMessageEjb = (ProductMessageEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductMessageEjb!hn.com.tigo.josm.service.consumer.ejb.ProductMessageEjb");
            productEjb = (ProductEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductEjb!hn.com.tigo.josm.service.consumer.ejb.ProductEjb");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

}
