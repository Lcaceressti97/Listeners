package com.millicom.rm.web.auth;

import java.security.Principal;

/**
 * 
 * @author stefanini
 *
 */
public class PrincipalImpl implements Principal {
    
    /**
     * 
     */
    private String user;

    /**
     * Construct a principal from a string user name.
     * @param user The string form of the principal name.
     */
    public PrincipalImpl(String user) {
        this.user = user;
    }

    /**
     * This function returns true if the object passed matches
     * the principal represented in this implementation
     * @param another the Principal to compare with.
     * @return true if the Principal passed is the same as that
     * encapsulated in this object, false otherwise
     */
    @Override
    public boolean equals(Object another) {
        if (another instanceof PrincipalImpl) {
            PrincipalImpl p = (PrincipalImpl) another;
            return user.equals(p.toString());
        } else
          return false;
    }

    /**
     * Prints a stringified version of the principal.
     */
    @Override
    public String toString() {
        return user;
    }

    /**
     * return a hashcode for the principal.
     */
    @Override
    public int hashCode() {
        return user.hashCode();
    }

    /**
     * return the name of the principal.
     */
    @Override
    public String getName() {
        return user;
    }

}
