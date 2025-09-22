package com.warehouse.management.exception;

public class RackNotFoundException extends RuntimeException {

    public RackNotFoundException(Long rackId){
        super("The rack with id: " + rackId+" does not exist in our records");
    }
}
