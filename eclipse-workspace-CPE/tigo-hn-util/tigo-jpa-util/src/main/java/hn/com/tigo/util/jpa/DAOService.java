package hn.com.tigo.util.jpa;

import java.io.Serializable;
import java.util.Map;

import hn.com.tigo.util.application.exception.AppException;
import hn.com.tigo.util.jpa.model.Status;

public interface DAOService<T extends Persistent<ID>, ID extends Serializable> extends Serializable {

    void add(T entity) throws AppException;

    void add(T entity, String username) throws AppException;

    T update(T entity) throws AppException;

    T update(T entity, String username) throws AppException;

    void remove(T entity) throws AppException;

    void remove(T entity, String username) throws AppException;

    void remove(ID id) throws AppException;

    void remove(ID id, String username) throws AppException;

    T findById(ID id);

    T findByIdThrowIfNotFound(ID id) throws AppException;

    Slice<T, ID> findAll(Map<String, String> orderBy);

    Slice<T, ID> findAllByStatus(Map<String, String> orderBy);

    Slice<T, ID> findAll(int pageSize, Map<String, String> orderBy);

    Slice<T, ID> findAllByStatus(int pageSize, Map<String, String> sorted, Status... status);

    Page<T, ID> findAll(int pageNumber, int pageSize, Map<String, String> orderBy);

    Page<T, ID> findAllByStatus(int pageNumber, int pageSize, Map<String, String> sorted, Status... status);

}
