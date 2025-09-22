package com.warehouse.management.exception;

public class PalletNotFoundException extends RuntimeException {
       public PalletNotFoundException(Long palletId){
        super("The Pallet with id: " + palletId +" does not exist in our records");
    }
}
