package com.codewithlei.vendora.product.exception;

public class ProductAlreadyActivatedException extends RuntimeException {
    public ProductAlreadyActivatedException(String message) {
        super(message);
    }

    public ProductAlreadyActivatedException() {
        super("This product is already activated.");
    }

}
