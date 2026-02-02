package com.clinic.util;

public class ActiveAppointmentException extends Exception {

    private String message;

    public ActiveAppointmentException(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "Active Appointment Exists : " + message;
    }
}