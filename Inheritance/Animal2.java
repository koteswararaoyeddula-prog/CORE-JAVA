package Inheritance;

//abstraction
abstract class Animal3{
	abstract void sound();
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dog2 extends Animal3{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
}
class cat1 extends Animal3{
	@Override
	void sound() {
		System.out.println("cat meows");
	}
}
public class Animal2{
	public static void main(String[] args) {
		Dog2 a=new Dog2();
		a.sound();
		cat1 c=new cat1();
		c.sound();
	}
}

