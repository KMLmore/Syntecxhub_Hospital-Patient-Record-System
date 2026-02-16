package com.config;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.model.Patient;

public class PatientDao {
	public void addPatiet(Patient p) throws Exception {
		String sql = "INSERT INTO patients(name,age,gender,disease,contact,address,medical_history) VALUES(?,?,?,?,?,?,?)";
		try (Connection con = PatientDb.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, p.getName());
			ps.setInt(2, p.getAge());
			ps.setString(3, p.getGender());
			ps.setString(4, p.getDisease());
			ps.setString(5, p.getContact());
			ps.setString(6, p.getAddress());
			ps.setString(7, p.getMedicalHistory());
			ps.executeUpdate();
		}
	}

	public List<Patient> getAllPatients() throws Exception {
		List<Patient> list = new ArrayList<Patient>();
		String sql = "Select* FROM patients";
		try (Connection con = PatientDb.getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {
			while (rs.next())
			{
				Patient p = new Patient();
				p.setPetientId(rs.getInt("patient_id"));
				p.setName(rs.getString("name"));
				p.setAge(rs.getInt("age"));
				p.setGender(rs.getString("gender"));
				p.setDisease(rs.getString("disease"));
				p.setMobNo(rs.getString("contact"));
				p.setAddress(rs.getString("address"));
				p.setMedicalHistory(rs.getString("medical_history"));

				list.add(p);
			}
		}
		return list;
	}

	public void updateMedicalHistory(int id, String history) throws Exception {
		String sql = "UPDATE patients SET medical_history=? WHERE patient_id=?";

		try (Connection con = PatientDb.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, history);
			ps.setInt(2, id);
			ps.executeUpdate();
		}
	}

	public void deletePatient(int id) throws Exception {
		String sql = "DELETE FROM patients WHERE patient_id=?";

		try (Connection con = PatientDb.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}
}
