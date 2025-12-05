package hn.com.tigo.decommissioning.services;


import hn.com.tigo.decommissioning.dto.InvoiceDetailDTO;
import hn.com.tigo.decommissioning.manager.InvoiceCancellationProcessManager;
import hn.com.tigo.decommissioning.response.ReserveSerialBsimModel;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import javax.ws.rs.BadRequestException;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class ReleaseSerialBsimService {


    public ReserveSerialBsimModel releaseSeries(String accessToken, String inventoryType, String itemCode,
                                                String warehouseCode, String subWarehouseCode, List<InvoiceDetailDTO> invoiceDetails) throws PersistenceException {
    	InvoiceCancellationProcessManager manager = null;

		ServiceSessionEJBLocal<InvoiceCancellationProcessManager> serviceSession = ServiceSessionEJB.getInstance();
		manager = (InvoiceCancellationProcessManager) serviceSession
				.getSessionDataSource(InvoiceCancellationProcessManager.class, "asdcmmssi");
		final HashMap<String, String> params = manager.listAllParamByIdApplication(30410);


        String reserveSeriesUrl = params.get("RELEASE_SERIAL_ENDPOINT");

        // Crear el cliente REST
        Client client = ClientBuilder.newClient();

        // Crear el cuerpo de la solicitud
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("inventory_type", inventoryType);
        requestBody.put("item_code", itemCode);
        requestBody.put("warehouse_code", warehouseCode);
        requestBody.put("sub_warehouse_code", subWarehouseCode);

        List<Map<String, String>> serialNumberList = new ArrayList<>();
        for (InvoiceDetailDTO detail : invoiceDetails) {
            Map<String, String> serialNumberMap = new HashMap<>();
            serialNumberMap.put("serial_number", detail.getSerieOrBoxNumber());
            serialNumberList.add(serialNumberMap);
        }
        requestBody.put("serial_number_list", serialNumberList);

        // Realizar la solicitud POST
        Response response = client.target(reserveSeriesUrl)
                .request(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + accessToken)
                .post(Entity.entity(requestBody, MediaType.APPLICATION_JSON));

        // Manejar la respuesta
        if (response.getStatus() == Response.Status.OK.getStatusCode()) {
            Gson gson = new Gson();
            Type reservationResponseType = new TypeToken<ReserveSerialBsimModel>() {}.getType();
            ReserveSerialBsimModel reserveSerialResponse = gson.fromJson(response.readEntity(String.class), reservationResponseType);

            if (reserveSerialResponse.getResult_code().endsWith("000")) {
                return reserveSerialResponse;
            } else {
                throw new BadRequestException("Error releasing series: " + reserveSerialResponse.getReservation_result_list().get(0).getReservation_result());
            }
        } else {
            throw new BadRequestException("Error releasing series: HTTP " + response.getStatus());
        }
    }
}