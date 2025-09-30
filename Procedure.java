package com.PatientDriverApp;

public class Procedure 
{
	private String procedureName;
	private String procedureDate;
	private String practitionerName;
	private double charges;
	
	// Constructor.
	public Procedure()
	{
		procedureName = "";
		procedureDate = "";
		practitionerName = "";
		charges = 0.0;
	}
	
	public Procedure(String procedureName, String procedureDate)
	{
		this.procedureName = procedureName;
		this.procedureDate = procedureDate;
	}
	
	public Procedure(String procedureName, String procedureDate, 
					 String practitionerName, double charges)
	{
		this.procedureName = procedureName;
		this.procedureDate = procedureDate;
		this.practitionerName = practitionerName;
		this.charges = charges;
	}
	
	// Accessor methods.
	
	public String getProcedureName()
	{
		return this.procedureName;
	}
	
	public String getProcedureDate()
	{
		return this.procedureDate;
	}
	
	public String getPractitionerName()
	{
		return this.practitionerName;
	}
	
	public double getCharges()
	{
		return this.charges;
	}
	
	// Mutator methods.
	
	public void setProcedureName(String procedureName)
	{
		this.procedureName = procedureName;
	}
	
	public void setProcedureDate(String procedureDate)
	{
		this.procedureDate = procedureDate;
	}
	
	public void setPractitionerName(String practitionerName)
	{
		this.practitionerName = practitionerName;
	}
	
	public void setCharges(double charges)
	{
		this.charges = charges;
	}
	
	//.....
	
	public String toString()
	{
		return "\tProcedure: " + this.procedureName + "\n"
			 + "\tProcedure Date: " + this.procedureDate + "\n"
			 + "\tPractitioner: " + this.practitionerName + "\n"
			 + "\tCharge: " + this.charges + "\n";
	}
}
