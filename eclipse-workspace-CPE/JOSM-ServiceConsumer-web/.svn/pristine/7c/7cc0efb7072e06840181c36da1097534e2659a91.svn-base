/**
 * Message.java
 * hn.com.tigo.service.consumer.test
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

import java.util.HashMap;
import java.util.Map;

import hn.com.tigo.component.policypageresponse.v1.PolicyDetail;
import hn.com.tigo.josm.service.consumer.bean.PolicyBean;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyEjb;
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
 * Policy.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/05/2016 15:21:53
 *
 */
public final class Policy {

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer ejbContainer;

    private PolicyEjb policyEjb;

    private PolicyBean policy;

    private static NexusServiceEjb nexus;

    private final String version;

    private PolicyDetail pDetail;
    
    private RollManager rollManager;

    /**
     *
     * @param container
     * @param version
     * @param nexus
     */
    public Policy(final EJBContainer container, final String version, final NexusServiceEjb nexus) {
        Policy.ejbContainer = container;
        this.version = version;
        Policy.nexus = nexus;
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

        pDetail = new PolicyDetail();
        pDetail.setIdPolicy(980098);
        pDetail.setNamePolicy("test policy from junit");
        pDetail.setJndiPolicy("----");
        pDetail.setAllOrNothingPolicy(true);

        success();
        fail();
    }

    public void success() {
        policy = new PolicyBean();
        policy.setPolicyEjb(policyEjb);
        policy.setNexusServiceEjb(nexus);

        policy.setCurrentTransactionId("448a4facc3514b0790ae");
        policy.setCurrentUser("gary.gonzalez");
        policy.setCurrentIt("254");

        rollManager = new RollManager();  
        policy.setRollManager(rollManager);
        
        policy.init();

        policy.setIdPolicy(pDetail.getIdPolicy());
        policy.setName(pDetail.getNamePolicy());
        policy.setJndi(pDetail.getJndiPolicy());
        policy.setAllOrNothingBool(pDetail.isAllOrNothingPolicy());

        policy.setIsEditable(false);
        policy.insertPolicy(pDetail.getIdPolicy(), pDetail.getNamePolicy(), pDetail.getJndiPolicy(), false);

        policy.setIsEditable(true);
        policy.updatePolicy(pDetail);
        policy.insertPolicy(pDetail.getIdPolicy(), pDetail.getNamePolicy(), pDetail.getJndiPolicy(), false);

        policy.setIdPolicyDelete(pDetail.getIdPolicy());

        policy.deletePolicy();

    }

    public void fail() {
        policy = new PolicyBean();
        policy.setPolicyEjb(policyEjb);
        policy.setNexusServiceEjb(nexus);

        rollManager = new RollManager();    
        policy.setRollManager(rollManager);
        policy.init();

        policy.insertPolicy(null, null, null, false);
        policy.setIsEditable(true);
        policy.insertPolicy(null, null, null, false);

        policy.setIdPolicyDelete(0L);
        policy.deletePolicy();

    }

    public void init() {
        try {
            policyEjb = (PolicyEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/PolicyEjb!hn.com.tigo.josm.service.consumer.ejb.PolicyEjb");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

}
