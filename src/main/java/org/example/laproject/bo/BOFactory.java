package org.example.laproject.bo;

import org.example.laproject.bo.custom.impl.CustomerBOImpl;

import java.sql.SQLException;

public class BOFactory {
    private static BOFactory instance;
    private BOFactory() {}
    public static BOFactory getInstance() {
        return instance==null?new BOFactory():instance;
    }
    public enum BOType {
        CUSTOMER
    }
    public SuperBO getBO(BOType type){
        switch (type){
            case CUSTOMER:
                return new CustomerBOImpl();
            default:
                return null;
        }
    }
}
