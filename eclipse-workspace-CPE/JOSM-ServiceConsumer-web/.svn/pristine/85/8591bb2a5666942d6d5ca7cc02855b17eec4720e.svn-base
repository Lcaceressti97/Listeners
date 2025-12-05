/**
 * Message.java
 * hn.com.tigo.service.consumer.test
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

import java.util.HashMap;
import java.util.Map;

import hn.com.tigo.component.policyinstancepageresponse.v1.PolicyInstanceDetail;
import hn.com.tigo.component.policypageresponse.v1.PolicyDetail;
import hn.com.tigo.josm.service.consumer.bean.PolicyInstanceBean;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyEjb;
import hn.com.tigo.josm.service.consumer.ejb.PolicyInstanceEjb;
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
 * PolicyInstance.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/05/2016 15:21:53
 *
 */
public final class PolicyInstance {

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer ejbContainer;

    private PolicyEjb policyEjb;

    private PolicyInstanceEjb pInstanceEjb;

    private PolicyInstanceBean pInstance;

    private static NexusServiceEjb nexus;

    private final String version;

    private PolicyInstanceDetail pDetail;

    private PolicyDetail polDetail;
    
    private RollManager rollManager;

    /**
     *
     * @param container
     * @param version
     * @param nexus
     */
    public PolicyInstance(final EJBContainer container, final String version, final NexusServiceEjb nexus) {
        PolicyInstance.ejbContainer = container;
        this.version = version;
        PolicyInstance.nexus = nexus;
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

        pDetail = new PolicyInstanceDetail();
        pDetail.setIdPolicyInstance(9899989);
        pDetail.setIdPolicy(9800989);
        pDetail.setNamePolicyInstance("test policy instance");

        polDetail = new PolicyDetail();
        polDetail.setIdPolicy(1);
        polDetail.setNamePolicy("Test");
        polDetail.setJndiPolicy("Test");
        polDetail.setAllOrNothingPolicy(true);

        success();
        fail();
    }

    public void success() {
        pInstance = new PolicyInstanceBean();
        pInstance.setNexusServiceEjb(nexus);
        pInstance.setPolicyEjb(policyEjb);
        pInstance.setPolicyInstanceEjb(pInstanceEjb);

        pInstance.setCurrentTransactionId("448a4facc3514b0790ae");
        pInstance.setCurrentUser("gary.gonzalez");
        pInstance.setCurrentIt("254");
        
        rollManager = new RollManager();    
        
        pInstance.setRollManager(rollManager);

        pInstance.init();

        pInstance.setPolicyInstanceDetailObject(polDetail);

        pInstance.setIdPolicyInstance(pDetail.getIdPolicyInstance());
        pInstance.setIdPolicy(pDetail.getIdPolicy());
        pInstance.setName(pDetail.getNamePolicyInstance());
        pInstance.getIdPolicyInstanceDelete();
        pInstance.getIdPolicy();
        pInstance.getName();
        pInstance.getPolicyInstanceDetailObject();
        pInstance.setPolicyInstanceDetailFilter(pInstance.getPolicyInstanceDetail());

        pInstance.setIsEditable(false);

        pInstance.insertPolicyInstance();

        pDetail.setNamePolicy("test");

        pInstance.setIsEditable(true);

        pInstance.updatePolicyInstance(pDetail);

        pInstance.setIsFromParent(true);
        pInstance.getIsFromParent();

        pInstance.setPolicyInstanceDetailObject(polDetail);
        pInstance.insertPolicyInstance();

        pInstance.setIdPolicyInstanceDelete(pDetail.getIdPolicyInstance());

        pInstance.deletePolicyInstance();
    }

    public void fail() {
        pInstance = new PolicyInstanceBean();
        pInstance.setNexusServiceEjb(nexus);
        pInstance.setPolicyEjb(policyEjb);
        pInstance.setPolicyInstanceEjb(pInstanceEjb);

        rollManager = new RollManager(); 
        pInstance.setRollManager(rollManager);
        pInstance.init();

        polDetail.setIdPolicy(0);
        pInstance.setPolicyInstanceDetailObject(polDetail);
        pInstance.insertPolicyInstance();

        polDetail.setIdPolicy(-1);
        pInstance.setPolicyInstanceDetailObject(polDetail);
        pInstance.setIsEditable(true);
        pInstance.insertPolicyInstance();

        pInstance.deletePolicyInstance();

    }

    public void init() {
        try {
            policyEjb = (PolicyEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/PolicyEjb!hn.com.tigo.josm.service.consumer.ejb.PolicyEjb");
            pInstanceEjb = (PolicyInstanceEjb) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/PolicyInstanceEjb!hn.com.tigo.josm.service.consumer.ejb.PolicyInstanceEjb");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

}
