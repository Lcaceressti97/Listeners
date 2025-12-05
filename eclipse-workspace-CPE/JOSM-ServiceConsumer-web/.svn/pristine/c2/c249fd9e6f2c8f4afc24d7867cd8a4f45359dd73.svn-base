/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.service.consumer.test;

import javax.faces.context.FacesContext;
import org.mockito.Mockito;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.primefaces.context.RequestContext;

/**
 * RequestContextMocker.java.
 *
 * @author Gary González Zepeda
 * @version 1.0
 * @since 04/05/2016 11:20:37
 *
 */
public abstract class RequestContextMocker extends RequestContext {

    /**
     *
     */
    private RequestContextMocker() {
    }

    /**
     *
     */
    private static final Release RELEASE = new Release();

    /**
     *
     */
    private static class Release implements Answer<Void> {

        @Override
        public Void answer(InvocationOnMock invocation) throws Throwable {
            setCurrentInstance(null, null);
            return null;
        }
    }

    /**
     * @return requestContext.
     */
    public static RequestContext mockRequestContext() {
        FacesContext context = Mockito.mock(FacesContext.class);
        RequestContext requestContext = Mockito.mock(RequestContext.class);
        setCurrentInstance(requestContext, context);
        Mockito.doAnswer(RELEASE)
                .when(context)
                .release();
        return requestContext;
    }

}
