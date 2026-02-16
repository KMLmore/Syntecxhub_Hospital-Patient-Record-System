package com.service;

import java.util.List;

import com.config.PatientDao;
import com.model.Patient;

public class PatientService {

	private PatientDao dao = new PatientDao();

	public void addPatient(Patient p) throws Exception {
		dao.addPatiet(p);
	}

	public List<Patient> viewPatients() throws Exception {
		return dao.getAllPatients();
	}

	public void updateHistory(int id, String history) throws Exception {
		dao.updateMedicalHistory(id, history);
	}

	public void deletePatient(int id) throws Exception {
		dao.deletePatient(id);
	}
}
