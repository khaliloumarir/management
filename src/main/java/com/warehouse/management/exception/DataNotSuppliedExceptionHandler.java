package com.warehouse.management.exception;

import org.springframework.dao.DataIntegrityViolationException;

public class DataNotSuppliedExceptionHandler extends DataIntegrityViolationException {

    public DataNotSuppliedExceptionHandler(String msg) {
        super(msg);
        
    }
    
}
