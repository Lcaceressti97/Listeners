package hn.com.tigo.util.jersey.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public class ResourceNotFoundException extends WebApplicationException {

    private static final long serialVersionUID = 9171701501797482216L;

    private static Response getResponse(String message) {
        return Response.status(Response.Status.NOT_FOUND)
                .entity(message)
                .type(MediaType.TEXT_PLAIN_TYPE)
                .build();
    }

    public ResourceNotFoundException() {
        super(Response.status(Response.Status.NOT_FOUND).build());
    }

    public ResourceNotFoundException(String message) {
        super(getResponse(message));
    }


    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause, getResponse(message));
    }

}
