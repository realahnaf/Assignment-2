package com.PatientDriverApp;

public class Patient 
{
	private String firstName;
	private String middleName;
	private String lastName;
	private String streetAddress;
	private String city;
	private String state;
	private String zipCode;
	private String phoneNumber;
	private String emergencyContactName;
	private String emergencyContactPhoneNumber;
	
	// Constructor.
	
	public Patient()
	{
		firstName = "";
		middleName = "";
		lastName = "";
		streetAddress = "";
		city = "";
		state = "";
		zipCode = "";
		phoneNumber = "";
		emergencyContactName = "";
		emergencyContactPhoneNumber = "";
	}
	
	public Patient(String firstName, String middleName, String lastName)
	{
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
	}
	
	public Patient(String firstName, String middleName, String lastName, 
				   String streetAddress, String city, String state, String zipCode,
				   String phoneNumber, String emergencyContactName, 
				   String emergencyContactPhoneNumber)
	{
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.streetAddress = streetAddress;
		this.city = city;
		this.state = state;
		this.zipCode = zipCode;
		this.phoneNumber = phoneNumber;
		this.emergencyContactName = emergencyContactName;
		this.emergencyContactPhoneNumber = emergencyContactPhoneNumber;
	}
	
	// Accessor methods.
	
	public String getFirstName()
	{
		return this.firstName;
	}
	
	public String getMiddleName()
	{
		return this.middleName;
	}
	
	public String getLastName()
	{
		return this.lastName;
	}
	
	public String getStreetAddress()
	{
		return this.streetAddress;
	}
	
	public String getCity()
	{
		return this.city;
	}
	
	public String getState()
	{
		return this.state;
	}
	
	public String getZipCode()
	{
		return this.zipCode;
	}
	
	public String getPhoneNumber()
	{
		return this.phoneNumber;
	}
	
	public String getEmergencyContactName()
	{
		return this.emergencyContactName;
	}
	
	public String getEmergencyContactPhoneNumber()
	{
		return this.emergencyContactPhoneNumber;
	}
	
	// Mutator methods.
	
	public void setFirstName(String firstName)
	{
		this.firstName = firstName;
	}
	
	public void setMiddleName(String middleName)
	{
		this.middleName = middleName;
	}
	
	public void setLastName(String lastName)
	{
		this.lastName = lastName;
	}
	
	public void setStreetAddress(String streetAddress)
	{
		this.streetAddress = streetAddress;
	}
	
	public void setCity(String city)
	{
		this.city = city;
	}
	
	public void setState(String state)
	{
		this.state = state;
	}
	
	public void setZipCode(String zipCode)
	{
		this.zipCode = zipCode;
	}
	
	public void setPhoneNumber(String phoneNumber)
	{
		this.phoneNumber = phoneNumber;
	}
	
	public void setEmergencyContactName(String emergencyContactName)
	{
		this.emergencyContactName = emergencyContactName;
	}
	
	public void setEmergencyContactPhoneNumber(String emergencyContactPhoneNumber)
	{
		this.emergencyContactPhoneNumber = emergencyContactPhoneNumber;
	}
	
	// .....
	
	public String toString()
	{
		return "\tName: " + buildFullName() + "\n"
			 + "\tAddress: " + buildAddress() + "\n"
			 + "\tEmergency Contact: " + buildEmergencyContact() + "\n";
	}
	
	public String buildFullName()
	{
		return this.firstName + " " + this.middleName + " " + this.lastName;
	}
	
	public String buildAddress()
	{
		return this.streetAddress + ", " + this.city + ", " + this.state + " "
			   + this.zipCode;
	}
	
	public String buildEmergencyContact()
	{
		return this.emergencyContactName + " " + this.emergencyContactPhoneNumber;
	}
	
	
}
