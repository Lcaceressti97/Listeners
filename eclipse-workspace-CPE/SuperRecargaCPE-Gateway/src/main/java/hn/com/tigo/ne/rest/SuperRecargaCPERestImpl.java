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

import hn.com.tigo.ne.common.nevents.SuperRecargaEvent;
import hn.com.tigo.ne.response.GatewayResponse;
import hn.com.tigo.ne.response.GatewayResponseDetail;

@Path("/")
public class SuperRecargaCPERestImpl extends SuperRecargaCPEAbstractRest implements StreamSource {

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
			final SuperRecargaEvent superRecargaEvent = this.mapper.readValue(json, SuperRecargaEvent.class);

			gatewayResponse.setCode(GatewayResponseDetail.SUCCESS.getCode());
			gatewayResponse.setMessage(GatewayResponseDetail.SUCCESS.getMessage());
			SuperRecargaCPERestImpl.streamSender.sendInsertEvent(superRecargaEvent);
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
		SuperRecargaCPERestImpl.streamSender = streamSender;
	}

}
