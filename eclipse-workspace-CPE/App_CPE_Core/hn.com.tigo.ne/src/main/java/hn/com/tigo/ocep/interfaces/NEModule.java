package hn.com.tigo.ocep.interfaces;

public interface NEModule<I , O> {
	
	String createGeneralRequest(final I request);
	
	O createGeneralResponse(final String response);
}
