package encapsulation.hacker;

/*
Write a Java program to create a class called Car with private instance variables company_name, model_name, year, and mileage. 
Provide public getter and setter methods to access and modify the company_name, model_name, and year variables. 
However, only provide a getter method for the mileage variable.
*/
public class CarPract {
	
	  private String company_name;	 
	  private String model_name;
	  private int year;
	  private double mileage;

	  // Getter method for company_name
	  public String getCompany_name() {
	    return company_name;
	  }

	  // Setter method for company_name
	  public void setCompany_name(String company_name) {
	    this.company_name = company_name;
	  }

	  // Getter method for model_name
	  public String getModel_name() {
	    return model_name;
	  }

	  // Setter method for model_name
	  public void setModel_name(String model_name) {
	    this.model_name = model_name;
	  }

	  // Getter method for year
	  public int getYear() {
	    return year;
	  }

	  // Setter method for year
	  public void setYear(int year) {
	    this.year = year;
	  }

	  // Getter method for mileage
	  public double getMileage() {
	    return mileage;
	  }
	  

	 // Main Class

	
	     public static void main(String[] args) {
	        
	         CarPract car = new CarPract();

	         // Set the values using the setter methods
	         car.setCompany_name("Chevrolet");
	         car.setModel_name("Cruze");
	         car.setYear(2009);	        
	         // mileage is not set using the setter method

	         // Get the values using the getter methods
	         String company_name = car.getCompany_name();
	         String model_name = car.getModel_name();
	         int year = car.getYear();
	         double mileage = car.getMileage();

	         // Print the values
	         System.out.println("Company Name: " + company_name);
	         System.out.println("Model Name: " + model_name);
	         System.out.println("Year: " + year);
	         System.out.println("Mileage: " + mileage);
	     }
	 }




