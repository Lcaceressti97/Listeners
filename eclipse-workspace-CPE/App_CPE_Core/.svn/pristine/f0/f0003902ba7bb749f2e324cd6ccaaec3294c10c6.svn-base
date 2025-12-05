package hn.com.tigo.ocep.event;

import hn.com.tigo.ocep.common.AttributeValuePair;

import java.util.ArrayList;
import java.util.List;

public abstract class AdditionalsParamsEvent {
        
    private List<AttributeValuePair> additionalsParams;
    
    public AdditionalsParamsEvent() {
    	additionalsParams = new ArrayList<AttributeValuePair>();
    }

	public List<AttributeValuePair> getAdditionalsParams() {
		return additionalsParams;
	}

	public void setAdditionalsParams(List<AttributeValuePair> additionalsParams) {
		this.additionalsParams = additionalsParams;
	}
	
	public boolean existParam(String param) {

		final AttributeValuePair avp = new AttributeValuePair();
		avp.setAttribute(param);

		return additionalsParams.contains(avp);
	}
	
	public AttributeValuePair getAttributeValuePair(String param) {

		final AttributeValuePair avp = new AttributeValuePair();
		avp.setAttribute(param);
		final int index = additionalsParams.indexOf(avp);
		
		if (index >= 0) {
			return additionalsParams.get(index);
		}

		return null;
	}
	
	public String getAttributeValue(final String paramName){
		String value = null;
		final AttributeValuePair avp = getAttributeValuePair(paramName);
		if(avp != null){
			value = avp.getValue();
		}
		return value;
	}
	
	public void setAttributeValue(final String paramName, final String paramValue){
		final AttributeValuePair avp = getAttributeValuePair(paramName);
		avp.setValue(paramValue);
		final int index = additionalsParams.indexOf(avp);
		additionalsParams.remove(index);
		additionalsParams.add(avp);
	}
	
	@Override
	public String toString(){
		return String.format("\"metaParams\":[%s]", additionalsToString(additionalsParams));
	}
	
    public String additionalsToString(List<AttributeValuePair> params) {

        StringBuilder additional = new StringBuilder();
        String additionalString = "No params found";
        if (params != null && !params.isEmpty()) {
            for (AttributeValuePair i : params) {
                additional.append(String.format("{name:\"%s\",value:\"%s\"},", i.getAttribute(), i.getValue()));
            }
            additionalString = additional.substring(0, additional.length() - 1);
        }
        return additionalString;
    }

}
