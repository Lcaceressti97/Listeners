package hn.com.tigo.api.upsell.v1;

import javax.json.stream.JsonGenerator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;

import hn.com.tigo.util.jersey.filter.CORSFilter;
import hn.com.tigo.util.jersey.filter.JwtTokenBasedFilter;

public class JerseyConfig extends ResourceConfig {

    private static final Logger LOGGER = LogManager.getLogger(JerseyConfig.class);

    public JerseyConfig() {

        /*
         * Registra el paquete que contiene las clases que exponen los servicios rest
         */
        packages(true, String.format("%s.%s", getClass().getPackage(), "resources"));

        /*
         * Habilita el soporte JSON con Jackson
         */
        register(new JacksonFeature());

        /*
         * Habilita CORS en los llamados REST
         */
        register(CORSFilter.class);

        /*
         * Habilita el filtro de seguridad
         */
        register(JwtTokenBasedFilter.class);

        /**
         * Habilita el soporte para las anotaciones @PermitAll, @DenyAll, @RolesAllowed
         */
        // register(RolesAllowedDynamicFeature.class);

        /*
         * Habilita el log en los servicios Jersey Rest, siempre y cuando el log esté en modo trace
         */
        if (LOGGER.isTraceEnabled()) {
            property(JsonGenerator.PRETTY_PRINTING, true);
        }

    }
}
