package com.ramiatowers.people.people_domain_exceptions.exception;

public class InvalidNameFormatException extends IllegalArgumentException {
    public InvalidNameFormatException(String message) {
        super(message);
    }
}
