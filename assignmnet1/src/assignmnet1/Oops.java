package assignmnet1;
import java.util.*;


//class car{
//	String color;
//	String driver;
//	
//	public void display() {
//		System.out.println("nice car");	}
//}
//public class Oops {
//	public static void main (String args[]) {
//		car c1=new car();
//		c1.color="red";
//		c1.driver="ferrari";
//		
//		
//		car c2=new car();
//		c2.driver="Max";
//		c2.color="red bull";
//		
//		c2.display();
//		
//	}
//}

















// ------classsssssss----------------------



////INTERFACE
//interface Printable {
//    void print();                                               // abstract method in interface
//}
//// ABSTRACT CLASS
//abstract class Parent {
//
//    int value;                                                  // instance variable
//    Parent(int value) {                                        // constructor using parameter
//        this.value = value;                                    // this keyword             
//    }
//    abstract void show();                                      // abstract method (no body)
//    }
//
//public class Oops extends Parent implements Printable {
//	int id;
//	static String company = "ABC";                           // static variable
//	final int MAX = 100;                                     // final variable
//	
//
//static {
//    System.out.println("Static block executed");               // static method
//}
//{
//    System.out.println("Instance block executed");             // instance method
//}
//Oops() {                                                       // default constructor
//    super(0);                                                  // super keyword
//    System.out.println("Default constructor");
//}
//Oops(int id, int value) {                                      // parameterized constructor
//    super(value);                                              // super keyword
//    this.id = id;                                              // this keyword
//    System.out.println("Parameterized constructor");
//}
//void display() {
//    System.out.println("ID: " + id);                           //INSTANCE METHOD
//}
//
//static void showCompany() {
//    System.out.println("Company: " + company);                 // STATIC METHOD
//}
//final void fixedMethod() {
//    System.out.println("Final method");                        // final method
//}
//
//@Override
//void show() {
//    System.out.println("Abstract method implemented");          //  ABSTRACT METHOD IMPLEMENTATION
//}
//@Override
//public void print() {
//    System.out.println("Interface method implemented");          // INTERFACE METHOD IMPLEMENTATION
//}                  
//
//
//public static void main(String[] args) {
//    Oops obj = new Oops(10, 20);                                  // creating object using parameterized constructor
//    obj.display();                                               // instance method call
//    obj.show();                                                   // abstract method call
//    obj.print();                                                   // interface method call
//    obj.fixedMethod();                                            // final method call

//    Oops.showCompany();                                            // static method call
//}}











// -----POLYMORPHISM---------- ALLOWS SAME METHOD NAME TO BEHAVE DIFFEENTLY 



//======= METHOD OVERLOADING----------- same method name diff parameters

//	 class cars{
//		String driver;
//		String team;
//		
//		public void display(String driver) {
//			System.out.println(driver);
//		}
//		public void display(String driver, String team ) {
//			System.out.println(driver + " ,"+team);
//		}
//   public void display(String team) { System.out.println(team); } // ERROR BCZ STRINGG NAME,TEAM CANNOT HAPPEN TYPE OR DOUNT OR ORDER SHLD DIFFER
//		
//	}
//	 public class Oops{
//		 public static void main(String[] args) {
//		 cars c1=new cars();
//		 c1.driver="max";
//		 c1.team="red bull";
//		 
//		 c1.display(c1.team);
//		 c1.display(c1.driver, c1.team);
//	 }}






//==========METHOD OVERRIDING ---------- RUNTIME , REQ INHERITENCE, SAME METHOD AS PARENT

// SINGLE LEVEL INHERITENCE

//class Shape{
//	public void area() {
//		System.out.println("displays area:");
//	}}
//	
//	class Triangle extends Shape{
//		public void area(int l, int h) {
//			System.out.println((l*h)/2);
//		}
//	}
//public class Oops{
//	public static void main (String args[]) {
//		Triangle t1=new Triangle();
//		t1.area();
//		t1.area(10,5);
//	}
//}


//// MULTI LEVEL and OVERRIDING
//class Shape {
//    public void area() {
//        System.out.println("Shape: area method");
//    }
//}
//
//class Polygon extends Shape {
//    @Override
//    public void area() {
//        super.area();  // calls Shape's method
//        System.out.println("Polygon: area method");
//    }
//}
//
//class Triangle extends Polygon {
//    @Override
//    public void area() {
//        super.area();  // calls Polygon (and Shape indirectly)
//        int l = 10, h = 5;
//        System.out.println("Triangle area: " + (l * h) / 2);
//    }
//}
//
//public class Oops {
//    public static void main(String[] args) {
//        Shape s = new Triangle();   // runtime polymorphism
//        s.area();
//    }
//}
//




////Hierarchical Inheritance
//
//class Shape {
//    public void display() {
//        System.out.println("This is a Shape");
//    }
//}
//
//class Triangle extends Shape {
//    public void area() {
//        int b = 10, h = 5;
//        System.out.println("Triangle area: " + (b * h) / 2);
//    }
//}
//
//class Rectangle extends Shape {
//    public void area() {
//        int l = 10, w = 4;
//        System.out.println("Rectangle area: " + (l * w));
//    }
//}
//
//public class Oops {
//    public static void main(String[] args) {
//
//        Triangle t = new Triangle();
//        t.display();
//        t.area();
//
//        Rectangle r = new Rectangle();
//        r.display();
//        r.area();
//    }
//}









///===========ENCAPSULATION-----combing methods and attribuutes, uses access modifiers and getter setter methods 

//
//
//class BankAccount {
//    private double balance;
//    String bankName = "ABC Bank";
//    protected String accountType = "Savings"; //accessible in subclasses
//    public String holderName;
//    public BankAccount(String holderName, double balance) {
//        this.holderName = holderName;
//        this.balance = balance;
//    }
//    public double getBalance() {
//        return balance;
//    }
//
//    public void setBalance(double amount) {
//        if (amount >= 0) {
//            balance = amount;
//        }
//    }
//}
//class PremiumAccount extends BankAccount {
//
//    public PremiumAccount(String name, double balance) {
//        super(name, balance);
//    }
//
//    public void showDetails() {
//        System.out.println("Account Type: " + accountType); // protected
//        System.out.println("Bank Name: " + bankName);       // default
//    }
//}
//
//
//public class Oops {
//    public static void main(String[] args) {
//
//        BankAccount acc = new BankAccount("Lavanya", 5000);
//        System.out.println("Holder: " + acc.holderName);
//
//        // Getter (private data access)
//        System.out.println("Balance: " + acc.getBalance());
//
//        // Setter
//        acc.setBalance(7000);
//        System.out.println("Updated Balance: " + acc.getBalance());
//
//        // Hierarchical / protected demonstration
//        PremiumAccount p = new PremiumAccount("Lavanya", 10000);
//        p.showDetails();
//    }
//}




////====ABSTRACTION---hiding implementation and showing only useful parts


//abstract class Vehicle {                 // abstract class (cannot be instantiated)
//
//    abstract void start();               // abstract method (no body, must be overridden)
//
//    public void fuelType() {              // concrete method
//        System.out.println("Vehicle uses fuel");
//    }
//
//    public void stop() {                  // concrete method
//        System.out.println("Vehicle stopped");
//    }
//}
//class Car extends Vehicle {               // Car inherits Vehicle
//
//    @Override
//    void start() {                        // implementation of abstract method
//        System.out.println("Car starts with key ignition");
//    }
//}
//class Bike extends Vehicle {              // Bike inherits Vehicle
//
//    @Override
//    void start() {                        // implementation of abstract method
//        System.out.println("Bike starts with self-start or kick");
//    }
//}
//public class Oops {
//    public static void main(String[] args) {
//
//        Vehicle v1 = new Car();            // abstract class reference, child object
//        v1.start();                        // calls Car's implementation (runtime polymorphism)
//        v1.fuelType();                    // inherited concrete method
//        v1.stop();                        // inherited concrete method
//
//        Vehicle v2 = new Bike();           // another child object
//        v2.start();                       // calls Bike's implementation
//        v2.fuelType();                    // common method
//        v2.stop();                        // common method
//    }
//}
//
//
//





////Interface ==== achieves full abstraction 

interface Payment {                              // interface -keyword

    void pay();                                  // abstract method (public by default)
}
class CreditCardPayment implements Payment {     //  implements interface -keyword

    @Override
    public void pay() {                           // must implement interface method
        System.out.println("Payment done using Credit Card");
    }
}

class UpiPayment implements Payment {             // another implementing class

    @Override
    public void pay() {                           // different implementation
        System.out.println("Payment done using UPI");
    }
}
public class Oops {
    public static void main(String[] args) {

        Payment p1 = new CreditCardPayment();     
        p1.pay();                                 // runtime polymorphism

        Payment p2 = new UpiPayment();            // another implementation
        p2.pay();                                 // dynamic method binding
    }
}

