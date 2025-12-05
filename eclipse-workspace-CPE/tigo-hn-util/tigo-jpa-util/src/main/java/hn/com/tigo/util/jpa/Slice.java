package hn.com.tigo.util.jpa;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaQuery;

import org.apache.commons.lang3.math.NumberUtils;

public class Slice<T extends Persistent<ID>, ID extends Serializable> extends AbstractPageable<T, ID> {

    private static final long serialVersionUID = -5680512294969677508L;

    public Slice(final EntityManager em, final CriteriaQuery<T> criteria, int pageSize) {
        super(em, criteria, pageSize);
        executeQuery(criteria);
        hasNext = !next.isEmpty();
        isLast = next.size() < pageSize + 1;
    }

    public List<T> next() {

        // 1. Si no hay pagina se lanza error
        if (!hasNext) {
            throw new ArrayIndexOutOfBoundsException("There is no next result");
        }

        // 2. Si se movió la pagina, se consulta la info
        if (this.next == null) {
            isFirst = Boolean.FALSE;
            pageNumber++;
            executeQuery(criteria);
        }

        // 3. Se coloca los elementos en una variable temporal
        this.current = this.next;
        this.next = null;

        hasNext = current.size() > pageSize;
        isLast = !hasNext;

        return hasNext ? current.subList(NumberUtils.INTEGER_ZERO, pageSize) : current;
    }

    @Override
    public String toString() {
        return "Slice [hasNext=" + hasNext + ", pageNumber=" + pageNumber + ", pageSize=" + pageSize + ", isFirst="
                + isFirst + ", isLast=" + isLast + "]";
    }

    @Override
    public long getTotalCount() {
        return NumberUtils.LONG_MINUS_ONE;
    }

    @Override
    public int getTotalPages() {
        return NumberUtils.INTEGER_MINUS_ONE;
    }

}
