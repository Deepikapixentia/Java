package polymorphism.override;

public class Circle_Override extends Shape_Override {

	double radius;
	
	public void getRadius(double radius) {
		super.getPerimeter();
		super.getArea();
		this.radius=radius;
	}
	
	@Override
	public double getPerimeter() {
		return 2*Math.PI*radius;
			}

	@Override
	public double getArea() {
		return Math.PI*radius*radius;
	
	}
		
	public static void main(String[] args) {
		Circle_Override cir=new Circle_Override();
		cir.getRadius(8.5);
		System.out.println("The perimeter of the circle is "+cir.getPerimeter());
		System.out.println("The area of the cicle is "+cir.getArea());
		
		/*to call the parent methods this way or we can use super keyword-top
		 * Shape_Override so=new Shape_Override(); 
		 * so.getPerimeter(); 
		 * so.getArea();
		 */
	}

}
