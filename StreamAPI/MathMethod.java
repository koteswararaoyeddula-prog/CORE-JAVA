package StreamAPI;

import java.util.Arrays;
import java.util.List;
public class MathMethod {
public static void main(String[]rgs) {
	List<String> names=Arrays.asList("java","python","spring");
	names.stream()
	.map(String::toUpperCase)
	.forEach(System.out::println);
}
}