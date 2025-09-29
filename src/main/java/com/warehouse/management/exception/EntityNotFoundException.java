package com.warehouse.management.exception;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(Long id, Class<?> entity){
        super("The" + entity.getSimpleName().toLowerCase()+" with id '"+id+"' couldn't be found in the records");
    }
}
