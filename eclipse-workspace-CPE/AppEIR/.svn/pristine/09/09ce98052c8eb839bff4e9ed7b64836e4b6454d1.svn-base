package hn.com.tigo.ne.rest;

import java.util.UUID;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.bea.wlevs.ede.api.StreamSender;
import com.bea.wlevs.ede.api.StreamSource;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.ne.common.nevents.EirEvent;
import hn.com.tigo.ne.common.nevents.EirRootEvent;
import hn.com.tigo.ne.response.GatewayResponse;
import hn.com.tigo.ne.response.GatewayResponseDetail;

/**
 * As400RestImpl.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 7/05/2018 12:04:15 PM 2018
 */
@Path("/")
public class EirRestImpl extends EirAbstractRest implements StreamSource {

	/** Attribute that determine streamSender. */
	private static StreamSender streamSender;

	/** Attribute that determine mapper. */
	private final ObjectMapper mapper = new ObjectMapper();

	/**
	 * Gateway EIR.
	 *
	 * @param json
	 *            the json
	 * @return the response
	 */
	@POST
	@Path("/")
	@Consumes(MediaType.APPLICATION_JSON)
	public Response gatewayEir(final String json) {

		final GatewayResponse gatewayResponse = new GatewayResponse();

		try {
			final EirRootEvent eirRootEvent = this.mapper.readValue(json, EirRootEvent.class);
			final EirEvent event = new EirEvent();
			event.setImei(eirRootEvent.getImei());
			event.setImsi(eirRootEvent.getImsi());
			event.setMsisdn(eirRootEvent.getMsisdn());
			event.setTransactionId(UUID.randomUUID().toString());
			gatewayResponse.setCode(GatewayResponseDetail.SUCCESS.getCode());
			gatewayResponse.setMessage(GatewayResponseDetail.SUCCESS.getMessage());
			EirRestImpl.streamSender.sendInsertEvent(event);
		} catch (Exception e) {
			LOGGER.error("Request ::: " + json);
			LOGGER.error(e.getMessage(), e);
			gatewayResponse.setCode(GatewayResponseDetail.MALFORMED.getCode());
			gatewayResponse.setMessage(GatewayResponseDetail.MALFORMED.getMessage());
		}

		return Response.ok(this.generateRespose(gatewayResponse), MediaType.APPLICATION_JSON).build();
	}

	/**
	 * Generate respose.
	 *
	 * @param gatewayResponse
	 *            the gateway response
	 * @return the string
	 */
	private String generateRespose(final GatewayResponse gatewayResponse) {
		String response = null;
		try {
			response = this.mapper.writeValueAsString(gatewayResponse);
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage(), e);
		}

		return response;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.bea.wlevs.ede.api.StreamSource#setEventSender(com.bea.wlevs.ede.api.
	 * StreamSender)
	 */
	@Override
	public void setEventSender(final StreamSender streamSender) {
		EirRestImpl.streamSender = streamSender;
	}

}
