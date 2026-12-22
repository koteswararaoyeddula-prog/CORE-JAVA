package Interface;


//interfaceexample 
interface Animal3{
	void sound();
	void eat();
}
class Dog3 implements Animal3{
	public void sound() {
		System.out.println("Dog barks");
	}
	public void eat() {
		System.out.println("Dog eats biryani");
	}
}
public class interfaceexample{
	public static void main(String[] args) {
		Dog3 d=new Dog3();
		d.sound();
		d.eat();
	}
}
