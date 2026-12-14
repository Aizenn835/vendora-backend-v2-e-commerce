package com.codewithlei.vendora.product.exception;

public class ProductAlreadyDeactivatedException extends RuntimeException {
    public ProductAlreadyDeactivatedException(String message) {
        super(message);
    }

    public ProductAlreadyDeactivatedException() {
        super("This product is already deactivated.");
    }
}
