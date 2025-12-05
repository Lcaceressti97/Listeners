package hn.com.tigo.ne.rest;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.bea.wlevs.ede.api.StreamSender;
import com.bea.wlevs.ede.api.StreamSource;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.ne.common.nevents.ScratchCardsEvent;
import hn.com.tigo.ne.response.GatewayResponse;
import hn.com.tigo.ne.response.GatewayResponseDetail;

@Path("/")
public class ScratchCards_SRRestImpl extends ScratchCards_SRAbstractRest implements StreamSource {

	/** Attribute that determine streamSender. */
	private static StreamSender streamSender;

	/** Attribute that determine mapper. */
	private final ObjectMapper mapper = new ObjectMapper();

	@POST
	@Path("/")
	@Consumes(MediaType.APPLICATION_JSON)
	public Response gatewayScratchCards_SR(final String json) {

		final GatewayResponse gatewayResponse = new GatewayResponse();

		try {
			final ScratchCardsEvent ScratchCardsEvent = this.mapper.readValue(json, ScratchCardsEvent.class);

			gatewayResponse.setCode(GatewayResponseDetail.SUCCESS.getCode());
			gatewayResponse.setMessage(GatewayResponseDetail.SUCCESS.getMessage());
			ScratchCards_SRRestImpl.streamSender.sendInsertEvent(ScratchCardsEvent);
		} catch (Exception e) {
			LOGGER.error("Request ::: " + json);
			LOGGER.error(e.getMessage(), e);
			gatewayResponse.setCode(GatewayResponseDetail.MALFORMED.getCode());
			gatewayResponse.setMessage(GatewayResponseDetail.MALFORMED.getMessage());
		}

		return Response.ok(this.generateRespose(gatewayResponse), MediaType.APPLICATION_JSON).build();
	}

	private String generateRespose(final GatewayResponse gatewayResponse) {
		String response = null;
		try {
			response = this.mapper.writeValueAsString(gatewayResponse);
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage(), e);
		}

		return response;
	}

	public void setEventSender(final StreamSender streamSender) {
		ScratchCards_SRRestImpl.streamSender = streamSender;
	}

}
