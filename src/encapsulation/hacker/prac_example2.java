package encapsulation.hacker;

public class prac_example2 {

	//	private instance variable
	
	private Double radius;

	// get method
	public Double getradius() {
		return radius;
		}
	
	// set method
	public void setradius(Double radius) {
		this.radius=radius;
		}
	
	// method to calculate the area a=pi*r^2
	public  double areaCal() {
	// Math.PI * radius * radius;	-- getting error
		return Math.PI * radius * radius;
	}
	
	// method to calculate the circumference/perimeter p=2*pi*r
	public double perimetercal() {
		return Math.PI*2*radius;	
	}
	
	public static void main(String[]args) {
		prac_example2 p2=new prac_example2();
		
		p2.setradius(6.5);
		
		// assigning the values to variables to call them 
		double radius =p2.getradius();
		double area =p2.areaCal();
		double circum =p2.perimetercal();
		
		System.out.println("The Radius of the circle is "+ radius); 
		System.out.println("The area of the Circle is "+ area);
		System.out.println("The circumference of the circle is "+circum);
		
	}

}
