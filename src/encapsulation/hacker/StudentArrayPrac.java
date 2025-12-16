package encapsulation.hacker;

import java.util.ArrayList;
import java.util.List;

/*Write a Java program to create a class called Student with private instance variables student_id, student_name, and grades. 
Provide public getter and setter methods to access and modify the student_id and student_name variables. 
However, provide a method called addGrade() that allows adding a grade to the grades variable 
while performing additional validation.
*/

public class StudentArrayPrac {
	// instance variables
	
	private int studentid;
	private String studentname;
	//private double grades;
	private List grades;
	
	
	
	// public getter and setter methods
	
	public int getstudentid() {
		return studentid;
	}
	
	public void setstudentid(int studentid) {
		this.studentid=studentid;		
	}
	
	public String getstudentname() {
		return studentname;
	}
	
	public void setstudentname(String studentname) {
		this.studentname=studentname;	
	}
	
	public List getgrades() {
		return grades;
	}
	
	
	//method called addGrade() that allows adding a grade to the grades variable
	
	public void addgrade(double grade) {
		if (grades == null) { // getting an error if the grades is double The operator == is undefined for the argument type(s) double, null
		      grades = new ArrayList<>();
		       }
		grades.add(grade);
	}
	
	public static void main(String[] args) {
		StudentArrayPrac sap=new StudentArrayPrac();
		
		sap.setstudentid(24);
		int studentid=sap.getstudentid();
		System.out.println("The student ID is "+ studentid);
		
		sap.setstudentname("krishna");
		String studentname =sap.getstudentname();
		System.out.println("The student name is "+ studentname);
		
		// to set the values to grades we will give data in addgrades
		sap.addgrade(85.6);
		sap.addgrade(74.84);
		sap.addgrade(97.213);
		
		 List<Double> grades = sap.getgrades();
		sap.getgrades();
		System.out.println("The student grades are "+ grades);		
	}
 
}
