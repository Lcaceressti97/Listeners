package hn.tigo.money.tag.trigger.facade;

import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.ws.BindingProvider;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import hn.com.tigo.api.schemas.josm.adapter.v1.ExecuteTaskRequestType;
import hn.com.tigo.api.schemas.josm.adapter.v1.ExecuteTaskResponseType;
import hn.com.tigo.api.schemas.josm.commons.v1.ArrayOfParameterType;
import hn.com.tigo.api.schemas.josm.commons.v1.ParameterType;
import hn.com.tigo.digital.josm.adapter.getclientinfo.GetClientInfoTask;
import hn.com.tigo.digital.josm.adapter.getclientinfo.GetClientInfoTaskService;
import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;
import hn.tigo.money.tag.trigger.util.Constants;
import hn.tigo.money.tag.trigger.util.DataBaseMethods;
import hn.tigo.money.tag.trigger.util.FactoryServices;

public class AS400AdapterFacade {

    /**
     * Attribute that determine the transactionId field.
     */
    private final String transactionId;
    /**
     * Attribute that determine the msisdn field.
     */
    private String msisdn;
  
    private final DataBaseMethods dbMethods;
    private static final int TIME_IN_MILLIS_REQUEST_TIMEOUT = 8000;
    private static final int TIME_IN_MILLIS_CONNECT_TIMEOUT = 3000;

    public AS400AdapterFacade(final String transactionId) throws TagAndTriggerException {
        this.transactionId = transactionId;
        this.dbMethods = new DataBaseMethods();

        /*try {
            this._service = (GetClientInfoTaskService) FactoryServices.getInstance(GetClientInfoTaskService.class);
            //this._service = new GetClientInfoTaskService(dbMethods.extractEndPointAs400());
            if (this._service == null) {
                this._service = new GetClientInfoTaskService(new URL(
                        GetProperties.getProperty(Constants.AS400)));
            }
        } catch (MalformedURLException e) {
            throw new TagAndTriggerException(
                    Constants.CODE_ERROR_CONEXION_SERVICE,
                    "MOBIQUITY_ADAPTER: ".concat(e.getMessage()));
        }

        this._port = this._service.getGetClientInfoTaskPort();*/
    }

    /**
     * Method that consume AS400 service
     *
     * @param msisdn
     * @return Array of parameters that contains client BIRTHDATE, client
     * FIRSTNAME and client LASTNAME or null
     */
    public HashMap<String, String> AS400AdapterConsumer(final String msisdn) {
        this.msisdn = msisdn;
        HashMap<String, String> result = null;
        GetClientInfoTask _port = null;
        GetClientInfoTaskService _service;
        try {
            _service = new GetClientInfoTaskService();
            _port = _service.getGetClientInfoTaskPort();
            ((BindingProvider) _port).getRequestContext().put("javax.xml.ws.service.endpoint.address", FactoryServices.getEndpoint(GetClientInfoTaskService.class.getSimpleName()));
            ((BindingProvider) _port).getRequestContext().put("com.sun.xml.ws.connect.timeout", TIME_IN_MILLIS_CONNECT_TIMEOUT);
            ((BindingProvider) _port).getRequestContext().put("com.sun.xml.ws.request.timeout", TIME_IN_MILLIS_REQUEST_TIMEOUT);
            ExecuteTaskResponseType response = _port
                    .executeTask(createRequest());

            if (response.getResultCode() == Constants.AS400_OK) {
                result = returnAddParam(getParameter(response.getParameters(),
                        Constants.RESULT));
            }
        } catch (Exception ex) {

        } finally {
            if (_port != null) {
                try {
                    ((com.sun.xml.ws.Closeable) _port).close();
                } catch (Exception ex) {

                }
            }
        }

        return result;

    }

    /**
     *
     * @return A request for AS400 service
     */
    private ExecuteTaskRequestType createRequest() {
        ExecuteTaskRequestType request = new ExecuteTaskRequestType();

        request.setGlobalTransactionId(this.transactionId);

        ParameterType paramSubscriber = new ParameterType();
        paramSubscriber.setName(Constants.SUBSCRIBERID);
        paramSubscriber.setValue(Constants.PREFIX_504.concat(this.msisdn));

        ArrayOfParameterType array = new ArrayOfParameterType();
        array.getParameter().add(paramSubscriber);

        request.setParameters(array);
        return request;
    }

    /*
     * private String returnParam() { StringBuilder string = new
     * StringBuilder(); InputStream inputStream; inputStream =
     * this.getClass().getResourceAsStream("json.txt"); try { int cp; while ((cp
     * = inputStream.read()) != -1) { string.append((char) cp); }
     * inputStream.close(); } catch (IOException e) { e.printStackTrace(); }
     * return string.toString(); }
     */
    /**
     *
     * @param json Json Structure returned by AS400 service
     * @return Array of parameters with client information
     */
    public HashMap<String, String> returnAddParam(final String json) {
        if (json.equals(Constants.EMPTY)) {
            return null;
        }
        JSONObject obj;
        JSONObject additionalResults;
        JSONArray arr;
        HashMap<String, String> parameters = new HashMap<>();
        try {
            obj = new JSONObject(json);
            additionalResults = obj.getJSONObject("response").getJSONObject(
                    "additionalResults");
            arr = additionalResults.getJSONArray("parameterType");
            for (int i = 0; i < arr.length(); i++) {
                String paramName = arr.getJSONObject(i).getString(
                        "parameterName");
                if (paramName.equals(Constants.FIRSTNAME)) {
                    parameters.put(Constants.FIRSTNAME, aplicarRegex(arr.getJSONObject(i).getString("parameterValue")));
                }
                if (paramName.equals(Constants.LASTNAME)) {
                    parameters.put(Constants.LASTNAME, aplicarRegex(arr.getJSONObject(i).getString("parameterValue")));
                }
                if (paramName.equals(Constants.BIRTHDATE)) {
                    parameters.put(Constants.BIRTHDATE, arr.getJSONObject(i)
                            .getString("parameterValue"));
                }
                if (paramName.equals(Constants.DOCUMENTID)) {
                    parameters.put(Constants.DOCUMENTID, arr.getJSONObject(i)
                            .getString("parameterValue"));
                }
            }

        } catch (JSONException e) {
            return null;
        }
        return parameters;
    }

    public String aplicarRegex(String text) {
        String regex = "";
        try {
            regex = dbMethods.extractREGEXAs400();
        } catch (Exception e) {
            regex = Constants.REGEX_DEFAULT;
        }
        
        StringBuilder respuesta = new StringBuilder();
        if (!regex.isEmpty()) {
            Pattern patron = Pattern.compile(regex);
            Matcher emparejador = patron.matcher(text);

            while (emparejador.find()) {
                respuesta.append(emparejador.group().replace("ñ", "n").replace("Ñ", "N").replace("á", "a")
                        .replace("é", "e").replace("í", "i").replace("ó", "o").replace("ú", "u").replace("_", "").replace("-", ""));
            }
        } else {
            respuesta.append(text);
        }

        if (respuesta.toString().equals("")) {
            respuesta.append(text);
        }

        return respuesta.toString();
    }

    /**
     *
     * @param array The array to iterate
     * @param name param to search
     * @return value of param
     */
    private String getParameter(ArrayOfParameterType array, final String name) {
        for (ParameterType param : array.getParameter()) {
            if (param.getName().startsWith(name)) {
                return param.getValue();
            }
        }
        return Constants.EMPTY;
    }
}
