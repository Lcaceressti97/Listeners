package hn.com.tigo.util.jersey.resource;

import java.io.Serializable;
import java.net.URISyntaxException;

import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.core.UriInfo;

public interface Resource<P, ID> extends Serializable {

    Response add(P payload, SecurityContext sc, UriInfo uriInfo) throws URISyntaxException;

    Response update(ID id, P payload, SecurityContext sc);

    Response delete(ID id, SecurityContext sc);

    Response findAll(Integer pageNumber, Integer pageSize, UriInfo uriInfo);

    Response findById(ID id);

}
