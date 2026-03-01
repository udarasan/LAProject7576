package org.example.laproject.bo.custom.impl;

import org.example.laproject.bo.custom.CustomerBO;
import org.example.laproject.dao.DAOFactory;
import org.example.laproject.dao.custom.CustomerDAO;
import org.example.laproject.dto.CustomerDTO;
import org.example.laproject.entity.Customer;

import java.sql.SQLException;

public class CustomerBOImpl implements CustomerBO {

    CustomerDAO customerDAO = (CustomerDAO) DAOFactory.getInstance().getDAOType(DAOFactory.DAOType.CUSTOMER);
    @Override
    public boolean saveCustomer(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {
        return customerDAO.save(new Customer(customerDTO.getId(),customerDTO.getName(),customerDTO.getAddress()));
    }

    @Override
    public boolean deleteCustomer(String id) throws SQLException, ClassNotFoundException {
        return customerDAO.delete(id);
    }
}
