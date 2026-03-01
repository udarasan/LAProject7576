package org.example.laproject.dao.custom.impl;

import org.example.laproject.dao.CRUDUtil;
import org.example.laproject.dao.custom.CustomerDAO;
import org.example.laproject.entity.Customer;

import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerDAOImpl implements CustomerDAO {
    @Override
    public ArrayList<Customer> getAll() {
        return null;
    }

    @Override
    public boolean save(Customer entity) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("INSERT INTO Customer (id,name,address) VALUES (?,?,?)",
                entity.getId(),entity.getName(),entity.getAddress());
    }

    @Override
    public boolean update() {
        return false;
    }

    @Override
    public boolean delete(String id)throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("DELETE FROM Customer WHERE id=?",id);
    }

    @Override
    public boolean exits() {
        return false;
    }

    @Override
    public void search(String id) throws SQLException, ClassNotFoundException {

    }
}
