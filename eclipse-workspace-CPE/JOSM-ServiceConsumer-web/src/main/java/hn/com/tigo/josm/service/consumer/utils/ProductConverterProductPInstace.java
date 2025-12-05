/**
 * ProductConverter.java
 * hn.com.tigo.josm.service.consumer.dto
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.service.consumer.utils;

import hn.com.tigo.component.productpageresponse.v1.ProductDetail;
import hn.com.tigo.josm.service.consumer.bean.ProductPolicyInstanceBean;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.ConverterException;
import javax.faces.convert.FacesConverter;

/**
 * Converts the value of the xhtml list to an object and to a string when
 * needed.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 19/04/2016 13:26:14
 *
 */
@FacesConverter("productConverterProductPolicyInstance")
public class ProductConverterProductPInstace implements Converter {

    /**
     * Gets the object.
     *
     * @param fc the current context
     * @param uic the UI component
     * @param value the String value of the list.
     * @return the object
     */
    @Override
    public Object getAsObject(final FacesContext fc, final UIComponent uic, final String value) {
        if (value != null && value.trim().length() > 0) {
            try {

                final ProductPolicyInstanceBean service = (ProductPolicyInstanceBean) fc.getApplication()
                        .evaluateExpressionGet(fc, "#{productPolicyInstanceBean}", ProductPolicyInstanceBean.class);
                if (service != null) {
                    return service.getProductMap().get(Long.valueOf(value));
                } else {
                    return null;
                }

            } catch (NumberFormatException e) {
                throw new ConverterException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "Conversion Error", "Not a valid product."));
            }
        } else {
            return null;
        }
    }

    /**
     * Gets the String representation of the object.
     *
     * @param fc the current context
     * @param uic the ui component
     * @param obj5 the object
     * @return the String
     */
    @Override
    public String getAsString(final FacesContext fc, final UIComponent uic, final Object obj5) {
        if (obj5 != null) {
            return String.valueOf(((ProductDetail) obj5).getIdProduct());
        } else {
            return null;
        }
    }
}
