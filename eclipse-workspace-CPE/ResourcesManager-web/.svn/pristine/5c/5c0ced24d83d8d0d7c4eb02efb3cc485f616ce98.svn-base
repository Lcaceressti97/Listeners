package com.millicom.rm.web.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

import com.millicom.rm.api.enums.EnumMaterialStatus;

@FacesConverter(value = "enumMaterialStatusConverter")
public class EnumMaterialStatusConverter implements Converter {

	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String label) {

		return EnumMaterialStatus.stringToObject(label);

	}

	@Override
	public String getAsString(FacesContext context, UIComponent component, Object obj) {
		return ((EnumMaterialStatus) obj).getLabel();

	}
}