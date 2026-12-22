package Java8;

import java.util.function.Consumer;
public class ConsumerFunctionalInterface {
public static void main(String[]args) {
	Consumer<String> s=name -> System.out.println("Student " + name);
	s.accept("Koteswararo");
}
}
