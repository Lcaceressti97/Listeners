package hn.com.tigo.util.mapper;

import java.util.LinkedList;
import java.util.List;

import com.googlecode.jmapper.JMapper;

public class JMapperUtil<D, S> {

    private JMapper<D, S> mapperStoD;
    private JMapper<S, D> mapperDtoS;

    JMapperUtil(JMapper<D, S> mapperStoD, JMapper<S, D> mapperDtoS) {
        super();
        this.mapperStoD = mapperStoD;
        this.mapperDtoS = mapperDtoS;
    }

    public D to(S source) {
        return mapperStoD.getDestination(source);
    }

    public D to(S source, Object object, boolean t) {
        return mapperStoD.getDestination(source);
    }

    public D to(S source, D destination) {
        return mapperStoD.getDestination(destination, source);
    }

    public List<D> to(List<S> source) {

        List<D> list = new LinkedList<D>();

        for (S s : source) {
            list.add(to(s));
        }

        return list;
    }

    public S from(D destination) {
        return mapperDtoS.getDestination(destination);
    }

    public S from(S source, D destination) {
        return mapperDtoS.getDestination(source, destination);
    }

    public List<S> from(List<D> destination) {

        List<S> list = new LinkedList<S>();

        for (D d : destination) {
            list.add(from(d));
        }

        return list;
    }

}
