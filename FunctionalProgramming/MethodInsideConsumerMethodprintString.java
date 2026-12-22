package FunctionalProgramming;

import java.util.function.Consumer;
public class MethodInsideConsumerMethodprintString {
static void display(String name) {
	System.out.println(name);
}
public static void main(String[] args) {
	Consumer<String> c=MethodInsideConsumerMethodprintString::display;
	c.accept("java");
}
}
