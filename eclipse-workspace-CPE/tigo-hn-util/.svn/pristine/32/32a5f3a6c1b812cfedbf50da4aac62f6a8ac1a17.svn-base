package hn.com.tigo.util.jersey.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public class ResourceException extends WebApplicationException {

    private static final long serialVersionUID = 9171701501797482216L;

    public ResourceException(Throwable e) {
        super(e, Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(e.getMessage())
                .type(MediaType.TEXT_PLAIN_TYPE)
                .build());
    }

}
