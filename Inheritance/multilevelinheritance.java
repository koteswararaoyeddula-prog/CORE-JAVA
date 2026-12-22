package Inheritance;

class A4 {
	void run() {
		System.out.println("running");
	}
}
class B4 extends A4{
	void stop() {
		System.out.println("stopped");
	}
}
class C4 extends B4{
	void dance() {
		System.out.println("dancing");
	}
	public class multilevelinheritance{
public static void main(String[] args) {
	C4 c=new C4();
	c.run();
	c.stop();
	c.dance();
}
}
}
