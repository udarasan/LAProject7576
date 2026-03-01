package org.example.laproject.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import org.example.laproject.bo.BOFactory;
import org.example.laproject.bo.custom.CustomerBO;
import org.example.laproject.dto.CustomerDTO;

import java.sql.SQLException;

public class CustomerViewController {

    @FXML
    private TextField txtCustomerAddress;

    @FXML
    private TextField txtCustomerId;

    @FXML
    private TextField txtCustomerName;

    CustomerBO customerBO= (CustomerBO) BOFactory.getInstance().getBO(BOFactory.BOType.CUSTOMER);

    @FXML
    void customerDeleteOnAction(ActionEvent event) {
       String id=txtCustomerId.getText();
        try {
            customerBO.deleteCustomer(id);
            new Alert(Alert.AlertType.INFORMATION, "Customer Deleted", ButtonType.OK).show();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();
            throw new RuntimeException(e);
        }

    }

    @FXML
    void customerSaveOnAction(ActionEvent event) {
        String id=txtCustomerId.getText();
        String name=txtCustomerName.getText();
        String address=txtCustomerAddress.getText();
        try {
            customerBO.saveCustomer(new CustomerDTO(id,name,address));
            new Alert(Alert.AlertType.INFORMATION, "Customer Saved", ButtonType.OK).show();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();
            throw new RuntimeException(e);
        }
    }

}
