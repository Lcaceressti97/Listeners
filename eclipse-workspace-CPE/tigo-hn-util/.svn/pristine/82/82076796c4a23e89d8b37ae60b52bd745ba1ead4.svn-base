package hn.com.tigo.util.jpa;

import java.io.Serializable;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Date;
import java.util.Map;

import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import javax.transaction.Transactional;
import javax.transaction.Transactional.TxType;

import hn.com.tigo.util.application.exception.AppException;
import hn.com.tigo.util.application.exception.AppException.Type;
import hn.com.tigo.util.jpa.model.AbstractEntity;
import hn.com.tigo.util.jpa.model.Status;

public class AbstractDAOService<T extends AbstractEntity<ID>, ID extends Serializable>
        implements DAOService<T, ID> {

    private static final long serialVersionUID = 5082602305996622177L;

    public static final int DEFAULT_PAGE_SIZE = 2000;

    @Inject
    protected EntityManager em;

    private Class<T> entityClass;

    public AbstractDAOService(Class<T> entityClass) {
        super();
        this.entityClass = entityClass;
    }

    @Transactional(value = TxType.NOT_SUPPORTED)
    public T findById(ID id) {
        return em.find(entityClass, id);
    }

    @Transactional(value = TxType.NOT_SUPPORTED)
    public T findByIdThrowIfNotFound(ID id) throws AppException {

        T entity = findById(id);

        if (entity == null) {
            throw new AppException(Type.NOT_FOUND);
        }

        return entity;
    }

    @Transactional(value = TxType.NOT_SUPPORTED)
    public Slice<T, ID> findAll(int pageSize, Map<String, String> orderBy) {
        CriteriaQuery<T> cq = buildFindAllCriteria();
        return new Slice<T, ID>(em, cq, pageSize);
    }

    protected CriteriaQuery<T> buildFindAllCriteria() {
        CriteriaBuilder cb = em.getCriteriaBuilder();

        CriteriaQuery<T> cq = cb.createQuery(entityClass);
        Root<T> rootEntry = cq.from(entityClass);
        cq.select(rootEntry)
                .orderBy(cb.asc(rootEntry.get("id")));
        return cq;
    }

    @Transactional(value = TxType.NOT_SUPPORTED)
    public Slice<T, ID> findAllByStatus(int pageSize, Map<String, String> orderBy, Status... status) {
        return null;
    }

    @Transactional(value = TxType.NOT_SUPPORTED)
    public Slice<T, ID> findAll(Map<String, String> orderBy) {
        return findAll(DEFAULT_PAGE_SIZE, orderBy);
    }

    @Transactional(value = TxType.NOT_SUPPORTED)
    public Slice<T, ID> findAllByStatus(Map<String, String> orderBy) {

        // TODO Auto-generated method stub
        return null;
    }

    @Transactional(value = TxType.NOT_SUPPORTED)
    public Page<T, ID> findAll(int pageNumber, int pageSize, Map<String, String> orderBy) {

        CriteriaQuery<T> cq = buildFindAllCriteria();

        Page<T, ID> page = new Page<T, ID>(em, cq, pageSize);
        page.setPageNumber(pageNumber);

        return page;
    }

    @Transactional(value = TxType.NOT_SUPPORTED)
    public Page<T, ID> findAllByStatus(int pageNumber, int pageSize, Map<String, String> sorted, Status... status) {
        // TODO Auto-generated method stub
        return null;
    }

    @Transactional(value = TxType.REQUIRES_NEW)
    public void add(T entity) throws AppException {
        em.getTransaction().begin();

        try {
            em.persist(entity);
            em.flush();
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            // TODO enviar al logger
            throw buildException(e);
        }
    }

    protected AppException buildException(Throwable e) {

        if (e.getCause() != null) {

            if (e.getCause() instanceof SQLIntegrityConstraintViolationException) {
                return new AppException(Type.BAD_REQUEST, e.getCause().getMessage());
            } else {
                return buildException(e.getCause());
            }
        }

        return new AppException(Type.UNKNOW_ERROR, "Error desconocido  ", e.getMessage());
    }

    @Transactional(value = TxType.REQUIRES_NEW)
    public T update(T entity) throws AppException {
        em.getTransaction().begin();

        try {
            return em.merge(entity);
        } finally {
            em.flush();
            em.getTransaction().commit();
        }
    }

    @Transactional(value = TxType.REQUIRES_NEW)
    public void remove(T entity) throws AppException {
        em.getTransaction().begin();
        em.remove(entity);
        em.getTransaction().commit();
    }

    @Transactional(value = TxType.REQUIRES_NEW)
    public void remove(T entity, String username) throws AppException {
        remove(entity);
    }

    @Transactional(value = TxType.REQUIRES_NEW)
    public void remove(ID id) throws AppException {
        remove(findByIdThrowIfNotFound(id));
    }

    @Transactional(value = TxType.REQUIRES_NEW)
    public void remove(ID id, String username) throws AppException {
        remove(findByIdThrowIfNotFound(id));
    }

    @Transactional(value = TxType.REQUIRES_NEW)
    public void add(T entity, String username) throws AppException {
        entity.setCreation(new Date());
        entity.setOwner(username);
        entity.setStatus(Status.ACTIVO);
        add(entity);
    }

    @Transactional(value = TxType.REQUIRES_NEW)
    public T update(T entity, String username) throws AppException {
        entity.setUpdate(new Date());
        entity.setUpdateUser(username);

        return update(entity);
    }

}
