package hn.com.tigo.digital.supermarket.utils;

public class UtilJpa {
	
	private UtilJpa() {
		//
	}
	
	/**
	 * 
	 * @param o
	 * @param defaul
	 * @return
	 */
	public static Object isNull(Object o, String defaul) {
		if(o == null){
			return defaul;
		}
		return o;
	}

}
