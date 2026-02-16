package com.model;

public class Patient {
	private int petientId;
	private String name;
	private String disease;
	private String gender;
	private int age;
	private String address;
	private String contact;
	private String medicalHistory;
	
	
	public int getPetientId() {
		return petientId;
	}
	public void setPetientId(int petientId) {
		this.petientId = petientId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDisease() {
		return disease;
	}
	public void setDisease(String disease) {
		this.disease = disease;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getContact() {
		return contact;
	}
	public void setMobNo(String contact) {
		this.contact = contact;
	}
	public String getMedicalHistory() {
		return medicalHistory;
	}
	public void setMedicalHistory(String medicalHistory) {
		this.medicalHistory = medicalHistory;
	}
	
	@Override
	public String toString() {
		return "Patient [petientId=" + petientId + ", name=" + name + ", disease=" + disease + ", gender=" + gender
				+ ", age=" + age + ", address=" + address + ", contact=" + contact + ", medicalHistory=" + medicalHistory
				+ "]";
	}
	
	
	public Patient(String name, String disease, String gender, int age, String address, String contact,
			String medicalHistory) {
		super();
		this.name = name;
		this.disease = disease;
		this.gender = gender;
		this.age = age;
		this.address = address;
		this.contact = contact;
		this.medicalHistory = medicalHistory;
	}
	
	
	public Patient() {
		// TODO Auto-generated constructor stub
	}

}
