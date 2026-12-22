package Java8;


//LamdaExpressionwithoneparameter
interface Message{
	void display(String name);
	
}
public class LamdaExpressionwithoneparameter{
	public static void main(String[] args) {
		Message m=name-> {
			System.out.println("Welcome to "+ name);
		};
		m.display("Java");
	}
}

