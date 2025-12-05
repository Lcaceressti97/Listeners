/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.cassandra.codec;

import com.datastax.driver.extras.codecs.json.JacksonJsonCodec;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * The Class JsonCodec, a JSON codec that uses the Jackson library to perform
 * serialization and deserialization of JSON objects.
 *
 * @author harold.castillo
 * @since 03-03-2017 04:26:14 PM
 */
public class JsonCodec extends JacksonJsonCodec<JsonNode> {

    /**
     * Instantiates a new json codec.
     */
    public JsonCodec() {
        super(JsonNode.class);
    }

}
