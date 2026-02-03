package com.clinic.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.clinic.bean.Patient;

import in.kce.book.util.DBUtil;

public class PatientDAO {

	public Patient findPatient(String patientID) {
		Patient patient = null;

		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("SELECT * FROM patient_tbl WHERE patient_id = ?");

			ps.setString(1, patientID);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				patient = new Patient();
				patient.setPatientID(rs.getString("patient_id"));
				patient.setPatientName(rs.getString("patient_name"));
				patient.setAge(rs.getInt("age"));
				patient.setGender(rs.getString("gender"));
				patient.setPhone(rs.getString("phone"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return patient; 
	}

	public List<Patient> viewAllPatients() {
		List<Patient> list = new ArrayList<>();

		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("SELECT * FROM patient_tbl");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Patient patient = new Patient();
				patient.setPatientID(rs.getString("patient_id"));
				patient.setPatientName(rs.getString("patient_name"));
				patient.setAge(rs.getInt("age"));
				patient.setGender(rs.getString("gender"));
				patient.setPhone(rs.getString("phone"));
				list.add(patient);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	public boolean insertPatient(Patient patient) {
		boolean flag = false;

		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("INSERT INTO patient_tbl VALUES (?,?,?,?,?)");

			ps.setString(1, patient.getPatientID());
			ps.setString(2, patient.getPatientName());
			ps.setInt(3, patient.getAge());
			ps.setString(4, patient.getGender());
			ps.setString(5, patient.getPhone());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				flag = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	public boolean deletePatient(String patientID) {
		boolean flag = false;

		try {
			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("DELETE FROM patient_tbl WHERE patient_id = ?");

			ps.setString(1, patientID);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				flag = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
}