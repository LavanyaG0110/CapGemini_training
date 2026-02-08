package assignmnet1;


abstract class Shape{
	abstract void area();
	void display() {
		System.out.println("this is a shape");
		
	}
}

class Circle extends Shape{
	double radius=5;
	@Override 
	void area() {
		System.out.println("AREA="+ (Math.PI*radius*radius*radius));
	}
}
public class Example {
	public static void main (String [] args){
		Shape s= new Circle();
		s.display();
		s.area();
		
	}

}
