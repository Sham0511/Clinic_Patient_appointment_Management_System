package com.clinic.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.clinic.bean.Appointment;

import in.kce.book.util.DBUtil;

public class AppointmentDAO {

	public int generateAppointmentID() {
		int id = 0;

		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("SELECT appointment_seq.NEXTVAL FROM dual");

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				id = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return id;
	}

	public boolean recordAppointment(Appointment appt) {
		boolean flag = false;

		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("INSERT INTO appointment_tbl VALUES (?,?,?,?,?,?)");

			ps.setInt(1, appt.getAppointmentID());
			ps.setString(2, appt.getPatientID());
			ps.setString(3, appt.getDoctorID());
			ps.setDate(4, new java.sql.Date(appt.getAppointmentDate().getTime()));
			ps.setString(5, appt.getAppointmentTime());
			ps.setString(6, appt.getStatus());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				flag = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	public boolean cancelAppointment(int appointmentID) {
		boolean flag = false;

		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con
					.prepareStatement("UPDATE appointment_tbl SET status='CANCELLED' WHERE appointment_id=?");

			ps.setInt(1, appointmentID);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				flag = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	public int checkSlotAvailability(String doctorID, java.util.Date date, String time) {
		int count = 0;

		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement(
					"SELECT COUNT(*) FROM appointment_tbl WHERE doctor_id=? AND appointment_date=? AND appointment_time=? AND status='ACTIVE'");

			ps.setString(1, doctorID);
			ps.setDate(2, new java.sql.Date(date.getTime()));
			ps.setString(3, time);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				count = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}

	public int countActiveAppointmentsForPatient(String patientID) {
		int count = 0;

		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con
					.prepareStatement("SELECT COUNT(*) FROM appointment_tbl WHERE patient_id=? AND status='ACTIVE'");

			ps.setString(1, patientID);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				count = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}
}