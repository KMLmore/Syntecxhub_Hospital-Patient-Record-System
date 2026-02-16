package com.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.Scanner;

import com.config.PatientDb;
import com.model.Patient;
import com.service.PatientService;

public class Main
{

	static Scanner sc = new Scanner(System.in);
	static PatientService service = new PatientService();
	

	public static void main(String[] args) 
	{

		if (!login()) {
			System.out.println("Invalid Login. Exiting...");
			return;
		}

		int choice;
	     do {
	            System.out.println("\n===== Hospital Patient Record System =====");
	            System.out.println("1. Add Patient");
	            System.out.println("2. View All Patients");
	            System.out.println("3. Update Medical History");
	            System.out.println("4. Delete Patient");
	            System.out.println("5. Exit");
	            System.out.print("Enter Choice: ");
	            choice = sc.nextInt();
	            sc.nextLine();
	            try {
	                switch(choice) {

	                    case 1:
	                        System.out.print("Name: ");
	                        String name = sc.nextLine();

	                        System.out.print("Age: ");
	                        int age = sc.nextInt();
	                        sc.nextLine();

	                        System.out.print("Gender: ");
	                        String gender = sc.nextLine();
	                        System.out.print("Disease: ");
	                        String disease = sc.nextLine();

	                        System.out.print("mobNo: ");
	                        String mobNo = sc.nextLine();

	                        System.out.print("Address: ");
	                        String address = sc.nextLine();

	                        System.out.print("Medical History: ");
	                        String history = sc.nextLine();
	                        
	                        Patient p = new Patient(name, disease, gender, age, address, mobNo, history);
	                        service.addPatient(p);
	                        System.out.println("Patient Added Successfully");
	                        break;
	                        
	                    case 2:
	                        List<Patient> list = service.viewPatients();
	                        for(Patient pt : list) 
	                        {
	                            System.out.println(pt.getPetientId()+" | "+pt.getName()+" | "+pt.getDisease());
	                        }
	                        break;

	                    case 3:
	                        System.out.print("Enter Patient ID: ");
	                        int id = sc.nextInt();
	                        sc.nextLine();
	                        System.out.print("New Medical History: ");
	                        String newHistory = sc.nextLine();
	                        service.updateHistory(id,newHistory);
	                        System.out.println("Updated Successfully");
	                        break;
	                        
	                    case 4:
	                        System.out.print("Enter Patient ID: ");
	                        int delId = sc.nextInt();
	                        service.deletePatient(delId);
	                        System.out.println("Deleted Successfully");
	                        break;
	                }

	            } catch(Exception e)
	            {
	                System.out.println("Error: "+e.getMessage());
	            }
	              

	        } while(choice != 5);

	        System.out.println("Thank You");
	    }

	    private static boolean login() {
	        try {
	            System.out.print("Username: ");
	            String username = sc.nextLine();

	            System.out.print("Password: ");
	            String password = sc.nextLine();

	            String sql = "SELECT * FROM users WHERE username=? AND password=?";
	            
	            try(Connection con = PatientDb.getConnection();
	                    PreparedStatement ps = con.prepareStatement(sql)) {

	                    ps.setString(1, username);
	                    ps.setString(2, password);

	                    ResultSet rs = ps.executeQuery();
	                    return rs.next();
	                }

	            } catch(Exception e) {
	                return false;
	            }
	        }
	    }
