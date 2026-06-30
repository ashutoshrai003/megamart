package com.megamart.exception;

public class InvalidCouponException
        extends RuntimeException {

    public InvalidCouponException(String message) {
        super(message);
    }
}
