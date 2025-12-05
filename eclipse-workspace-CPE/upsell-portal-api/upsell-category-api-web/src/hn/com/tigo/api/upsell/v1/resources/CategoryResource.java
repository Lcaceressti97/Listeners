package hn.com.tigo.api.upsell.v1.resources;

import java.net.URISyntaxException;

import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.core.UriInfo;

import hn.com.tigo.api.upsell.model.Category;
import hn.com.tigo.api.upsell.service.CategoryService;
import hn.com.tigo.api.upsell.v1.resources.payload.CategoryPayload;
import hn.com.tigo.util.application.exception.AppException;
import hn.com.tigo.util.jersey.exception.ResourceNotFoundException;
import hn.com.tigo.util.jersey.resource.AbstractResource;
import hn.com.tigo.util.mapper.JMapperBuilder;

@Path("category")
public class CategoryResource extends AbstractResource<Category, CategoryPayload, Long> {

    private static final long serialVersionUID = -2770083463677085935L;

    @Inject
    private CategoryService service;

    @GET
    @Produces({ MediaType.APPLICATION_JSON })
    public Response findAll(@QueryParam("page") @DefaultValue("1") Integer pageNumber,
            @QueryParam("pageSize") @DefaultValue("2000") Integer pageSize, @Context final UriInfo uriInfo) {
        return ok(service.findAll(pageNumber, pageSize, null), uriInfo);
    }

    @POST
    @Consumes({ MediaType.APPLICATION_JSON })
    public Response add(CategoryPayload payload,
            @Context SecurityContext sc, @Context final UriInfo uriInfo)
            throws URISyntaxException {

        Category entity = JMapperBuilder.build(Category.class, CategoryPayload.class).to(payload);

        try {

            service.add(entity, getUserName(sc));
            return create(entity, uriInfo);

        } catch (AppException e) {
            // TODO cambiar esto por los errores correctos
            throw new ResourceNotFoundException(e.getMessage(), e);
        }
    }

    @PUT
    @Path("/{Category.Id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response update(@PathParam("Category.Id") Long id,
            CategoryPayload payload, @Context SecurityContext sc) {

        Category entity = JMapperBuilder.build(Category.class, CategoryPayload.class).to(payload);

        try {

            Category up = service.update(entity, getUserName(sc));
            return Response.ok(up).build();

        } catch (AppException e) {
            throw new ResourceNotFoundException(e.getMessage(), e);
        }

    }

    @DELETE
    @Path("/{Category.Id}")
    public Response delete(@PathParam("Category.Id") Long id,
            @Context SecurityContext sc) {

        try {

            service.remove(id, getUserName(sc));
            return Response.accepted("Registro eliminado correctamente").build();

        } catch (AppException e) {
            throw new ResourceNotFoundException(e.getMessage(), e);
        }

    }

    @GET
    @Path("/{Category.Id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findById(@PathParam("Category.Id") Long id) {
        return ok(service.findById(id));
    }

}
