package com.clinic.service;

import java.sql.Connection;
import java.util.Date;
import java.util.List;

import com.clinic.bean.Appointment;
import com.clinic.bean.Patient;
import com.clinic.dao.AppointmentDAO;
import com.clinic.dao.PatientDAO;
import com.clinic.util.ActiveAppointmentException;
import com.clinic.util.AppointmentSlotUnavailableException;
import com.clinic.util.ValidationException;

import in.kce.book.util.DBUtil;

public class ClinicService {

	private PatientDAO patientDAO = new PatientDAO();
	private AppointmentDAO appointmentDAO = new AppointmentDAO();

	public Patient viewPatientDetails(String patientID) {
		try {
			if (patientID != null && !patientID.isEmpty()) {
				return patientDAO.findPatient(patientID);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<Patient> viewAllPatients() {
		return patientDAO.viewAllPatients();
	}

	public boolean addNewPatient(Patient patient) {
		try {
			if (patient != null) {
				if (patientDAO.findPatient(patient.getPatientID()) == null) {
					return patientDAO.insertPatient(patient);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean removePatient(String patientID) throws ActiveAppointmentException {

		try {
			if (patientID != null && !patientID.isEmpty()) {

				int count = appointmentDAO.countActiveAppointmentsForPatient(patientID);

				if (count > 0) {
					throw new ActiveAppointmentException("Patient has active appointments");
				}

				return patientDAO.deletePatient(patientID);
			}
		} catch (ActiveAppointmentException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	public boolean bookAppointment(String patientID, String doctorID, Date date, String time)
			throws AppointmentSlotUnavailableException {

		Connection con = null;
		boolean result = false;

		try {
			if (patientDAO.findPatient(patientID) != null) {

				int count = appointmentDAO.checkSlotAvailability(doctorID, date, time);

				if (count > 0) {
					throw new AppointmentSlotUnavailableException("Slot already booked");
				}

				con = DBUtil.getConnection();
				con.setAutoCommit(false);

				int apptID = appointmentDAO.generateAppointmentID();

				Appointment appt = new Appointment();
				appt.setAppointmentID(apptID);
				appt.setPatientID(patientID);
				appt.setDoctorID(doctorID);
				appt.setAppointmentDate(date);
				appt.setAppointmentTime(time);
				appt.setStatus("ACTIVE");

				result = appointmentDAO.recordAppointment(appt);

				if (result) {
					con.commit();
				} else {
					con.rollback();
				}
			}

		} catch (AppointmentSlotUnavailableException e) {
			throw e;
		} catch (Exception e) {
			try {
				if (con != null)
					con.rollback();
			} catch (Exception ex) {
				ex.printStackTrace();
			}
			e.printStackTrace();
		}

		return result;
	}

	public boolean cancelAppointment(int appointmentID) {

		Connection con = null;
		boolean result = false;

		try {
			con = DBUtil.getConnection();
			con.setAutoCommit(false);

			result = appointmentDAO.cancelAppointment(appointmentID);

			if (result) {
				con.commit();
			} else {
				con.rollback();
			}

		} catch (Exception e) {
			try {
				if (con != null)
					con.rollback();
			} catch (Exception ex) {
				ex.printStackTrace();
			}
			e.printStackTrace();
		}

		return result;
	}
}