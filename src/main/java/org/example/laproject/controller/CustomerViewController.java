package org.example.laproject.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class CustomerViewController {

    @FXML
    private TextField txtCustomerAddress;

    @FXML
    private TextField txtCustomerId;

    @FXML
    private TextField txtCustomerName;

    @FXML
    void customerDeleteOnAction(ActionEvent event) {
        System.out.println(txtCustomerId.getText());

    }

    @FXML
    void customerSaveOnAction(ActionEvent event) {
        System.out.println(txtCustomerName.getText());
        System.out.println(txtCustomerAddress.getText());
    }

}
