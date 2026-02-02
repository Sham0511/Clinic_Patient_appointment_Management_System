package com.clinic.app;

import java.util.Date;
import java.util.Scanner;

import com.clinic.bean.Patient;
import com.clinic.service.ClinicService;
import com.clinic.util.ActiveAppointmentException;
import com.clinic.util.AppointmentSlotUnavailableException;

public class ClinicMain {

	private static ClinicService clinicService;

	public static void main(String[] args) {

		clinicService = new ClinicService();
		Scanner sc = new Scanner(System.in);

		System.out.println("--- Clinic Appointment Console ---");

		
		try {
			boolean r = clinicService.bookAppointment("PT1002", "DR101", new Date(), "12:00 AM");
			System.out.println(r ? "BOOKED" : "FAILED");
		} catch (Exception e) {
			System.out.println(e);
		}

		
		try {
			boolean r = clinicService.cancelAppointment(40001);
			System.out.println(r ? "CANCELLED" : "FAILED");
		} catch (Exception e) {
			System.out.println(e);
		}

		
		Patient p = new Patient();
		p.setPatientID("PT2005");
		p.setPatientName("Kavya Iyer");
		p.setAge(29);
		p.setGender("Female");
		p.setPhone("9988776655");

		try {
			boolean r = clinicService.addNewPatient(p);
			System.out.println(r ? "ADDED" : "FAILED");
		} catch (Exception e) {
			System.out.println(e);
		}

		sc.close();
	}
}