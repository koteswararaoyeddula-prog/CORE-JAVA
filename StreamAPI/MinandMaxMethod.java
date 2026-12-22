package StreamAPI;

import java.util.*;
public class MinandMaxMethod {
     public static void main(String[] args) {
    	 List<Integer> number=Arrays.asList(546,345,5,8,9);
    	 int min=number.stream()
    			 .min(Integer::compareTo)
    			 .orElseThrow();
    	 System.out.println(min);
    	 int max=number.stream()
    			 .max(Integer::compareTo)
    			 .orElseThrow();
    	 System.out.println(max);
     }
}
