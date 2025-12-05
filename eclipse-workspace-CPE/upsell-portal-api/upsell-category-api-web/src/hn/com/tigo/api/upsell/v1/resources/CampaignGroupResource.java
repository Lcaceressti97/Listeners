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
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.core.UriInfo;

import hn.com.tigo.api.upsell.model.CampaignGroup;
import hn.com.tigo.api.upsell.service.CampaignGroupService;
import hn.com.tigo.api.upsell.v1.resources.payload.CampaignGroupPayload;
import hn.com.tigo.util.application.exception.AppException;
import hn.com.tigo.util.jersey.exception.ResourceNotFoundException;
import hn.com.tigo.util.jersey.resource.AbstractResource;
import hn.com.tigo.util.mapper.JMapperBuilder;

@Path("group")
public class CampaignGroupResource extends AbstractResource<CampaignGroup, CampaignGroupPayload, Long> {

    private static final long serialVersionUID = -464109169651500320L;

    @Inject
    private CampaignGroupService service;

    @POST
    @Consumes({ MediaType.APPLICATION_JSON })
    @Override
    public Response add(CampaignGroupPayload payload, @Context SecurityContext sc, @Context UriInfo uriInfo)
            throws URISyntaxException {

        CampaignGroup entity = JMapperBuilder.build(CampaignGroup.class, CampaignGroupPayload.class).to(payload);

        try {

            service.add(entity, getUserName(sc));
            return create(entity, uriInfo);

        } catch (AppException e) {
            // TODO cambiar esto por los errores correctos
            throw new ResourceNotFoundException(e.getMessage(), e);
        }
    }

    @PUT
    @Path("/{Group.Id}")
    @Produces({ MediaType.APPLICATION_JSON })
    @Consumes({ MediaType.APPLICATION_JSON })
    @Override
    public Response update(@QueryParam("Group.Id") Long id, CampaignGroupPayload payload, @Context SecurityContext sc) {
        CampaignGroup entity = JMapperBuilder.build(CampaignGroup.class, CampaignGroupPayload.class).to(payload);

        try {

            CampaignGroup up = service.update(entity, getUserName(sc));
            return Response.ok(up).build();

        } catch (AppException e) {
            throw new ResourceNotFoundException(e.getMessage(), e);
        }
    }

    @DELETE
    @Path("/{Group.Id}")
    @Override
    public Response delete(@QueryParam("Group.Id") Long id, @Context SecurityContext sc) {
        try {

            service.remove(id, getUserName(sc));
            return Response.accepted("Registro eliminado correctamente").build();

        } catch (AppException e) {
            throw new ResourceNotFoundException(e.getMessage(), e);
        }
    }

    @GET
    @Produces({ MediaType.APPLICATION_JSON })
    @Override
    public Response findAll(@QueryParam("page") @DefaultValue("1") Integer pageNumber,
            @QueryParam("pageSize") @DefaultValue("2000") Integer pageSize, @Context final UriInfo uriInfo) {
        return ok(service.findAll(pageNumber, pageSize, null), uriInfo);
    }

    @GET
    @Path("/{Group.Id}")
    @Produces({ MediaType.APPLICATION_JSON })
    @Override
    public Response findById(@QueryParam("Group.Id") Long id) {
        return ok(service.findById(id));
    }

}
