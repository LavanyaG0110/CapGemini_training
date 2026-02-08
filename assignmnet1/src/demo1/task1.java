package demo1;

class animal{
	void eat() {
		System.out.println("eating");
	}
}
class Dog extends animal{
	void bark() {
		System.out.println("dog barks");
	}
}
class Puppy extends Dog{
	void play() {
		System.out.println("puppy is playing");
	}
}
public class task1 {
	public static void main (String[] args) {
		Puppy p1=new Puppy();
		p1.eat();
		p1.bark();
		p1.play();
		
	}

}
