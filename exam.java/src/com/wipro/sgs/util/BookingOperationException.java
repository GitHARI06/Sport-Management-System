package com.wipro.sgs.util;

public class BookingOperationException extends Exception {

    @Override
    public String toString() {
        return "BookingOperationException: Invalid booking operation.";
    }
}