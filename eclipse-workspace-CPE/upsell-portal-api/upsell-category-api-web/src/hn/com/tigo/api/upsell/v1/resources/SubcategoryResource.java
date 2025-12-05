package hn.com.tigo.api.upsell.v1.resources;

import java.net.URISyntaxException;

import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.core.UriInfo;

import org.apache.commons.lang3.math.NumberUtils;

import hn.com.tigo.api.upsell.model.Category;
import hn.com.tigo.api.upsell.model.SubCategory;
import hn.com.tigo.api.upsell.service.SubcategoryService;
import hn.com.tigo.api.upsell.v1.resources.payload.SubcategoryPayload;
import hn.com.tigo.util.application.exception.AppException;
import hn.com.tigo.util.jersey.exception.ResourceNotFoundException;
import hn.com.tigo.util.jersey.resource.AbstractResource;
import hn.com.tigo.util.mapper.JMapperBuilder;

@Path("category/{Category.Id}/subcategory")
public class SubcategoryResource extends AbstractResource<SubCategory, SubcategoryPayload, Long> {

    private static final long serialVersionUID = 4490516143545410539L;

    @Inject
    private SubcategoryService service;

    private Long getCategoryId(UriInfo uriInfo) {
        String categoryId = uriInfo.getPathParameters().getFirst("Category.Id");
        return NumberUtils.toLong(categoryId);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Override
    public Response add(SubcategoryPayload payload, @Context SecurityContext sc, @Context UriInfo uriInfo)
            throws URISyntaxException {

        SubCategory entity = JMapperBuilder.build(SubCategory.class, SubcategoryPayload.class).to(payload);
        Category category = new Category();
        category.setId(getCategoryId(uriInfo));
        entity.setCategory(category);

        try {

            service.add(entity, getUserName(sc));
            return create(entity, uriInfo);

        } catch (AppException e) {
            // TODO cambiar esto por los errores correctos
            throw new ResourceNotFoundException(e.getMessage(), e);
        }
    }

    @PUT
    @Path("/{Subcategory.Id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response update(@PathParam("Subcategory.Id") Long id, SubcategoryPayload payload,
            @Context SecurityContext sc) {

        // TODO hay que corregir el JMapper de un update
        SubCategory entity = JMapperBuilder.build(SubCategory.class, SubcategoryPayload.class).to(payload);
        Category category = new Category();// TODO
//        category.setId(getCategoryId(uriInfo));
//        entity.setCategory(category);

        try {

            SubCategory up = service.update(entity, getUserName(sc));
            return Response.ok(up).build();

        } catch (AppException e) {
            throw new ResourceNotFoundException(e.getMessage(), e);
        }
    }

    @DELETE
    @Path("/{Subcategory.Id}")
    @Override
    public Response delete(@PathParam("Subcategory.Id") Long id,
            @Context SecurityContext sc) {
        try {

            service.remove(id, getUserName(sc));
            return Response.accepted("Registro eliminado correctamente").build();

        } catch (AppException e) {
            throw new ResourceNotFoundException(e.getMessage(), e);
        }
    }

    @GET
    @Produces({ MediaType.APPLICATION_JSON })
    public Response findAllByCategory(@Context UriInfo uriInfo) {
        return ok(service.findByCategory(getCategoryId(uriInfo)));
    }

    @Override
    public Response findAll(Integer pageNumber, Integer pageSize, UriInfo uriInfo) {
        throw new UnsupportedOperationException("Operacion no soportada");

    }

    @Override
    @GET
    @Path("/{Subcategory.Id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findById(@PathParam("Subcategory.Id") Long id) {
        return ok(service.findById(id));
    }

}
