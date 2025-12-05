/**
 * ContextMocker.java
 * hn.com.tigo.josm.service.consumer.utils
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.service.consumer.test;

/**
 * ContextMocker.java
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 04/05/2016 11:20:37
 *
 */
import javax.faces.context.FacesContext;

import org.mockito.Mockito;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

public abstract class ContextMocker extends FacesContext {

    private ContextMocker() {
    }

    private static final Release RELEASE = new Release();

    private static class Release implements Answer<Void> {

        @Override
        public Void answer(InvocationOnMock invocation) throws Throwable {
            setCurrentInstance(null);
            return null;
        }
    }

    public static FacesContext mockFacesContext() {
        FacesContext context = Mockito.mock(FacesContext.class);
        setCurrentInstance(context);
        Mockito.doAnswer(RELEASE)
                .when(context)
                .release();
        return context;
    }
}
