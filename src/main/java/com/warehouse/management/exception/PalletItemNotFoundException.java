package com.warehouse.management.exception;

public class PalletItemNotFoundException extends RuntimeException {
    
    public PalletItemNotFoundException(Long id)
    {
        super("Pallet item with id '"+id+"' is not in our records");
    }
}
