package org.example.laproject.dao;

import java.sql.SQLException;
import java.util.ArrayList;

public interface CurdDAO<T> extends SuperDAO{
    ArrayList<T> getAll();
    boolean save(T entity) throws SQLException, ClassNotFoundException;
    boolean update();
    boolean delete(String id) throws SQLException, ClassNotFoundException;
    boolean exits();
    void search(String id) throws SQLException, ClassNotFoundException;
}
