package com.example.reactiveweb2.common;

import java.net.URI;

public class TimezoneNotFoundException extends RuntimeException {
    public TimezoneNotFoundException(String message) {
        super(message);
    }
}
