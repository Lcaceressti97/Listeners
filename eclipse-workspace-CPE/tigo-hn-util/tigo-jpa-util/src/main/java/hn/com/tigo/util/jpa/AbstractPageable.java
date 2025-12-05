package hn.com.tigo.util.jpa;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaQuery;

import org.apache.commons.lang3.math.NumberUtils;

public abstract class AbstractPageable<T extends Persistent<ID>, ID extends Serializable>
        implements Pageable<T, ID> {

    private static final long serialVersionUID = -5680512294969677508L;

    protected List<T> next;
    protected List<T> current;
    protected boolean hasNext;
    protected CriteriaQuery<T> criteria;
    protected EntityManager em;
    protected int pageNumber;
    protected int pageSize;
    protected boolean isFirst;
    protected boolean isLast;

    public AbstractPageable(final EntityManager em, final CriteriaQuery<T> criteria, int pageSize) {
        super();
        this.em = em;
        this.pageSize = pageSize;
        this.pageNumber = NumberUtils.INTEGER_ONE;
        this.criteria = criteria;
        this.isFirst = Boolean.TRUE;
    }

    protected void executeQuery(CriteriaQuery<T> criteria) {

        TypedQuery<T> query = em.createQuery(criteria);

        query.setFirstResult((pageNumber - 1) * pageSize)
                .setMaxResults(pageSize + 1);

        next = (List<T>) query.getResultList();
    }

    public boolean hasNext() {
        return hasNext;
    }

    public boolean hasPrevious() {
        return pageNumber > NumberUtils.INTEGER_ONE;
    }

    public abstract List<T> next();

    public List<T> current() {
        return current;
    }

    public List<T> first() {
        this.pageNumber = NumberUtils.INTEGER_ONE;
        return next();
    }

    public List<T> previous() {

        if (pageNumber == NumberUtils.INTEGER_ZERO) {
            throw new ArrayIndexOutOfBoundsException("There is no previous page");
        }

        pageNumber--;
        return next();
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public int getPageSize() {
        return pageSize;
    }

    public boolean isFirst() {
        return isFirst;
    }

    public boolean isLast() {
        return isLast;
    }

}
