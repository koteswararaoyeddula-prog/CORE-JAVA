package Java8;


//@FunctionalInterface
interface Message1{
	void show();
}
public class FunctionalInterface {
	public static void main(String[] args) {
		Message1 m=new Message1() {
			public void show() {
				System.out.println("I AM Koteswararao");
			}
		};
		m.show();
	}

}

