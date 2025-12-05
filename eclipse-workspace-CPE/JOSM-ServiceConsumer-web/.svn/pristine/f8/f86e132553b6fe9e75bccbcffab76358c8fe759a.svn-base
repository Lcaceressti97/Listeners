/**
 * Message.java
 * hn.com.tigo.service.consumer.test
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

import java.util.HashMap;
import java.util.Map;

import hn.com.tigo.component.messagebundlepageresponse.v1.MessageBundleDetail;
import hn.com.tigo.josm.service.consumer.bean.MessageBean;
import hn.com.tigo.josm.service.consumer.ejb.MessageBundleEjb;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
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
public final class Message {

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer ejbContainer;

    private MessageBundleEjb messageEjb;

    private MessageBean message;
    
    private RollManager rollManager;

    private static NexusServiceEjb nexus;

    private final String version;

    private MessageBundleDetail mDetail;

    /**
     *
     * @param container
     * @param version
     * @param nexus
     */
    public Message(final EJBContainer container, final String version, final NexusServiceEjb nexus) {
        Message.ejbContainer = container;
        this.version = version;
        Message.nexus = nexus;        
        this.init();
    }

    public void executeTests() {

        mDetail = new MessageBundleDetail();
        mDetail.setIdMessage(989898L);
        mDetail.setMessageText("test from junit web");
        mDetail.setMessageFrom("911");
    
        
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

    public void success() {
        message = new MessageBean();
        message.setMessageEjb(messageEjb);
        message.setNexusServiceEjb(nexus);
        
        rollManager = new RollManager();    
        message.setRollManager(rollManager);

        message.setCurrentTransactionId("3d4cd8dd589e4b30b496");
        message.setCurrentUser("gary.gonzalez");
        message.setCurrentIt("254");

        message.init();
        message.setIdMessage(mDetail.getIdMessage());
        message.setMessageText(mDetail.getMessageText());
        message.setMessageFrom(mDetail.getMessageFrom());
        message.getIdMessage();
        message.getMessageText();
        message.getMessageFrom();
        message.setMessagesFiltered(message.getMessages());
        message.getMessagesFiltered();
        message.saveMessage();
        message.getIsEdition();
        message.setEdition(true);

        mDetail.setMessageFrom("test again");
        message.updateMessageDetails(mDetail);
        message.saveMessage();
        message.setIdMessageDelete(mDetail.getIdMessage());
        message.deleteMessage();

    }

    public void fail() {
        message = new MessageBean();
        message.setMessageEjb(messageEjb);
        message.setNexusServiceEjb(nexus);
        
        rollManager = new RollManager();    
        message.setRollManager(rollManager);

        message.init();

        message.setIdMessage(null);
        message.saveMessage();
        message.setIdMessageDelete(0L);
        message.deleteMessage();

    }

    public void init() {
        try {
            messageEjb = (MessageBundleEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/MessageBundleEjb!hn.com.tigo.josm.service.consumer.ejb.MessageBundleEjb");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

}
