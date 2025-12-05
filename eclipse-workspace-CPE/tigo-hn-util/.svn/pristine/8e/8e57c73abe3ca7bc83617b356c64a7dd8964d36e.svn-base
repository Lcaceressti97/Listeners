package hn.com.tigo.util.jersey.resource;

import java.io.Serializable;
import java.net.URI;
import java.util.List;

import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.core.UriInfo;

import org.apache.commons.lang3.math.NumberUtils;

import hn.com.tigo.util.jersey.exception.ResourceNotFoundException;
import hn.com.tigo.util.jersey.payload.LinkDto;
import hn.com.tigo.util.jersey.payload.PageableResponsePayload;
import hn.com.tigo.util.jpa.Pageable;
import hn.com.tigo.util.jpa.Persistent;

public abstract class AbstractResource<T extends Persistent<ID>, P, ID extends Serializable>
        implements Resource<P, ID> {

    private static final long serialVersionUID = 6429580530545145949L;

    protected Response ok(Pageable<T, ID> page, UriInfo uriInfo) {

        if (!page.hasNext()) {
            throw new ResourceNotFoundException("No hay resultados");
        }

        List<T> list = page.next();

        PageableResponsePayload<T> r = new PageableResponsePayload<T>();
        r.setItems(list);
        r.setCurrentPage(page.getPageNumber());
        r.setHasMore(page.hasNext());
        r.setPageSize(page.getPageSize());
        r.setTotalCount(page.getTotalCount());
        r.setTotalPages(page.getTotalPages());

        Integer current = page.getPageNumber();
        Integer pageSize = page.getPageSize();

        r.getLinks().put(LinkDto.SELF, buildLinkFromPage(LinkDto.SELF, current, pageSize, uriInfo));
        r.getLinks().put(LinkDto.FIRST, buildLinkFromPage(LinkDto.FIRST, NumberUtils.INTEGER_ONE, pageSize, uriInfo));
        r.getLinks().put(LinkDto.LAST, buildLinkFromPage(LinkDto.LAST, page.getTotalPages(), pageSize, uriInfo));

        if (page.hasNext()) {
            r.getLinks().put(LinkDto.NEXT, buildLinkFromPage(LinkDto.NEXT, current + 1, pageSize, uriInfo));
        }

        if (page.hasPrevious()) {
            r.getLinks().put(LinkDto.PREVIOUS, buildLinkFromPage(LinkDto.PREVIOUS, current - 1, pageSize, uriInfo));
        }

        return Response.ok(r).build();
    }

    protected Response ok(List<T> list) {

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No hay resultados");
        }

        return Response.ok(list).build();
    }

    protected Response ok(T entity) {
        if (entity == null) {
            throw new ResourceNotFoundException("No hay resultados");
        }

        return Response.ok(entity).build();
    }

    protected Response create(T entity, UriInfo uriInfo) {
        URI uri = buildCurrentUri(entity, uriInfo);
        return Response.created(uri).build();
    }

    public LinkDto buildLinkFromPage(String rel, Integer page, Integer pageSize, UriInfo uriInfo) {
        String href = uriInfo.getAbsolutePathBuilder()
                .replaceQueryParam("pageNumber", page)
                .replaceQueryParam("pageSize", pageSize)
                .build()
                .toString();
        return new LinkDto(rel, href);
    }

    protected URI buildCurrentUri(T entity, UriInfo uriInfo) {

        return uriInfo.getAbsolutePathBuilder() // Obtiene el path
                .path(entity.getId().toString()) // Agrega el id como parámetro de path
                .build(); // Genera el URI
    }

    protected String getUserName(SecurityContext sc) {

        if (sc != null) {
            return sc.getUserPrincipal() != null ? sc.getUserPrincipal().getName() : null;
        }

        return null;
    }

}
