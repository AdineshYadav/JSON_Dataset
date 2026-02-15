package com.freightfox.jsondataset.exception;

public class InvalidQueryParameterException extends RuntimeException {
    public InvalidQueryParameterException(String parameter) {
        super("Invalid query parameter: " + parameter);
    }
}

