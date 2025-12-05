/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.service.consumer.test;

import hn.com.tigo.josm.service.consumer.bean.DataTransferBean;
import hn.com.tigo.josm.service.consumer.ejb.DataTransferEJB;
import hn.com.tigo.josm.service.consumer.ejb.NexusServiceEjb;
import hn.com.tigo.josm.service.consumer.model.DataTransferModel;
import hn.com.tigo.josm.service.consumer.utils.RollManager;
import hn.com.tigo.josm.service.consumer.utils.UtilServices;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
 * DataTransfer.java.
 *
 * @author Gary González Zepeda
 * @version 1.0
 * @since 04/05/2016 15:21:53
 *
 */
public final class DataTransfer {

    /**
     * ID constant.
     */
    public static final Integer ID_1 = 266;

    /**
     * ID constant.
     */
    public static final Integer ID_2 = 358;

    /**
     * ID constant.
     */
    public static final Integer ID_3 = 267;

    /**
     * Attribute that determine the EJB container.
     */
    private static EJBContainer ejbContainer;

    /**
     * Attribute that defines the NexusServiceEjb.
     */
    private static NexusServiceEjb nexus;

    /**
     * Attribute that defines the MAVEN version.
     */
    private final String version;

    /**
     * Attribute that defines the BPMN bean.
     */
    private final DataTransferBean dataTransferBean;

    /**
     * The data transfer DataTransfer object.
     */
    private DataTransferModel dataTransferModel;

    /**
     * Defines the DataTransferEJB.
     */
    private DataTransferEJB dataTransferEJB;

    private RollManager rollManager;
    
    /**
     * Initialize the DataTransfer test.
     *
     * @param container
     * @param version
     * @param nexus
     */
    public DataTransfer(final EJBContainer container, final String version, final NexusServiceEjb nexus) {
        this.version = version;
        this.dataTransferBean = new DataTransferBean();
        DataTransfer.ejbContainer = container;
        DataTransfer.nexus = nexus;
        this.init();
    }

    /**
     *
     */
    public void init() {
        try {
            dataTransferEJB = (DataTransferEJB) ejbContainer.getContext().lookup(
                    "java:global/JOSM-ServiceConsumer-ejb" + version + "/DataTransferEJB!hn.com.tigo.josm.service.consumer.ejb.DataTransferEJB");
        } catch (NamingException e) {
            e.printStackTrace();
        }
    }

    /**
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
        UtilServices.convertGregorianToString(null);
        UtilServices.addMessage(context, "15", "", "ORA-00001", null, null);
        UtilServices.addMessage(context, "904", "", "aaa '50' bbb", null, null);
    }

    public void success() {
        dataTransferBean.setNexusServiceEjb(nexus);
        dataTransferBean.setDataTransferejb(dataTransferEJB);
        
    	rollManager = new RollManager();    
        dataTransferBean.setRollManager(rollManager);
        
        dataTransferBean.init();

        List<DataTransferModel> list = new ArrayList<>();

        dataTransferModel = new DataTransferModel();
        dataTransferBean.setDataTransferModel(dataTransferModel);
        dataTransferBean.setId(String.valueOf(ID_2));
        dataTransferModel.setIdDataTransfer(ID_2);
        dataTransferModel.setIdProduct(8000000);
        dataTransferModel.setJasonValue("{a}");
        dataTransferModel.setJasonValueBackUp("{b}");
        dataTransferModel.setOrderType("PURCHASE");
        dataTransferModel.setState("O");
        dataTransferBean.init();
        list.add(dataTransferModel);
        dataTransferBean.getJSONValues(dataTransferModel);
        dataTransferBean.processAction(dataTransferModel);

        dataTransferModel = new DataTransferModel();
        dataTransferBean.setDataTransferModel(dataTransferModel);
        dataTransferBean.setId(String.valueOf(ID_1));
        dataTransferModel.setIdDataTransfer(ID_1);
        dataTransferModel.setIdProduct(8000000);
        dataTransferModel.setJasonValue("{a}");
        dataTransferModel.setJasonValueBackUp("{b}");
        dataTransferModel.setOrderType("PURCHASE");
        dataTransferModel.setState("C");
        dataTransferBean.init();
        list.add(dataTransferModel);
        dataTransferBean.processAction(dataTransferModel);
        dataTransferBean.processPass();

        dataTransferModel = new DataTransferModel();
        dataTransferBean.setDataTransferModel(dataTransferModel);
        dataTransferBean.setId(String.valueOf(ID_3));
        dataTransferModel.setIdDataTransfer(ID_3);
        dataTransferModel.setIdProduct(8000000);
        dataTransferModel.setJasonValue("{a}");
        dataTransferModel.setJasonValueBackUp("{b}");
        dataTransferModel.setOrderType("PURCHASE");
        dataTransferModel.setState("I");
        dataTransferBean.init();
        list.add(dataTransferModel);
        dataTransferBean.processAction(dataTransferModel);
        dataTransferBean.processRollback();

        dataTransferBean.setList(list);

        dataTransferBean.handleClose();

        dataTransferBean.getOrderTypeMap();
        dataTransferBean.getDataTransferModel();
        dataTransferBean.getList();
        dataTransferBean.getId();
        dataTransferBean.getDataTransferejb();
        dataTransferBean.getNexusServiceEjb();

        dataTransferBean.init();
    }

    public void fail() {
        dataTransferBean.setNexusServiceEjb(nexus);
        dataTransferBean.setDataTransferejb(dataTransferEJB);

        dataTransferModel = new DataTransferModel();
        dataTransferBean.setCurrentUser("gary.gonzalez");
        dataTransferBean.setId("1000");
        
        
    	rollManager = new RollManager();    
        dataTransferBean.setRollManager(rollManager);
        dataTransferBean.init();
        dataTransferBean.processPass();
        dataTransferBean.processRollback();
    }
}
