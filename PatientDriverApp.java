/*
 * Class: CMSC203 21332
 * Instructor: Grigoriy Grinberg
 * Description: This assignment involves creating three Java classes 
 * 				to manage patient and procedure data, handle user input,
 * 				calculate total charges, and display formatted information.
 * Due: 09/29/2025
 * Platform/compiler: Windows
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ahnaf Ahmed
*/


package com.PatientDriverApp;

import java.util.Scanner;

public class PatientDriverApp 
{
	public static void main(String[] args) 
	{
		// Patient variables.
		String firstName;
		String middleName;
		String lastName;
		String streetAddress;
		String city;
		String state;
		String zipCode;
		String phoneNumber;
		String emergencyContactName;
		String emergencyContactPhoneNumber;
		
		// Procedure variables.
		String procedureName;
		String procedureDate;
		String practitionerName;
		double charges;
		
		// IO object.
		Scanner keyboard = new Scanner(System.in);
		
		// Patient object.
		Patient patient;
		
		// Procedure objects.
		Procedure p1;
		Procedure p2;
		Procedure p3;
		
		// Prompts for patient information.
		System.out.print("Enter your first name: ");
		firstName = keyboard.nextLine();
		
		System.out.print("Enter your middle name: ");
		middleName = keyboard.nextLine();
		
		System.out.print("Enter your last name: ");
		lastName = keyboard.nextLine();
		
		System.out.print("Enter your street address: ");
		streetAddress = keyboard.nextLine();
		
		System.out.print("Enter your city: ");
		city = keyboard.nextLine();
		
		System.out.print("Enter your state: ");
		state = keyboard.nextLine();
		
		System.out.print("Enter your zip code: ");
		zipCode = keyboard.nextLine();
		
		System.out.print("Enter your phone number: ");
		phoneNumber = keyboard.nextLine();
		
		System.out.print("Enter your emergency contact's name: ");
		emergencyContactName = keyboard.nextLine();
		
		System.out.print("Enter your emergency contact's phone number: ");
		emergencyContactPhoneNumber = keyboard.nextLine();
		
		// Setting patient information into the patient object.
		patient = new Patient(firstName, middleName, lastName,
						streetAddress, city, state, zipCode, phoneNumber,
						emergencyContactName, emergencyContactPhoneNumber);
		
		// First procedure information.
		System.out.print("Enter name of the first procedure: ");
		procedureName = keyboard.nextLine();
		
		System.out.print("Enter the date of when the procedure happened: ");
		procedureDate = keyboard.nextLine();
		
		System.out.print("Enter name of the practitioner: ");
		practitionerName = keyboard.nextLine();
		
		System.out.print("Enter the amount of charge: ");
		charges = keyboard.nextDouble();
		keyboard.nextLine();
		
		// Setting procedure information into the procedure object.
		p1 = new Procedure();
		
		p1.setProcedureName(procedureName);
		p1.setProcedureDate(procedureDate);
		p1.setPractitionerName(practitionerName);
		p1.setCharges(charges);
		
		// Second procedure information.
		System.out.print("Enter name of the second procedure: ");
		procedureName = keyboard.nextLine();
		
		System.out.print("Enter the date of when the procedure happened: ");
		procedureDate = keyboard.nextLine();
		
		System.out.print("Enter name of the practitioner: ");
		practitionerName = keyboard.nextLine();
		
		System.out.print("Enter the amount of charge: ");
		charges = keyboard.nextDouble();
		keyboard.nextLine();
		
		// Setting procedure information into the procedure object.
		p2 = new Procedure(procedureName, procedureDate);
	
		p2.setPractitionerName(practitionerName);
		p2.setCharges(charges);
		
		// Third procedure information.
		System.out.print("Enter name of the third procedure: ");
		procedureName = keyboard.nextLine();
		
		System.out.print("Enter the date of when the procedure happened: ");
		procedureDate = keyboard.nextLine();
		
		System.out.print("Enter name of the practitioner: ");
		practitionerName = keyboard.nextLine();
		
		System.out.print("Enter the amount of charge: ");
		charges = keyboard.nextDouble();
		keyboard.nextLine();
		
		// Setting procedure information into the procedure object.
		p3 = new Procedure(procedureName, procedureDate, practitionerName, charges);

		// Displaying everything.
		System.out.println("Patient info:");
		displayPatient(patient);
		displayProcedure(p1);
		displayProcedure(p2);
		displayProcedure(p3);
		System.out.printf("Total Charges: " + calculateTotalCharges(p1, p2, p3));
		
		// Student information.
		System.out.println("\nStudent Name: Ahnaf Ahmed");
		System.out.println("Due Date: 09/29/2025");
	}

	public static void displayPatient(Patient patient)
	{
		System.out.println(patient.toString());
	}
	
	public static void displayProcedure(Procedure procedure)
	{
		System.out.println(procedure.toString());
	}
	
	public static double calculateTotalCharges(Procedure p1, Procedure p2, Procedure p3)
	{
		return p1.getCharges() + p2.getCharges() + p3.getCharges();
	}
}
