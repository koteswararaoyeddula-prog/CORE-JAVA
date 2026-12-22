package Java8;

//LandaExpressionExample
public class LandaExpressionExample{
	public static void main(String[] args) {
		Runnable r=()->{
		System.out.println("Hello Java 8 ");
		};
		r.run();
}
}