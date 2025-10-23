package com.tp.dao;

import java.util.List;

public interface IDao<T> {
    boolean create (T entity);
    boolean delete (T entity);
    boolean update (T entity);
    T findById(int id);
    List<T> findAll();
}
