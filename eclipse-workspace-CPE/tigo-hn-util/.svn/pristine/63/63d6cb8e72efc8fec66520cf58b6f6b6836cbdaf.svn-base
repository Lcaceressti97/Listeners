package hn.com.tigo.util.mapper;

import com.googlecode.jmapper.JMapper;

public class JMapperBuilder {

    public static <D, S> JMapperUtil<D, S> build(Class<D> destination, Class<S> source) {

        return new JMapperUtil<D, S>(new JMapper<D, S>(destination, source),
                new JMapper<S, D>(source, destination));
    }

}
