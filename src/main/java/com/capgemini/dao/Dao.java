package com.capgemini.dao;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;

public interface Dao<T, K extends Serializable> {

    T save(T entity);

    /**
     * @see EntityManager#getReference
     */
    T getOne(K id);

    /**
     * @see EntityManager#find
     */
    T findOne(K id);

    /**
     * Finds all entities of given type using Criteria Query.
     * @return List of T
     */
    List<T> findAll();
    
    /**
     * @see EntityManager#merge
     */
    T update(T entity);

    /**
     * @see EntityManager#remove
     */
    void delete(T entity);

    /**
     * Deletes using entity reference received using {@Link EntityManager#getReference} method
     * @param id
     */
    void delete(K id);

    /**
     * Removes all entities of given type T using a JQPL delete Query. It is important to remember, that this will
     * not trigger cascades, as delete and update JPQL statements do not cause cascades.
     */
    void deleteAll();

    /**
     * Counts the number of records of given entity type using jpql query.
     * @return number of entities of the type T
     */
    long count();

    /**
     * Checks, if entity with given ID exists in the database.
     * @param id
     * @return true if the entity exists, false otherwise.
     */
    boolean exists(K id);
}
