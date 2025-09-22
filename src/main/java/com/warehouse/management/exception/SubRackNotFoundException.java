package com.warehouse.management.exception;

public class SubRackNotFoundException extends RuntimeException {
       public SubRackNotFoundException(Long subRackId){
        super("The Sub rack with id: " + subRackId +" does not exist in our records");
    }
}
