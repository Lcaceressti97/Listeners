package hn.com.tigo.pia.ws.util;

/**
 * The Class Security.
 */
public class Security {

	/**
	 * Instantiates a new security.
	 */
	private Security(){
	}

	/**
	 * Encode for ldap.
	 *
	 * @param input the input
	 * @param encodeWildcards the encode wildcards
	 * @return the string
	 */
	public static String encodeForLDAP(final String input, final boolean encodeWildcards) {
		if (input == null) {
			return null;
		}
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < input.length(); i++) {
			char c = input.charAt(i);
			if (charAppend(sb, c, encodeWildcards).equals(sb)){
				sb.append(c);
			}
		}
		return sb.toString();
	}

	private static StringBuilder charAppend(final StringBuilder sb2,final char c, final boolean encodeWildcards){
		StringBuilder sb=sb2;
		if (c == '\\') {
			sb.append("\\5c");
		} else if ((c == '*') && encodeWildcards) {
			sb.append("\\2a");
		} else if (c == '(') {
			sb.append("\\28");
		} else if (c == ')') {
			sb.append("\\29");
		} else if (c == '\0') {
			sb.append("\\00");
		}
		return sb;
	}
}
