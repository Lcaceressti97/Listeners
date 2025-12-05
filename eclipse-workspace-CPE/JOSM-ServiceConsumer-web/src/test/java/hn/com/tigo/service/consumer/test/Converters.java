/**
 * Message.java
 * hn.com.tigo.service.consumer.test
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

import java.util.HashMap;
import java.util.Map;

import hn.com.tigo.component.messagebundlepageresponse.v1.MessageBundleDetail;
import hn.com.tigo.component.parampagedresponse.v1.ParamDetail;
import hn.com.tigo.component.policyinstancepageresponse.v1.PolicyInstanceDetail;
import hn.com.tigo.component.policypageresponse.v1.PolicyDetail;
import hn.com.tigo.component.productfamilypagedresponse.ProductFamilyDetail;
import hn.com.tigo.component.productpageresponse.v1.ProductDetail;
import hn.com.tigo.josm.service.consumer.utils.MessageConverter;
import hn.com.tigo.josm.service.consumer.utils.ParamConverter;
import hn.com.tigo.josm.service.consumer.utils.PolicyConverter;
import hn.com.tigo.josm.service.consumer.utils.PolicyInstanceConverter;
import hn.com.tigo.josm.service.consumer.utils.PolicyInstanceUConverter;
import hn.com.tigo.josm.service.consumer.utils.ProductConverter;
import hn.com.tigo.josm.service.consumer.utils.ProductConverterProductPInstace;
import hn.com.tigo.josm.service.consumer.utils.ProductFamilyConverter;
import hn.com.tigo.josm.service.consumer.utils.ProductForPPConverter;
import hn.com.tigo.josm.service.consumer.utils.RollManager;

import javax.ejb.embeddable.EJBContainer;
import javax.faces.application.Application;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import org.mockito.Mockito;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Message.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 19/05/2016 15:21:53
 *
 */
public class Converters {

    /**
     * Attribute that determine the ejb container.
     */
    private static EJBContainer ejbContainer;

    private final MessageConverter mConverter;
    private final ParamConverter pConverter;
    private final PolicyConverter polConverter;
    private final PolicyInstanceConverter polInConverter;
    private final ProductConverter prdConverter;
    private final ProductConverterProductPInstace prdMConverter;
    private final ProductFamilyConverter pFConverter;
    private final ProductForPPConverter prdPPConverter;
    private final PolicyInstanceUConverter polInUConverter;    

    /**     *
     * @param container
     */
    public Converters(final EJBContainer container) {
        Converters.ejbContainer = container;
        this.mConverter = new MessageConverter();
        pConverter = new ParamConverter();
        polConverter = new PolicyConverter();
        polInConverter = new PolicyInstanceConverter();
        prdConverter = new ProductConverter();
        prdMConverter = new ProductConverterProductPInstace();
        pFConverter = new ProductFamilyConverter();
        prdPPConverter = new ProductForPPConverter();
        polInUConverter = new PolicyInstanceUConverter();

    }

    public void executeTests() {

        success();
        fail();
    }

    public void success() {

        Map<String, String> paramMap = new HashMap<>();
        FacesContext context = ContextMocker.mockFacesContext();
        Application app = Mockito.mock(Application.class);
        Map<String, Object> session = new HashMap<>();
        ExternalContext ext = mock(ExternalContext.class);
        when(ext.getSessionMap()).thenReturn(session);
        when(context.getExternalContext()).thenReturn(ext);
        when(ext.getRequestParameterMap()).thenReturn(paramMap);
        when(context.getApplication()).thenReturn(app);

        mConverter.getAsObject(context, null, "1");
        mConverter.getAsString(context, null, new MessageBundleDetail());

        pConverter.getAsObject(context, null, "1");
        pConverter.getAsString(context, null, new ParamDetail());

        polConverter.getAsObject(context, null, "1");
        polConverter.getAsString(context, null, new PolicyDetail());

        polInConverter.getAsObject(context, null, "1");
        polInConverter.getAsString(context, null, new PolicyInstanceDetail());

        prdConverter.getAsObject(context, null, "1");
        prdConverter.getAsString(context, null, new ProductDetail());

        prdMConverter.getAsObject(context, null, "1");
        prdMConverter.getAsString(context, null, new ProductDetail());

        pFConverter.getAsObject(context, null, "1");
        pFConverter.getAsString(context, null, new ProductFamilyDetail());

        prdPPConverter.getAsObject(context, null, "1");
        prdPPConverter.getAsString(context, null, new ProductDetail());

        polInUConverter.getAsObject(context, null, "1");
        polInUConverter.getAsString(context, null, new PolicyDetail());

    }

    public void fail() {
        Map<String, String> paramMap = new HashMap<>();
        FacesContext context = ContextMocker.mockFacesContext();
        Application app = Mockito.mock(Application.class);
        Map<String, Object> session = new HashMap<>();
        ExternalContext ext = mock(ExternalContext.class);
        when(ext.getSessionMap()).thenReturn(session);
        when(context.getExternalContext()).thenReturn(ext);
        when(ext.getRequestParameterMap()).thenReturn(paramMap);
        when(context.getApplication()).thenReturn(app);

        mConverter.getAsObject(context, null, null);
        mConverter.getAsString(context, null, null);

        pConverter.getAsObject(context, null, null);
        pConverter.getAsString(context, null, null);

        polConverter.getAsObject(context, null, null);
        polConverter.getAsString(context, null, null);

        polInConverter.getAsObject(context, null, null);
        polInConverter.getAsString(context, null, null);

        prdConverter.getAsObject(context, null, null);
        prdConverter.getAsString(context, null, null);

        prdMConverter.getAsObject(context, null, null);
        prdMConverter.getAsString(context, null, null);

        pFConverter.getAsObject(context, null, null);
        pFConverter.getAsString(context, null, null);

        prdPPConverter.getAsObject(context, null, null);
        prdPPConverter.getAsString(context, null, null);

        polInUConverter.getAsObject(context, null, null);
        polInUConverter.getAsString(context, null, null);

    }

}
