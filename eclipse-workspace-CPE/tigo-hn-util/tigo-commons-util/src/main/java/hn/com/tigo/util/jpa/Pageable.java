package hn.com.tigo.util.jpa;

import java.io.Serializable;
import java.util.List;

public interface Pageable<T extends Persistent<ID>, ID extends Serializable> extends Serializable {

    boolean hasNext();

    boolean hasPrevious();

    List<T> next();

    List<T> current();

    List<T> first();

    List<T> previous();

    int getPageNumber();

    int getPageSize();

    long getTotalCount();

    int getTotalPages();

    boolean isFirst();

    boolean isLast();

}
