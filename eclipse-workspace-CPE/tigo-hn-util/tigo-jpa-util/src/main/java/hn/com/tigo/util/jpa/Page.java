package hn.com.tigo.util.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;

import org.apache.commons.lang3.math.NumberUtils;

public class Page<T extends Persistent<ID>, ID extends Serializable> extends AbstractPageable<T, ID> {

    private static final long serialVersionUID = 4178629413062746593L;

    private long totalCount;
    private int totalPages;

    public static Long count(final EntityManager em, final CriteriaQuery<?> criteria) {

        final CriteriaBuilder builder = em.getCriteriaBuilder();
        final CriteriaQuery<Long> countCriteria = builder.createQuery(Long.class);
        countCriteria.select(builder.count(criteria.getRoots().iterator().next()));

        final Predicate groupRestriction = criteria.getGroupRestriction(),
                fromRestriction = criteria.getRestriction();
        if (groupRestriction != null) {
            countCriteria.having(groupRestriction);
        }
        if (fromRestriction != null) {
            countCriteria.where(fromRestriction);
        }
        countCriteria.groupBy(criteria.getGroupList());
        countCriteria.distinct(criteria.isDistinct());

        return em.createQuery(countCriteria).getSingleResult();
    }

    public Page(final EntityManager em, final CriteriaQuery<T> criteria, int pageSize) {
        super(em, criteria, pageSize);
        this.totalCount = count(em, criteria);

        double total = BigDecimal.valueOf(totalCount)
                .divide(BigDecimal.valueOf(pageSize))
                .doubleValue();

        this.pageNumber = NumberUtils.INTEGER_ZERO;
        this.totalPages = Double.valueOf(Math.ceil(total)).intValue();
        this.hasNext = this.totalCount > NumberUtils.INTEGER_ZERO;
        this.isFirst = Boolean.FALSE;
        this.isLast = Boolean.FALSE;
    }

    public List<T> next() {

        // 1. Si no hay pagina se lanza error
        if (!hasNext) {
            throw new ArrayIndexOutOfBoundsException("There is no next result");
        }

        isFirst = pageNumber == NumberUtils.INTEGER_ZERO;
        pageNumber++;
        executeQuery(criteria);

        // 3. Se coloca los elementos en una variable temporal
        this.current = this.next;

        hasNext = current.size() > pageSize;
        isLast = !hasNext;

        return hasNext ? current.subList(NumberUtils.INTEGER_ZERO, pageSize) : current;

    }

    public List<T> jump(int pageNumber) {
        setPageNumber(pageNumber);
        return next();
    }

    public List<T> last() {
        pageNumber = totalPages;
        return next();
    }

    public long getTotalCount() {
        return totalCount;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setPageNumber(int pageNumber) {
        if (pageNumber < NumberUtils.INTEGER_ONE || pageNumber > totalPages)
            throw new ArrayIndexOutOfBoundsException(
                    "The " + pageNumber + " page number is invalid: min 0 max " + totalPages);

        this.pageNumber = pageNumber - 1;
    }

}
