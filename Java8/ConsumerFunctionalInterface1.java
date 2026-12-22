package Java8;

import java.util.function.Consumer;
public class ConsumerFunctionalInterface1 {
public static void main(String[] args) {
	Consumer<String> s= (name)-> System.out.println("Name: " +name);
	Consumer<Integer> I= (marks)-> System.out.println("Marks "+marks);
	
	s.accept("XYZ");
	I.accept(85);
}
}

