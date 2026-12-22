package StreamAPI;

import java.util.Arrays;
import java.util.List;

public class StreamAPIExample {
	public static void main(String[] args) {
		List<Integer> number = Arrays.asList(10, 20, 30, 50, 40);
		number.stream().filter(n -> n > 25).forEach(System.out::println);
	}
}
