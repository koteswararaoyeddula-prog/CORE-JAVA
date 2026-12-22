package StreamAPI;

import java.util.Arrays;
import java.util.List;
public class DistinctMethod {
 public static void main(String[] args) {
	 List<Integer> number=Arrays.asList(10,20,10,30,20,40);
	 number.stream().distinct().forEach(System.out::println);
 }
}