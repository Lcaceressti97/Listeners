/*
 * 
 * 
 * @Tigo Honduras (R) 2019
 */
package hn.com.tigo.util.jersey.security;

import java.security.Principal;

/**
 * Representa la información del usuario en el contexto de segurida de los
 */
public class User implements Principal {

    /**
     * The name.
     */
    private String name;

    /**
     * The global transaction id.
     */
    private String globalTransactionId;

    private String[] realm;

    public User() {
        super();
        // TODO Auto-generated constructor stub
    }

    public User(String name, String globalTransactionId, String[] realm) {
        super();
        this.name = name;
        this.globalTransactionId = globalTransactionId;
        this.realm = realm;
    }

    /**
     * Gets the name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the global transaction id.
     *
     * @return the global transaction id
     */
    public String getGlobalTransactionId() {
        return globalTransactionId;
    }

    public String[] getRealm() {
        return realm;
    }

    @Override
    public String toString() {
        return "User [name=" + name + ", globalTransactionId=" + globalTransactionId + ", realm=" + realm + "]";
    }

}
