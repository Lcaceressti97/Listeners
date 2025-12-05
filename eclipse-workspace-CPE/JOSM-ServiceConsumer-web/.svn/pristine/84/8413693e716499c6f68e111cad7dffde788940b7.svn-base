/**
 * Message.java
 * hn.com.tigo.service.consumer.test
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

import java.util.HashMap;
import java.util.Map;

import hn.com.tigo.component.parampagedresponse.v1.ParamDetail;
import hn.com.tigo.josm.service.consumer.bean.ParamBean;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.ParamEjb;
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
 * Message.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/05/2016 15:21:53
 *
 */
public final class Param {

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer ejbContainer;

    private ParamEjb paramEjb;

    private ParamBean param;

    private static NexusServiceEjb nexus;

    private final String version;

    private ParamDetail pDetail;
    
    private RollManager rollManager;

    /**
     *
     * @param container
     * @param version
     * @param nexus
     */
    public Param(final EJBContainer container, final String version, final NexusServiceEjb nexus) {
        Param.ejbContainer = container;
        this.version = version;
        Param.nexus = nexus;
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

        pDetail = new ParamDetail();
        pDetail.setIdParam(989898);
        pDetail.setNameParam("test param from junit");
        pDetail.setValue("test from junit");
        pDetail.setDataSource("C");

        success();
        fail();
    }

    public void success() {
        param = new ParamBean();
        param.setParamEjb(paramEjb);
        param.setNexusServiceEjb(nexus);

        param.setCurrentTransactionId("448a4facc3514b0790ae");
        param.setCurrentUser("gary.gonzalez");
        param.setCurrentIt("254");
        
        rollManager = new RollManager();    
        
        param.setRollManager(rollManager);
        

        param.init();

        param.setIdParam(pDetail.getIdParam());
        param.setNameParam(pDetail.getNameParam());
        param.setDatasource(pDetail.getDataSource());
        param.setValueParam(pDetail.getValue());

        param.saveParam();

        param.setIsEdit(true);

        pDetail.setValue("test junit 2");

        param.updateParamDetail(pDetail);

        param.saveParam();

        param.setIdParamDelete(pDetail.getIdParam());

        param.deleteParam();

    }

    public void fail() {
        param = new ParamBean();
        param.setParamEjb(paramEjb);
        param.setNexusServiceEjb(nexus);

        rollManager = new RollManager();   
        
        param.setRollManager(rollManager);
        
        param.init();

        param.saveParam();
        param.setIsEdit(true);

        param.saveParam();
        param.deleteParam();

        pDetail.setIdParam(1234567);
        pDetail.setNameParam("test param from junit");
        pDetail.setValue("test from junit");
        pDetail.setDataSource("PC");
        param.saveParam();
        param.deleteParam();
        
        pDetail.setIdParam(1234567);
        pDetail.setNameParam("test param from junit");
        pDetail.setValue("");
        pDetail.setDataSource("C");
        param.saveParam();
        param.deleteParam();

    }

    public void init() {
        try {
            paramEjb = (ParamEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/ParamEjb!hn.com.tigo.josm.service.consumer.ejb.ParamEjb");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

}
