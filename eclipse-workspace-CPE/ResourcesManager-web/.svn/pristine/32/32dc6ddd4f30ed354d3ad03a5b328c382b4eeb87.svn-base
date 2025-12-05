package com.millicom.rm.web.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

import com.millicom.rm.api.dto.Export;

/**
 * @author stefanini
 *
 */
@FacesConverter(value = "exportConverter")
public class ExportConverter implements Converter{

	/* (non-Javadoc)
	 * @see javax.faces.convert.Converter#getAsObject(javax.faces.context.FacesContext, javax.faces.component.UIComponent, java.lang.String)
	 */
	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {

		Export export = new Export();
		
		String [] cadenaToString = value.split("\\|");
		
		if(cadenaToString.length > 4){
			export.setClassName(cadenaToString[0]);
			export.setFieldNameBase(cadenaToString[1]);	
			export.setLabel(cadenaToString[2]);
			if(!"-".equals(cadenaToString[3])){				
				export.setColumnOrder(new Integer(cadenaToString[3]));
			}
			export.setFieldNameForeigner(cadenaToString[4]);
		}else{
			export.setClassName(cadenaToString[0]);
			export.setFieldNameBase(cadenaToString[1]);	
			export.setLabel(cadenaToString[2]);
			if(!"-".equals(cadenaToString[3])){				
				export.setColumnOrder(new Integer(cadenaToString[3]));
			}
		}
		
		return export;
	}

	/* (non-Javadoc)
	 * @see javax.faces.convert.Converter#getAsString(javax.faces.context.FacesContext, javax.faces.component.UIComponent, java.lang.Object)
	 */
	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		Export export = (Export)value;
		
		return export.toString();
	}
}


