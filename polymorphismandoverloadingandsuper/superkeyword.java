package polymorphismandoverloadingandsuper;


class Animal1{
	
	void run() {
		System.out.println("Animal is running");
	}
}
class Dog1 extends Animal1{
void run() {
	System.out.println("Dog is running");
}
}
class Cat extends Animal1{
	void stop() {
	System.out.println("Cat stopped");
	}
}
public class superkeyword{
public static void main(String[] args) {
	Dog1 d=new Dog1();
	d.run();
	Cat c=new Cat();
	c.stop();
}
}