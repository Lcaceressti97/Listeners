/**
 * Message.java
 * hn.com.tigo.service.consumer.test
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

import java.util.HashMap;
import java.util.Map;

import hn.com.tigo.component.productfamilypagedresponse.ProductFamilyDetail;
import hn.com.tigo.josm.service.consumer.bean.ProductFamilyBean;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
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
 * ProductFamily.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/05/2016 15:21:53
 *
 */
public final class ProductFamily {

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer ejbContainer;

    private ProductFamilyEjb pFEjb;

    private ProductFamilyBean pBean;

    private static NexusServiceEjb nexus;

    private final String version;

    private ProductFamilyDetail pFDetail;
    
    private RollManager rollManager;

    /**
     *
     * @param container
     * @param version
     * @param nexus
     */
    public ProductFamily(final EJBContainer container, final String version, final NexusServiceEjb nexus) {
        ProductFamily.ejbContainer = container;
        this.version = version;
        ProductFamily.nexus = nexus;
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

        pFDetail = new ProductFamilyDetail();
        pFDetail.setIdProductFamily(980098);
        pFDetail.setNameProductFamily("test junit web");
        pFDetail.setDescriptionProductFamily("...");

        success();
        fail();
    }

    public void success() {
        pBean = new ProductFamilyBean();
        pBean.setProdcutFamilyEjb(pFEjb);
        pBean.setNexusServiceEjb(nexus);

        pBean.setCurrentTransactionId("448a4facc3514b0790ae");
        pBean.setCurrentUser("gary.gonzalez");
        pBean.setCurrentIt("254");

        rollManager = new RollManager(); 
        
        pBean.setRollManager(rollManager);
        pBean.init();

        pBean.setIdProductFamily(pFDetail.getIdProductFamily());
        pBean.setName(pFDetail.getNameProductFamily());
        pBean.setDescription(pFDetail.getDescriptionProductFamily());

        pBean.setIsEditable(false);

        pBean.insertProductFamily(String.valueOf(pBean.getIdProductFamily()),
                pBean.getName(), pBean.getDescription());

        pBean.setIsEditable(true);

        pBean.setIdProductFamily(pFDetail.getIdProductFamily());
        pBean.setName(pFDetail.getNameProductFamily());
        pBean.setDescription(pFDetail.getDescriptionProductFamily());

        pBean.insertProductFamily(String.valueOf(pBean.getIdProductFamily()),
                pBean.getName(), pBean.getDescription());

        pBean.setIdproductFamiliyDelete(pFDetail.getIdProductFamily());

        pBean.deleteProductFamily();

    }

    public void fail() {
        pBean = new ProductFamilyBean();
        pBean.setProdcutFamilyEjb(pFEjb);
        pBean.setNexusServiceEjb(nexus);

        rollManager = new RollManager();    
        
        pBean.setRollManager(rollManager);
        pBean.init();

        pBean.setIsEditable(false);
        pBean.insertProductFamily(null, null, null);

        pBean.setIsEditable(true);
        pBean.insertProductFamily(null, null, null);

        pBean.deleteProductFamily();

    }

    public void init() {
        try {
            pFEjb = (ProductFamilyEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ProductFamilyEjb!hn.com.tigo.josm.service.consumer.ejb.ProductFamilyEjb");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

}
