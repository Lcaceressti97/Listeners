package hn.com.tigo.josm.tigomoneyreversetransactionutil;

import javax.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the hn.com.tigo.josm.tigomoneyreversetransactionutil package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since 27-sep-2016
 */
@XmlRegistry
public class ObjectFactory {


    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: hn.com.tigo.josm.tigomoneyreversetransactionutil
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link RequestCommandType }.
     *
     * @return the request command type
     */
    public RequestCommandType createRequestCommandType() {
        return new RequestCommandType();
    }

    /**
     * Create an instance of {@link ResponseCommandType }.
     *
     * @return the response command type
     */
    public ResponseCommandType createResponseCommandType() {
        return new ResponseCommandType();
    }

    /**
     * Create an instance of {@link CommandResponseType }.
     *
     * @return the command response type
     */
    public CommandResponseType createCommandResponseType() {
        return new CommandResponseType();
    }

    /**
     * Create an instance of {@link CommandRequestType }.
     *
     * @return the command request type
     */
    public CommandRequestType createCommandRequestType() {
        return new CommandRequestType();
    }

}
