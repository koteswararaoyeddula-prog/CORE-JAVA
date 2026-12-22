package polymorphismandoverloadingandsuper;

//Superclass (parent)
class Animal6{
	String name="Animal";
	
	void sound() {
		System.out.println("Animal makes a sound");
		}
}
//Subclass (child)
class Dog5 extends Animal6{
	void bark() {
		System.out.println(name + " barks");
	}
}
public class SuperClass {
	public static void main(String[] args) {
		Dog5 d=new Dog5();
		d.sound();
		d.bark();
	}

}
