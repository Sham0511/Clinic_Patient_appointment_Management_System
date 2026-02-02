package com.clinic.util;

public class AppointmentSlotUnavailableException extends Exception {

    private String message;

    public AppointmentSlotUnavailableException(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "Appointment Slot Unavailable : " + message;
    }
}